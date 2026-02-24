package com.example.code;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HospitalTest {

	@Test
	void testGetPatient_id() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
	    assertEquals(202,h.getPatient_id());
	    }

	@Test
	void testSetPatient_id() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
	    assertEquals(202,h.getPatient_id());
	}

	@Test
	void testGetPatient_name() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
	    assertEquals("kumar",h.getPatient_name());
	}

	@Test
	void testSetPatient_name() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
		assertEquals("kumar",h.getPatient_name());
		
	}

	@Test
	void testGetDoj() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
		assertEquals("23-feb-26",h.getDoj());

	}

	@Test
	void testSetDoj() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
		assertEquals("23-feb-26",h.getDoj());
	}

	@Test
	void testGetSlot() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
		assertEquals("11am",h.getSlot());
	}

	@Test
	void testSetSlot() {
		Hospital h = new Hospital(202,"kumar","23-feb-26","11am");
		assertEquals("11am",h.getSlot());
	}

}
