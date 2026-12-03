package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gld;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzay> CREATOR = new gld(2);
    public final zzao A1;
    public final zzap B1;
    public final zzaq C1;
    public final zzau X;
    public final zzav Y;
    public final zzax Z;
    public final int a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final Point[] e;
    public final int f;
    public final zzar g;
    public final zzaw y1;
    public final zzas z1;

    public zzay(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, zzar zzarVar, zzau zzauVar, zzav zzavVar, zzax zzaxVar, zzaw zzawVar, zzas zzasVar, zzao zzaoVar, zzap zzapVar, zzaq zzaqVar) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = zzarVar;
        this.X = zzauVar;
        this.Y = zzavVar;
        this.Z = zzaxVar;
        this.y1 = zzawVar;
        this.z1 = zzasVar;
        this.A1 = zzaoVar;
        this.B1 = zzapVar;
        this.C1 = zzaqVar;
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
