/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Project).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

import com.asnproject.asnunit.R;

public final class AsnSnack {
    private static final String TAG = AsnSnack.class.getName();
    private static final int DURATION_MS = 2500;

    private AsnSnack() {}

    public static void show(Activity a, @StringRes int message) {
        if (a.isFinishing()) return;
        final ViewGroup content = a.findViewById(android.R.id.content);
        if (!(content instanceof FrameLayout)) return;

        View old = content.findViewWithTag(TAG);
        if (old != null) content.removeView(old);

        float d = a.getResources().getDisplayMetrics().density;
        final TextView bar = new TextView(a);
        bar.setTag(TAG);
        bar.setText(message);
        bar.setTextSize(14);
        bar.setIncludeFontPadding(false);
        bar.setLineSpacing(Math.round(4 * d), 1f);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setMinHeight(Math.round(48 * d));
        bar.setPadding(Math.round(16 * d), Math.round(12 * d), Math.round(16 * d), Math.round(12 * d));
        bar.setTextColor(ContextCompat.getColor(a, R.color.asn_panel));
        bar.setTypeface(ResourcesCompat.getFont(a, R.font.poppins_regular));
        bar.setBackgroundResource(R.drawable.asn_snackbar_bg);
        bar.setClickable(true);
        bar.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);

        int m = Math.round(16 * d);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.BOTTOM);
        lp.setMargins(m, 0, m, m);
        content.addView(bar, lp);

        bar.setAlpha(0f);
        bar.animate().alpha(1f)
                .setDuration(a.getResources().getInteger(R.integer.asn_motion_fade))
                .start();

        final int exitMs = a.getResources().getInteger(R.integer.asn_motion_fade);
        bar.postDelayed(new Runnable() {
            @Override public void run() { dismiss(content, bar, exitMs); }
        }, DURATION_MS);
    }

    private static void dismiss(final ViewGroup content, final View bar, int exitMs) {
        if (bar.getParent() == null) return;
        bar.animate().cancel();
        bar.animate().alpha(0f).setDuration(exitMs).setListener(new AnimatorListenerAdapter() {
            @Override public void onAnimationEnd(Animator animation) {
                content.removeView(bar);
            }
        }).start();
    }
}
