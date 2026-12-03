package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hh3;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class BiometricsStartResponse implements Parcelable {
    private final String biometricRegistrationId;
    private final String challenge;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<BiometricsStartResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    public BiometricsStartResponse(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "biometric_registration_id") String str2, String str3) {
        ih1.x(str, str2, str3);
        this.statusCode = i;
        this.requestId = str;
        this.biometricRegistrationId = str2;
        this.challenge = str3;
    }

    public static /* synthetic */ BiometricsStartResponse copy$default(BiometricsStartResponse biometricsStartResponse, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = biometricsStartResponse.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = biometricsStartResponse.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = biometricsStartResponse.biometricRegistrationId;
        }
        if ((i2 & 8) != 0) {
            str3 = biometricsStartResponse.challenge;
        }
        return biometricsStartResponse.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.biometricRegistrationId;
    }

    public final String component4() {
        return this.challenge;
    }

    public final BiometricsStartResponse copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "biometric_registration_id") String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new BiometricsStartResponse(i, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricsStartResponse)) {
            return false;
        }
        BiometricsStartResponse biometricsStartResponse = (BiometricsStartResponse) obj;
        return this.statusCode == biometricsStartResponse.statusCode && rg6.d(this.requestId, biometricsStartResponse.requestId) && rg6.d(this.biometricRegistrationId, biometricsStartResponse.biometricRegistrationId) && rg6.d(this.challenge, biometricsStartResponse.challenge);
    }

    public final String getBiometricRegistrationId() {
        return this.biometricRegistrationId;
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.challenge.hashCode() + ksb.h(ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId), 31, this.biometricRegistrationId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        return qq6.j(hh3.q(i, "BiometricsStartResponse(statusCode=", ", requestId=", str, ", biometricRegistrationId="), this.biometricRegistrationId, ", challenge=", this.challenge, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.biometricRegistrationId);
        parcel.writeString(this.challenge);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<BiometricsStartResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricsStartResponse createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BiometricsStartResponse(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricsStartResponse[] newArray(int i) {
            return new BiometricsStartResponse[i];
        }
    }
}
