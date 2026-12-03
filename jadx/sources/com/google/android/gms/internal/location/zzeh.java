package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ckf;
import defpackage.dpe;
import defpackage.lsf;
import defpackage.ohf;
import defpackage.oqf;
import defpackage.tmd;
import defpackage.tne;
import defpackage.u5d;
import defpackage.xsf;
import defpackage.yrf;
import defpackage.znf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzeh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzeh> CREATOR = new dpe(1);
    public final int a;
    public final zzef b;
    public final xsf c;
    public final oqf d;
    public final PendingIntent e;
    public final ckf f;
    public final String g;

    public zzeh(int i, zzef zzefVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        xsf yrfVar;
        oqf znfVar;
        this.a = i;
        this.b = zzefVar;
        ckf ohfVar = null;
        if (iBinder != null) {
            int i2 = lsf.b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            yrfVar = iInterfaceQueryLocalInterface instanceof xsf ? (xsf) iInterfaceQueryLocalInterface : new yrf(iBinder, "com.google.android.gms.location.ILocationListener", 4);
        } else {
            yrfVar = null;
        }
        this.c = yrfVar;
        this.e = pendingIntent;
        if (iBinder2 != null) {
            int i3 = tne.c;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            znfVar = iInterfaceQueryLocalInterface2 instanceof oqf ? (oqf) iInterfaceQueryLocalInterface2 : new znf(iBinder2, "com.google.android.gms.location.ILocationCallback", 4);
        } else {
            znfVar = null;
        }
        this.d = znfVar;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            ohfVar = iInterfaceQueryLocalInterface3 instanceof ckf ? (ckf) iInterfaceQueryLocalInterface3 : new ohf(iBinder3);
        }
        this.f = ohfVar;
        this.g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.k(parcel, 2, this.b, i, false);
        IInterface iInterface = this.c;
        tmd.g(parcel, 3, iInterface == null ? null : ((u5d) iInterface).b);
        tmd.k(parcel, 4, this.e, i, false);
        oqf oqfVar = this.d;
        tmd.g(parcel, 5, oqfVar == null ? null : oqfVar.asBinder());
        ckf ckfVar = this.f;
        tmd.g(parcel, 6, ckfVar != null ? ckfVar.asBinder() : null);
        tmd.l(parcel, 8, this.g, false);
        tmd.t(parcel, iS);
    }
}
