package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSOSAMLUpdateConnectionByURLResponseData implements Parcelable {
    private final SAMLConnection connection;
    public static final Parcelable.Creator<B2BSSOSAMLUpdateConnectionByURLResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSSOSAMLUpdateConnectionByURLResponseData(SAMLConnection sAMLConnection) {
        sAMLConnection.getClass();
        this.connection = sAMLConnection;
    }

    public static /* synthetic */ B2BSSOSAMLUpdateConnectionByURLResponseData copy$default(B2BSSOSAMLUpdateConnectionByURLResponseData b2BSSOSAMLUpdateConnectionByURLResponseData, SAMLConnection sAMLConnection, int i, Object obj) {
        if ((i & 1) != 0) {
            sAMLConnection = b2BSSOSAMLUpdateConnectionByURLResponseData.connection;
        }
        return b2BSSOSAMLUpdateConnectionByURLResponseData.copy(sAMLConnection);
    }

    public final SAMLConnection component1() {
        return this.connection;
    }

    public final B2BSSOSAMLUpdateConnectionByURLResponseData copy(SAMLConnection sAMLConnection) {
        sAMLConnection.getClass();
        return new B2BSSOSAMLUpdateConnectionByURLResponseData(sAMLConnection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSSOSAMLUpdateConnectionByURLResponseData) && rg6.d(this.connection, ((B2BSSOSAMLUpdateConnectionByURLResponseData) obj).connection);
    }

    public final SAMLConnection getConnection() {
        return this.connection;
    }

    public int hashCode() {
        return this.connection.hashCode();
    }

    public String toString() {
        return "B2BSSOSAMLUpdateConnectionByURLResponseData(connection=" + this.connection + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.connection.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSOSAMLUpdateConnectionByURLResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOSAMLUpdateConnectionByURLResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSSOSAMLUpdateConnectionByURLResponseData(SAMLConnection.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOSAMLUpdateConnectionByURLResponseData[] newArray(int i) {
            return new B2BSSOSAMLUpdateConnectionByURLResponseData[i];
        }
    }
}
