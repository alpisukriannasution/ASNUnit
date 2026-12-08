/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Project).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class KeyInputTest {
    private static String press(String start, boolean negative, String... keys) {
        String s = start;
        for (String k : keys) s = KeyInput.apply(s, k, negative);
        return s;
    }

    @Test public void digitsReplaceLeadingZero() {
        assertEquals("5", press("", true, "0", "5"));
        assertEquals("-5", press("", true, "neg", "0", "5"));
        assertEquals("10", press("", true, "1", "0"));
    }

    @Test public void decimalSeparator() {
        assertEquals("0,", press("", true, ","));
        assertEquals("-0,", press("", true, "neg", ","));
        assertEquals("1,5", press("", true, "1", ",", "5"));
        assertEquals("1,", press("1,", true, ","));
    }

    @Test public void backspaceAndClear() {
        assertEquals("1", press("12", true, "back"));
        assertEquals("", press("-5", true, "back"));
        assertEquals("", press("", true, "back"));
        assertEquals("", press("123,4", true, "clear"));
    }

    @Test public void negateOnlyWhenAllowed() {
        assertEquals("-", press("", true, "neg"));
        assertEquals("5", press("-5", true, "neg"));
        assertEquals("5", press("5", false, "neg"));
    }

    @Test public void digitLimitIgnoresSignAndComma() {
        String full = "123456789012345";
        assertEquals(full, press(full, true, "1"));
        assertEquals(full, press(full, true, ","));
        assertEquals("-" + full, press("-" + full, true, "1"));
        assertEquals("12345678901234,5", press("12345678901234", true, ",", "5"));
        assertEquals("12345678901234,5", press("12345678901234,5", true, "9"));
    }

    @Test public void uncleanInputIsReset() {
        assertEquals("7", press("9,4607E15", true, "7"));
        assertFalse(KeyInput.isClean("∞"));
        assertTrue(KeyInput.isClean(""));
        assertTrue(KeyInput.isClean("-12,5"));
    }
}
