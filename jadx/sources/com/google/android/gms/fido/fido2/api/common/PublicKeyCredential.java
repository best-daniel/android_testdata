package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.brf;
import defpackage.ch0;
import defpackage.ite;
import defpackage.l2f;
import defpackage.lmf;
import defpackage.qq6;
import defpackage.sxe;
import defpackage.wbd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class PublicKeyCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = new wbd(19);
    public final String X;
    public final String a;
    public final String b;
    public final sxe c;
    public final AuthenticatorAttestationResponse d;
    public final AuthenticatorAssertionResponse e;
    public final AuthenticatorErrorResponse f;
    public final AuthenticationExtensionsClientOutputs g;

    public PublicKeyCredential(String str, String str2, byte[] bArr, AuthenticatorAttestationResponse authenticatorAttestationResponse, AuthenticatorAssertionResponse authenticatorAssertionResponse, AuthenticatorErrorResponse authenticatorErrorResponse, AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, String str3) {
        sxe sxeVarN = bArr == null ? null : sxe.n(bArr, bArr.length);
        boolean z = false;
        brf.a("Must provide a response object.", (authenticatorAttestationResponse != null && authenticatorAssertionResponse == null && authenticatorErrorResponse == null) || (authenticatorAttestationResponse == null && authenticatorAssertionResponse != null && authenticatorErrorResponse == null) || (authenticatorAttestationResponse == null && authenticatorAssertionResponse == null && authenticatorErrorResponse != null));
        if (authenticatorErrorResponse != null || (str != null && sxeVarN != null)) {
            z = true;
        }
        brf.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = sxeVarN;
        this.d = authenticatorAttestationResponse;
        this.e = authenticatorAssertionResponse;
        this.f = authenticatorErrorResponse;
        this.g = authenticationExtensionsClientOutputs;
        this.X = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return lmf.a(this.a, publicKeyCredential.a) && lmf.a(this.b, publicKeyCredential.b) && lmf.a(this.c, publicKeyCredential.c) && lmf.a(this.d, publicKeyCredential.d) && lmf.a(this.e, publicKeyCredential.e) && lmf.a(this.f, publicKeyCredential.f) && lmf.a(this.g, publicKeyCredential.g) && lmf.a(this.X, publicKeyCredential.X);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.g, this.X});
    }

    public final String toString() {
        sxe sxeVar = this.c;
        String strD = ite.d(sxeVar == null ? null : sxeVar.o());
        String strValueOf = String.valueOf(this.d);
        String strValueOf2 = String.valueOf(this.e);
        String strValueOf3 = String.valueOf(this.f);
        String strValueOf4 = String.valueOf(this.g);
        StringBuilder sbO = ch0.o("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        qq6.o(sbO, strD, ", \n registerResponse=", strValueOf, ", \n signResponse=");
        qq6.o(sbO, strValueOf2, ", \n errorResponse=", strValueOf3, ", \n extensionsClientOutputs=");
        return qq6.j(sbO, strValueOf4, ", \n authenticatorAttachment='", this.X, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        l2f.a.a();
        throw null;
    }
}
