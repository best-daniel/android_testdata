package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d16;
import defpackage.dh8;
import defpackage.snf;
import defpackage.tmd;
import defpackage.yn7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class StampStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StampStyle> CREATOR = new snf(13);
    public final yn7 a;

    public StampStyle(IBinder iBinder) {
        this.a = new yn7(dh8.o(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.g(parcel, 2, ((d16) this.a.b).asBinder());
        tmd.t(parcel, iS);
    }
}
