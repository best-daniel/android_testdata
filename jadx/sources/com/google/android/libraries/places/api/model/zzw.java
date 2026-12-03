package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import defpackage.hh3;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzw extends CircularBounds {
    public final LatLng a;
    public final double b;

    public zzw(LatLng latLng, double d) {
        if (latLng == null) {
            s16.u("Null center");
            throw null;
        }
        this.a = latLng;
        this.b = d;
    }

    @Override // com.google.android.libraries.places.api.model.CircularBounds
    public final LatLng a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.CircularBounds
    public final double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CircularBounds)) {
            return false;
        }
        CircularBounds circularBounds = (CircularBounds) obj;
        return this.a.equals(circularBounds.a()) && Double.doubleToLongBits(this.b) == Double.doubleToLongBits(circularBounds.b());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        double d = this.b;
        return ((int) (Double.doubleToLongBits(d) ^ (Double.doubleToLongBits(d) >>> 32))) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        double d = this.b;
        StringBuilder sb = new StringBuilder(length + 31 + String.valueOf(d).length() + 1);
        hh3.A(sb, "CircularBounds{center=", string, ", radius=");
        sb.append(d);
        sb.append('}');
        return sb.toString();
    }
}
