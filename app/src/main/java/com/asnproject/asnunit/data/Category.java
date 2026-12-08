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

public final class Category {
    public final String id;
    public final String name;
    public final boolean allowNegative;
    public final List<Unit> units;
    private final String defaultFromId;
    private final String defaultToId;

    Category(String id, String name, boolean allowNegative,
             String defaultFromId, String defaultToId, Unit... units) {
        this.id = id;
        this.name = name;
        this.allowNegative = allowNegative;
        this.defaultFromId = defaultFromId;
        this.defaultToId = defaultToId;
        this.units = Collections.unmodifiableList(Arrays.asList(units));
    }

    public Unit find(String unitId, Unit fallback) {
        for (Unit u : units) {
            if (u.id.equals(unitId)) return u;
        }
        return fallback;
    }

    public Unit defaultFrom() {
        return find(defaultFromId, units.get(0));
    }

    public Unit defaultTo() {
        return find(defaultToId, units.get(units.size() > 1 ? 1 : 0));
    }

    public int indexOf(Unit unit) {
        return units.indexOf(unit);
    }

    public static double convert(double value, Unit from, Unit to) {
        if (from == to) return value;
        return to.fromBase(from.toBase(value));
    }
}
