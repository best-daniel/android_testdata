package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import defpackage.brf;
import defpackage.hh3;
import defpackage.ite;
import defpackage.l2f;
import defpackage.lmf;
import defpackage.qq6;
import defpackage.s16;
import defpackage.tmd;
import defpackage.wbd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class PublicKeyCredentialRequestOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = new wbd(26);
    public final AuthenticationExtensions X;
    public final Long Y;
    public final ResultReceiver Z;
    public final byte[] a;
    public final Double b;
    public final String c;
    public final List d;
    public final Integer e;
    public final TokenBinding f;
    public final UserVerificationRequirement g;

    public PublicKeyCredentialRequestOptions(byte[] bArr, Double d, String str, ArrayList arrayList, Integer num, TokenBinding tokenBinding, String str2, AuthenticationExtensions authenticationExtensions, Long l, String str3, ResultReceiver resultReceiver) {
        this.Z = resultReceiver;
        if (str3 != null) {
            l2f.a.a();
            throw null;
        }
        brf.h(bArr);
        this.a = bArr;
        this.b = d;
        brf.h(str);
        this.c = str;
        this.d = arrayList;
        this.e = num;
        this.f = tokenBinding;
        this.Y = l;
        if (str2 != null) {
            try {
                this.g = UserVerificationRequirement.a(str2);
            } catch (zzbc e) {
                s16.t(e);
                throw null;
            }
        } else {
            this.g = null;
        }
        this.X = authenticationExtensions;
    }

    public final boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        List list2 = publicKeyCredentialRequestOptions.d;
        return Arrays.equals(this.a, publicKeyCredentialRequestOptions.a) && lmf.a(this.b, publicKeyCredentialRequestOptions.b) && lmf.a(this.c, publicKeyCredentialRequestOptions.c) && (((list = this.d) == null && list2 == null) || (list != null && list2 != null && list.containsAll(list2) && list2.containsAll(list))) && lmf.a(this.e, publicKeyCredentialRequestOptions.e) && lmf.a(this.f, publicKeyCredentialRequestOptions.f) && lmf.a(this.g, publicKeyCredentialRequestOptions.g) && lmf.a(this.X, publicKeyCredentialRequestOptions.X) && lmf.a(this.Y, publicKeyCredentialRequestOptions.Y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.a)), this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y});
    }

    public final String toString() {
        String strD = ite.d(this.a);
        String strValueOf = String.valueOf(this.d);
        String strValueOf2 = String.valueOf(this.f);
        String strValueOf3 = String.valueOf(this.g);
        String strValueOf4 = String.valueOf(this.X);
        StringBuilder sbR = hh3.r("PublicKeyCredentialRequestOptions{\n challenge=", strD, ", \n timeoutSeconds=");
        sbR.append(this.b);
        sbR.append(", \n rpId='");
        qq6.o(sbR, this.c, "', \n allowList=", strValueOf, ", \n requestId=");
        sbR.append(this.e);
        sbR.append(", \n tokenBinding=");
        sbR.append(strValueOf2);
        sbR.append(", \n userVerification=");
        qq6.o(sbR, strValueOf3, ", \n authenticationExtensions=", strValueOf4, ", \n longRequestId=");
        sbR.append(this.Y);
        sbR.append("}");
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.c(parcel, 2, this.a, false);
        tmd.d(parcel, 3, this.b);
        tmd.l(parcel, 4, this.c, false);
        tmd.p(parcel, 5, this.d, false);
        tmd.i(parcel, 6, this.e);
        tmd.k(parcel, 7, this.f, i, false);
        UserVerificationRequirement userVerificationRequirement = this.g;
        tmd.l(parcel, 8, userVerificationRequirement == null ? null : userVerificationRequirement.a, false);
        tmd.k(parcel, 9, this.X, i, false);
        tmd.j(parcel, 10, this.Y);
        tmd.k(parcel, 12, this.Z, i, false);
        tmd.t(parcel, iS);
    }
}
