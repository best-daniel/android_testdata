package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.a9e;
import defpackage.brf;
import defpackage.ch0;
import defpackage.iqf;
import defpackage.ite;
import defpackage.lmf;
import defpackage.s16;
import defpackage.sxe;
import defpackage.tmd;
import defpackage.wbd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR;
    public final PublicKeyCredentialType a;
    public final sxe b;
    public final List c;

    static {
        a9e.s(2, iqf.a, iqf.b);
        CREATOR = new wbd(20);
    }

    public PublicKeyCredentialDescriptor(String str, byte[] bArr, ArrayList arrayList) {
        sxe sxeVar = sxe.c;
        sxe sxeVarN = sxe.n(bArr, bArr.length);
        brf.h(str);
        try {
            this.a = PublicKeyCredentialType.a(str);
            this.b = sxeVarN;
            this.c = arrayList;
        } catch (PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException e) {
            s16.t(e);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialDescriptor)) {
            return false;
        }
        PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
        List list = publicKeyCredentialDescriptor.c;
        if (!this.a.equals(publicKeyCredentialDescriptor.a) || !lmf.a(this.b, publicKeyCredentialDescriptor.b)) {
            return false;
        }
        List list2 = this.c;
        if (list2 == null && list == null) {
            return true;
        }
        return list2 != null && list != null && list2.containsAll(list) && list.containsAll(list2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strD = ite.d(this.b.o());
        return ch0.l(ch0.o("PublicKeyCredentialDescriptor{\n type=", strValueOf, ", \n id=", strD, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        this.a.getClass();
        tmd.l(parcel, 2, "public-key", false);
        tmd.c(parcel, 3, this.b.o(), false);
        tmd.p(parcel, 4, this.c, false);
        tmd.t(parcel, iS);
    }
}
