/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 *
 * Berkas ini bagian dari proyek sumber Unit Converter Ultimate
 * (https://github.com/physphil/unitconverterultimate),
 * Copyright Phil Shadlyn dan kontributor, berlisensi Apache License 2.0.
 * Berkas ini telah dimodifikasi oleh Alpi Sukrian Nasution (ASN Project).
 *
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

public class CatalogTest {
    private static double conv(String cat, String from, String to, double v) {
        Category c = Catalog.find(cat);
        return Category.convert(v, c.find(from, null), c.find(to, null));
    }

    @Test public void length() {
        assertEquals(1000, conv("length", "km", "m", 1), 1e-9);
        assertEquals(2.54, conv("length", "in", "cm", 1), 1e-12);
        assertEquals(1.609344, conv("length", "mi", "km", 1), 1e-12);
    }

    @Test public void temperature() {
        assertEquals(212, conv("temperature", "c", "f", 100), 1e-9);
        assertEquals(-40, conv("temperature", "f", "c", -40), 1e-9);
        assertEquals(273.15, conv("temperature", "c", "k", 0), 1e-9);
        assertEquals(0, conv("temperature", "c", "de", 100), 1e-9);
        assertEquals(33, conv("temperature", "c", "n", 100), 1e-9);
        assertEquals(80, conv("temperature", "c", "re", 100), 1e-9);
        assertEquals(60, conv("temperature", "c", "ro", 100), 1e-9);
        assertEquals(491.67, conv("temperature", "f", "r", 32), 1e-9);
    }

    @Test public void gasMarkRoundTrip() {
        assertEquals(275, conv("temperature", "gm", "f", 1), 1e-9);
        assertEquals(300, conv("temperature", "gm", "f", 2), 1e-9);
        assertEquals(250, conv("temperature", "gm", "f", 0.5), 1e-9);
        assertEquals(225, conv("temperature", "gm", "f", 0.25), 1e-9);
        for (double gm : new double[]{0.25, 0.5, 0.75, 1, 4, 9}) {
            double f = conv("temperature", "gm", "f", gm);
            assertEquals(gm, conv("temperature", "f", "gm", f), 1e-9);
        }
    }

    @Test public void otherCategories() {
        assertEquals(60, conv("time", "h", "min", 1), 1e-9);
        assertEquals(764.554857984, conv("volume", "yd3", "l", 1), 1e-9);
        assertEquals(1.0 / 0.76455485798, conv("volume", "m3", "yd3", 1), 1e-8);
        assertEquals(14.5037738, conv("pressure", "bar", "psi", 1), 1e-6);
        assertEquals(1.34102209, conv("power", "kw", "hpm", 1), 1e-8);
        assertEquals(3.6, conv("speed", "ms", "kmh", 1), 1e-12);
    }

    @Test public void categoryCount() {
        assertEquals(9, Catalog.all().size());
    }

    @Test public void unknownCategoryFallsBackToFirst() {
        assertEquals(Catalog.all().get(0), Catalog.find("tidak-ada"));
    }

    @Test public void catalogIsConsistent() {
        for (Category c : Catalog.all()) {
            Set<String> ids = new HashSet<>();
            for (Unit u : c.units) {
                assertTrue(c.id + "/" + u.id, ids.add(u.id));
                if (u.id.equals("gm")) continue;
                assertEquals(c.id + "/" + u.id, 7.5, u.fromBase(u.toBase(7.5)), 1e-9);
            }
            assertTrue(c.defaultFrom() != null && c.defaultTo() != null);
        }
    }

    @Test public void formatter() {
        assertEquals("1234,5", NumberFormatter.format(1234.5));
        assertEquals("2,54", NumberFormatter.format(0.0254 / 0.01));
        assertEquals("0", NumberFormatter.format(-0.0));
        assertEquals("–", NumberFormatter.format(Double.NaN));
        assertEquals("∞", NumberFormatter.format(Double.POSITIVE_INFINITY));
        assertEquals("-∞", NumberFormatter.format(Double.NEGATIVE_INFINITY));
        assertEquals("1E-9", NumberFormatter.format(1e-9));
        assertEquals("9,4607E15", NumberFormatter.format(9460730472580800.0));
        assertEquals("-12,5", NumberFormatter.format(-12.5));
        assertEquals("0,3333", NumberFormatter.format(1.0 / 3));
    }

    @Test public void grouping() {
        assertEquals("", NumberFormatter.group(""));
        assertEquals("-", NumberFormatter.group("-"));
        assertEquals("0", NumberFormatter.group("0"));
        assertEquals("999", NumberFormatter.group("999"));
        assertEquals("1.000", NumberFormatter.group("1000"));
        assertEquals("12.345", NumberFormatter.group("12345"));
        assertEquals("1.000.000", NumberFormatter.group("1000000"));
        assertEquals("-1.234.567,89", NumberFormatter.group("-1234567,89"));
        assertEquals("1.000,", NumberFormatter.group("1000,"));
        assertEquals("0,5", NumberFormatter.group("0,5"));
        assertEquals("123.456.789.012.345", NumberFormatter.group("123456789012345"));
    }

    @Test public void groupingLeavesNonPlainTextAlone() {
        assertEquals("9,4607E15", NumberFormatter.group("9,4607E15"));
        assertEquals("1E-9", NumberFormatter.group("1E-9"));
        assertEquals("–", NumberFormatter.group("–"));
        assertEquals("∞", NumberFormatter.group("∞"));
        assertEquals("-∞", NumberFormatter.group("-∞"));
    }

    @Test public void groupedFormatterOutput() {
        assertEquals("1.234,5", NumberFormatter.group(NumberFormatter.format(1234.5)));
        assertEquals("1.000.000", NumberFormatter.group(NumberFormatter.format(1e6)));
        assertEquals("-12,5", NumberFormatter.group(NumberFormatter.format(-12.5)));
    }
}
