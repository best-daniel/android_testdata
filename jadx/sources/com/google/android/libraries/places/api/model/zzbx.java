package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbx extends RectangularBounds {
    public final LatLng a;
    public final LatLng b;

    public zzbx(LatLng latLng, LatLng latLng2) {
        if (latLng == null) {
            s16.u("Null southwest");
            throw null;
        }
        this.a = latLng;
        if (latLng2 != null) {
            this.b = latLng2;
        } else {
            s16.u("Null northeast");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds
    public final LatLng a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds
    public final LatLng b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RectangularBounds)) {
            return false;
        }
        RectangularBounds rectangularBounds = (RectangularBounds) obj;
        return this.a.equals(rectangularBounds.b()) && this.b.equals(rectangularBounds.a());
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String string2 = this.b.toString();
        StringBuilder sb = new StringBuilder(length + 40 + string2.length() + 1);
        qq6.o(sb, "RectangularBounds{southwest=", string, ", northeast=", string2);
        sb.append('}');
        return sb.toString();
    }
}
