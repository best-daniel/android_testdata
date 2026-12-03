package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.brf;
import defpackage.ch0;
import defpackage.d16;
import defpackage.gld;
import defpackage.lmf;
import defpackage.tmd;
import defpackage.yn7;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class Cap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Cap> CREATOR = new gld(6);
    public final int a;
    public final yn7 b;
    public final Float c;

    public Cap(int i, yn7 yn7Var, Float f) {
        boolean z = true;
        boolean z2 = f != null && f.floatValue() > 0.0f;
        if (i == 3) {
            z = yn7Var != null && z2;
            i = 3;
        }
        brf.a("Invalid Cap: type=" + i + " bitmapDescriptor=" + yn7Var + " bitmapRefWidth=" + f, z);
        this.a = i;
        this.b = yn7Var;
        this.c = f;
    }

    public final Cap a() {
        int i = this.a;
        if (i == 0) {
            return new ButtCap();
        }
        if (i == 1) {
            return new SquareCap(1, null, null);
        }
        if (i == 2) {
            return new RoundCap(2, null, null);
        }
        if (i != 3) {
            Log.w("Cap", "Unknown Cap type: " + i);
            return this;
        }
        yn7 yn7Var = this.b;
        brf.j("bitmapDescriptor must not be null", yn7Var != null);
        Float f = this.c;
        brf.j("bitmapRefWidth must not be null", f != null);
        return new CustomCap(yn7Var, f.floatValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.a == cap.a && lmf.a(this.b, cap.b) && lmf.a(this.c, cap.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c});
    }

    public String toString() {
        return ch0.h(this.a, "]", new StringBuilder("[Cap: type="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.a);
        yn7 yn7Var = this.b;
        tmd.g(parcel, 3, yn7Var == null ? null : ((d16) yn7Var.b).asBinder());
        tmd.f(parcel, 4, this.c);
        tmd.t(parcel, iS);
    }
}
