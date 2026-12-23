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

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class NumberFormatter {
    private static final int DECIMALS = 4;
    private static final char DECIMAL_SEPARATOR = ',';
    private static final char GROUPING_SEPARATOR = '.';
    private static final int GROUP_SIZE = 3;
    private static final MathContext PRECISION = new MathContext(15, RoundingMode.HALF_UP);
    private static final double SCIENTIFIC_FROM = 1e15;
    private static final double SCIENTIFIC_BELOW = 0.5 * Math.pow(10, -DECIMALS);
    private static final Pattern PLAIN = Pattern.compile("(-?)(\\d*)(,\\d*)?");

    private static final DecimalFormat PLAIN_FORMAT = newFormat("0.####");
    private static final DecimalFormat SCIENTIFIC_FORMAT = newFormat("0.####E0");

    private NumberFormatter() {}

    private static DecimalFormat newFormat(String pattern) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setDecimalSeparator(DECIMAL_SEPARATOR);
        DecimalFormat df = new DecimalFormat(pattern, symbols);
        df.setRoundingMode(RoundingMode.HALF_UP);
        return df;
    }

    /** Memformat hasil konversi dengan koma desimal; {@code DecimalFormat} dibagi, sehingga metode ini disinkronkan. */
    public static synchronized String format(double value) {
        if (Double.isNaN(value)) return "–";
        if (Double.isInfinite(value)) return value > 0 ? "∞" : "-∞";
        if (value == 0) return "0";

        double abs = Math.abs(value);
        boolean scientific = abs >= SCIENTIFIC_FROM || abs < SCIENTIFIC_BELOW;
        DecimalFormat df = scientific ? SCIENTIFIC_FORMAT : PLAIN_FORMAT;
        return df.format(new BigDecimal(value).round(PRECISION));
    }

    /**
     * Menyisipkan pemisah ribuan (titik) pada bagian bulat sebuah angka mentah
     * berformat "-1234567,89" (koma sebagai desimal, tanpa pemisah ribuan).
     * Teks yang bukan angka biasa, misalnya notasi ilmiah, "–", atau "∞",
     * dikembalikan apa adanya.
     */
    public static String group(String raw) {
        Matcher m = PLAIN.matcher(raw);
        if (!m.matches()) return raw;

        String sign = m.group(1);
        String integer = m.group(2);
        String fraction = m.group(3) == null ? "" : m.group(3);

        StringBuilder sb = new StringBuilder(raw.length() + integer.length() / GROUP_SIZE + 1);
        sb.append(sign);
        int first = integer.length() % GROUP_SIZE;
        if (first > 0) sb.append(integer, 0, first);
        for (int i = first; i < integer.length(); i += GROUP_SIZE) {
            if (sb.length() > sign.length()) sb.append(GROUPING_SEPARATOR);
            sb.append(integer, i, i + GROUP_SIZE);
        }
        return sb.append(fraction).toString();
    }
}
