package com.google.android.gms.maps.model;

import defpackage.brf;
import defpackage.hh3;
import defpackage.oq3;
import defpackage.px3;
import defpackage.yn7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CustomCap extends Cap {
    public final yn7 d;
    public final float e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCap(yn7 yn7Var, float f) {
        super(3, yn7Var, Float.valueOf(f));
        brf.i(yn7Var, "bitmapDescriptor must not be null");
        if (f <= 0.0f) {
            oq3.n("refWidth must be positive");
            throw null;
        }
        this.d = yn7Var;
        this.e = f;
    }

    @Override // com.google.android.gms.maps.model.Cap
    public final String toString() {
        return px3.k(hh3.r("[CustomCap: bitmapDescriptor=", String.valueOf(this.d), " refWidth="), this.e, "]");
    }
}
