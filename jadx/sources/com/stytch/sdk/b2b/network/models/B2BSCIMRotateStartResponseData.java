package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.IBasicData;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSCIMRotateStartResponseData implements IBasicData, Parcelable {
    private final SCIMConnectionWithNextBearerToken connection;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<B2BSCIMRotateStartResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSCIMRotateStartResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SCIMConnectionWithNextBearerToken sCIMConnectionWithNextBearerToken) {
        str.getClass();
        sCIMConnectionWithNextBearerToken.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.connection = sCIMConnectionWithNextBearerToken;
    }

    public static /* synthetic */ B2BSCIMRotateStartResponseData copy$default(B2BSCIMRotateStartResponseData b2BSCIMRotateStartResponseData, int i, String str, SCIMConnectionWithNextBearerToken sCIMConnectionWithNextBearerToken, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = b2BSCIMRotateStartResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = b2BSCIMRotateStartResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            sCIMConnectionWithNextBearerToken = b2BSCIMRotateStartResponseData.connection;
        }
        return b2BSCIMRotateStartResponseData.copy(i, str, sCIMConnectionWithNextBearerToken);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final SCIMConnectionWithNextBearerToken component3() {
        return this.connection;
    }

    public final B2BSCIMRotateStartResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SCIMConnectionWithNextBearerToken sCIMConnectionWithNextBearerToken) {
        str.getClass();
        sCIMConnectionWithNextBearerToken.getClass();
        return new B2BSCIMRotateStartResponseData(i, str, sCIMConnectionWithNextBearerToken);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSCIMRotateStartResponseData)) {
            return false;
        }
        B2BSCIMRotateStartResponseData b2BSCIMRotateStartResponseData = (B2BSCIMRotateStartResponseData) obj;
        return this.statusCode == b2BSCIMRotateStartResponseData.statusCode && rg6.d(this.requestId, b2BSCIMRotateStartResponseData.requestId) && rg6.d(this.connection, b2BSCIMRotateStartResponseData.connection);
    }

    public final SCIMConnectionWithNextBearerToken getConnection() {
        return this.connection;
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
        return this.connection.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        SCIMConnectionWithNextBearerToken sCIMConnectionWithNextBearerToken = this.connection;
        StringBuilder sbQ = hh3.q(i, "B2BSCIMRotateStartResponseData(statusCode=", ", requestId=", str, ", connection=");
        sbQ.append(sCIMConnectionWithNextBearerToken);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.connection.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSCIMRotateStartResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMRotateStartResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSCIMRotateStartResponseData(parcel.readInt(), parcel.readString(), SCIMConnectionWithNextBearerToken.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMRotateStartResponseData[] newArray(int i) {
            return new B2BSCIMRotateStartResponseData[i];
        }
    }
}
