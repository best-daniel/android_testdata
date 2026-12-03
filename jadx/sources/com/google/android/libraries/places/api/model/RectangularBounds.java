package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RectangularBounds implements LocationBias, LocationRestriction {
    public static RectangularBounds c(LatLng latLng, LatLng latLng2) {
        LatLngBounds latLngBounds = new LatLngBounds(latLng, latLng2);
        LatLng latLng3 = latLngBounds.a;
        if (latLng3 == null) {
            s16.u("Null southwest");
            return null;
        }
        LatLng latLng4 = latLngBounds.b;
        if (latLng4 != null) {
            return new zzgj(latLng3, latLng4);
        }
        s16.u("Null northeast");
        return null;
    }

    public abstract LatLng a();

    public abstract LatLng b();
}
