/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.jcboe.otpreauthorization.model.response.ExportDataOverTimePreAuth;

/**
 * 
 * 
 * Date: 09-Dec-2022 Class: ApplicationFormPdfReplacer.java
 * Purpose:ApplicationFormPdfReplacer use for update the forms
 *
 */
@Service
public class ApplicationFormPdfReplacer {

	private final Logger logger = LogManager.getLogger(ApplicationFormPdfReplacer.class);

	/*
	 * 
	 * Date: 10-11-2022 Method: replaceTemplateplcHolder Purpose:replace the form
	 * template
	 *
	 */

	public String replaceExportTSPayrollReportPlcHolder(String formPath, List<ExportDataOverTimePreAuth> exportData) {
	    File formApplication = new File(formPath);

	    try {
	        if (CollectionUtils.isNotEmpty(exportData)) {

	            String actualformContent = FileUtils.readFileToString(formApplication, StandardCharsets.UTF_8);

	            String pageBreakContent = StringUtils.substringBetween(actualformContent, "{PAGE_BREAK_STR}", "{PAGE_BREAK_END}");
	            String empRowTemplate = StringUtils.substringBetween(actualformContent, "{TBL_EMP_ROW_STR}", "{TBL_EMP_ROW_END}");

	            Map<String, List<ExportDataOverTimePreAuth>> groupByLocation = exportData.stream()
	                    .collect(Collectors.groupingBy(ExportDataOverTimePreAuth::getLocationId, LinkedHashMap::new, Collectors.toList()));

	            StringBuilder allLocationRows = new StringBuilder();

	            for (Map.Entry<String, List<ExportDataOverTimePreAuth>> locEntry : groupByLocation.entrySet()) {
	                List<ExportDataOverTimePreAuth> locationRecords = locEntry.getValue();

	                StringBuilder empAllRows = new StringBuilder();

	                for (ExportDataOverTimePreAuth empRecord : locationRecords) {
	                    String empRow = StringUtils.replaceEach(empRowTemplate,
	                            new String[]{
	                                    "{EMPLOYEE_ID}", "{EMPLOYEE_NAME}", "{WORK_DATE}", "{WORK_TIME}",
	                                    "{WORK_ORDER}", "{WORK_ORDER_TYPE}", "{COMMENTS}", "{STATUS}", "{SUBMITTED_BY}",
	                                    "{APPROVED_BY}"
	                            },
	                            new String[]{
	                                    String.valueOf(empRecord.getEmployeeId()),
	                                    empRecord.getEmployeeName(),
	                                    empRecord.getWorkDate(),
	                                    empRecord.getWorkTime(),
	                                    empRecord.getWorkOrder(),
	                                    empRecord.getWorkOrderType(),
	                                    empRecord.getComments(),
	                                    empRecord.getStatusValue(),
	                                    empRecord.getSubmittedByName(),
	                                    empRecord.getApprovedByName()
	                            });

	                    empAllRows.append(empRow);
	                }

	                String firstEmpId = String.valueOf(locationRecords.get(0).getEmployeeId());
	                String firstEmpName = locationRecords.get(0).getEmployeeName();

	                String pageSection = StringUtils.replaceEach(pageBreakContent,
	                        new String[]{
	                                "{LOCATION_ID}", "{LOCATION_NAME}", "{LOCATION_TOTAL_WORK}",
	                                "{EMPLOYEE_ID}", "{EMPLOYEE_NAME}",
	                                "{TBL_EMP_ROW_STR}" + empRowTemplate + "{TBL_EMP_ROW_END}"
	                        },
	                        new String[]{
	                                locationRecords.get(0).getLocationId(),
	                                locationRecords.get(0).getLocation(),
	                                String.valueOf(locationRecords.get(0).getLocTotalWork()),
	                                firstEmpId, firstEmpName,
	                                empAllRows.toString()
	                        });

	                allLocationRows.append(pageSection);
	            }

	            actualformContent = StringUtils.replace(actualformContent,
	                    "{PAGE_BREAK_STR}" + pageBreakContent + "{PAGE_BREAK_END}", allLocationRows.toString());

	            return actualformContent;
	        }
	    } catch (IOException e) {
	        logger.error("Error while replacing template placeholders: {}", e.getMessage(), e);
	    }

	    return null;
	}




}
