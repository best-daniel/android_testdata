package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gld;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbc> CREATOR = new gld(19);
    public final zzbt a;
    public final zzbv b;
    public final boolean c;

    public zzbc(zzbt zzbtVar, zzbv zzbvVar, boolean z) {
        this.a = zzbtVar;
        this.b = zzbvVar;
        this.c = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 1, this.a, i, false);
        tmd.k(parcel, 2, this.b, i, false);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(1);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        tmd.t(parcel, iS);
    }
}
