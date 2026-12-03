package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class OAuthAttachResponseData implements Parcelable {
    private final String oauthAttachToken;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<OAuthAttachResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public OAuthAttachResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "oauth_attach_token") String str2) {
        str.getClass();
        str2.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.oauthAttachToken = str2;
    }

    public static /* synthetic */ OAuthAttachResponseData copy$default(OAuthAttachResponseData oAuthAttachResponseData, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = oAuthAttachResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = oAuthAttachResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = oAuthAttachResponseData.oauthAttachToken;
        }
        return oAuthAttachResponseData.copy(i, str, str2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.oauthAttachToken;
    }

    public final OAuthAttachResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "oauth_attach_token") String str2) {
        str.getClass();
        str2.getClass();
        return new OAuthAttachResponseData(i, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OAuthAttachResponseData)) {
            return false;
        }
        OAuthAttachResponseData oAuthAttachResponseData = (OAuthAttachResponseData) obj;
        return this.statusCode == oAuthAttachResponseData.statusCode && rg6.d(this.requestId, oAuthAttachResponseData.requestId) && rg6.d(this.oauthAttachToken, oAuthAttachResponseData.oauthAttachToken);
    }

    public final String getOauthAttachToken() {
        return this.oauthAttachToken;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.oauthAttachToken.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        return ch0.l(hh3.q(i, "OAuthAttachResponseData(statusCode=", ", requestId=", str, ", oauthAttachToken="), this.oauthAttachToken, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.oauthAttachToken);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OAuthAttachResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthAttachResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OAuthAttachResponseData(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthAttachResponseData[] newArray(int i) {
            return new OAuthAttachResponseData[i];
        }
    }
}
