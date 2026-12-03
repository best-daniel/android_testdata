package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class BasicData implements Parcelable, IBasicData {
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<BasicData> CREATOR = new Creator();
    public static final int $stable = 8;

    public BasicData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        str.getClass();
        this.statusCode = i;
        this.requestId = str;
    }

    public static /* synthetic */ BasicData copy$default(BasicData basicData, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = basicData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = basicData.requestId;
        }
        return basicData.copy(i, str);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final BasicData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str) {
        str.getClass();
        return new BasicData(i, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicData)) {
            return false;
        }
        BasicData basicData = (BasicData) obj;
        return this.statusCode == basicData.statusCode && rg6.d(this.requestId, basicData.requestId);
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
        return "BasicData(statusCode=" + this.statusCode + ", requestId=" + this.requestId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<BasicData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BasicData(parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicData[] newArray(int i) {
            return new BasicData[i];
        }
    }
}
