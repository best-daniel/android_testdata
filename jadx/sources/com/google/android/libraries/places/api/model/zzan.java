package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzan extends FuelOptions {
    public final List a;

    public zzan(List list) {
        if (list != null) {
            this.a = list;
        } else {
            s16.u("Null fuelPrices");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.FuelOptions
    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FuelOptions) {
            return this.a.equals(((FuelOptions) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String string = this.a.toString();
        return hh3.j(new StringBuilder(string.length() + 24), "FuelOptions{fuelPrices=", string, '}');
    }
}
