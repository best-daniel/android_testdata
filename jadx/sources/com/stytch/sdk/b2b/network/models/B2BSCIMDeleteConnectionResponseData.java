package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.IBasicData;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSCIMDeleteConnectionResponseData implements Parcelable, IBasicData {
    private final String connectionId;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<B2BSCIMDeleteConnectionResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSCIMDeleteConnectionResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "connection_id") String str2) {
        str.getClass();
        str2.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.connectionId = str2;
    }

    public static /* synthetic */ B2BSCIMDeleteConnectionResponseData copy$default(B2BSCIMDeleteConnectionResponseData b2BSCIMDeleteConnectionResponseData, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = b2BSCIMDeleteConnectionResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = b2BSCIMDeleteConnectionResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = b2BSCIMDeleteConnectionResponseData.connectionId;
        }
        return b2BSCIMDeleteConnectionResponseData.copy(i, str, str2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.connectionId;
    }

    public final B2BSCIMDeleteConnectionResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "connection_id") String str2) {
        str.getClass();
        str2.getClass();
        return new B2BSCIMDeleteConnectionResponseData(i, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSCIMDeleteConnectionResponseData)) {
            return false;
        }
        B2BSCIMDeleteConnectionResponseData b2BSCIMDeleteConnectionResponseData = (B2BSCIMDeleteConnectionResponseData) obj;
        return this.statusCode == b2BSCIMDeleteConnectionResponseData.statusCode && rg6.d(this.requestId, b2BSCIMDeleteConnectionResponseData.requestId) && rg6.d(this.connectionId, b2BSCIMDeleteConnectionResponseData.connectionId);
    }

    public final String getConnectionId() {
        return this.connectionId;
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
        return this.connectionId.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        return ch0.l(hh3.q(i, "B2BSCIMDeleteConnectionResponseData(statusCode=", ", requestId=", str, ", connectionId="), this.connectionId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.connectionId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSCIMDeleteConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMDeleteConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSCIMDeleteConnectionResponseData(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSCIMDeleteConnectionResponseData[] newArray(int i) {
            return new B2BSCIMDeleteConnectionResponseData[i];
        }
    }
}
