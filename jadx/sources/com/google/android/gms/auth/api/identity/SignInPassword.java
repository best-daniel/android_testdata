package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.brf;
import defpackage.j9d;
import defpackage.lmf;
import defpackage.tmd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SignInPassword extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInPassword> CREATOR = new j9d(1);
    public final String a;
    public final String b;

    public SignInPassword(String str, String str2) {
        brf.i(str, "Account identifier cannot be null");
        String strTrim = str.trim();
        brf.f(strTrim, "Account identifier cannot be empty");
        this.a = strTrim;
        brf.e(str2);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return lmf.a(this.a, signInPassword.a) && lmf.a(this.b, signInPassword.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        tmd.l(parcel, 2, this.b, false);
        tmd.t(parcel, iS);
    }
}
