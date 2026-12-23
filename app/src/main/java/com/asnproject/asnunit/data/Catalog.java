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

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static com.asnproject.asnunit.data.Unit.affine;
import static com.asnproject.asnunit.data.Unit.linear;

public final class Catalog {
    private static final double INCH = 0.0254;
    private static final double FOOT = 0.3048;
    private static final double MILE = 1609.344;
    private static final double POUND = 0.45359237;
    private static final double GAL_US = 3.785411784;
    private static final double GAL_UK = 4.54609;
    private static final double LBF_FT = 1.3558179483314004;
    private static final double CAL = 4.184;
    private static final double BTU = 1055.05585262;
    private static final double HOUR = 3600.0;
    private static final double DAY = 86400.0;

    private static final List<Category> ALL = Collections.unmodifiableList(Arrays.asList(
            length(), mass(), temperature(), area(), volume(), speed(), time(),
            pressure(), power()));

    private Catalog() {}

    public static List<Category> all() {
        return ALL;
    }

    public static Category find(String id) {
        for (Category c : ALL) {
            if (c.id.equals(id)) return c;
        }
        return ALL.get(0);
    }

    private static Category length() {
        return new Category("length", "Panjang", false, "km", "m",
                linear("km", "Kilometer", "km", 1000),
                linear("m", "Meter", "m", 1),
                linear("cm", "Sentimeter", "cm", 0.01),
                linear("mm", "Milimeter", "mm", 0.001),
                linear("um", "Mikrometer", "µm", 1e-6),
                linear("nm", "Nanometer", "nm", 1e-9),
                linear("mi", "Mil", "mi", MILE),
                linear("yd", "Yard", "yd", 3 * FOOT),
                linear("ft", "Kaki", "ft", FOOT),
                linear("in", "Inci", "in", INCH),
                linear("nmi", "Mil laut", "nmi", 1852),
                linear("fur", "Furlong", "fur", 201.168),
                linear("ly", "Tahun cahaya", "ly", 9460730472580800.0));
    }

    private static Category mass() {
        return new Category("mass", "Massa", false, "kg", "g",
                linear("t", "Ton metrik", "t", 1000),
                linear("kg", "Kilogram", "kg", 1),
                linear("g", "Gram", "g", 0.001),
                linear("mg", "Miligram", "mg", 1e-6),
                linear("lb", "Pound", "lb", POUND),
                linear("oz", "Ounce", "oz", POUND / 16),
                linear("gr", "Grain", "gr", 0.00006479891),
                linear("st", "Stone", "st", POUND * 14),
                linear("ston", "Ton AS", "ton AS", POUND * 2000),
                linear("lton", "Ton Inggris", "ton UK", POUND * 2240));
    }

    private static Category temperature() {
        return new Category("temperature", "Suhu", true, "c", "f",
                affine("c", "Celsius", "°C", 1, 273.15),
                affine("f", "Fahrenheit", "°F", 5.0 / 9, 459.67 * 5.0 / 9),
                affine("k", "Kelvin", "K", 1, 0),
                affine("r", "Rankine", "°R", 5.0 / 9, 0),
                affine("de", "Delisle", "°De", -2.0 / 3, 373.15),
                affine("n", "Newton", "°N", 100.0 / 33, 273.15),
                affine("re", "Réaumur", "°Ré", 5.0 / 4, 273.15),
                affine("ro", "Rømer", "°Rø", 40.0 / 21, 273.15 - 7.5 * 40.0 / 21),
                new GasMark());
    }

    private static Category area() {
        return new Category("area", "Luas", false, "m2", "ha",
                linear("km2", "Kilometer persegi", "km²", 1e6),
                linear("ha", "Hektare", "ha", 1e4),
                linear("m2", "Meter persegi", "m²", 1),
                linear("cm2", "Sentimeter persegi", "cm²", 1e-4),
                linear("mi2", "Mil persegi", "mi²", MILE * MILE),
                linear("ac", "Acre", "ac", 4046.8564224),
                linear("yd2", "Yard persegi", "yd²", 9 * FOOT * FOOT),
                linear("ft2", "Kaki persegi", "ft²", FOOT * FOOT),
                linear("in2", "Inci persegi", "in²", INCH * INCH));
    }

    private static Category volume() {
        return new Category("volume", "Volume", false, "l", "ml",
                linear("m3", "Meter kubik", "m³", 1000),
                linear("l", "Liter", "L", 1),
                linear("ml", "Mililiter", "mL", 0.001),
                linear("cm3", "Sentimeter kubik", "cm³", 0.001),
                linear("in3", "Inci kubik", "in³", INCH * INCH * INCH * 1000),
                linear("ft3", "Kaki kubik", "ft³", FOOT * FOOT * FOOT * 1000),
                linear("yd3", "Yard kubik", "yd³", 27 * FOOT * FOOT * FOOT * 1000),
                linear("gal", "Galon AS", "gal AS", GAL_US),
                linear("galuk", "Galon Inggris", "gal UK", GAL_UK),
                linear("bbl", "Barel AS", "bbl AS", GAL_US * 31.5),
                linear("bbluk", "Barel Inggris", "bbl UK", GAL_UK * 36));
    }

    private static Category speed() {
        return new Category("speed", "Kecepatan", false, "kmh", "mph",
                linear("kmh", "Kilometer per jam", "km/j", 1000 / HOUR),
                linear("ms", "Meter per detik", "m/s", 1),
                linear("mph", "Mil per jam", "mph", MILE / HOUR),
                linear("fps", "Kaki per detik", "ft/s", FOOT),
                linear("kn", "Knot", "kn", 1852 / HOUR));
    }

    private static Category time() {
        return new Category("time", "Waktu", false, "h", "min",
                linear("y", "Tahun", "thn", 365 * DAY),
                linear("mo", "Bulan", "bln", 365 * DAY / 12),
                linear("w", "Minggu", "mgg", 7 * DAY),
                linear("d", "Hari", "hr", DAY),
                linear("h", "Jam", "jam", HOUR),
                linear("min", "Menit", "mnt", 60),
                linear("s", "Detik", "dtk", 1),
                linear("ms", "Milidetik", "ms", 1e-3),
                linear("us", "Mikrodetik", "µs", 1e-6),
                linear("ns", "Nanodetik", "ns", 1e-9));
    }

    private static Category pressure() {
        return new Category("pressure", "Tekanan", false, "bar", "psi",
                linear("mpa", "Megapascal", "MPa", 1e6),
                linear("kpa", "Kilopascal", "kPa", 1e3),
                linear("pa", "Pascal", "Pa", 1),
                linear("bar", "Bar", "bar", 1e5),
                linear("psi", "Pound per inci persegi", "psi", POUND * 9.80665 / (INCH * INCH)),
                linear("psf", "Pound per kaki persegi", "psf", POUND * 9.80665 / (FOOT * FOOT)),
                linear("atm", "Atmosfer standar", "atm", 101325),
                linear("at", "Atmosfer teknis", "at", 98066.5),
                linear("mmhg", "Milimeter air raksa", "mmHg", 133.322387415),
                linear("torr", "Torr", "Torr", 101325.0 / 760));
    }

    private static Category power() {
        return new Category("power", "Daya", false, "kw", "hp",
                linear("w", "Watt", "W", 1),
                linear("kw", "Kilowatt", "kW", 1e3),
                linear("mw", "Megawatt", "MW", 1e6),
                linear("hp", "Tenaga kuda (metrik)", "PS", 735.49875),
                linear("hpm", "Tenaga kuda (mekanik)", "hp", 33000 * LBF_FT / 60),
                linear("ftlbfs", "Kaki-pound gaya per detik", "ft·lbf/s", LBF_FT),
                linear("cals", "Kalori per detik", "cal/s", CAL),
                linear("btus", "BTU per detik", "BTU/s", BTU));
    }

    private static final class GasMark extends Unit {
        GasMark() {
            super("gm", "Gas mark", "GM");
        }

        @Override
        public double toBase(double v) {
            if (v < 0) v = 0;
            double f;
            if (v >= 1) f = 250 + 25 * v;
            else if (v >= 0.5) f = 225 + 50 * v;
            else f = 200 + 100 * v;
            return (f + 459.67) * 5.0 / 9;
        }

        @Override
        public double fromBase(double k) {
            double f = k * 9.0 / 5 - 459.67;
            double gm;
            if (f >= 275) gm = (f - 250) / 25;
            else if (f >= 250) gm = (f - 225) / 50;
            else gm = (f - 200) / 100;
            return gm < 0 ? 0 : gm;
        }
    }
}
