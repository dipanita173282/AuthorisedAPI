package com.jcboe.otpreauthorization.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.request.OTPreAuthPrintContentReq;
import com.jcboe.otpreauthorization.model.request.TimeMgmtConfig;
import com.jcboe.otpreauthorization.model.response.ExportDataOverTimePreAuth;
import com.jcboe.otpreauthorization.model.response.PrintResponseDTO;
import com.jcboe.otpreauthorization.repo.OTPreAuthDownloadPrintRepo;
import com.jcboe.otpreauthorization.utilities.Constant;

@ExtendWith(MockitoExtension.class)
class OTPreAuthDownloadPrintServiceImplTest {

	@Mock
	private OTPreAuthDownloadPrintRepo repo;

	@Mock
	private ApplicationFormPdfReplacer pdfReplacer;

	@InjectMocks
	private OTPreAuthDownloadPrintServiceImpl service;

	private OTPreAuthPrintContentReq printReq;

	@BeforeEach
	void setUp() {
		printReq = new OTPreAuthPrintContentReq();
		printReq.setTemplateName("testTemplate.pdf");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetOTPreAuthPrintContentProcess_success() throws Exception {
		// Mocking configuration value
		TimeMgmtConfig config = new TimeMgmtConfig();
		config.setConfigValue("/tmp");
		when(repo.getMgmtConfigValuesByKey("OTPreAuthTemplatePath")).thenReturn(Arrays.asList(config));

		// Mocking export data
		List<ExportDataOverTimePreAuth> exportData = Arrays.asList(new ExportDataOverTimePreAuth());
		when(repo.getOverTimePreAuthReport(printReq)).thenReturn(exportData);

		// Mocking PDF replacer
		when(pdfReplacer.replaceExportTSPayrollReportPlcHolder(any(String.class), any(List.class)))
				.thenReturn("PDF content string");

		PrintResponseDTO response = service.getOTPreAuthPrintContentProcess(printReq);

		assertTrue(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.OTPR_PCF), response.getMessage());
		assertEquals("PDF content string", response.getPrintContent());
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetOTPreAuthPrintContentProcess_noContent() throws Exception {
		TimeMgmtConfig config = new TimeMgmtConfig();
		config.setConfigValue("/tmp");
		when(repo.getMgmtConfigValuesByKey("OTPreAuthTemplatePath")).thenReturn(Arrays.asList(config));

		when(repo.getOverTimePreAuthReport(printReq)).thenReturn(Collections.emptyList());

		when(pdfReplacer.replaceExportTSPayrollReportPlcHolder(any(String.class), any(List.class))).thenReturn("");

		PrintResponseDTO response = service.getOTPreAuthPrintContentProcess(printReq);

		assertFalse(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.OTPR_NCF), response.getMessage());
		assertEquals("", response.getPrintContent());
	}

	@Test
	void testGetOTPreAuthPrintContentProcess_sqlException() throws SQLException {
		when(repo.getMgmtConfigValuesByKey("OTPreAuthTemplatePath")).thenThrow(new SQLException("DB error"));

		OTPreAuthorizationException ex = assertThrows(OTPreAuthorizationException.class,
				() -> service.getOTPreAuthPrintContentProcess(printReq));

		assertEquals(Constant.DATABASE_ERROR_MSG, ex.getMessage());
		assertTrue(ex.getCause() instanceof SQLException);
	}
}
