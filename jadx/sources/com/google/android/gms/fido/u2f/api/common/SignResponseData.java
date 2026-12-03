package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.brf;
import defpackage.gof;
import defpackage.ive;
import defpackage.lmf;
import defpackage.p8f;
import defpackage.sve;
import defpackage.tmd;
import defpackage.yaa;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SignResponseData extends ResponseData {
    public static final Parcelable.Creator<SignResponseData> CREATOR = new p8f(5);
    public final byte[] a;
    public final String b;
    public final byte[] c;
    public final byte[] d;

    public SignResponseData(String str, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        brf.h(bArr);
        this.a = bArr;
        brf.h(str);
        this.b = str;
        brf.h(bArr2);
        this.c = bArr2;
        brf.h(bArr3);
        this.d = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignResponseData)) {
            return false;
        }
        SignResponseData signResponseData = (SignResponseData) obj;
        return Arrays.equals(this.a, signResponseData.a) && lmf.a(this.b, signResponseData.b) && Arrays.equals(this.c, signResponseData.c) && Arrays.equals(this.d, signResponseData.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.a)), this.b, Integer.valueOf(Arrays.hashCode(this.c)), Integer.valueOf(Arrays.hashCode(this.d))});
    }

    public final String toString() {
        yaa yaaVarF = gof.f(this);
        ive iveVar = sve.d;
        byte[] bArr = this.a;
        yaaVarF.K(iveVar.c(bArr, bArr.length), "keyHandle");
        yaaVarF.K(this.b, "clientDataString");
        byte[] bArr2 = this.c;
        yaaVarF.K(iveVar.c(bArr2, bArr2.length), "signatureData");
        byte[] bArr3 = this.d;
        yaaVarF.K(iveVar.c(bArr3, bArr3.length), "application");
        return yaaVarF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.c(parcel, 2, this.a, false);
        tmd.l(parcel, 3, this.b, false);
        tmd.c(parcel, 4, this.c, false);
        tmd.c(parcel, 5, this.d, false);
        tmd.t(parcel, iS);
    }
}
