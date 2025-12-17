/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.request.OTPreAuthPrintContentReq;
import com.jcboe.otpreauthorization.model.request.TimeMgmtConfig;
import com.jcboe.otpreauthorization.model.response.ExportDataOverTimePreAuth;
import com.jcboe.otpreauthorization.model.response.PrintResponseDTO;
import com.jcboe.otpreauthorization.repo.OTPreAuthDownloadPrintRepo;
import com.jcboe.otpreauthorization.utilities.Constant;

@Service
public class OTPreAuthDownloadPrintServiceImpl implements IOTPreAuthDownloadPrintService {

	@Value("${temp-file-path:}")
	private String tempFilePath;

	private final Logger logger = LogManager.getLogger(OTPreAuthDownloadPrintServiceImpl.class);

	private final OTPreAuthDownloadPrintRepo timeMgmtRepo;
	private final ApplicationFormPdfReplacer applicationFormPdfReplacer;

	@Autowired
	public OTPreAuthDownloadPrintServiceImpl(OTPreAuthDownloadPrintRepo timeMgmtRepo,
			ApplicationFormPdfReplacer applicationFormPdfReplacer) {
		this.timeMgmtRepo = timeMgmtRepo;
		this.applicationFormPdfReplacer = applicationFormPdfReplacer;
	}

	/**
	 * Date: 09-11-2025 Method: getOTPreAuthPrintContentProcess Purpose: Print the
	 * form content template (direct TemplateName usage)
	 */
	@Override
	public PrintResponseDTO getOTPreAuthPrintContentProcess(OTPreAuthPrintContentReq req) {
		logger.info("Request for GetPrintContent API. PrintContentReq: {}", req);

		try {
			String mailConfigkeys = "OTPreAuthTemplatePath";
			String formContent = getDownloadedTimesheetReport(req, mailConfigkeys);

			if (StringUtils.isNotEmpty(StringUtils.strip(formContent))) {
				logger.info("Print content found successfully.");
				return new PrintResponseDTO(true, Constant.getMessageMap().get(Constant.OTPR_PCF), formContent);
			} else {
				logger.info("No print content found.");
				return new PrintResponseDTO(false, Constant.getMessageMap().get(Constant.OTPR_NCF), "");
			}

		} catch (SQLException e) {
			logger.error("Database error while processing print content", e);
			throw new OTPreAuthorizationException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE, e);
		}
	}

	private String getDownloadedTimesheetReport(OTPreAuthPrintContentReq req, String mailConfigkeys)
			throws SQLException {

		List<TimeMgmtConfig> timeMgmtConfig = timeMgmtRepo.getMgmtConfigValuesByKey(mailConfigkeys);

		String templateName = req.getTemplateName();
		File formApplication = new File(timeMgmtConfig.get(0).getConfigValue() + File.separator + templateName);

		List<ExportDataOverTimePreAuth> exportData = timeMgmtRepo.getOverTimePreAuthReport(req);

		return applicationFormPdfReplacer.replaceExportTSPayrollReportPlcHolder(formApplication.getAbsolutePath(),
				exportData);
	}
}
