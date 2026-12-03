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
public final class B2BSCIMGetConnectionResponseData implements IBasicData, Parcelable {
    private final SCIMConnection connection;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<B2BSCIMGetConnectionResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSCIMGetConnectionResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SCIMConnection sCIMConnection) {
        str.getClass();
        sCIMConnection.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.connection = sCIMConnection;
    }

    public static /* synthetic */ B2BSCIMGetConnectionResponseData copy$default(B2BSCIMGetConnectionResponseData b2BSCIMGetConnectionResponseData, int i, String str, SCIMConnection sCIMConnection, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = b2BSCIMGetConnectionResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = b2BSCIMGetConnectionResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            sCIMConnection = b2BSCIMGetConnectionResponseData.connection;
        }
        return b2BSCIMGetConnectionResponseData.copy(i, str, sCIMConnection);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final SCIMConnection component3() {
        return this.connection;
    }

    public final B2BSCIMGetConnectionResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, SCIMConnection sCIMConnection) {
        str.getClass();
        sCIMConnection.getClass();
        return new B2BSCIMGetConnectionResponseData(i, str, sCIMConnection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSCIMGetConnectionResponseData)) {
            return false;
        }
        B2BSCIMGetConnectionResponseData b2BSCIMGetConnectionResponseData = (B2BSCIMGetConnectionResponseData) obj;
        return this.statusCode == b2BSCIMGetConnectionResponseData.statusCode && rg6.d(this.requestId, b2BSCIMGetConnectionResponseData.requestId) && rg6.d(this.connection, b2BSCIMGetConnectionResponseData.connection);
    }

    public final SCIMConnection getConnection() {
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
        SCIMConnection sCIMConnection = this.connection;
        StringBuilder sbQ = hh3.q(i, "B2BSCIMGetConnectionResponseData(statusCode=", ", requestId=", str, ", connection=");
        sbQ.append(sCIMConnection);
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
    public static final class Creator implements Parcelable.Creator<B2BSCIMGetConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMGetConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSCIMGetConnectionResponseData(parcel.readInt(), parcel.readString(), SCIMConnection.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMGetConnectionResponseData[] newArray(int i) {
            return new B2BSCIMGetConnectionResponseData[i];
        }
    }
}
