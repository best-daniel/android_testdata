package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.IBasicData;
import defpackage.ch0;
import defpackage.in6;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSCIMCreateConnectionResponseData implements Parcelable, IBasicData {
    private final SCIMConnectionWithBearerToken connection;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<B2BSCIMCreateConnectionResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSCIMCreateConnectionResponseData(SCIMConnectionWithBearerToken sCIMConnectionWithBearerToken, @zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        sCIMConnectionWithBearerToken.getClass();
        str.getClass();
        this.connection = sCIMConnectionWithBearerToken;
        this.statusCode = i;
        this.requestId = str;
    }

    public static /* synthetic */ B2BSCIMCreateConnectionResponseData copy$default(B2BSCIMCreateConnectionResponseData b2BSCIMCreateConnectionResponseData, SCIMConnectionWithBearerToken sCIMConnectionWithBearerToken, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sCIMConnectionWithBearerToken = b2BSCIMCreateConnectionResponseData.connection;
        }
        if ((i2 & 2) != 0) {
            i = b2BSCIMCreateConnectionResponseData.statusCode;
        }
        if ((i2 & 4) != 0) {
            str = b2BSCIMCreateConnectionResponseData.requestId;
        }
        return b2BSCIMCreateConnectionResponseData.copy(sCIMConnectionWithBearerToken, i, str);
    }

    public final SCIMConnectionWithBearerToken component1() {
        return this.connection;
    }

    public final int component2() {
        return this.statusCode;
    }

    public final String component3() {
        return this.requestId;
    }

    public final B2BSCIMCreateConnectionResponseData copy(SCIMConnectionWithBearerToken sCIMConnectionWithBearerToken, @zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        sCIMConnectionWithBearerToken.getClass();
        str.getClass();
        return new B2BSCIMCreateConnectionResponseData(sCIMConnectionWithBearerToken, i, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSCIMCreateConnectionResponseData)) {
            return false;
        }
        B2BSCIMCreateConnectionResponseData b2BSCIMCreateConnectionResponseData = (B2BSCIMCreateConnectionResponseData) obj;
        return rg6.d(this.connection, b2BSCIMCreateConnectionResponseData.connection) && this.statusCode == b2BSCIMCreateConnectionResponseData.statusCode && rg6.d(this.requestId, b2BSCIMCreateConnectionResponseData.requestId);
    }

    public final SCIMConnectionWithBearerToken getConnection() {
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
        return this.requestId.hashCode() + px3.c(this.statusCode, this.connection.hashCode() * 31, 31);
    }

    public String toString() {
        SCIMConnectionWithBearerToken sCIMConnectionWithBearerToken = this.connection;
        int i = this.statusCode;
        String str = this.requestId;
        StringBuilder sb = new StringBuilder("B2BSCIMCreateConnectionResponseData(connection=");
        sb.append(sCIMConnectionWithBearerToken);
        sb.append(", statusCode=");
        sb.append(i);
        sb.append(", requestId=");
        return ch0.l(sb, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.connection.writeToParcel(parcel, i);
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSCIMCreateConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMCreateConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSCIMCreateConnectionResponseData(SCIMConnectionWithBearerToken.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMCreateConnectionResponseData[] newArray(int i) {
            return new B2BSCIMCreateConnectionResponseData[i];
        }
    }
}
