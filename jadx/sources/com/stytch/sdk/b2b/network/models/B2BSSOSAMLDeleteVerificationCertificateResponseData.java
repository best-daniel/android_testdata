package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSOSAMLDeleteVerificationCertificateResponseData implements Parcelable {
    private final String certificateId;
    public static final Parcelable.Creator<B2BSSOSAMLDeleteVerificationCertificateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSSOSAMLDeleteVerificationCertificateResponseData(@zm6(name = "certificate_id") String str) {
        str.getClass();
        this.certificateId = str;
    }

    public static /* synthetic */ B2BSSOSAMLDeleteVerificationCertificateResponseData copy$default(B2BSSOSAMLDeleteVerificationCertificateResponseData b2BSSOSAMLDeleteVerificationCertificateResponseData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b2BSSOSAMLDeleteVerificationCertificateResponseData.certificateId;
        }
        return b2BSSOSAMLDeleteVerificationCertificateResponseData.copy(str);
    }

    public final String component1() {
        return this.certificateId;
    }

    public final B2BSSOSAMLDeleteVerificationCertificateResponseData copy(@zm6(name = "certificate_id") String str) {
        str.getClass();
        return new B2BSSOSAMLDeleteVerificationCertificateResponseData(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSSOSAMLDeleteVerificationCertificateResponseData) && rg6.d(this.certificateId, ((B2BSSOSAMLDeleteVerificationCertificateResponseData) obj).certificateId);
    }

    public final String getCertificateId() {
        return this.certificateId;
    }

    public int hashCode() {
        return this.certificateId.hashCode();
    }

    public String toString() {
        return oe9.m("B2BSSOSAMLDeleteVerificationCertificateResponseData(certificateId=", this.certificateId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.certificateId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSOSAMLDeleteVerificationCertificateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOSAMLDeleteVerificationCertificateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSSOSAMLDeleteVerificationCertificateResponseData(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOSAMLDeleteVerificationCertificateResponseData[] newArray(int i) {
            return new B2BSSOSAMLDeleteVerificationCertificateResponseData[i];
        }
    }
}
