package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class NativeOAuthData implements INativeOAuthData, Parcelable {
    private final SessionData session;
    private final String sessionJwt;
    private final String sessionToken;
    private final UserData user;
    private final boolean userCreated;
    public static final Parcelable.Creator<NativeOAuthData> CREATOR = new Creator();
    public static final int $stable = 8;

    public NativeOAuthData(SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str2, UserData userData, @zm6(name = "user_created") boolean z) {
        sessionData.getClass();
        str.getClass();
        str2.getClass();
        userData.getClass();
        this.session = sessionData;
        this.sessionJwt = str;
        this.sessionToken = str2;
        this.user = userData;
        this.userCreated = z;
    }

    public static /* synthetic */ NativeOAuthData copy$default(NativeOAuthData nativeOAuthData, SessionData sessionData, String str, String str2, UserData userData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            sessionData = nativeOAuthData.session;
        }
        if ((i & 2) != 0) {
            str = nativeOAuthData.sessionJwt;
        }
        if ((i & 4) != 0) {
            str2 = nativeOAuthData.sessionToken;
        }
        if ((i & 8) != 0) {
            userData = nativeOAuthData.user;
        }
        if ((i & 16) != 0) {
            z = nativeOAuthData.userCreated;
        }
        boolean z2 = z;
        String str3 = str2;
        return nativeOAuthData.copy(sessionData, str, str3, userData, z2);
    }

    public final SessionData component1() {
        return this.session;
    }

    public final String component2() {
        return this.sessionJwt;
    }

    public final String component3() {
        return this.sessionToken;
    }

    public final UserData component4() {
        return this.user;
    }

    public final boolean component5() {
        return this.userCreated;
    }

    public final NativeOAuthData copy(SessionData sessionData, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str2, UserData userData, @zm6(name = "user_created") boolean z) {
        sessionData.getClass();
        str.getClass();
        str2.getClass();
        userData.getClass();
        return new NativeOAuthData(sessionData, str, str2, userData, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeOAuthData)) {
            return false;
        }
        NativeOAuthData nativeOAuthData = (NativeOAuthData) obj;
        return rg6.d(this.session, nativeOAuthData.session) && rg6.d(this.sessionJwt, nativeOAuthData.sessionJwt) && rg6.d(this.sessionToken, nativeOAuthData.sessionToken) && rg6.d(this.user, nativeOAuthData.user) && this.userCreated == nativeOAuthData.userCreated;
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

    @Override // com.stytch.sdk.consumer.network.models.INativeOAuthData
    public boolean getUserCreated() {
        return this.userCreated;
    }

    public int hashCode() {
        return Boolean.hashCode(this.userCreated) + ((this.user.hashCode() + ksb.h(ksb.h(this.session.hashCode() * 31, 31, this.sessionJwt), 31, this.sessionToken)) * 31);
    }

    public String toString() {
        SessionData sessionData = this.session;
        String str = this.sessionJwt;
        String str2 = this.sessionToken;
        UserData userData = this.user;
        boolean z = this.userCreated;
        StringBuilder sb = new StringBuilder("NativeOAuthData(session=");
        sb.append(sessionData);
        sb.append(", sessionJwt=");
        sb.append(str);
        sb.append(", sessionToken=");
        sb.append(str2);
        sb.append(", user=");
        sb.append(userData);
        sb.append(", userCreated=");
        return hh3.m(sb, z, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.session.writeToParcel(parcel, i);
        parcel.writeString(this.sessionJwt);
        parcel.writeString(this.sessionToken);
        this.user.writeToParcel(parcel, i);
        parcel.writeInt(this.userCreated ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<NativeOAuthData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NativeOAuthData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NativeOAuthData(SessionData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), UserData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NativeOAuthData[] newArray(int i) {
            return new NativeOAuthData[i];
        }
    }
}
