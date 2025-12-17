package com.jcboe.otpreauthorization.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.jcboe.otpreauthorization.model.response.ExportDataOverTimePreAuth;

class ApplicationFormPdfReplacerTest {

	private ApplicationFormPdfReplacer replacer;

	@TempDir
	File tempDir;

	private File templateFile;

	@BeforeEach
	void setUp() throws IOException {
		replacer = new ApplicationFormPdfReplacer();

		// Create a temporary template file
		templateFile = new File(tempDir, "template.html");
		String templateContent = "<html>\n" + "{PAGE_BREAK_STR}LocationTemplate{PAGE_BREAK_END}\n"
				+ "{TBL_EMP_ROW_STR}EmployeeRow{TBL_EMP_ROW_END}\n" + "</html>";
		FileUtils.writeStringToFile(templateFile, templateContent, StandardCharsets.UTF_8);
	}

	@Test
	void testReplaceExportTSPayrollReportPlcHolder_success() {
		ExportDataOverTimePreAuth record = new ExportDataOverTimePreAuth();
		record.setLocationId("L1");
		record.setLocation("HQ");
		record.setLocTotalWork(8.5);
		record.setEmployeeName("E101");
		record.setEmployeeName("John Doe");
		record.setWorkDate("2025-11-14");
		record.setWorkTime("08:00");
		record.setWorkOrder("WO123");
		record.setWorkOrderType("Normal");
		record.setComments("Overtime");
		record.setStatusValue("Approved");
		record.setSubmittedByName("Manager");
		record.setApprovedByName("Director");

		List<ExportDataOverTimePreAuth> data = Arrays.asList(record);

		String result = replacer.replaceExportTSPayrollReportPlcHolder(templateFile.getAbsolutePath(), data);

		assertNotNull(result);
		assertTrue(result.contains("E101"));
		assertTrue(result.contains("John Doe"));
		assertTrue(result.contains("HQ"));
		assertTrue(result.contains("Approved"));
	}

	@Test
	void testReplaceExportTSPayrollReportPlcHolder_emptyData() {
		List<ExportDataOverTimePreAuth> data = Arrays.asList();
		String result = replacer.replaceExportTSPayrollReportPlcHolder(templateFile.getAbsolutePath(), data);
		assertNull(result, "Expected null when export data is empty");
	}

	@Test
	void testReplaceExportTSPayrollReportPlcHolder_fileNotFound() {
		List<ExportDataOverTimePreAuth> data = Arrays.asList(new ExportDataOverTimePreAuth());
		String result = replacer.replaceExportTSPayrollReportPlcHolder("invalid_path.html", data);
		assertNull(result, "Expected null when file does not exist");
	}
}
