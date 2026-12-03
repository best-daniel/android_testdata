package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dpe;
import defpackage.gof;
import defpackage.ive;
import defpackage.lmf;
import defpackage.s16;
import defpackage.sve;
import defpackage.tmd;
import defpackage.yaa;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class RegisterResponseData extends ResponseData {
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new dpe(20);
    public final byte[] a;
    public final ProtocolVersion b;
    public final String c;

    public RegisterResponseData(byte[] bArr, String str, String str2) {
        this.a = bArr;
        try {
            this.b = ProtocolVersion.a(str);
            this.c = str2;
        } catch (ProtocolVersion.UnsupportedProtocolException e) {
            s16.t(e);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return lmf.a(this.b, registerResponseData.b) && Arrays.equals(this.a, registerResponseData.a) && lmf.a(this.c, registerResponseData.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(Arrays.hashCode(this.a)), this.c});
    }

    public final String toString() {
        yaa yaaVarF = gof.f(this);
        yaaVarF.K(this.b, "protocolVersion");
        ive iveVar = sve.d;
        byte[] bArr = this.a;
        yaaVarF.K(iveVar.c(bArr, bArr.length), "registerData");
        String str = this.c;
        if (str != null) {
            yaaVarF.K(str, "clientDataString");
        }
        return yaaVarF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.c(parcel, 2, this.a, false);
        tmd.l(parcel, 3, this.b.a, false);
        tmd.l(parcel, 4, this.c, false);
        tmd.t(parcel, iS);
    }
}
