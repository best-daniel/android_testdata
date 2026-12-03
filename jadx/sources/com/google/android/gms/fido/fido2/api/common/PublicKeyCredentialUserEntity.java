package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.brf;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.ite;
import defpackage.lmf;
import defpackage.sxe;
import defpackage.tmd;
import defpackage.wbd;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialUserEntity> CREATOR = new wbd(28);
    public final sxe a;
    public final String b;
    public final String c;
    public final String d;

    public PublicKeyCredentialUserEntity(String str, String str2, String str3, byte[] bArr) {
        brf.h(bArr);
        this.a = sxe.n(bArr, bArr.length);
        brf.h(str);
        this.b = str;
        this.c = str2;
        brf.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return lmf.a(this.a, publicKeyCredentialUserEntity.a) && lmf.a(this.b, publicKeyCredentialUserEntity.b) && lmf.a(this.c, publicKeyCredentialUserEntity.c) && lmf.a(this.d, publicKeyCredentialUserEntity.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder sbR = hh3.r("PublicKeyCredentialUserEntity{\n id=", ite.d(this.a.o()), ", \n name='");
        sbR.append(this.b);
        sbR.append("', \n icon='");
        sbR.append(this.c);
        sbR.append("', \n displayName='");
        return ch0.l(sbR, this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.c(parcel, 2, this.a.o(), false);
        tmd.l(parcel, 3, this.b, false);
        tmd.l(parcel, 4, this.c, false);
        tmd.l(parcel, 5, this.d, false);
        tmd.t(parcel, iS);
    }
}
