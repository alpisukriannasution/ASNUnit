/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Project
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Project).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnproject.asnunit.ui;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.asnproject.asnunit.R;
import com.asnproject.asnunit.data.Catalog;
import com.asnproject.asnunit.data.Category;
import com.asnproject.asnunit.data.KeyInput;
import com.asnproject.asnunit.data.NumberFormatter;
import com.asnproject.asnunit.data.Unit;
import com.asnproject.asnunit.util.AsnSnack;
import com.asnproject.asnunit.util.Motion;
import com.asnproject.asnunit.util.Prefs;

import java.util.ArrayList;
import java.util.List;

public class ConverterActivity extends AppCompatActivity {
    private Prefs mPrefs;
    private Category mCategory;

    private Field mInput;
    private Field mOutput;
    private Field mActive;

    private HorizontalScrollView mChipScroll;
    private LinearLayout mChipRow;
    private final List<TextView> mChips = new ArrayList<>();
    private View mNegateKey;
    private ListPopupWindow mPopup;
    private Typeface mRegular;
    private Typeface mMedium;

    private final class Field {
        final boolean isInput;
        final View root;
        final KeypadEditText edit;
        final TextView symbol;
        final TextView name;
        final View unitButton;
        final ImageView chevron;
        final String label;
        Unit unit;
        /** Nilai mentah: koma desimal, tanpa pemisah ribuan. Yang tampil di layar adalah versi berpemisah. */
        String raw = "";

        @SuppressLint("ClickableViewAccessibility")
        Field(boolean isInput, View root, int labelRes) {
            this.isInput = isInput;
            this.root = root;
            this.edit = root.findViewById(R.id.field_value);
            this.symbol = root.findViewById(R.id.field_unit_symbol);
            this.name = root.findViewById(R.id.field_unit_name);
            this.unitButton = root.findViewById(R.id.field_unit_button);
            this.chevron = root.findViewById(R.id.field_unit_chevron);
            this.label = getString(labelRes);

            final GestureDetector detector = new GestureDetector(ConverterActivity.this,
                    new GestureDetector.SimpleOnGestureListener() {
                        @Override
                        public boolean onDown(MotionEvent e) {
                            return true;
                        }

                        @Override
                        public boolean onSingleTapUp(MotionEvent e) {
                            setActive(Field.this);
                            return true;
                        }

                        @Override
                        public void onLongPress(MotionEvent e) {
                            copy(edit.getText().toString());
                        }
                    });
            edit.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    detector.onTouchEvent(event);
                    return true;
                }
            });

            View.OnClickListener activate = new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    setActive(Field.this);
                }
            };
            edit.setOnClickListener(activate);
            root.setOnClickListener(activate);
            unitButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showUnitMenu(Field.this);
                }
            });
            describe("");
        }

        void setText(String value) {
            raw = value;
            String shown = NumberFormatter.group(value);
            if (!shown.contentEquals(edit.getText())) {
                edit.setText(shown);
                edit.setSelection(edit.getText().length());
            }
            describe(shown);
        }

        /** Label saja akan menutupi isi kolom bagi pembaca layar, sehingga nilai ikut dibacakan. */
        private void describe(String shown) {
            edit.setContentDescription(label + ": " + (shown.isEmpty() ? "0" : shown));
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setBackgroundDrawableResource(R.color.asn_bg);
        setContentView(R.layout.activity_converter);

        mPrefs = new Prefs(this);
        mRegular = ResourcesCompat.getFont(this, R.font.poppins_regular);
        mMedium = ResourcesCompat.getFont(this, R.font.poppins_medium);
        applyEdgeToEdge();
        mChipScroll = findViewById(R.id.chip_scroll);
        mChipRow = findViewById(R.id.chip_row);

        mInput = new Field(true, findViewById(R.id.field_input), R.string.label_input);
        mOutput = new Field(false, findViewById(R.id.field_output), R.string.label_output);

        setUpKeypad(findViewById(R.id.keypad));
        buildChips();

        mActive = mPrefs.sourceIsInput() ? mInput : mOutput;
        String saved = mPrefs.value();
        mActive.setText(KeyInput.isClean(saved) ? saved : "");
        selectCategory(Catalog.find(mPrefs.category()));
        updateActiveUi();
        // Hanya saat dibuka pertama kali, bukan ketika orientasi berganti.
        if (savedInstanceState == null) reveal();
    }

    /** Bilah sistem tembus pandang; konten diberi jarak sesuai inset sehingga latarnya tampil di sana. */
    private void applyEdgeToEdge() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content),
                new OnApplyWindowInsetsListener() {
                    @Override
                    public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                        Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                                | WindowInsetsCompat.Type.displayCutout());
                        v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                        return WindowInsetsCompat.CONSUMED;
                    }
                });
    }

    private void reveal() {
        View[] views = {findViewById(R.id.title), mChipScroll, mInput.root, mOutput.root,
                findViewById(R.id.keypad)};
        Interpolator ease = AnimationUtils.loadInterpolator(this, R.interpolator.asn_ease_soft);
        int duration = integer(R.integer.asn_motion_reveal);
        int stagger = integer(R.integer.asn_motion_stagger);
        for (int i = 0; i < views.length; i++) {
            Motion.reveal(views[i], duration, i * stagger, ease);
        }
    }

    private int integer(int res) {
        return getResources().getInteger(res);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mPopup != null) mPopup.dismiss();
        saveState();
    }

    private void saveState() {
        if (mCategory == null) return;
        mPrefs.save(mCategory.id, mActive.raw, mActive.isInput, mInput.unit.id, mOutput.unit.id);
    }

    private void setUpKeypad(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) view;
            for (int i = 0; i < g.getChildCount(); i++) setUpKeypad(g.getChildAt(i));
        }
        final Object tag = view.getTag();
        if (!(tag instanceof String)) return;
        if (KeyInput.NEGATE.equals(tag)) mNegateKey = view;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                onKey((String) tag);
            }
        });
        if (KeyInput.BACKSPACE.equals(tag)) {
            view.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    onKey(KeyInput.CLEAR);
                    return true;
                }
            });
        }
    }

    private void onKey(String key) {
        String next = KeyInput.apply(mActive.raw, key, mCategory.allowNegative);
        if (next.equals(mActive.raw)) return;
        mActive.setText(next);
        convertFromActive();
    }

    private void setActive(Field f) {
        if (f != mActive) {
            if (!KeyInput.isClean(f.raw)) {
                mInput.setText("");
                mOutput.setText("");
            }
            mActive = f;
        }
        updateActiveUi();
    }

    private void updateActiveUi() {
        mInput.root.setActivated(mActive == mInput);
        mOutput.root.setActivated(mActive == mOutput);
        mActive.edit.requestFocus();
        mActive.edit.setSelection(mActive.edit.getText().length());
    }

    private Field other(Field f) {
        return f == mInput ? mOutput : mInput;
    }

    private void buildChips() {
        final int chipHeight = getResources().getDimensionPixelSize(R.dimen.asn_touch_min);
        final int chipGap = getResources().getDimensionPixelSize(R.dimen.asn_space_s);
        final List<Category> all = Catalog.all();
        for (int i = 0; i < all.size(); i++) {
            final Category c = all.get(i);
            TextView chip = new TextView(this, null, 0, R.style.ASN_Chip);
            chip.setText(c.name);
            chip.setTag(c);
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (c != mCategory) {
                        saveState();
                        selectCategory(c);
                        updateActiveUi();
                        Motion.fadeIn(mInput.root, integer(R.integer.asn_motion_fade));
                        Motion.fadeIn(mOutput.root, integer(R.integer.asn_motion_fade));
                    }
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, chipHeight);
            lp.rightMargin = (i == all.size() - 1) ? 0 : chipGap;
            mChipRow.addView(chip, lp);
            mChips.add(chip);
        }
    }

    private void selectCategory(Category c) {
        mCategory = c;
        mInput.unit = c.find(mPrefs.from(c.id), c.defaultFrom());
        mOutput.unit = c.find(mPrefs.to(c.id), c.defaultTo());

        for (TextView chip : mChips) {
            boolean selected = chip.getTag() == c;
            chip.setSelected(selected);
            applyChipIcon(chip, selected);
            if (selected) revealChip(chip);
        }

        mNegateKey.setEnabled(c.allowNegative);
        if (!c.allowNegative && mActive.raw.startsWith("-")) {
            mActive.setText(mActive.raw.substring(1));
        }
        applyLabels();
        convertFromActive();
    }

    /** Menggulir chip terpilih ke area terlihat; sebelum tata letak selesai, penggulirannya ditunda tanpa animasi. */
    private void revealChip(final TextView chip) {
        if (chip.isLaidOut()) {
            if (ValueAnimator.areAnimatorsEnabled()) {
                mChipScroll.smoothScrollTo(chipScrollX(chip), 0);
            } else {
                mChipScroll.scrollTo(chipScrollX(chip), 0);
            }
            return;
        }
        chip.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b,
                                       int ol, int ot, int or, int ob) {
                v.removeOnLayoutChangeListener(this);
                mChipScroll.scrollTo(chipScrollX(chip), 0);
            }
        });
    }

    private static int chipScrollX(View chip) {
        return Math.max(0, chip.getLeft() - chip.getWidth());
    }

    private void applyChipIcon(TextView chip, boolean selected) {
        if (!selected) {
            chip.setCompoundDrawablesRelative(null, null, null, null);
            return;
        }
        chip.setCompoundDrawablesRelative(
                checkIcon(R.dimen.asn_icon_xs), null, null, null);
    }

    private Drawable checkIcon(int sizeRes) {
        Drawable check = ContextCompat.getDrawable(this, R.drawable.asn_ic_check);
        if (check == null) return null;
        check = check.mutate();
        int size = getResources().getDimensionPixelSize(sizeRes);
        check.setBounds(0, 0, size, size);
        return check;
    }

    private Drawable tinted(Drawable d, int colorRes) {
        if (d != null) d.setTint(ContextCompat.getColor(this, colorRes));
        return d;
    }

    private void applyLabels() {
        for (Field f : new Field[]{mInput, mOutput}) {
            f.symbol.setText(f.unit.symbol);
            f.name.setText(f.unit.name);
            f.unitButton.setContentDescription(getString(R.string.pick_unit_current, f.unit.name));
        }
    }

    private void showUnitMenu(final Field field) {
        if (mPopup != null && mPopup.isShowing()) return;
        final List<Unit> units = mCategory.units;
        final ListPopupWindow popup = new ListPopupWindow(this);
        mPopup = popup;
        popup.setAnchorView(field.unitButton);
        popup.setModal(true);
        popup.setAnimationStyle(R.style.ASN_PopupAnimation);
        popup.setAdapter(new UnitAdapter(units, field.unit));
        popup.setContentWidth(getResources().getDimensionPixelSize(R.dimen.asn_menu_width));
        popup.setDropDownGravity(Gravity.END);
        popup.setVerticalOffset(getResources().getDimensionPixelSize(R.dimen.asn_space_s));
        popup.setBackgroundDrawable(ContextCompat.getDrawable(this, R.drawable.asn_menu_bg));
        popup.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                field.unit = units.get(position);
                popup.dismiss();
                applyLabels();
                convertFromActive();
            }
        });
        final View scrim = showScrim();
        rotateChevron(field, 180f);
        popup.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public void onDismiss() {
                hideScrim(scrim);
                rotateChevron(field, 0f);
            }
        });
        popup.show();

        ListView list = popup.getListView();
        if (list != null) {
            int pad = getResources().getDimensionPixelSize(R.dimen.asn_space_s);
            list.setSelector(new ColorDrawable(Color.TRANSPARENT));
            list.setDivider(null);
            list.setVerticalScrollBarEnabled(false);
            list.setPadding(0, pad, 0, pad);
            list.setClipToPadding(false);
            final float radius = getResources().getDimension(R.dimen.asn_radius_m);
            list.setOutlineProvider(new ViewOutlineProvider() {
                @Override
                public void getOutline(View v, Outline outline) {
                    outline.setRoundRect(0, 0, v.getWidth(), v.getHeight(), radius);
                }
            });
            list.setClipToOutline(true);
            list.setSelection(Math.max(0, mCategory.indexOf(field.unit) - 2));
        }
    }

    private View showScrim() {
        View scrim = new View(this);
        scrim.setBackgroundColor(ContextCompat.getColor(this, R.color.asn_scrim));
        scrim.setClickable(true);
        ((ViewGroup) getWindow().getDecorView()).addView(scrim, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        scrim.setAlpha(0f);
        scrim.animate().alpha(1f).setDuration(integer(R.integer.asn_motion_fade)).start();
        return scrim;
    }

    private void hideScrim(final View scrim) {
        final ViewGroup decor = (ViewGroup) getWindow().getDecorView();
        scrim.animate().alpha(0f).setDuration(getResources().getInteger(R.integer.asn_motion_press))
                .withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        decor.removeView(scrim);
                    }
                }).start();
    }

    private void rotateChevron(Field field, float degrees) {
        field.chevron.animate().rotation(degrees)
                .setDuration(integer(R.integer.asn_motion_fade))
                .start();
    }

    private final class UnitAdapter extends BaseAdapter {
        private final List<Unit> units;
        private final Unit selected;
        private final Drawable check = tinted(checkIcon(R.dimen.asn_icon_s), R.color.asn_accent);

        UnitAdapter(List<Unit> units, Unit selected) {
            this.units = units;
            this.selected = selected;
        }

        @Override public int getCount() { return units.size(); }
        @Override public Object getItem(int position) { return units.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView tv = (TextView) convertView;
            if (tv == null) {
                tv = (TextView) LayoutInflater.from(ConverterActivity.this)
                        .inflate(R.layout.item_dropdown, parent, false);
            }
            Unit u = units.get(position);
            boolean isSelected = u == selected;
            tv.setText(u.label());
            tv.setActivated(isSelected);
            tv.setTextColor(ContextCompat.getColor(ConverterActivity.this,
                    isSelected ? R.color.asn_ink : R.color.asn_sub));
            tv.setTypeface(isSelected ? mMedium : mRegular);
            tv.setCompoundDrawablesRelative(null, null, isSelected ? check : null, null);
            return tv;
        }
    }

    private void convertFromActive() {
        Field src = mActive;
        Field dst = other(src);
        String s = src.raw;
        if (s.isEmpty() || s.equals("-") || !KeyInput.isClean(s)) {
            dst.setText("");
            return;
        }
        try {
            double v = Double.parseDouble(s.replace(',', '.'));
            dst.setText(NumberFormatter.format(Category.convert(v, src.unit, dst.unit)));
        } catch (NumberFormatException e) {
            dst.setText("");
        }
    }

    private void copy(String text) {
        if (text.isEmpty()) return;
        ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (cm == null) return;
        cm.setPrimaryClip(ClipData.newPlainText(getString(R.string.app_name), text));
        if (Build.VERSION.SDK_INT < 33) AsnSnack.show(this, R.string.copied);
    }
}
