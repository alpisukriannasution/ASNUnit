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
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;

import androidx.core.content.ContextCompat;

import com.asnproject.asnunit.R;

public class FadingHorizontalScrollView extends HorizontalScrollView {
    private final int mInset;
    private final int mFade;
    private final Paint mPaint = new Paint();
    private LinearGradient mLeftMask;
    private LinearGradient mRightMask;

    public FadingHorizontalScrollView(Context context) {
        this(context, null);
    }

    public FadingHorizontalScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        mInset = getResources().getDimensionPixelSize(R.dimen.asn_margin_screen);
        mFade = getResources().getDimensionPixelSize(R.dimen.asn_chip_fade);
        setHorizontalFadingEdgeEnabled(false);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        int zone = mInset + mFade;
        float stop = zone == 0 ? 0f : (float) mInset / zone;
        int bg = ContextCompat.getColor(getContext(), R.color.asn_bg);
        int[] colors = {bg, bg, bg & 0x00FFFFFF};
        float[] stops = {0f, stop, 1f};
        mLeftMask = new LinearGradient(0, 0, zone, 0, colors, stops, Shader.TileMode.CLAMP);
        mRightMask = new LinearGradient(w, 0, w - zone, 0, colors, stops, Shader.TileMode.CLAMP);
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        View child = getChildAt(0);
        int w = getWidth();
        int h = getHeight();
        if (child == null || mLeftMask == null || mFade <= 0) {
            super.dispatchDraw(canvas);
            return;
        }
        int sx = getScrollX();
        int range = Math.max(0, child.getWidth() + getPaddingLeft() + getPaddingRight() - w);
        float left = Math.min(1f, Math.max(0f, sx / (float) mFade));
        float right = Math.min(1f, Math.max(0f, (range - sx) / (float) mFade));
        if (left <= 0f && right <= 0f) {
            super.dispatchDraw(canvas);
            return;
        }

        // Latar layar polos, jadi cukup ditimpa gradasi warna latar tanpa layer offscreen.
        int save = canvas.save();
        super.dispatchDraw(canvas);
        canvas.translate(sx, 0);
        int zone = mInset + mFade;
        if (left > 0f) {
            mPaint.setShader(mLeftMask);
            mPaint.setAlpha(Math.round(255 * left));
            canvas.drawRect(0, 0, zone, h, mPaint);
        }
        if (right > 0f) {
            mPaint.setShader(mRightMask);
            mPaint.setAlpha(Math.round(255 * right));
            canvas.drawRect(w - zone, 0, w, h, mPaint);
        }
        canvas.restoreToCount(save);
    }
}
