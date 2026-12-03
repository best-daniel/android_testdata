package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class BiometricsAuthData implements IAuthData, Parcelable {
    private final String biometricRegistrationId;
    private final String requestId;
    private final SessionData session;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    private final UserData user;
    private final SDKDeviceHistory userDevice;
    public static final Parcelable.Creator<BiometricsAuthData> CREATOR = new Creator();
    public static final int $stable = 8;

    public BiometricsAuthData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, UserData userData, @zm6(name = "biometric_registration_id") String str4, @zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        sessionData.getClass();
        str2.getClass();
        str3.getClass();
        userData.getClass();
        str4.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.session = sessionData;
        this.sessionJwt = str2;
        this.sessionToken = str3;
        this.user = userData;
        this.biometricRegistrationId = str4;
        this.userDevice = sDKDeviceHistory;
    }

    public static /* synthetic */ BiometricsAuthData copy$default(BiometricsAuthData biometricsAuthData, int i, String str, SessionData sessionData, String str2, String str3, UserData userData, String str4, SDKDeviceHistory sDKDeviceHistory, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = biometricsAuthData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = biometricsAuthData.requestId;
        }
        if ((i2 & 4) != 0) {
            sessionData = biometricsAuthData.session;
        }
        if ((i2 & 8) != 0) {
            str2 = biometricsAuthData.sessionJwt;
        }
        if ((i2 & 16) != 0) {
            str3 = biometricsAuthData.sessionToken;
        }
        if ((i2 & 32) != 0) {
            userData = biometricsAuthData.user;
        }
        if ((i2 & 64) != 0) {
            str4 = biometricsAuthData.biometricRegistrationId;
        }
        if ((i2 & 128) != 0) {
            sDKDeviceHistory = biometricsAuthData.userDevice;
        }
        String str5 = str4;
        SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
        String str6 = str3;
        UserData userData2 = userData;
        return biometricsAuthData.copy(i, str, sessionData, str2, str6, userData2, str5, sDKDeviceHistory2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final SessionData component3() {
        return this.session;
    }

    public final String component4() {
        return this.sessionJwt;
    }

    public final String component5() {
        return this.sessionToken;
    }

    public final UserData component6() {
        return this.user;
    }

    public final String component7() {
        return this.biometricRegistrationId;
    }

    public final SDKDeviceHistory component8() {
        return this.userDevice;
    }

    public final BiometricsAuthData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, UserData userData, @zm6(name = "biometric_registration_id") String str4, @zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        sessionData.getClass();
        str2.getClass();
        str3.getClass();
        userData.getClass();
        str4.getClass();
        return new BiometricsAuthData(i, str, sessionData, str2, str3, userData, str4, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricsAuthData)) {
            return false;
        }
        BiometricsAuthData biometricsAuthData = (BiometricsAuthData) obj;
        return this.statusCode == biometricsAuthData.statusCode && rg6.d(this.requestId, biometricsAuthData.requestId) && rg6.d(this.session, biometricsAuthData.session) && rg6.d(this.sessionJwt, biometricsAuthData.sessionJwt) && rg6.d(this.sessionToken, biometricsAuthData.sessionToken) && rg6.d(this.user, biometricsAuthData.user) && rg6.d(this.biometricRegistrationId, biometricsAuthData.biometricRegistrationId) && rg6.d(this.userDevice, biometricsAuthData.userDevice);
    }

    public final String getBiometricRegistrationId() {
        return this.biometricRegistrationId;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData
    public SessionData getSession() {
        return this.session;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionJwt() {
        return this.sessionJwt;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData, com.stytch.sdk.common.network.models.CommonAuthenticationData
    public String getSessionToken() {
        return this.sessionToken;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData
    public UserData getUser() {
        return this.user;
    }

    public final SDKDeviceHistory getUserDevice() {
        return this.userDevice;
    }

    public int hashCode() {
        int iH = ksb.h((this.user.hashCode() + ksb.h(ksb.h((this.session.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId)) * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31, 31, this.biometricRegistrationId);
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        return iH + (sDKDeviceHistory == null ? 0 : sDKDeviceHistory.hashCode());
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        SessionData sessionData = this.session;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        UserData userData = this.user;
        String str4 = this.biometricRegistrationId;
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        StringBuilder sbQ = hh3.q(i, "BiometricsAuthData(statusCode=", ", requestId=", str, ", session=");
        sbQ.append(sessionData);
        sbQ.append(", sessionJwt=");
        sbQ.append(str2);
        sbQ.append(", sessionToken=");
        sbQ.append(str3);
        sbQ.append(", user=");
        sbQ.append(userData);
        sbQ.append(", biometricRegistrationId=");
        sbQ.append(str4);
        sbQ.append(", userDevice=");
        sbQ.append(sDKDeviceHistory);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.session.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.user.writeToParcel(parcel, i);
        parcel.writeString(this.biometricRegistrationId);
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        if (sDKDeviceHistory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sDKDeviceHistory.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<BiometricsAuthData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricsAuthData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BiometricsAuthData(parcel.readInt(), parcel.readString(), SessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), UserData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricsAuthData[] newArray(int i) {
            return new BiometricsAuthData[i];
        }
    }
}
