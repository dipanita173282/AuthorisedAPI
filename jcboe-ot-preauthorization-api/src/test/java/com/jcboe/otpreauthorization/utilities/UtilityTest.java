package com.jcboe.otpreauthorization.utilities;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

public class UtilityTest {

    private Utility utility;

    @BeforeEach
    public void setup() {
        utility = new Utility();
    }

    @Test
    public void testStringToXmlFormat() throws JsonProcessingException {
        TestObject obj = new TestObject("John", 25);
        String xml = utility.stringToXmlFormat(obj);
        assertTrue(xml.contains("John"));
        assertTrue(xml.contains("25"));
    }

    @Test
    public void testPrintJson() {
        TestObject obj = new TestObject("Jane", 30);
        String json = utility.printJson(obj);
        assertTrue(json.contains("Jane"));
        assertTrue(json.contains("30"));
    }

    @Test
    public void testResponseDate() {
        LocalDateTime now = LocalDateTime.of(2025, 11, 14, 15, 30);
        String formatted = utility.responseDate(now);
        assertEquals("11/14/2025 03:30 PM", formatted);
    }

    @Test
    public void testCovertToDate() {
        String dateStr = "11/14/2025";
        assertNotNull(utility.covertToDate(dateStr));
    }

    @Test
    public void testCovertDateToString() {
        LocalDateTime now = LocalDateTime.of(2025, 11, 14, 15, 30);
        String formatted = utility.covertDateToString(now, "yyyy-MM-dd HH:mm");
        assertEquals("2025-11-14 15:30", formatted);
    }

    @Test
    public void testCheckDateFormat() {
        assertTrue(utility.checkDateFormat("11/14/2025", "MM/dd/yyyy"));
        assertFalse(utility.checkDateFormat("2025-11-14", "MM/dd/yyyy"));
    }

    @Test
    public void testChangeDateFormatPattern() {
        String input = "11/14/2025";
        String result = utility.changeDateFormatPattern(input, "MM/dd/yyyy", "yyyyMMdd");
        assertEquals("20251114", result);
    }

    @Test
    public void testGenerateFolderCounter() {
        String folderPath = System.getProperty("java.io.tmpdir");
        String folderName = utility.generateFolderCounter(folderPath);
        assertNotNull(folderName);
        assertTrue(folderName.matches("\\d{8}(_\\d+)?"));
    }

    @Test
    public void testDistinctByKey() {
        List<TestObject> list = Arrays.asList(
                new TestObject("A", 1),
                new TestObject("B", 2),
                new TestObject("A", 3)
        );

        List<TestObject> distinctList = list.stream()
                .filter(utility.distinctByKey(TestObject::getName))
                .collect(Collectors.toList());

        assertEquals(2, distinctList.size());
    }

    // Optional: PDF generation test (creates file in temp folder)
    @Test
    public void testGeneratePDF() throws Exception {
        String tempHtml = System.getProperty("java.io.tmpdir") + "/test.html";
        String tempPdf = System.getProperty("java.io.tmpdir") + "/test.pdf";

        // create dummy HTML file
        java.nio.file.Files.writeString(java.nio.file.Path.of(tempHtml), "<html><body><h1>Hello</h1></body></html>");

        String pdfPath = utility.generatePDF(tempHtml, tempPdf);
        File pdfFile = new File(pdfPath);

        assertTrue(pdfFile.exists());
        assertTrue(pdfFile.length() > 0);

        // cleanup
        pdfFile.delete();
        new File(tempHtml).delete();
    }

    // Helper class for testing
    static class TestObject {
        private String name;
        private int age;

        public TestObject(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
    }
}
