package com.google.android.gms.fido.fido2.api.common;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.lmf;
import defpackage.snf;
import defpackage.sxe;
import defpackage.tmd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class FidoCredentialDetails extends AbstractSafeParcelable {
    public static final Parcelable.Creator<FidoCredentialDetails> CREATOR = new snf(23);
    public final Account X;
    public final boolean Y;
    public final String a;
    public final String b;
    public final sxe c;
    public final sxe d;
    public final boolean e;
    public final boolean f;
    public final long g;

    public FidoCredentialDetails(String str, String str2, byte[] bArr, byte[] bArr2, boolean z, boolean z2, long j, Account account, boolean z3) {
        sxe sxeVarN = bArr == null ? null : sxe.n(bArr, bArr.length);
        sxe sxeVar = sxe.c;
        sxe sxeVarN2 = sxe.n(bArr2, bArr2.length);
        this.a = str;
        this.b = str2;
        this.c = sxeVarN;
        this.d = sxeVarN2;
        this.e = z;
        this.f = z2;
        this.g = j;
        this.X = account;
        this.Y = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FidoCredentialDetails)) {
            return false;
        }
        FidoCredentialDetails fidoCredentialDetails = (FidoCredentialDetails) obj;
        return lmf.a(this.a, fidoCredentialDetails.a) && lmf.a(this.b, fidoCredentialDetails.b) && lmf.a(this.c, fidoCredentialDetails.c) && lmf.a(this.d, fidoCredentialDetails.d) && this.e == fidoCredentialDetails.e && this.f == fidoCredentialDetails.f && this.Y == fidoCredentialDetails.Y && this.g == fidoCredentialDetails.g && lmf.a(this.X, fidoCredentialDetails.X);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, Boolean.valueOf(this.e), Boolean.valueOf(this.f), Boolean.valueOf(this.Y), Long.valueOf(this.g), this.X});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        tmd.l(parcel, 2, this.b, false);
        sxe sxeVar = this.c;
        tmd.c(parcel, 3, sxeVar == null ? null : sxeVar.o(), false);
        tmd.c(parcel, 4, this.d.o(), false);
        tmd.r(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        tmd.r(parcel, 7, 8);
        parcel.writeLong(this.g);
        tmd.k(parcel, 8, this.X, i, false);
        tmd.r(parcel, 9, 4);
        parcel.writeInt(this.Y ? 1 : 0);
        tmd.t(parcel, iS);
    }
}
