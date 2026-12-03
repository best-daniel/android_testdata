package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.lmf;
import defpackage.m7d;
import defpackage.tmd;
import defpackage.wnf;
import defpackage.x5;
import defpackage.y06;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zay> CREATOR = new m7d(18);
    public final int a;
    public final IBinder b;
    public final ConnectionResult c;
    public final boolean d;
    public final boolean e;

    public zay(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = connectionResult;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object wnfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zay)) {
            return false;
        }
        zay zayVar = (zay) obj;
        if (!this.c.equals(zayVar.c)) {
            return false;
        }
        Object wnfVar2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            wnfVar = null;
        } else {
            int i = x5.b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            wnfVar = iInterfaceQueryLocalInterface instanceof y06 ? (y06) iInterfaceQueryLocalInterface : new wnf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
        }
        IBinder iBinder2 = zayVar.b;
        if (iBinder2 != null) {
            int i2 = x5.b;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            wnfVar2 = iInterfaceQueryLocalInterface2 instanceof y06 ? (y06) iInterfaceQueryLocalInterface2 : new wnf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 3);
        }
        return lmf.a(wnfVar, wnfVar2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.g(parcel, 2, this.b);
        tmd.k(parcel, 3, this.c, i, false);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        tmd.r(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        tmd.t(parcel, iS);
    }
}
