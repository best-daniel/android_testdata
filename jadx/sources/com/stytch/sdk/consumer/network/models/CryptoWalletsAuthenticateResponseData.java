package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class CryptoWalletsAuthenticateResponseData implements Parcelable, IAuthData {
    private final SessionData session;
    private final String sessionJwt;
    private final String sessionToken;
    private final UserData user;
    private final SDKDeviceHistory userDevice;
    public static final Parcelable.Creator<CryptoWalletsAuthenticateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public CryptoWalletsAuthenticateResponseData(@zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str2, UserData userData) {
        sessionData.getClass();
        str.getClass();
        str2.getClass();
        userData.getClass();
        this.userDevice = sDKDeviceHistory;
        this.session = sessionData;
        this.sessionJwt = str;
        this.sessionToken = str2;
        this.user = userData;
    }

    public static /* synthetic */ CryptoWalletsAuthenticateResponseData copy$default(CryptoWalletsAuthenticateResponseData cryptoWalletsAuthenticateResponseData, SDKDeviceHistory sDKDeviceHistory, SessionData sessionData, String str, String str2, UserData userData, int i, Object obj) {
        if ((i & 1) != 0) {
            sDKDeviceHistory = cryptoWalletsAuthenticateResponseData.userDevice;
        }
        if ((i & 2) != 0) {
            sessionData = cryptoWalletsAuthenticateResponseData.session;
        }
        if ((i & 4) != 0) {
            str = cryptoWalletsAuthenticateResponseData.sessionJwt;
        }
        if ((i & 8) != 0) {
            str2 = cryptoWalletsAuthenticateResponseData.sessionToken;
        }
        if ((i & 16) != 0) {
            userData = cryptoWalletsAuthenticateResponseData.user;
        }
        UserData userData2 = userData;
        String str3 = str;
        return cryptoWalletsAuthenticateResponseData.copy(sDKDeviceHistory, sessionData, str3, str2, userData2);
    }

    public final SDKDeviceHistory component1() {
        return this.userDevice;
    }

    public final SessionData component2() {
        return this.session;
    }

    public final String component3() {
        return this.sessionJwt;
    }

    public final String component4() {
        return this.sessionToken;
    }

    public final UserData component5() {
        return this.user;
    }

    public final CryptoWalletsAuthenticateResponseData copy(@zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str2, UserData userData) {
        sessionData.getClass();
        str.getClass();
        str2.getClass();
        userData.getClass();
        return new CryptoWalletsAuthenticateResponseData(sDKDeviceHistory, sessionData, str, str2, userData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CryptoWalletsAuthenticateResponseData)) {
            return false;
        }
        CryptoWalletsAuthenticateResponseData cryptoWalletsAuthenticateResponseData = (CryptoWalletsAuthenticateResponseData) obj;
        return rg6.d(this.userDevice, cryptoWalletsAuthenticateResponseData.userDevice) && rg6.d(this.session, cryptoWalletsAuthenticateResponseData.session) && rg6.d(this.sessionJwt, cryptoWalletsAuthenticateResponseData.sessionJwt) && rg6.d(this.sessionToken, cryptoWalletsAuthenticateResponseData.sessionToken) && rg6.d(this.user, cryptoWalletsAuthenticateResponseData.user);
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

    @Override // com.stytch.sdk.consumer.network.models.IAuthData
    public UserData getUser() {
        return this.user;
    }

    public final SDKDeviceHistory getUserDevice() {
        return this.userDevice;
    }

    public int hashCode() {
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        return this.user.hashCode() + ksb.h(ksb.h((this.session.hashCode() + ((sDKDeviceHistory == null ? 0 : sDKDeviceHistory.hashCode()) * 31)) * 31, 31, this.sessionJwt), 31, this.sessionToken);
    }

    public String toString() {
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        SessionData sessionData = this.session;
        String str = this.sessionJwt;
        String str2 = this.sessionToken;
        UserData userData = this.user;
        StringBuilder sb = new StringBuilder("CryptoWalletsAuthenticateResponseData(userDevice=");
        sb.append(sDKDeviceHistory);
        sb.append(", session=");
        sb.append(sessionData);
        sb.append(", sessionJwt=");
        qq6.o(sb, str, ", sessionToken=", str2, ", user=");
        sb.append(userData);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        if (sDKDeviceHistory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sDKDeviceHistory.writeToParcel(parcel, i);
        }
        this.session.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.user.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<CryptoWalletsAuthenticateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletsAuthenticateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CryptoWalletsAuthenticateResponseData(parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel), SessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), UserData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletsAuthenticateResponseData[] newArray(int i) {
            return new CryptoWalletsAuthenticateResponseData[i];
        }
    }
}
