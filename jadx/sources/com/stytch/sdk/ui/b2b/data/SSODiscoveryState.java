package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.b2b.network.models.SSOActiveConnection;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSODiscoveryState implements Parcelable {
    private final List<SSOActiveConnection> connections;
    public static final Parcelable.Creator<SSODiscoveryState> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ SSODiscoveryState(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SSODiscoveryState copy$default(SSODiscoveryState sSODiscoveryState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sSODiscoveryState.connections;
        }
        return sSODiscoveryState.copy(list);
    }

    public final List<SSOActiveConnection> component1() {
        return this.connections;
    }

    public final SSODiscoveryState copy(List<SSOActiveConnection> list) {
        list.getClass();
        return new SSODiscoveryState(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SSODiscoveryState) && rg6.d(this.connections, ((SSODiscoveryState) obj).connections);
    }

    public final List<SSOActiveConnection> getConnections() {
        return this.connections;
    }

    public int hashCode() {
        return this.connections.hashCode();
    }

    public String toString() {
        return ih1.i("SSODiscoveryState(connections=", ")", this.connections);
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
    public static final class Creator implements Parcelable.Creator<SSODiscoveryState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSODiscoveryState createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(SSOActiveConnection.CREATOR, parcel, arrayList, iG, 1);
            }
            return new SSODiscoveryState(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSODiscoveryState[] newArray(int i) {
            return new SSODiscoveryState[i];
        }
    }

    public SSODiscoveryState(List<SSOActiveConnection> list) {
        list.getClass();
        this.connections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SSODiscoveryState() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
