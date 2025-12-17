/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jcboe.otpreauthorization.model.request.OTPreAuthPrintContentReq;
import com.jcboe.otpreauthorization.model.response.PrintResponseDTO;
import com.jcboe.otpreauthorization.service.IMessageService;
import com.jcboe.otpreauthorization.service.IOTPreAuthDownloadPrintService;
import com.jcboe.otpreauthorization.utilities.Constant;


@RestController
/**
 * 
 * Date: 03-Dec-2022 Class: DownloadPrintController.java Purpose: API Controller
 * used for print or download Employee details
 *
 */
public class OTPreAuthDownloadPrintController {

	private IOTPreAuthDownloadPrintService downloadPrintService;
	private IMessageService msgService;

	@Autowired
	public OTPreAuthDownloadPrintController(IOTPreAuthDownloadPrintService downloadPrintService, IMessageService msgService) {
		this.downloadPrintService = downloadPrintService;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 08-nov-2025 Method: getOTPreAuthPrintContent Purpose: controller method
	 * print the content of the manager details
	 *
	 */
	@PostMapping(value = "/GetOTPreAuthPrintContent", produces = "application/json")
	public ResponseEntity<PrintResponseDTO> getOTPreAuthPrintContent(@RequestBody OTPreAuthPrintContentReq req) {

		msgService.getMessage(Constant.PRINT_API_REF);

		PrintResponseDTO response = downloadPrintService.getOTPreAuthPrintContentProcess(req);

		return new ResponseEntity<PrintResponseDTO>(response, HttpStatus.OK);
	}

}
