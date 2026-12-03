package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class X509Certificate implements Parcelable {
    private final String certificate;
    private final String certificateId;
    private final Date createdAt;
    private final Date expiresAt;
    private final String issuer;
    public static final Parcelable.Creator<X509Certificate> CREATOR = new Creator();
    public static final int $stable = 8;

    public X509Certificate(@zm6(name = "certificate_id") String str, @zm6(name = "certificate") String str2, @zm6(name = "issuer") String str3, @zm6(name = "created_at") Date date, @zm6(name = "expires_at") Date date2) {
        ih1.x(str, str2, str3);
        this.certificateId = str;
        this.certificate = str2;
        this.issuer = str3;
        this.createdAt = date;
        this.expiresAt = date2;
    }

    public static /* synthetic */ X509Certificate copy$default(X509Certificate x509Certificate, String str, String str2, String str3, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = x509Certificate.certificateId;
        }
        if ((i & 2) != 0) {
            str2 = x509Certificate.certificate;
        }
        if ((i & 4) != 0) {
            str3 = x509Certificate.issuer;
        }
        if ((i & 8) != 0) {
            date = x509Certificate.createdAt;
        }
        if ((i & 16) != 0) {
            date2 = x509Certificate.expiresAt;
        }
        Date date3 = date2;
        String str4 = str3;
        return x509Certificate.copy(str, str2, str4, date, date3);
    }

    public final String component1() {
        return this.certificateId;
    }

    public final String component2() {
        return this.certificate;
    }

    public final String component3() {
        return this.issuer;
    }

    public final Date component4() {
        return this.createdAt;
    }

    public final Date component5() {
        return this.expiresAt;
    }

    public final X509Certificate copy(@zm6(name = "certificate_id") String str, @zm6(name = "certificate") String str2, @zm6(name = "issuer") String str3, @zm6(name = "created_at") Date date, @zm6(name = "expires_at") Date date2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new X509Certificate(str, str2, str3, date, date2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X509Certificate)) {
            return false;
        }
        X509Certificate x509Certificate = (X509Certificate) obj;
        return rg6.d(this.certificateId, x509Certificate.certificateId) && rg6.d(this.certificate, x509Certificate.certificate) && rg6.d(this.issuer, x509Certificate.issuer) && rg6.d(this.createdAt, x509Certificate.createdAt) && rg6.d(this.expiresAt, x509Certificate.expiresAt);
    }

    public final String getCertificate() {
        return this.certificate;
    }

    public final String getCertificateId() {
        return this.certificateId;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final Date getExpiresAt() {
        return this.expiresAt;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public int hashCode() {
        int iH = ksb.h(ksb.h(this.certificateId.hashCode() * 31, 31, this.certificate), 31, this.issuer);
        Date date = this.createdAt;
        int iHashCode = (iH + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.expiresAt;
        return iHashCode + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        String str = this.certificateId;
        String str2 = this.certificate;
        String str3 = this.issuer;
        Date date = this.createdAt;
        Date date2 = this.expiresAt;
        StringBuilder sbO = ch0.o("X509Certificate(certificateId=", str, ", certificate=", str2, ", issuer=");
        sbO.append(str3);
        sbO.append(", createdAt=");
        sbO.append(date);
        sbO.append(", expiresAt=");
        sbO.append(date2);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.certificateId);
        parcel.writeString(this.certificate);
        parcel.writeString(this.issuer);
        parcel.writeSerializable(this.createdAt);
        parcel.writeSerializable(this.expiresAt);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<X509Certificate> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final X509Certificate createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new X509Certificate(parcel.readString(), parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final X509Certificate[] newArray(int i) {
            return new X509Certificate[i];
        }
    }

    public /* synthetic */ X509Certificate(String str, String str2, String str3, Date date, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : date, (i & 16) != 0 ? null : date2);
    }
}
