package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import defpackage.btf;
import defpackage.lmf;
import defpackage.tg5;
import defpackage.tmd;
import defpackage.xpe;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new btf(11);
    public final long a;
    public final int b;
    public final boolean c;
    public final zzd d;

    public LastLocationRequest(long j, int i, boolean z, zzd zzdVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.a == lastLocationRequest.a && this.b == lastLocationRequest.b && this.c == lastLocationRequest.c && lmf.a(this.d, lastLocationRequest.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            sb.append("maxAge=");
            xpe.a(j, sb);
        }
        int i = this.b;
        if (i != 0) {
            sb.append(", ");
            sb.append(tg5.m(i));
        }
        if (this.c) {
            sb.append(", bypass");
        }
        zzd zzdVar = this.d;
        if (zzdVar != null) {
            sb.append(", impersonation=");
            sb.append(zzdVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 8);
        parcel.writeLong(this.a);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(this.b);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        tmd.k(parcel, 5, this.d, i, false);
        tmd.t(parcel, iS);
    }
}
