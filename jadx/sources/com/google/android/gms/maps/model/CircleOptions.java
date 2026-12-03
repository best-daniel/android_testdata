package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kzd;
import defpackage.tmd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CircleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CircleOptions> CREATOR = new kzd(8);
    public boolean X;
    public ArrayList Y;
    public LatLng a;
    public double b;
    public float c;
    public int d;
    public int e;
    public float f;
    public boolean g;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 2, this.a, i, false);
        double d = this.b;
        tmd.r(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        tmd.r(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        tmd.r(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        tmd.r(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        tmd.r(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.g;
        tmd.r(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.X;
        tmd.r(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        tmd.p(parcel, 10, this.Y, false);
        tmd.t(parcel, iS);
    }
}
