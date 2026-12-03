package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gld;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbr> CREATOR = new gld(29);
    public final boolean a;
    public final byte[] b;
    public final boolean c;
    public final float d;
    public final boolean e;

    public zzbr(boolean z, byte[] bArr, boolean z2, float f, boolean z3) {
        this.a = z;
        this.b = bArr;
        this.c = z2;
        this.d = f;
        this.e = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        tmd.c(parcel, 2, this.b, false);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        tmd.r(parcel, 4, 4);
        parcel.writeFloat(this.d);
        tmd.r(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        tmd.t(parcel, iS);
    }
}
