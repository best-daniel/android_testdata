package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.snf;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new snf(10);
    public zzl A1;
    public zzm B1;
    public byte[] C1;
    public boolean D1;
    public double E1;
    public zzr X;
    public zzt Y;
    public zzs Z;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public zzn f;
    public zzq g;
    public zzo y1;
    public zzk z1;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        int i2 = this.a;
        tmd.r(parcel, 2, 4);
        parcel.writeInt(i2);
        tmd.l(parcel, 3, this.b, false);
        tmd.l(parcel, 4, this.c, false);
        int i3 = this.d;
        tmd.r(parcel, 5, 4);
        parcel.writeInt(i3);
        tmd.o(parcel, 6, this.e, i);
        tmd.k(parcel, 7, this.f, i, false);
        tmd.k(parcel, 8, this.g, i, false);
        tmd.k(parcel, 9, this.X, i, false);
        tmd.k(parcel, 10, this.Y, i, false);
        tmd.k(parcel, 11, this.Z, i, false);
        tmd.k(parcel, 12, this.y1, i, false);
        tmd.k(parcel, 13, this.z1, i, false);
        tmd.k(parcel, 14, this.A1, i, false);
        tmd.k(parcel, 15, this.B1, i, false);
        tmd.c(parcel, 16, this.C1, false);
        boolean z = this.D1;
        tmd.r(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        double d = this.E1;
        tmd.r(parcel, 18, 8);
        parcel.writeDouble(d);
        tmd.t(parcel, iS);
    }
}
