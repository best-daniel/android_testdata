package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSOGetConnectionsResponseData implements Parcelable {
    private final List<OIDCConnection> oidcConnections;
    private final List<SAMLConnection> samlConnections;
    public static final Parcelable.Creator<B2BSSOGetConnectionsResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSSOGetConnectionsResponseData(@zm6(name = "saml_connections") List<SAMLConnection> list, @zm6(name = "oidc_connections") List<OIDCConnection> list2) {
        list.getClass();
        list2.getClass();
        this.samlConnections = list;
        this.oidcConnections = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BSSOGetConnectionsResponseData copy$default(B2BSSOGetConnectionsResponseData b2BSSOGetConnectionsResponseData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = b2BSSOGetConnectionsResponseData.samlConnections;
        }
        if ((i & 2) != 0) {
            list2 = b2BSSOGetConnectionsResponseData.oidcConnections;
        }
        return b2BSSOGetConnectionsResponseData.copy(list, list2);
    }

    public final List<SAMLConnection> component1() {
        return this.samlConnections;
    }

    public final List<OIDCConnection> component2() {
        return this.oidcConnections;
    }

    public final B2BSSOGetConnectionsResponseData copy(@zm6(name = "saml_connections") List<SAMLConnection> list, @zm6(name = "oidc_connections") List<OIDCConnection> list2) {
        list.getClass();
        list2.getClass();
        return new B2BSSOGetConnectionsResponseData(list, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BSSOGetConnectionsResponseData)) {
            return false;
        }
        B2BSSOGetConnectionsResponseData b2BSSOGetConnectionsResponseData = (B2BSSOGetConnectionsResponseData) obj;
        return rg6.d(this.samlConnections, b2BSSOGetConnectionsResponseData.samlConnections) && rg6.d(this.oidcConnections, b2BSSOGetConnectionsResponseData.oidcConnections);
    }

    public final List<OIDCConnection> getOidcConnections() {
        return this.oidcConnections;
    }

    public final List<SAMLConnection> getSamlConnections() {
        return this.samlConnections;
    }

    public int hashCode() {
        return this.oidcConnections.hashCode() + (this.samlConnections.hashCode() * 31);
    }

    public String toString() {
        return "B2BSSOGetConnectionsResponseData(samlConnections=" + this.samlConnections + ", oidcConnections=" + this.oidcConnections + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.samlConnections, parcel);
        while (itQ.hasNext()) {
            ((SAMLConnection) itQ.next()).writeToParcel(parcel, i);
        }
        Iterator itQ2 = ch0.q(this.oidcConnections, parcel);
        while (itQ2.hasNext()) {
            ((OIDCConnection) itQ2.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSOGetConnectionsResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOGetConnectionsResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            int iG2 = 0;
            while (iG2 != i) {
                iG2 = dwd.g(SAMLConnection.CREATOR, parcel, arrayList, iG2, 1);
            }
            int i2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i2);
            while (iG != i2) {
                iG = dwd.g(OIDCConnection.CREATOR, parcel, arrayList2, iG, 1);
            }
            return new B2BSSOGetConnectionsResponseData(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSOGetConnectionsResponseData[] newArray(int i) {
            return new B2BSSOGetConnectionsResponseData[i];
        }
    }
}
