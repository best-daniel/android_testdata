package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ckf;
import defpackage.dkf;
import defpackage.dpe;
import defpackage.elf;
import defpackage.fmf;
import defpackage.ohf;
import defpackage.tmd;
import defpackage.u5d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new dpe(25);
    public final int a;
    public final zzg b;
    public final fmf c;
    public final ckf d;

    public zzi(int i, zzg zzgVar, IBinder iBinder, IBinder iBinder2) {
        fmf dkfVar;
        this.a = i;
        this.b = zzgVar;
        ckf ohfVar = null;
        if (iBinder == null) {
            dkfVar = null;
        } else {
            int i2 = elf.b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
            dkfVar = iInterfaceQueryLocalInterface instanceof fmf ? (fmf) iInterfaceQueryLocalInterface : new dkf(iBinder, "com.google.android.gms.location.IDeviceOrientationListener", 4);
        }
        this.c = dkfVar;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            ohfVar = iInterfaceQueryLocalInterface2 instanceof ckf ? (ckf) iInterfaceQueryLocalInterface2 : new ohf(iBinder2);
        }
        this.d = ohfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.k(parcel, 2, this.b, i, false);
        IInterface iInterface = this.c;
        tmd.g(parcel, 3, iInterface == null ? null : ((u5d) iInterface).b);
        ckf ckfVar = this.d;
        tmd.g(parcel, 4, ckfVar != null ? ckfVar.asBinder() : null);
        tmd.t(parcel, iS);
    }
}
