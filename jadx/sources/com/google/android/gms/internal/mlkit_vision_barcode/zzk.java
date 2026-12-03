package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.snf;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new snf(17);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public zzj f;
    public zzj g;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 2, this.a, false);
        tmd.l(parcel, 3, this.b, false);
        tmd.l(parcel, 4, this.c, false);
        tmd.l(parcel, 5, this.d, false);
        tmd.l(parcel, 6, this.e, false);
        tmd.k(parcel, 7, this.f, i, false);
        tmd.k(parcel, 8, this.g, i, false);
        tmd.t(parcel, iS);
    }
}
