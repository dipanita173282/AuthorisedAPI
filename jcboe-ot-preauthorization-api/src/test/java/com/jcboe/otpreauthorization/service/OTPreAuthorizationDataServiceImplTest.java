package com.jcboe.otpreauthorization.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
import com.jcboe.otpreauthorization.utilities.Constant;
import com.jcboe.otpreauthorization.utilities.Utility;

@ExtendWith(MockitoExtension.class)
class OTPreAuthorizationDataServiceImplTest {

	@Mock
	private OTPreAuthorizationDataRepo repo;

	@Mock
	private Utility utility;

	@Mock
	private ApplicationConfigRepo configRepo;

	@InjectMocks
	private OTPreAuthorizationDataServiceImpl service;

	private PreAuthorizationRequest preRequest;
	private OTPremultipleApproveRecord updateRequest;

	@BeforeEach
	void setUp() {
		preRequest = new PreAuthorizationRequest();
		updateRequest = new OTPremultipleApproveRecord();
	}

	// -------------------- getOTPreAuthorizationData Tests -------------------- //

	@Test
	void testGetOTPreAuthorizationData_success() throws SQLException {
		preRequest.setPageLoad(true);
		preRequest.setGetEmplist(true);
		preRequest.setGetLocationlist(true);
		preRequest.setLookupList(true);

		when(configRepo.getRegistrationConfigValuesByKey("OTAUTH_DefaultStatusType"))
				.thenReturn(Arrays.asList(new ApplicationConfiguration(0, "Pending", null, false, null)));
		when(configRepo.getRegistrationConfigValuesByKey("OTAUTH_template_name"))
				.thenReturn(Arrays.asList(new ApplicationConfiguration(0, "Standard", null, false, null)));

		when(repo.getAllEmployeeForQuickTsPage(any(), any(), any(), any(), any()))
				.thenReturn(Arrays.asList(new EmployeeIdAndName()));
		when(repo.getLocationListDetails(any()))
				.thenReturn(Arrays.asList(new Location(1, "HQ", "HQ", true, "", "", "")));
		when(repo.getStatuswiseDataRepoCall("", "")).thenReturn(Arrays.asList(new LookUpDetails()));
		when(repo.getEmployeeBasicDetails(any(), any()))
				.thenReturn(Arrays.asList(new OTEmployeeBasicDetails("John", "Doe", "HQ")));
		when(repo.getOTPreAuthorizationData(any(), any(), any(), any()))
				.thenReturn(Arrays.asList(new OTPreAuthorizationResponseData(0, 0, null, null, null, null, null, null,
						null, null, 0, null, null, null, null, null, null, null, null)));

		CommonResponseDTO response = service.getOTPreAuthorizationData(preRequest);

		assertTrue(response.isSuccess());
		assertEquals("Pending", response.getSelectedStatusAbbvr());
		assertEquals("Standard", response.getTemplateName());
		assertFalse(response.getAllEmployeeList().isEmpty());
	}

	@Test
	void testGetOTPreAuthorizationData_noData() throws SQLException {
		preRequest.setPageLoad(true);

		when(configRepo.getRegistrationConfigValuesByKey(any())).thenReturn(Collections.emptyList());
		when(repo.getEmployeeBasicDetails(any(), any())).thenReturn(Collections.emptyList());
		when(repo.getOTPreAuthorizationData(any(), any(), any(), any())).thenReturn(Collections.emptyList());

		CommonResponseDTO response = service.getOTPreAuthorizationData(preRequest);

		assertFalse(response.isSuccess());

	}

	@Test
	void testGetOTPreAuthorizationData_sqlException() throws SQLException {
		preRequest.setPageLoad(true);

		when(repo.getEmployeeBasicDetails(any(), any())).thenThrow(new SQLException("DB Error"));

		CommonResponseDTO response = service.getOTPreAuthorizationData(preRequest);

		assertFalse(response.isSuccess());
		assertTrue(response.getMessage().contains("DB Error"));
	}

	// -------------------- updateOTPreAuthorizationData Tests --------------------
	// //

	@Test
	void testUpdateOTPreAuthorizationData_success() throws Exception {

		when(utility.stringToXmlFormat(any())).thenReturn("<xml></xml>");
		when(repo.updateOverPreAuthorizationData(any())).thenReturn(Arrays.asList(
				new PreAuthorizationOTUpdateResponse(0, 0, "1"), new PreAuthorizationOTUpdateResponse(0, 0, "2"),
				new PreAuthorizationOTUpdateResponse(0, 0, "3")));

		CommonResponseDTO response = service.updateOTPreAuthorizationData(updateRequest);

		assertTrue(response.isSuccess());
		assertTrue(response.getMessage().contains("1"));
		assertTrue(response.getMessage().contains("2"));
		assertTrue(response.getMessage().contains("3"));
	}

	@Test
	void testUpdateOTPreAuthorizationData_emptyList() throws Exception {
		updateRequest.setoTPremultipleApprove(Collections.emptyList());

		when(utility.stringToXmlFormat(any())).thenReturn("<xml></xml>");
		when(repo.updateOverPreAuthorizationData(any())).thenReturn(Collections.emptyList());

		CommonResponseDTO response = service.updateOTPreAuthorizationData(updateRequest);

		assertFalse(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.OTPA_RAN), response.getMessage());
	}

}
