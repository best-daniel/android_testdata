package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.snf;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyb> CREATOR = new snf(25);
    public final zzxr A1;
    public final zzxs B1;
    public final zzxt C1;
    public final zzxx X;
    public final zzxy Y;
    public final zzya Z;
    public final int a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final Point[] e;
    public final int f;
    public final zzxu g;
    public final zzxz y1;
    public final zzxv z1;

    public zzyb(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, zzxu zzxuVar, zzxx zzxxVar, zzxy zzxyVar, zzya zzyaVar, zzxz zzxzVar, zzxv zzxvVar, zzxr zzxrVar, zzxs zzxsVar, zzxt zzxtVar) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = zzxuVar;
        this.X = zzxxVar;
        this.Y = zzxyVar;
        this.Z = zzyaVar;
        this.y1 = zzxzVar;
        this.z1 = zzxvVar;
        this.A1 = zzxrVar;
        this.B1 = zzxsVar;
        this.C1 = zzxtVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.l(parcel, 2, this.b, false);
        tmd.l(parcel, 3, this.c, false);
        tmd.c(parcel, 4, this.d, false);
        tmd.o(parcel, 5, this.e, i);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(this.f);
        tmd.k(parcel, 7, this.g, i, false);
        tmd.k(parcel, 8, this.X, i, false);
        tmd.k(parcel, 9, this.Y, i, false);
        tmd.k(parcel, 10, this.Z, i, false);
        tmd.k(parcel, 11, this.y1, i, false);
        tmd.k(parcel, 12, this.z1, i, false);
        tmd.k(parcel, 13, this.A1, i, false);
        tmd.k(parcel, 14, this.B1, i, false);
        tmd.k(parcel, 15, this.C1, i, false);
        tmd.t(parcel, iS);
    }
}
