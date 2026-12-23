/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.util;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;

/** Animasi ringan. Semuanya mengikuti skala animator sistem. */
public final class Motion {
    private Motion() {}

    /**
     * Masked reveal: isi naik dari balik tepi bawah yang diam. Hanya memakai clip dan translasi,
     * tanpa bitmap atau layer tambahan.
     */
    public static void reveal(final View v, final int duration, final int delay,
                              final Interpolator ease) {
        v.setAlpha(0f);
        v.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
            @Override
            public boolean onPreDraw() {
                v.getViewTreeObserver().removeOnPreDrawListener(this);
                final Rect mask = new Rect();
                ValueAnimator a = ValueAnimator.ofFloat(1f, 0f);
                a.setDuration(duration);
                a.setStartDelay(delay);
                a.setInterpolator(ease);
                a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(ValueAnimator animation) {
                        float hidden = (float) animation.getAnimatedValue();
                        int shift = Math.round(v.getHeight() * hidden);
                        v.setTranslationY(shift);
                        mask.set(0, 0, v.getWidth(), v.getHeight() - shift);
                        v.setClipBounds(hidden > 0f ? mask : null);
                        v.setAlpha(1f);
                    }
                });
                a.start();
                return true;
            }
        });
    }

    /** Pudar masuk yang singkat saat isi berganti. */
    public static void fadeIn(View v, int duration) {
        v.animate().cancel();
        v.setAlpha(0.35f);
        v.animate().alpha(1f).setDuration(duration).start();
    }
}
