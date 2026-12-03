package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.brf;
import defpackage.lmf;
import defpackage.p8f;
import defpackage.sxe;
import defpackage.tmd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new p8f(25);
    public final long a;
    public final sxe b;
    public final sxe c;
    public final sxe d;

    public zzq(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        brf.h(bArr);
        sxe sxeVarN = sxe.n(bArr, bArr.length);
        brf.h(bArr2);
        sxe sxeVarN2 = sxe.n(bArr2, bArr2.length);
        brf.h(bArr3);
        sxe sxeVarN3 = sxe.n(bArr3, bArr3.length);
        this.a = j;
        this.b = sxeVarN;
        this.c = sxeVarN2;
        this.d = sxeVarN3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.a == zzqVar.a && lmf.a(this.b, zzqVar.b) && lmf.a(this.c, zzqVar.c) && lmf.a(this.d, zzqVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 8);
        parcel.writeLong(this.a);
        tmd.c(parcel, 2, this.b.o(), false);
        tmd.c(parcel, 3, this.c.o(), false);
        tmd.c(parcel, 4, this.d.o(), false);
        tmd.t(parcel, iS);
    }
}
