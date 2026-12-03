package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dpe;
import defpackage.lmf;
import defpackage.sxe;
import defpackage.tmd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new dpe(9);
    public final sxe a;
    public final sxe b;

    public zzf(sxe sxeVar, sxe sxeVar2) {
        this.a = sxeVar;
        this.b = sxeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return lmf.a(this.a, zzfVar.a) && lmf.a(this.b, zzfVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        sxe sxeVar = this.a;
        tmd.c(parcel, 1, sxeVar == null ? null : sxeVar.o(), false);
        sxe sxeVar2 = this.b;
        tmd.c(parcel, 2, sxeVar2 != null ? sxeVar2.o() : null, false);
        tmd.t(parcel, iS);
    }
}
