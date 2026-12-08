/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Project).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.util;

import android.content.Context;
import android.content.SharedPreferences;

public final class Prefs {
    private static final String FILE = "asn_unit";
    private static final String KEY_CATEGORY = "category";
    private static final String KEY_VALUE = "value";
    private static final String KEY_SOURCE_INPUT = "source_input";
    private static final String KEY_FROM = "from_";
    private static final String KEY_TO = "to_";

    private final SharedPreferences p;

    public Prefs(Context c) {
        p = c.getApplicationContext().getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public String category() { return p.getString(KEY_CATEGORY, "length"); }
    public String value() { return p.getString(KEY_VALUE, ""); }
    public boolean sourceIsInput() { return p.getBoolean(KEY_SOURCE_INPUT, true); }
    public String from(String category) { return p.getString(KEY_FROM + category, null); }
    public String to(String category) { return p.getString(KEY_TO + category, null); }

    public void save(String category, String value, boolean sourceIsInput, String from, String to) {
        p.edit()
                .putString(KEY_CATEGORY, category)
                .putString(KEY_VALUE, value)
                .putBoolean(KEY_SOURCE_INPUT, sourceIsInput)
                .putString(KEY_FROM + category, from)
                .putString(KEY_TO + category, to)
                .apply();
    }
}
