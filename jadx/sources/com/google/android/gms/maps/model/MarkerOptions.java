package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d16;
import defpackage.dh8;
import defpackage.p8f;
import defpackage.tmd;
import defpackage.yn7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new p8f(19);
    public float A1;
    public float B1;
    public int C1;
    public View D1;
    public int E1;
    public String F1;
    public boolean X;
    public boolean Y;
    public float Z;
    public LatLng a;
    public String b;
    public String c;
    public yn7 d;
    public float e;
    public float f;
    public boolean g;
    public float y1;
    public float z1;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 2, this.a, i, false);
        tmd.l(parcel, 3, this.b, false);
        tmd.l(parcel, 4, this.c, false);
        yn7 yn7Var = this.d;
        tmd.g(parcel, 5, yn7Var == null ? null : ((d16) yn7Var.b).asBinder());
        float f = this.e;
        tmd.r(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        tmd.r(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.g;
        tmd.r(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.X;
        tmd.r(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.Y;
        tmd.r(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.Z;
        tmd.r(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.y1;
        tmd.r(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.z1;
        tmd.r(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.A1;
        tmd.r(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.B1;
        tmd.r(parcel, 15, 4);
        parcel.writeFloat(f7);
        int i2 = this.C1;
        tmd.r(parcel, 17, 4);
        parcel.writeInt(i2);
        tmd.g(parcel, 18, new dh8(this.D1));
        int i3 = this.E1;
        tmd.r(parcel, 19, 4);
        parcel.writeInt(i3);
        tmd.l(parcel, 20, this.F1, false);
        tmd.t(parcel, iS);
    }
}
