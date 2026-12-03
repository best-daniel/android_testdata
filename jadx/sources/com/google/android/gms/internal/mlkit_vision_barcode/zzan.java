package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.tmd;
import defpackage.wbd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new wbd(18);
    public int a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public zzan(int i, int i2, int i3, int i4, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        int i2 = this.a;
        tmd.r(parcel, 2, 4);
        parcel.writeInt(i2);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.b);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.c);
        tmd.r(parcel, 5, 8);
        parcel.writeLong(this.d);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(this.e);
        tmd.t(parcel, iS);
    }
}
