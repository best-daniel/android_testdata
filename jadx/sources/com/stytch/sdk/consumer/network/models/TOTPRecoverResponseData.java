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
public final class TOTPRecoverResponseData implements IAuthData, Parcelable {
    private final SessionData session;
    private final String sessionJwt;
    private final String sessionToken;
    private final String totpId;
    private final UserData user;
    private final SDKDeviceHistory userDevice;
    public static final Parcelable.Creator<TOTPRecoverResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTPRecoverResponseData(@zm6(name = "totp_id") String str, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, UserData userData, @zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        sessionData.getClass();
        str2.getClass();
        str3.getClass();
        userData.getClass();
        this.totpId = str;
        this.session = sessionData;
        this.sessionJwt = str2;
        this.sessionToken = str3;
        this.user = userData;
        this.userDevice = sDKDeviceHistory;
    }

    public static /* synthetic */ TOTPRecoverResponseData copy$default(TOTPRecoverResponseData tOTPRecoverResponseData, String str, SessionData sessionData, String str2, String str3, UserData userData, SDKDeviceHistory sDKDeviceHistory, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tOTPRecoverResponseData.totpId;
        }
        if ((i & 2) != 0) {
            sessionData = tOTPRecoverResponseData.session;
        }
        if ((i & 4) != 0) {
            str2 = tOTPRecoverResponseData.sessionJwt;
        }
        if ((i & 8) != 0) {
            str3 = tOTPRecoverResponseData.sessionToken;
        }
        if ((i & 16) != 0) {
            userData = tOTPRecoverResponseData.user;
        }
        if ((i & 32) != 0) {
            sDKDeviceHistory = tOTPRecoverResponseData.userDevice;
        }
        UserData userData2 = userData;
        SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
        return tOTPRecoverResponseData.copy(str, sessionData, str2, str3, userData2, sDKDeviceHistory2);
    }

    public final String component1() {
        return this.totpId;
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

    public final SDKDeviceHistory component6() {
        return this.userDevice;
    }

    public final TOTPRecoverResponseData copy(@zm6(name = "totp_id") String str, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str3, UserData userData, @zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory) {
        str.getClass();
        sessionData.getClass();
        str2.getClass();
        str3.getClass();
        userData.getClass();
        return new TOTPRecoverResponseData(str, sessionData, str2, str3, userData, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTPRecoverResponseData)) {
            return false;
        }
        TOTPRecoverResponseData tOTPRecoverResponseData = (TOTPRecoverResponseData) obj;
        return rg6.d(this.totpId, tOTPRecoverResponseData.totpId) && rg6.d(this.session, tOTPRecoverResponseData.session) && rg6.d(this.sessionJwt, tOTPRecoverResponseData.sessionJwt) && rg6.d(this.sessionToken, tOTPRecoverResponseData.sessionToken) && rg6.d(this.user, tOTPRecoverResponseData.user) && rg6.d(this.userDevice, tOTPRecoverResponseData.userDevice);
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

    public final String getTotpId() {
        return this.totpId;
    }

    @Override // com.stytch.sdk.consumer.network.models.IAuthData
    public UserData getUser() {
        return this.user;
    }

    public final SDKDeviceHistory getUserDevice() {
        return this.userDevice;
    }

    public int hashCode() {
        int iHashCode = (this.user.hashCode() + ksb.h(ksb.h((this.session.hashCode() + (this.totpId.hashCode() * 31)) * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31;
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        return iHashCode + (sDKDeviceHistory == null ? 0 : sDKDeviceHistory.hashCode());
    }

    public String toString() {
        String str = this.totpId;
        SessionData sessionData = this.session;
        String str2 = this.sessionJwt;
        String str3 = this.sessionToken;
        UserData userData = this.user;
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        StringBuilder sb = new StringBuilder("TOTPRecoverResponseData(totpId=");
        sb.append(str);
        sb.append(", session=");
        sb.append(sessionData);
        sb.append(", sessionJwt=");
        qq6.o(sb, str2, ", sessionToken=", str3, ", user=");
        sb.append(userData);
        sb.append(", userDevice=");
        sb.append(sDKDeviceHistory);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.totpId);
        this.session.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.user.writeToParcel(parcel, i);
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        if (sDKDeviceHistory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sDKDeviceHistory.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<TOTPRecoverResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPRecoverResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TOTPRecoverResponseData(parcel.readString(), SessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), UserData.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : SDKDeviceHistory.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPRecoverResponseData[] newArray(int i) {
            return new TOTPRecoverResponseData[i];
        }
    }
}
