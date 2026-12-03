package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class CreateResponse implements IAuthData, Parcelable {
    private final String emailId;
    private final String methodId;
    private final String requestId;
    private final Boolean resetSessions;
    private final SessionData session;
    private final String sessionJwt;
    private final String sessionToken;
    private final int statusCode;
    private final UserData user;
    private final SDKDeviceHistory userDevice;
    private final String userId;
    public static final Parcelable.Creator<CreateResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    public CreateResponse(@zm6(name = "method_id") String str, @zm6(name = "request_id") String str2, @zm6(name = "status_code") int i, @zm6(name = "reset_sessions") Boolean bool, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str4, UserData userData, @zm6(name = "email_id") String str5, @zm6(name = "user_id") String str6, @zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory) {
        str2.getClass();
        sessionData.getClass();
        str3.getClass();
        str4.getClass();
        userData.getClass();
        str5.getClass();
        str6.getClass();
        this.methodId = str;
        this.requestId = str2;
        this.statusCode = i;
        this.resetSessions = bool;
        this.session = sessionData;
        this.sessionJwt = str3;
        this.sessionToken = str4;
        this.user = userData;
        this.emailId = str5;
        this.userId = str6;
        this.userDevice = sDKDeviceHistory;
    }

    public static /* synthetic */ CreateResponse copy$default(CreateResponse createResponse, String str, String str2, int i, Boolean bool, SessionData sessionData, String str3, String str4, UserData userData, String str5, String str6, SDKDeviceHistory sDKDeviceHistory, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = createResponse.methodId;
        }
        if ((i2 & 2) != 0) {
            str2 = createResponse.requestId;
        }
        if ((i2 & 4) != 0) {
            i = createResponse.statusCode;
        }
        if ((i2 & 8) != 0) {
            bool = createResponse.resetSessions;
        }
        if ((i2 & 16) != 0) {
            sessionData = createResponse.session;
        }
        if ((i2 & 32) != 0) {
            str3 = createResponse.sessionJwt;
        }
        if ((i2 & 64) != 0) {
            str4 = createResponse.sessionToken;
        }
        if ((i2 & 128) != 0) {
            userData = createResponse.user;
        }
        if ((i2 & 256) != 0) {
            str5 = createResponse.emailId;
        }
        if ((i2 & 512) != 0) {
            str6 = createResponse.userId;
        }
        if ((i2 & 1024) != 0) {
            sDKDeviceHistory = createResponse.userDevice;
        }
        String str7 = str6;
        SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
        UserData userData2 = userData;
        String str8 = str5;
        String str9 = str3;
        String str10 = str4;
        SessionData sessionData2 = sessionData;
        int i3 = i;
        return createResponse.copy(str, str2, i3, bool, sessionData2, str9, str10, userData2, str8, str7, sDKDeviceHistory2);
    }

    public final String component1() {
        return this.methodId;
    }

    public final String component10() {
        return this.userId;
    }

    public final SDKDeviceHistory component11() {
        return this.userDevice;
    }

    public final String component2() {
        return this.requestId;
    }

    public final int component3() {
        return this.statusCode;
    }

    public final Boolean component4() {
        return this.resetSessions;
    }

    public final SessionData component5() {
        return this.session;
    }

    public final String component6() {
        return this.sessionJwt;
    }

    public final String component7() {
        return this.sessionToken;
    }

    public final UserData component8() {
        return this.user;
    }

    public final String component9() {
        return this.emailId;
    }

    public final CreateResponse copy(@zm6(name = "method_id") String str, @zm6(name = "request_id") String str2, @zm6(name = "status_code") int i, @zm6(name = "reset_sessions") Boolean bool, SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str4, UserData userData, @zm6(name = "email_id") String str5, @zm6(name = "user_id") String str6, @zm6(name = "user_device") SDKDeviceHistory sDKDeviceHistory) {
        str2.getClass();
        sessionData.getClass();
        str3.getClass();
        str4.getClass();
        userData.getClass();
        str5.getClass();
        str6.getClass();
        return new CreateResponse(str, str2, i, bool, sessionData, str3, str4, userData, str5, str6, sDKDeviceHistory);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateResponse)) {
            return false;
        }
        CreateResponse createResponse = (CreateResponse) obj;
        return rg6.d(this.methodId, createResponse.methodId) && rg6.d(this.requestId, createResponse.requestId) && this.statusCode == createResponse.statusCode && rg6.d(this.resetSessions, createResponse.resetSessions) && rg6.d(this.session, createResponse.session) && rg6.d(this.sessionJwt, createResponse.sessionJwt) && rg6.d(this.sessionToken, createResponse.sessionToken) && rg6.d(this.user, createResponse.user) && rg6.d(this.emailId, createResponse.emailId) && rg6.d(this.userId, createResponse.userId) && rg6.d(this.userDevice, createResponse.userDevice);
    }

    public final String getEmailId() {
        return this.emailId;
    }

    public final String getMethodId() {
        return this.methodId;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Boolean getResetSessions() {
        return this.resetSessions;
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

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.methodId;
        int iC = px3.c(this.statusCode, ksb.h((str == null ? 0 : str.hashCode()) * 31, 31, this.requestId), 31);
        Boolean bool = this.resetSessions;
        int iH = ksb.h(ksb.h((this.user.hashCode() + ksb.h(ksb.h((this.session.hashCode() + ((iC + (bool == null ? 0 : bool.hashCode())) * 31)) * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31, 31, this.emailId), 31, this.userId);
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        return iH + (sDKDeviceHistory != null ? sDKDeviceHistory.hashCode() : 0);
    }

    public String toString() {
        String str = this.methodId;
        String str2 = this.requestId;
        int i = this.statusCode;
        Boolean bool = this.resetSessions;
        SessionData sessionData = this.session;
        String str3 = this.sessionJwt;
        String str4 = this.sessionToken;
        UserData userData = this.user;
        String str5 = this.emailId;
        String str6 = this.userId;
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        StringBuilder sbO = ch0.o("CreateResponse(methodId=", str, ", requestId=", str2, ", statusCode=");
        sbO.append(i);
        sbO.append(", resetSessions=");
        sbO.append(bool);
        sbO.append(", session=");
        sbO.append(sessionData);
        sbO.append(", sessionJwt=");
        sbO.append(str3);
        sbO.append(", sessionToken=");
        sbO.append(str4);
        sbO.append(", user=");
        sbO.append(userData);
        sbO.append(", emailId=");
        qq6.o(sbO, str5, ", userId=", str6, ", userDevice=");
        sbO.append(sDKDeviceHistory);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.methodId);
        parcel.writeString(this.requestId);
        parcel.writeInt(this.statusCode);
        Boolean bool = this.resetSessions;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        this.session.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.user.writeToParcel(parcel, i);
        parcel.writeString(this.emailId);
        parcel.writeString(this.userId);
        SDKDeviceHistory sDKDeviceHistory = this.userDevice;
        if (sDKDeviceHistory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sDKDeviceHistory.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<CreateResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CreateResponse createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new CreateResponse(string, string2, i, boolValueOf, SessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), UserData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? SDKDeviceHistory.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CreateResponse[] newArray(int i) {
            return new CreateResponse[i];
        }
    }
}
