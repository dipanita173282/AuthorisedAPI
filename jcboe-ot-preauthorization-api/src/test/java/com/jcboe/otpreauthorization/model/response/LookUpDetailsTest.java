package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LookUpDetailsTest {

    @Test
    void testDefaultConstructorAndSetters() {
        LookUpDetails lookup = new LookUpDetails();

        lookup.setLookuptablevalueId(101);
        lookup.setLookuptype("Department");
        lookup.setLookupvalueid(5);
        lookup.setLookupvalue("HR");
        lookup.setLookupabbreviation("HRD");
        lookup.setLookupdescription("Human Resources Department");
        lookup.setApplicationid(10);
        lookup.setProgramAbbvr("EMP");
        lookup.setActivityType("Insert");
        lookup.setDefaultSelectItem("Yes");

        assertEquals(101, lookup.getLookuptablevalueId());
        assertEquals("Department", lookup.getLookuptype());
        assertEquals(5, lookup.getLookupvalueid());
        assertEquals("HR", lookup.getLookupvalue());
        assertEquals("HRD", lookup.getLookupabbreviation());
        assertEquals("Human Resources Department", lookup.getLookupdescription());
        assertEquals(10, lookup.getApplicationid());
        assertEquals("EMP", lookup.getProgramAbbvr());
        assertEquals("Insert", lookup.getActivityType());
        assertEquals("Yes", lookup.getDefaultSelectItem());
    }

    @Test
    void testParameterizedConstructor() {
        LookUpDetails lookup = new LookUpDetails(
                102,
                "Location",
                7,
                "NYC",
                "NY",
                "New York City Office",
                12,
                "Update",
                "No"
        );

        assertEquals(102, lookup.getLookuptablevalueId());
        assertEquals("Location", lookup.getLookuptype());
        assertEquals(7, lookup.getLookupvalueid());
        assertEquals("NYC", lookup.getLookupvalue());
        assertEquals("NY", lookup.getLookupabbreviation());
        assertEquals("New York City Office", lookup.getLookupdescription());
        assertEquals(12, lookup.getApplicationid());
        assertEquals("Update", lookup.getActivityType());
        assertEquals("No", lookup.getDefaultSelectItem());
    }

    @Test
    void testToStringContainsAllFields() {
        LookUpDetails lookup = new LookUpDetails(
                103,
                "Designation",
                9,
                "Manager",
                "MGR",
                "Manages departments",
                15,
                "Read",
                "Default"
        );
        lookup.setProgramAbbvr("ORG");

        String result = lookup.toString();

        assertTrue(result.contains("lookuptablevalueId=103"));
        assertTrue(result.contains("lookuptype=Designation"));
        assertTrue(result.contains("lookupvalueid=9"));
        assertTrue(result.contains("lookupvalue=Manager"));
        assertTrue(result.contains("lookupabbreviation=MGR"));
        assertTrue(result.contains("lookupdescription=Manages departments"));
        assertTrue(result.contains("applicationid=15"));
        assertTrue(result.contains("programAbbvr=ORG"));
        assertTrue(result.contains("activityType=Read"));
        assertTrue(result.contains("defaultSelectItem=Default"));
    }
}
