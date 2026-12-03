package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cmd;
import defpackage.tmd;
import defpackage.u5d;
import defpackage.wbd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new wbd(7);
    public cmd a;
    public boolean b;
    public float c;
    public boolean d;
    public float e;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        cmd cmdVar = this.a;
        tmd.g(parcel, 2, cmdVar == null ? null : ((u5d) cmdVar).b);
        boolean z = this.b;
        tmd.r(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        float f = this.c;
        tmd.r(parcel, 4, 4);
        parcel.writeFloat(f);
        boolean z2 = this.d;
        tmd.r(parcel, 5, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f2 = this.e;
        tmd.r(parcel, 6, 4);
        parcel.writeFloat(f2);
        tmd.t(parcel, iS);
    }
}
