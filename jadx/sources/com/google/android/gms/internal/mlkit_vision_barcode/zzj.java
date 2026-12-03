package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.snf;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new snf(12);
    public String X;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        int i2 = this.a;
        tmd.r(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        tmd.r(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        tmd.r(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        tmd.r(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        tmd.r(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        tmd.r(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.g;
        tmd.r(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        tmd.l(parcel, 9, this.X, false);
        tmd.t(parcel, iS);
    }
}
