package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import defpackage.brf;
import defpackage.j9d;
import defpackage.lmf;
import defpackage.tmd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class SignInCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInCredential> CREATOR = new j9d(0);
    public final String X;
    public final PublicKeyCredential Y;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String g;

    public SignInCredential(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, PublicKeyCredential publicKeyCredential) {
        brf.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.g = str6;
        this.X = str7;
        this.Y = publicKeyCredential;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return lmf.a(this.a, signInCredential.a) && lmf.a(this.b, signInCredential.b) && lmf.a(this.c, signInCredential.c) && lmf.a(this.d, signInCredential.d) && lmf.a(this.e, signInCredential.e) && lmf.a(this.f, signInCredential.f) && lmf.a(this.g, signInCredential.g) && lmf.a(this.X, signInCredential.X) && lmf.a(this.Y, signInCredential.Y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.l(parcel, 1, this.a, false);
        tmd.l(parcel, 2, this.b, false);
        tmd.l(parcel, 3, this.c, false);
        tmd.l(parcel, 4, this.d, false);
        tmd.k(parcel, 5, this.e, i, false);
        tmd.l(parcel, 6, this.f, false);
        tmd.l(parcel, 7, this.g, false);
        tmd.l(parcel, 8, this.X, false);
        tmd.k(parcel, 9, this.Y, i, false);
        tmd.t(parcel, iS);
    }
}
