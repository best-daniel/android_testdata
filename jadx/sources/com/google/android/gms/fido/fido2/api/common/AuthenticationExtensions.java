package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ch0;
import defpackage.kzd;
import defpackage.lmf;
import defpackage.qq6;
import defpackage.tmd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AuthenticationExtensions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new kzd(20);
    public final zzag X;
    public final GoogleThirdPartyPaymentExtension Y;
    public final zzak Z;
    public final FidoAppIdExtension a;
    public final zzs b;
    public final UserVerificationMethodExtension c;
    public final zzz d;
    public final zzab e;
    public final zzad f;
    public final zzu g;
    public final zzaw y1;
    public final zzai z1;

    public AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, zzs zzsVar, UserVerificationMethodExtension userVerificationMethodExtension, zzz zzzVar, zzab zzabVar, zzad zzadVar, zzu zzuVar, zzag zzagVar, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, zzak zzakVar, zzaw zzawVar, zzai zzaiVar) {
        this.a = fidoAppIdExtension;
        this.c = userVerificationMethodExtension;
        this.b = zzsVar;
        this.d = zzzVar;
        this.e = zzabVar;
        this.f = zzadVar;
        this.g = zzuVar;
        this.X = zzagVar;
        this.Y = googleThirdPartyPaymentExtension;
        this.Z = zzakVar;
        this.y1 = zzawVar;
        this.z1 = zzaiVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return lmf.a(this.a, authenticationExtensions.a) && lmf.a(this.b, authenticationExtensions.b) && lmf.a(this.c, authenticationExtensions.c) && lmf.a(this.d, authenticationExtensions.d) && lmf.a(this.e, authenticationExtensions.e) && lmf.a(this.f, authenticationExtensions.f) && lmf.a(this.g, authenticationExtensions.g) && lmf.a(this.X, authenticationExtensions.X) && lmf.a(this.Y, authenticationExtensions.Y) && lmf.a(this.Z, authenticationExtensions.Z) && lmf.a(this.y1, authenticationExtensions.y1) && lmf.a(this.z1, authenticationExtensions.z1);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.c);
        String strValueOf4 = String.valueOf(this.d);
        String strValueOf5 = String.valueOf(this.e);
        String strValueOf6 = String.valueOf(this.f);
        String strValueOf7 = String.valueOf(this.g);
        String strValueOf8 = String.valueOf(this.X);
        String strValueOf9 = String.valueOf(this.Y);
        String strValueOf10 = String.valueOf(this.Z);
        String strValueOf11 = String.valueOf(this.y1);
        StringBuilder sbO = ch0.o("AuthenticationExtensions{\n fidoAppIdExtension=", strValueOf, ", \n cableAuthenticationExtension=", strValueOf2, ", \n userVerificationMethodExtension=");
        qq6.o(sbO, strValueOf3, ", \n googleMultiAssertionExtension=", strValueOf4, ", \n googleSessionIdExtension=");
        qq6.o(sbO, strValueOf5, ", \n googleSilentVerificationExtension=", strValueOf6, ", \n devicePublicKeyExtension=");
        qq6.o(sbO, strValueOf7, ", \n googleTunnelServerIdExtension=", strValueOf8, ", \n googleThirdPartyPaymentExtension=");
        qq6.o(sbO, strValueOf9, ", \n prfExtension=", strValueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return ch0.l(sbO, strValueOf11, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 2, this.a, i, false);
        tmd.k(parcel, 3, this.b, i, false);
        tmd.k(parcel, 4, this.c, i, false);
        tmd.k(parcel, 5, this.d, i, false);
        tmd.k(parcel, 6, this.e, i, false);
        tmd.k(parcel, 7, this.f, i, false);
        tmd.k(parcel, 8, this.g, i, false);
        tmd.k(parcel, 9, this.X, i, false);
        tmd.k(parcel, 10, this.Y, i, false);
        tmd.k(parcel, 11, this.Z, i, false);
        tmd.k(parcel, 12, this.y1, i, false);
        tmd.k(parcel, 13, this.z1, i, false);
        tmd.t(parcel, iS);
    }
}
