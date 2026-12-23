/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Project).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

import androidx.appcompat.widget.AppCompatEditText;

/** Kolom angka yang tidak pernah memunculkan keyboard sistem; masukan datang dari keypad internal. */
public class KeypadEditText extends AppCompatEditText {
    public KeypadEditText(Context context) {
        this(context, null);
    }

    public KeypadEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        setShowSoftInputOnFocus(false);
        setLongClickable(false);
        // Nilai dipulihkan lewat Prefs; dua kolom berid sama akan saling menimpa pada state bawaan.
        setSaveEnabled(false);
    }

    @Override
    public boolean onCheckIsTextEditor() {
        return false;
    }

    @Override
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        return null;
    }
}
