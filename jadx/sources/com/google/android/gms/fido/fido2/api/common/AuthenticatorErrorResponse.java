package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.eqd;
import defpackage.gof;
import defpackage.lmf;
import defpackage.p8f;
import defpackage.s16;
import defpackage.tmd;
import defpackage.yaa;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AuthenticatorErrorResponse extends AuthenticatorResponse {
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = new p8f(4);
    public final ErrorCode a;
    public final String b;
    public final int c;

    public AuthenticatorErrorResponse(int i, int i2, String str) {
        try {
            this.a = ErrorCode.a(i);
            this.b = str;
            this.c = i2;
        } catch (ErrorCode.UnsupportedErrorCodeException e) {
            s16.t(e);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return lmf.a(this.a, authenticatorErrorResponse.a) && lmf.a(this.b, authenticatorErrorResponse.b) && lmf.a(Integer.valueOf(this.c), Integer.valueOf(authenticatorErrorResponse.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        yaa yaaVarF = gof.f(this);
        String strValueOf = String.valueOf(this.a.a);
        eqd eqdVar = new eqd(27);
        ((yaa) yaaVarF.d).d = eqdVar;
        yaaVarF.d = eqdVar;
        eqdVar.c = strValueOf;
        eqdVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            yaaVarF.K(str, "errorMessage");
        }
        return yaaVarF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        int i2 = this.a.a;
        tmd.r(parcel, 2, 4);
        parcel.writeInt(i2);
        tmd.l(parcel, 3, this.b, false);
        tmd.r(parcel, 4, 4);
        parcel.writeInt(this.c);
        tmd.t(parcel, iS);
    }
}
