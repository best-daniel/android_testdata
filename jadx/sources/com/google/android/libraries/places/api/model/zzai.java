package com.google.android.libraries.places.api.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzai extends EVSearchOptions {
    public final Double a;
    public final List b;

    public zzai(Double d, ArrayList arrayList) {
        this.a = d;
        this.b = arrayList;
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions
    public final List a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions
    public final Double b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVSearchOptions)) {
            return false;
        }
        EVSearchOptions eVSearchOptions = (EVSearchOptions) obj;
        Double d = this.a;
        if (d == null) {
            if (eVSearchOptions.b() != null) {
                return false;
            }
        } else if (!d.equals(eVSearchOptions.b())) {
            return false;
        }
        List list = this.b;
        if (list == null) {
            return eVSearchOptions.a() == null;
        }
        return list.equals(eVSearchOptions.a());
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = d == null ? 0 : d.hashCode();
        List list = this.b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        Double d = this.a;
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 55 + strValueOf.length() + 1);
        sb.append("EVSearchOptions{minimumChargingRateKw=");
        sb.append(d);
        sb.append(", connectorTypes=");
        sb.append(strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
