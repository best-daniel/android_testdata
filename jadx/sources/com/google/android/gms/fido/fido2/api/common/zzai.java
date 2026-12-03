package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ch0;
import defpackage.ite;
import defpackage.lmf;
import defpackage.sxe;
import defpackage.tmd;
import defpackage.wbd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new wbd(10);
    public final sxe a;
    public final sxe b;
    public final sxe c;
    public final int d;

    public zzai(sxe sxeVar, sxe sxeVar2, sxe sxeVar3, int i) {
        this.a = sxeVar;
        this.b = sxeVar2;
        this.c = sxeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzai)) {
            return false;
        }
        zzai zzaiVar = (zzai) obj;
        return lmf.a(this.a, zzaiVar.a) && lmf.a(this.b, zzaiVar.b) && lmf.a(this.c, zzaiVar.c) && this.d == zzaiVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        sxe sxeVar = this.a;
        String strD = ite.d(sxeVar == null ? null : sxeVar.o());
        sxe sxeVar2 = this.b;
        String strD2 = ite.d(sxeVar2 == null ? null : sxeVar2.o());
        sxe sxeVar3 = this.c;
        String strD3 = ite.d(sxeVar3 != null ? sxeVar3.o() : null);
        StringBuilder sbO = ch0.o("HmacSecretExtension{coseKeyAgreement=", strD, ", saltEnc=", strD2, ", saltAuth=");
        sbO.append(strD3);
        sbO.append(", getPinUvAuthProtocol=");
        return ch0.h(this.d, "}", sbO);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        sxe sxeVar = this.a;
        tmd.c(parcel, 1, sxeVar == null ? null : sxeVar.o(), false);
        sxe sxeVar2 = this.b;
        tmd.c(parcel, 2, sxeVar2 == null ? null : sxeVar2.o(), false);
        sxe sxeVar3 = this.c;
        tmd.c(parcel, 3, sxeVar3 != null ? sxeVar3.o() : null, false);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.d);
        tmd.t(parcel, iS);
    }
}
