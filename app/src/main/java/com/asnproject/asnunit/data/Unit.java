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

public abstract class Unit {
    public final String id;
    public final String name;
    public final String symbol;

    protected Unit(String id, String name, String symbol) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
    }

    public abstract double toBase(double value);

    public abstract double fromBase(double base);

    public String label() {
        return name.equals(symbol) ? name : name + " (" + symbol + ")";
    }

    public static Unit linear(String id, String name, String symbol, final double factor) {
        return new Unit(id, name, symbol) {
            @Override public double toBase(double v) { return v * factor; }
            @Override public double fromBase(double b) { return b / factor; }
        };
    }

    public static Unit affine(String id, String name, String symbol,
                              final double scale, final double offset) {
        return new Unit(id, name, symbol) {
            @Override public double toBase(double v) { return v * scale + offset; }
            @Override public double fromBase(double b) { return (b - offset) / scale; }
        };
    }
}
