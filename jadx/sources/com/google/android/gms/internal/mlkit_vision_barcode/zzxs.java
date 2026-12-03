package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.snf;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxs> CREATOR = new snf(29);
    public final zzxw a;
    public final String b;
    public final String c;
    public final zzxx[] d;
    public final zzxu[] e;
    public final String[] f;
    public final zzxp[] g;

    public zzxs(zzxw zzxwVar, String str, String str2, zzxx[] zzxxVarArr, zzxu[] zzxuVarArr, String[] strArr, zzxp[] zzxpVarArr) {
        this.a = zzxwVar;
        this.b = str;
        this.c = str2;
        this.d = zzxxVarArr;
        this.e = zzxuVarArr;
        this.f = strArr;
        this.g = zzxpVarArr;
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
