package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSOOIDCUpdateConnectionResponseData implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<B2BSSOOIDCUpdateConnectionResponseData> CREATOR = new Creator();
    private final OIDCConnection connection;
    private final String warning;

    public B2BSSOOIDCUpdateConnectionResponseData(OIDCConnection oIDCConnection, String str) {
        oIDCConnection.getClass();
        this.connection = oIDCConnection;
        this.warning = str;
    }

    public static /* synthetic */ B2BSSOOIDCUpdateConnectionResponseData copy$default(B2BSSOOIDCUpdateConnectionResponseData b2BSSOOIDCUpdateConnectionResponseData, OIDCConnection oIDCConnection, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            oIDCConnection = b2BSSOOIDCUpdateConnectionResponseData.connection;
        }
        if ((i & 2) != 0) {
            str = b2BSSOOIDCUpdateConnectionResponseData.warning;
        }
        return b2BSSOOIDCUpdateConnectionResponseData.copy(oIDCConnection, str);
    }

    public final OIDCConnection component1() {
        return this.connection;
    }

    public final String component2() {
        return this.warning;
    }

    public final B2BSSOOIDCUpdateConnectionResponseData copy(OIDCConnection oIDCConnection, String str) {
        oIDCConnection.getClass();
        return new B2BSSOOIDCUpdateConnectionResponseData(oIDCConnection, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSSOOIDCUpdateConnectionResponseData)) {
            return false;
        }
        B2BSSOOIDCUpdateConnectionResponseData b2BSSOOIDCUpdateConnectionResponseData = (B2BSSOOIDCUpdateConnectionResponseData) obj;
        return rg6.d(this.connection, b2BSSOOIDCUpdateConnectionResponseData.connection) && rg6.d(this.warning, b2BSSOOIDCUpdateConnectionResponseData.warning);
    }

    public final OIDCConnection getConnection() {
        return this.connection;
    }

    public final String getWarning() {
        return this.warning;
    }

    public int hashCode() {
        int iHashCode = this.connection.hashCode() * 31;
        String str = this.warning;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "B2BSSOOIDCUpdateConnectionResponseData(connection=" + this.connection + ", warning=" + this.warning + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.connection.writeToParcel(parcel, i);
        parcel.writeString(this.warning);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSOOIDCUpdateConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOOIDCUpdateConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSSOOIDCUpdateConnectionResponseData(OIDCConnection.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOOIDCUpdateConnectionResponseData[] newArray(int i) {
            return new B2BSSOOIDCUpdateConnectionResponseData[i];
        }
    }

    public /* synthetic */ B2BSSOOIDCUpdateConnectionResponseData(OIDCConnection oIDCConnection, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oIDCConnection, (i & 2) != 0 ? null : str);
    }
}
