package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.btf;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new btf(10);
    public String A1;
    public String B1;
    public String X;
    public String Y;
    public String Z;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String y1;
    public String z1;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 2, this.a, false);
        tmd.l(parcel, 3, this.b, false);
        tmd.l(parcel, 4, this.c, false);
        tmd.l(parcel, 5, this.d, false);
        tmd.l(parcel, 6, this.e, false);
        tmd.l(parcel, 7, this.f, false);
        tmd.l(parcel, 8, this.g, false);
        tmd.l(parcel, 9, this.X, false);
        tmd.l(parcel, 10, this.Y, false);
        tmd.l(parcel, 11, this.Z, false);
        tmd.l(parcel, 12, this.y1, false);
        tmd.l(parcel, 13, this.z1, false);
        tmd.l(parcel, 14, this.A1, false);
        tmd.l(parcel, 15, this.B1, false);
        tmd.t(parcel, iS);
    }
}
