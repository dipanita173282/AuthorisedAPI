package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class OTPremultipleApproveRecordTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        OTPremultipleApproveRecord record = new OTPremultipleApproveRecord();

        List<OTPremultipleAuthorizationRecord> authList = new ArrayList<>();
        OTPremultipleAuthorizationRecord authRecord = new OTPremultipleAuthorizationRecord();
        authList.add(authRecord);

        record.setoTPremultipleApprove(authList);

        assertNotNull(record.getoTPremultipleApprove());
        assertEquals(1, record.getoTPremultipleApprove().size());
        assertSame(authRecord, record.getoTPremultipleApprove().get(0));
    }

    @Test
    void testAllArgsConstructor() {
        List<OTPremultipleAuthorizationRecord> authList = new ArrayList<>();
        OTPremultipleAuthorizationRecord authRecord = new OTPremultipleAuthorizationRecord();
        authList.add(authRecord);

        OTPremultipleApproveRecord record = new OTPremultipleApproveRecord(authList);

        assertNotNull(record.getoTPremultipleApprove());
        assertEquals(1, record.getoTPremultipleApprove().size());
        assertSame(authRecord, record.getoTPremultipleApprove().get(0));
    }
}
