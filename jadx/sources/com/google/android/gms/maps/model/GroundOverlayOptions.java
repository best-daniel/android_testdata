package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d16;
import defpackage.p8f;
import defpackage.tmd;
import defpackage.yn7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class GroundOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new p8f(1);
    public boolean X;
    public float Y;
    public float Z;
    public yn7 a;
    public LatLng b;
    public float c;
    public float d;
    public LatLngBounds e;
    public float f;
    public float g;
    public float y1;
    public boolean z1;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.g(parcel, 2, ((d16) this.a.b).asBinder());
        tmd.k(parcel, 3, this.b, i, false);
        float f = this.c;
        tmd.r(parcel, 4, 4);
        parcel.writeFloat(f);
        float f2 = this.d;
        tmd.r(parcel, 5, 4);
        parcel.writeFloat(f2);
        tmd.k(parcel, 6, this.e, i, false);
        float f3 = this.f;
        tmd.r(parcel, 7, 4);
        parcel.writeFloat(f3);
        float f4 = this.g;
        tmd.r(parcel, 8, 4);
        parcel.writeFloat(f4);
        boolean z = this.X;
        tmd.r(parcel, 9, 4);
        parcel.writeInt(z ? 1 : 0);
        float f5 = this.Y;
        tmd.r(parcel, 10, 4);
        parcel.writeFloat(f5);
        float f6 = this.Z;
        tmd.r(parcel, 11, 4);
        parcel.writeFloat(f6);
        float f7 = this.y1;
        tmd.r(parcel, 12, 4);
        parcel.writeFloat(f7);
        boolean z2 = this.z1;
        tmd.r(parcel, 13, 4);
        parcel.writeInt(z2 ? 1 : 0);
        tmd.t(parcel, iS);
    }
}
