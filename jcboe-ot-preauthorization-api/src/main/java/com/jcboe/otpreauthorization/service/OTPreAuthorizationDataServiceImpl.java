/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.jcboe.otpreauthorization.model.request.OTPremultipleApproveRecord;
import com.jcboe.otpreauthorization.model.request.PreAuthorizationRequest;
import com.jcboe.otpreauthorization.model.response.ApplicationConfiguration;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.model.response.EmployeeIdAndName;
import com.jcboe.otpreauthorization.model.response.Location;
import com.jcboe.otpreauthorization.model.response.LookUpDetails;
import com.jcboe.otpreauthorization.model.response.OTEmployeeBasicDetails;
import com.jcboe.otpreauthorization.model.response.OTPreAuthorizationResponseData;
import com.jcboe.otpreauthorization.model.response.PreAuthorizationOTUpdateResponse;
import com.jcboe.otpreauthorization.repo.ApplicationConfigRepo;
import com.jcboe.otpreauthorization.repo.OTPreAuthorizationDataRepo;
import com.jcboe.otpreauthorization.utilities.AES;
import com.jcboe.otpreauthorization.utilities.Constant;
import com.jcboe.otpreauthorization.utilities.Utility;

@Service
public class OTPreAuthorizationDataServiceImpl implements IOTPreAuthorizationDataService {

	private static final Logger logger = LogManager.getLogger(OTPreAuthorizationDataServiceImpl.class);

	private final OTPreAuthorizationDataRepo overtimepreauthorizationDataRepo;
	private final Utility utility;
	private ApplicationConfigRepo applicationConfigRepo;

	@Autowired
	public OTPreAuthorizationDataServiceImpl(OTPreAuthorizationDataRepo overtimepreauthorizationDataRepo,
			Utility utility, ApplicationConfigRepo applicationConfigRepo) {
		this.overtimepreauthorizationDataRepo = overtimepreauthorizationDataRepo;
		this.utility = utility;
		this.applicationConfigRepo = applicationConfigRepo;
	}

	@Override
	public CommonResponseDTO getOTPreAuthorizationData(PreAuthorizationRequest preApprovalRequest) { // NOSONAR
		logger.info("Processing getOverTimePreApprovalData for request: {}", preApprovalRequest);

		try {
			List<EmployeeIdAndName> employeeList = new ArrayList<>();
			List<Location> allLocationList = new ArrayList<>();
			List<LookUpDetails> allLookUpDetails = null;
			List<OTEmployeeBasicDetails> employeeBasicDetails = null;

			List<ApplicationConfiguration> configList = applicationConfigRepo
					.getRegistrationConfigValuesByKey("OTAUTH_DefaultStatusType");

			String selectedStatusType = CollectionUtils.isEmpty(configList) ? ""
					: configList.get(0).getConfigurationValue();

			List<ApplicationConfiguration> configListNEW = applicationConfigRepo
					.getRegistrationConfigValuesByKey("OTAUTH_template_name");

			String templatenameOt = CollectionUtils.isEmpty(configListNEW) ? ""
					: configListNEW.get(0).getConfigurationValue();

			if (preApprovalRequest.isPageLoad()) {
				preApprovalRequest.setStatus(selectedStatusType);
				preApprovalRequest.setTemplateName(templatenameOt);
			}
			String selectedActType = "";

			if (preApprovalRequest.isGetEmplist()) {
				employeeList = overtimepreauthorizationDataRepo.getAllEmployeeForQuickTsPage(
						preApprovalRequest.getLoggedinEmpId(), "", selectedActType, null, null);

			}

			if (preApprovalRequest.isGetLocationlist()) {
				allLocationList = overtimepreauthorizationDataRepo
						.getLocationListDetails(preApprovalRequest.getLoggedinEmpId());

				if (CollectionUtils.size(allLocationList) > 1) {
					Location locAll = new Location(0, "All", "All", false, "", "", "");
					allLocationList.add(0, locAll);
				}
			}

			if (preApprovalRequest.isLookupList()) {
				allLookUpDetails = overtimepreauthorizationDataRepo.getStatuswiseDataRepoCall("", "");
			} else {
				allLookUpDetails = new ArrayList<>();
			}

			employeeBasicDetails = overtimepreauthorizationDataRepo
					.getEmployeeBasicDetails(preApprovalRequest.getEmpId(), preApprovalRequest.getLoggedinEmpId());

			List<OTPreAuthorizationResponseData> otPreAuthorizationData = overtimepreauthorizationDataRepo
					.getOTPreAuthorizationData(preApprovalRequest.getEmpId(), preApprovalRequest.getLoggedinEmpId(),
							preApprovalRequest.getStatus(), preApprovalRequest.getLocationId());

			String firstName = null;
			String lastName = null;
			String location = null;

			if (CollectionUtils.isNotEmpty(employeeBasicDetails)) {
				OTEmployeeBasicDetails emp = employeeBasicDetails.get(0);
				firstName = emp.getFirstName();
				lastName = emp.getLastName();
				location = emp.getLocation();
			}

			if ((CollectionUtils.isNotEmpty(allLocationList) || !StringUtils.isEmpty(firstName)
					|| CollectionUtils.isNotEmpty(otPreAuthorizationData))
					&& "PFA".equals(preApprovalRequest.getStatus())) {

				CommonResponseDTO commonResp = new CommonResponseDTO(true,
						Constant.getMessageMap().get(Constant.OTPA_RFS), "", otPreAuthorizationData, employeeList,
						allLocationList, allLookUpDetails, firstName, lastName, location);
				commonResp.setSelectedStatusAbbvr(selectedStatusType);
				commonResp.setTemplateName(templatenameOt);
				return commonResp;

			} else if ((CollectionUtils.isNotEmpty(allLocationList) || !StringUtils.isEmpty(firstName)
					|| CollectionUtils.isNotEmpty(otPreAuthorizationData))
					&& !"PFA".equals(preApprovalRequest.getStatus())) {

				CommonResponseDTO commonResp = new CommonResponseDTO(true,
						Constant.getMessageMap().get(Constant.OTPA_RFS), "", otPreAuthorizationData, employeeList,
						allLocationList, allLookUpDetails, firstName, lastName, location);
				commonResp.setSelectedStatusAbbvr("");
				commonResp.setTemplateName(templatenameOt);
				return commonResp;

			} else if ("-3".equals(location)) {

				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_EFX), "",
						new ArrayList<>(), new ArrayList<>(), allLocationList, allLookUpDetails, firstName, lastName,
						null);
			} else if ("-4".equals(location)) {

				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_OPA), "",
						new ArrayList<>(), new ArrayList<>(), allLocationList, allLookUpDetails, firstName, lastName,
						null);
			} else {
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_NRF), "",
						new ArrayList<>(), new ArrayList<>(), allLocationList, allLookUpDetails, firstName, lastName,
						location);
			}

		} catch (SQLException e) {
			logger.error("Database error while fetching OT pre-approval data: {}", e.getMessage(), e);
			return new CommonResponseDTO(false, "Error occurred while processing request: " + e.getMessage(), "",
					new ArrayList<>(), null, null, null, null, null, null);
		}
	}

	@Override
	public CommonResponseDTO updateOTPreAuthorizationData(OTPremultipleApproveRecord preApprovalReq) {
		try {
			String otPreApproveData = null;
			preApprovalReq.getoTPremultipleApprove().forEach(e -> {
				if (!StringUtils.isEmpty(e.getEmployeeId())) {
					e.setEmployeeId(AES.decryptToString(e.getEmployeeId(), Constant.SALT_AES));
					e.setSubmittedBy(AES.decryptToString(e.getSubmittedBy(), Constant.SALT_AES));
				} else {
					e.setEmployeeId("0");
				}

			});

			otPreApproveData = utility.stringToXmlFormat(preApprovalReq.getoTPremultipleApprove());
			otPreApproveData = otPreApproveData.replace("ArrayList", "OTAuthorizationList").replace("item",
					"Authorization");

			List<PreAuthorizationOTUpdateResponse> otPreApprovalList = overtimepreauthorizationDataRepo
					.updateOverPreAuthorizationData(otPreApproveData);
			if (CollectionUtils.isNotEmpty(otPreApprovalList)) {

				long addedCount = otPreApprovalList.stream().filter(r -> "1".equals(r.getStatus())).count();
				long deletedCount = otPreApprovalList.stream().filter(r -> "2".equals(r.getStatus())).count();
				long updatedCount = otPreApprovalList.stream().filter(r -> "3".equals(r.getStatus())).count();

				List<String> messages = new ArrayList<>();

				if (addedCount > 0) {
					messages.add(addedCount + " " + Constant.getMessageMap().get(Constant.OTPA_RAS));
				}
				if (updatedCount > 0) {
					messages.add(updatedCount + " " + Constant.getMessageMap().get(Constant.OTPA_RUS));
				}
				if (deletedCount > 0) {
					messages.add(deletedCount + " " + Constant.getMessageMap().get(Constant.OTPA_RDS));
				}

				String finalMessage = String.join("<br>", messages);

				return new CommonResponseDTO(true, finalMessage, "", otPreApprovalList, null, null, null, null, null,
						null);
			} else {
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_RAN), "", null, null,
						null, null, null, null, null);
			}

		} catch (JsonProcessingException e) {
			logger.error("Error while processing updateOverTimePreApprovalData API. Error details -{} {}",
					e.getMessage(), e);
			return null;

		}

	}
}
