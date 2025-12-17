package com.jcboe.otpreauthorization.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.jcboe.otpreauthorization.model.request.OTPremultipleApproveRecord;
import com.jcboe.otpreauthorization.model.request.PreAuthorizationRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.service.IMessageService;
import com.jcboe.otpreauthorization.service.IOTPreAuthorizationDataService;
import com.jcboe.otpreauthorization.utilities.Constant;

@SpringBootTest
class OTPreAuthorizationControllerTest {
	@Mock
	private IOTPreAuthorizationDataService iOvertimepreapprovalDataService;

	@Mock
	private IMessageService msgService;

	@InjectMocks
	private OTPreAuthorizationController overtimepreAuthorDataController;

	@BeforeEach
	void setUp() {
		overtimepreAuthorDataController = new OTPreAuthorizationController(iOvertimepreapprovalDataService, msgService);
	}

	@Test
	void testGetOTPreAuthorizationData() {
		PreAuthorizationRequest preApprovalRequest = new PreAuthorizationRequest();

		CommonResponseDTO expectedResponse = new CommonResponseDTO(true, "Success", "2025-06-03", null, null, null,
				null, null, null, null);

		when(iOvertimepreapprovalDataService.getOTPreAuthorizationData(preApprovalRequest))
				.thenReturn(expectedResponse);

		ResponseEntity<CommonResponseDTO> responseEntity = overtimepreAuthorDataController
				.getOTPreAuthorizationData(preApprovalRequest);

		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
		assertNotNull(responseEntity.getBody());
		assertEquals(expectedResponse, responseEntity.getBody());

		verify(msgService).getMessage(Constant.OTPA_REF);
		verify(iOvertimepreapprovalDataService).getOTPreAuthorizationData(preApprovalRequest);
	}

	@Test
	void testUpdateOTPreAuthorizationData() {
		OTPremultipleApproveRecord preApprovalResponse = new OTPremultipleApproveRecord();
		CommonResponseDTO mockResponse = new CommonResponseDTO(true, "Update Success", "2025-06-09", null, null, null,
				null, null, null, null);

		when(iOvertimepreapprovalDataService.updateOTPreAuthorizationData(preApprovalResponse))
				.thenReturn(mockResponse);

		ResponseEntity<CommonResponseDTO> responseEntity = overtimepreAuthorDataController
				.updateOTPreAuthorizationData(preApprovalResponse);

		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
		assertEquals(mockResponse, responseEntity.getBody());

		verify(msgService).getMessage(Constant.OTPA_REF);
		verify(iOvertimepreapprovalDataService).updateOTPreAuthorizationData(preApprovalResponse);
	}

}
