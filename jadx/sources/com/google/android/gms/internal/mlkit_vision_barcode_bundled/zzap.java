package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gld;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new gld(25);
    public final zzat a;
    public final String b;
    public final String c;
    public final zzau[] d;
    public final zzar[] e;
    public final String[] f;
    public final zzam[] g;

    public zzap(zzat zzatVar, String str, String str2, zzau[] zzauVarArr, zzar[] zzarVarArr, String[] strArr, zzam[] zzamVarArr) {
        this.a = zzatVar;
        this.b = str;
        this.c = str2;
        this.d = zzauVarArr;
        this.e = zzarVarArr;
        this.f = strArr;
        this.g = zzamVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 1, this.a, i, false);
        tmd.l(parcel, 2, this.b, false);
        tmd.l(parcel, 3, this.c, false);
        tmd.o(parcel, 4, this.d, i);
        tmd.o(parcel, 5, this.e, i);
        tmd.m(parcel, 6, this.f);
        tmd.o(parcel, 7, this.g, i);
        tmd.t(parcel, iS);
    }
}
