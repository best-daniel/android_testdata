package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.brf;
import defpackage.kzd;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new kzd(7);
    public final long X;
    public final String Y;
    public final long a;
    public final boolean b;
    public final WorkSource c;
    public final String d;
    public final int[] e;
    public final boolean f;
    public final String g;

    public zzb(long j, boolean z, WorkSource workSource, String str, int[] iArr, boolean z2, String str2, long j2, String str3) {
        this.a = j;
        this.b = z;
        this.c = workSource;
        this.d = str;
        this.e = iArr;
        this.f = z2;
        this.g = str2;
        this.X = j2;
        this.Y = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        brf.h(parcel);
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 8);
        parcel.writeLong(this.a);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        tmd.k(parcel, 3, this.c, i, false);
        tmd.l(parcel, 4, this.d, false);
        tmd.h(parcel, 5, this.e);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        tmd.l(parcel, 7, this.g, false);
        tmd.r(parcel, 8, 8);
        parcel.writeLong(this.X);
        tmd.l(parcel, 9, this.Y, false);
        tmd.t(parcel, iS);
    }
}
