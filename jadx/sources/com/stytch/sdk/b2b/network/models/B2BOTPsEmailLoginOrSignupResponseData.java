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
public final class B2BOTPsEmailLoginOrSignupResponseData implements Parcelable, IBasicData {
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<B2BOTPsEmailLoginOrSignupResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BOTPsEmailLoginOrSignupResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        str.getClass();
        this.statusCode = i;
        this.requestId = str;
    }

    public static /* synthetic */ B2BOTPsEmailLoginOrSignupResponseData copy$default(B2BOTPsEmailLoginOrSignupResponseData b2BOTPsEmailLoginOrSignupResponseData, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = b2BOTPsEmailLoginOrSignupResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = b2BOTPsEmailLoginOrSignupResponseData.requestId;
        }
        return b2BOTPsEmailLoginOrSignupResponseData.copy(i, str);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final B2BOTPsEmailLoginOrSignupResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        str.getClass();
        return new B2BOTPsEmailLoginOrSignupResponseData(i, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BOTPsEmailLoginOrSignupResponseData)) {
            return false;
        }
        B2BOTPsEmailLoginOrSignupResponseData b2BOTPsEmailLoginOrSignupResponseData = (B2BOTPsEmailLoginOrSignupResponseData) obj;
        return this.statusCode == b2BOTPsEmailLoginOrSignupResponseData.statusCode && rg6.d(this.requestId, b2BOTPsEmailLoginOrSignupResponseData.requestId);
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
        return "B2BOTPsEmailLoginOrSignupResponseData(statusCode=" + this.statusCode + ", requestId=" + this.requestId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BOTPsEmailLoginOrSignupResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BOTPsEmailLoginOrSignupResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BOTPsEmailLoginOrSignupResponseData(parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BOTPsEmailLoginOrSignupResponseData[] newArray(int i) {
            return new B2BOTPsEmailLoginOrSignupResponseData[i];
        }
    }
}
