package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.in6;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSSODiscoveryConnectionResponseData implements Parcelable {
    private final List<SSOActiveConnection> connections;
    public static final Parcelable.Creator<B2BSSODiscoveryConnectionResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BSSODiscoveryConnectionResponseData(List<SSOActiveConnection> list) {
        list.getClass();
        this.connections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BSSODiscoveryConnectionResponseData copy$default(B2BSSODiscoveryConnectionResponseData b2BSSODiscoveryConnectionResponseData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = b2BSSODiscoveryConnectionResponseData.connections;
        }
        return b2BSSODiscoveryConnectionResponseData.copy(list);
    }

    public final List<SSOActiveConnection> component1() {
        return this.connections;
    }

    public final B2BSSODiscoveryConnectionResponseData copy(List<SSOActiveConnection> list) {
        list.getClass();
        return new B2BSSODiscoveryConnectionResponseData(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSSODiscoveryConnectionResponseData) && rg6.d(this.connections, ((B2BSSODiscoveryConnectionResponseData) obj).connections);
    }

    public final List<SSOActiveConnection> getConnections() {
        return this.connections;
    }

    public int hashCode() {
        return this.connections.hashCode();
    }

    public String toString() {
        return ih1.i("B2BSSODiscoveryConnectionResponseData(connections=", ")", this.connections);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.connections, parcel);
        while (itQ.hasNext()) {
            ((SSOActiveConnection) itQ.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSSODiscoveryConnectionResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSODiscoveryConnectionResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(SSOActiveConnection.CREATOR, parcel, arrayList, iG, 1);
            }
            return new B2BSSODiscoveryConnectionResponseData(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSSODiscoveryConnectionResponseData[] newArray(int i) {
            return new B2BSSODiscoveryConnectionResponseData[i];
        }
    }
}
