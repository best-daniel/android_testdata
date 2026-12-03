package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.brf;
import defpackage.dpe;
import defpackage.gof;
import defpackage.ite;
import defpackage.ive;
import defpackage.lb8;
import defpackage.lmf;
import defpackage.sve;
import defpackage.sxe;
import defpackage.tmd;
import defpackage.yaa;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = new dpe(23);
    public final sxe a;
    public final sxe b;
    public final sxe c;
    public final sxe d;
    public final sxe e;

    public AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        brf.h(bArr);
        sxe sxeVarN = sxe.n(bArr, bArr.length);
        brf.h(bArr2);
        sxe sxeVarN2 = sxe.n(bArr2, bArr2.length);
        brf.h(bArr3);
        sxe sxeVarN3 = sxe.n(bArr3, bArr3.length);
        brf.h(bArr4);
        sxe sxeVarN4 = sxe.n(bArr4, bArr4.length);
        sxe sxeVarN5 = bArr5 == null ? null : sxe.n(bArr5, bArr5.length);
        this.a = sxeVarN;
        this.b = sxeVarN2;
        this.c = sxeVarN3;
        this.d = sxeVarN4;
        this.e = sxeVarN5;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ite.d(this.b.o()));
            jSONObject.put("authenticatorData", ite.d(this.c.o()));
            jSONObject.put("signature", ite.d(this.d.o()));
            sxe sxeVar = this.e;
            if (sxeVar == null) {
                return jSONObject;
            }
            jSONObject.put("userHandle", ite.d(sxeVar == null ? null : sxeVar.o()));
            return jSONObject;
        } catch (JSONException e) {
            lb8.p("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return lmf.a(this.a, authenticatorAssertionResponse.a) && lmf.a(this.b, authenticatorAssertionResponse.b) && lmf.a(this.c, authenticatorAssertionResponse.c) && lmf.a(this.d, authenticatorAssertionResponse.d) && lmf.a(this.e, authenticatorAssertionResponse.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        yaa yaaVarF = gof.f(this);
        ive iveVar = sve.d;
        byte[] bArrO = this.a.o();
        yaaVarF.K(iveVar.c(bArrO, bArrO.length), "keyHandle");
        byte[] bArrO2 = this.b.o();
        yaaVarF.K(iveVar.c(bArrO2, bArrO2.length), "clientDataJSON");
        byte[] bArrO3 = this.c.o();
        yaaVarF.K(iveVar.c(bArrO3, bArrO3.length), "authenticatorData");
        byte[] bArrO4 = this.d.o();
        yaaVarF.K(iveVar.c(bArrO4, bArrO4.length), "signature");
        sxe sxeVar = this.e;
        byte[] bArrO5 = sxeVar == null ? null : sxeVar.o();
        if (bArrO5 != null) {
            yaaVarF.K(iveVar.c(bArrO5, bArrO5.length), "userHandle");
        }
        return yaaVarF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.c(parcel, 2, this.a.o(), false);
        tmd.c(parcel, 3, this.b.o(), false);
        tmd.c(parcel, 4, this.c.o(), false);
        tmd.c(parcel, 5, this.d.o(), false);
        sxe sxeVar = this.e;
        tmd.c(parcel, 6, sxeVar == null ? null : sxeVar.o(), false);
        tmd.t(parcel, iS);
    }
}
