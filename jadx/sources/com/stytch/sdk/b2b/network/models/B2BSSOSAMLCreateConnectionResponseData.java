package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSOSAMLCreateConnectionResponseData implements Parcelable {
    private final SAMLConnection connection;
    public static final Parcelable.Creator<B2BSSOSAMLCreateConnectionResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSSOSAMLCreateConnectionResponseData(SAMLConnection sAMLConnection) {
        sAMLConnection.getClass();
        this.connection = sAMLConnection;
    }

    public static /* synthetic */ B2BSSOSAMLCreateConnectionResponseData copy$default(B2BSSOSAMLCreateConnectionResponseData b2BSSOSAMLCreateConnectionResponseData, SAMLConnection sAMLConnection, int i, Object obj) {
        if ((i & 1) != 0) {
            sAMLConnection = b2BSSOSAMLCreateConnectionResponseData.connection;
        }
        return b2BSSOSAMLCreateConnectionResponseData.copy(sAMLConnection);
    }

    public final SAMLConnection component1() {
        return this.connection;
    }

    public final B2BSSOSAMLCreateConnectionResponseData copy(SAMLConnection sAMLConnection) {
        sAMLConnection.getClass();
        return new B2BSSOSAMLCreateConnectionResponseData(sAMLConnection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSSOSAMLCreateConnectionResponseData) && rg6.d(this.connection, ((B2BSSOSAMLCreateConnectionResponseData) obj).connection);
    }

    public final SAMLConnection getConnection() {
        return this.connection;
    }

    public int hashCode() {
        return this.connection.hashCode();
    }

    public String toString() {
        return "B2BSSOSAMLCreateConnectionResponseData(connection=" + this.connection + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.connection.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSOSAMLCreateConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOSAMLCreateConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSSOSAMLCreateConnectionResponseData(SAMLConnection.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOSAMLCreateConnectionResponseData[] newArray(int i) {
            return new B2BSSOSAMLCreateConnectionResponseData[i];
        }
    }
}
