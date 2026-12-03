package com.google.mlkit.vision.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dpe;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class VisionImageMetadataParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new dpe(8);
    public final int a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;

    public VisionImageMetadataParcel(int i, int i2, int i3, int i4, long j) {
        this.a = i;
        this.b = i2;
        this.e = i3;
        this.c = j;
        this.d = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.b);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.e);
        tmd.r(parcel, 4, 8);
        parcel.writeLong(this.c);
        tmd.r(parcel, 5, 4);
        parcel.writeInt(this.d);
        tmd.t(parcel, iS);
    }
}
