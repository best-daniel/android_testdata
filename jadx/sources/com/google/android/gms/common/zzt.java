package com.google.android.gms.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d16;
import defpackage.dh8;
import defpackage.n8f;
import defpackage.psf;
import defpackage.snf;
import defpackage.tmd;
import defpackage.uqf;
import defpackage.y4f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new snf(6);
    public final String a;
    public final n8f b;
    public final boolean c;
    public final boolean d;

    public zzt(String str, IBinder iBinder, boolean z, boolean z2) {
        this.a = str;
        n8f n8fVar = null;
        if (iBinder != null) {
            try {
                int i = y4f.c;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                d16 d16VarZzd = (iInterfaceQueryLocalInterface instanceof psf ? (psf) iInterfaceQueryLocalInterface : new uqf(iBinder, "com.google.android.gms.common.internal.ICertData", 3)).zzd();
                byte[] bArr = d16VarZzd == null ? null : (byte[]) dh8.p(d16VarZzd);
                if (bArr != null) {
                    n8fVar = new n8f(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.b = n8fVar;
        this.c = z;
        this.d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        n8f n8fVar = this.b;
        if (n8fVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            n8fVar = null;
        }
        tmd.g(parcel, 2, n8fVar);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        tmd.t(parcel, iS);
    }
}
