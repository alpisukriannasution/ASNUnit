/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Project).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.data;

import java.util.regex.Pattern;

/** Aturan penyuntingan nilai mentah (koma desimal, tanpa pemisah ribuan) dari keypad. */
public final class KeyInput {
    public static final String CLEAR = "clear";
    public static final String BACKSPACE = "back";
    public static final String NEGATE = "neg";
    public static final String DECIMAL = ",";

    /** Batas jumlah digit (tanda minus dan koma tidak dihitung). */
    public static final int MAX_DIGITS = 15;

    private static final Pattern RAW = Pattern.compile("-?\\d*(,\\d*)?");

    private KeyInput() {}

    /** Benar bila teks adalah angka mentah yang valid, termasuk teks kosong. */
    public static boolean isClean(String s) {
        return RAW.matcher(s).matches();
    }

    /** Hasil penekanan tombol {@code key} pada nilai {@code current}; nilai lama dikembalikan bila tombol tidak berlaku. */
    public static String apply(String current, String key, boolean allowNegative) {
        String s = isClean(current) ? current : "";
        switch (key) {
            case CLEAR:
                return "";
            case BACKSPACE:
                s = s.isEmpty() ? "" : s.substring(0, s.length() - 1);
                return s.equals("-") ? "" : s;
            case NEGATE:
                if (!allowNegative) return s;
                return s.startsWith("-") ? s.substring(1) : "-" + s;
            case DECIMAL:
                if (s.contains(",") || digits(s) >= MAX_DIGITS) return s;
                return (s.isEmpty() || s.equals("-")) ? s + "0," : s + ",";
            default:
                if (digits(s) >= MAX_DIGITS) return s;
                if (s.equals("0")) return key;
                if (s.equals("-0")) return "-" + key;
                return s + key;
        }
    }

    private static int digits(String s) {
        int n = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) n++;
        }
        return n;
    }
}
