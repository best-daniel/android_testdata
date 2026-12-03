package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSOOIDCCreateConnectionResponseData implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<B2BSSOOIDCCreateConnectionResponseData> CREATOR = new Creator();
    private final OIDCConnection connection;

    public B2BSSOOIDCCreateConnectionResponseData(OIDCConnection oIDCConnection) {
        oIDCConnection.getClass();
        this.connection = oIDCConnection;
    }

    public static /* synthetic */ B2BSSOOIDCCreateConnectionResponseData copy$default(B2BSSOOIDCCreateConnectionResponseData b2BSSOOIDCCreateConnectionResponseData, OIDCConnection oIDCConnection, int i, Object obj) {
        if ((i & 1) != 0) {
            oIDCConnection = b2BSSOOIDCCreateConnectionResponseData.connection;
        }
        return b2BSSOOIDCCreateConnectionResponseData.copy(oIDCConnection);
    }

    public final OIDCConnection component1() {
        return this.connection;
    }

    public final B2BSSOOIDCCreateConnectionResponseData copy(OIDCConnection oIDCConnection) {
        oIDCConnection.getClass();
        return new B2BSSOOIDCCreateConnectionResponseData(oIDCConnection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSSOOIDCCreateConnectionResponseData) && rg6.d(this.connection, ((B2BSSOOIDCCreateConnectionResponseData) obj).connection);
    }

    public final OIDCConnection getConnection() {
        return this.connection;
    }

    public int hashCode() {
        return this.connection.hashCode();
    }

    public String toString() {
        return "B2BSSOOIDCCreateConnectionResponseData(connection=" + this.connection + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.connection.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSOOIDCCreateConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOOIDCCreateConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSSOOIDCCreateConnectionResponseData(OIDCConnection.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOOIDCCreateConnectionResponseData[] newArray(int i) {
            return new B2BSSOOIDCCreateConnectionResponseData[i];
        }
    }
}
