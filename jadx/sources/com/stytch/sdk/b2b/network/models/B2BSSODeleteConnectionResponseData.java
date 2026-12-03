package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSODeleteConnectionResponseData implements Parcelable {
    private final String connectionId;
    public static final Parcelable.Creator<B2BSSODeleteConnectionResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSSODeleteConnectionResponseData(@zm6(name = "connection_id") String str) {
        str.getClass();
        this.connectionId = str;
    }

    public static /* synthetic */ B2BSSODeleteConnectionResponseData copy$default(B2BSSODeleteConnectionResponseData b2BSSODeleteConnectionResponseData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b2BSSODeleteConnectionResponseData.connectionId;
        }
        return b2BSSODeleteConnectionResponseData.copy(str);
    }

    public final String component1() {
        return this.connectionId;
    }

    public final B2BSSODeleteConnectionResponseData copy(@zm6(name = "connection_id") String str) {
        str.getClass();
        return new B2BSSODeleteConnectionResponseData(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSSODeleteConnectionResponseData) && rg6.d(this.connectionId, ((B2BSSODeleteConnectionResponseData) obj).connectionId);
    }

    public final String getConnectionId() {
        return this.connectionId;
    }

    public int hashCode() {
        return this.connectionId.hashCode();
    }

    public String toString() {
        return oe9.m("B2BSSODeleteConnectionResponseData(connectionId=", this.connectionId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.connectionId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSODeleteConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSODeleteConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSSODeleteConnectionResponseData(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSODeleteConnectionResponseData[] newArray(int i) {
            return new B2BSSODeleteConnectionResponseData[i];
        }
    }
}
