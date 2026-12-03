package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.IBasicData;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BDiscoveryOTPEmailSendResponseData implements Parcelable, IBasicData {
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<B2BDiscoveryOTPEmailSendResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BDiscoveryOTPEmailSendResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        str.getClass();
        this.statusCode = i;
        this.requestId = str;
    }

    public static /* synthetic */ B2BDiscoveryOTPEmailSendResponseData copy$default(B2BDiscoveryOTPEmailSendResponseData b2BDiscoveryOTPEmailSendResponseData, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = b2BDiscoveryOTPEmailSendResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = b2BDiscoveryOTPEmailSendResponseData.requestId;
        }
        return b2BDiscoveryOTPEmailSendResponseData.copy(i, str);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final B2BDiscoveryOTPEmailSendResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        str.getClass();
        return new B2BDiscoveryOTPEmailSendResponseData(i, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BDiscoveryOTPEmailSendResponseData)) {
            return false;
        }
        B2BDiscoveryOTPEmailSendResponseData b2BDiscoveryOTPEmailSendResponseData = (B2BDiscoveryOTPEmailSendResponseData) obj;
        return this.statusCode == b2BDiscoveryOTPEmailSendResponseData.statusCode && rg6.d(this.requestId, b2BDiscoveryOTPEmailSendResponseData.requestId);
    }

    @Override // com.stytch.sdk.common.network.models.IBasicData
    public String getRequestId() {
        return this.requestId;
    }

    @Override // com.stytch.sdk.common.network.models.IBasicData
    public int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.requestId.hashCode() + (Integer.hashCode(this.statusCode) * 31);
    }

    public String toString() {
        return "B2BDiscoveryOTPEmailSendResponseData(statusCode=" + this.statusCode + ", requestId=" + this.requestId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BDiscoveryOTPEmailSendResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BDiscoveryOTPEmailSendResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BDiscoveryOTPEmailSendResponseData(parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BDiscoveryOTPEmailSendResponseData[] newArray(int i) {
            return new B2BDiscoveryOTPEmailSendResponseData[i];
        }
    }
}
