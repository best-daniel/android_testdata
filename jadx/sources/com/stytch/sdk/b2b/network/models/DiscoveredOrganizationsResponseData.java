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
public final class DiscoveredOrganizationsResponseData implements Parcelable {
    private final List<DiscoveredOrganization> discoveredOrganizations;
    private final String emailAddress;
    public static final Parcelable.Creator<DiscoveredOrganizationsResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public DiscoveredOrganizationsResponseData(@zm6(name = "email_address") String str, @zm6(name = "discovered_organizations") List<DiscoveredOrganization> list) {
        str.getClass();
        list.getClass();
        this.emailAddress = str;
        this.discoveredOrganizations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoveredOrganizationsResponseData copy$default(DiscoveredOrganizationsResponseData discoveredOrganizationsResponseData, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = discoveredOrganizationsResponseData.emailAddress;
        }
        if ((i & 2) != 0) {
            list = discoveredOrganizationsResponseData.discoveredOrganizations;
        }
        return discoveredOrganizationsResponseData.copy(str, list);
    }

    public final String component1() {
        return this.emailAddress;
    }

    public final List<DiscoveredOrganization> component2() {
        return this.discoveredOrganizations;
    }

    public final DiscoveredOrganizationsResponseData copy(@zm6(name = "email_address") String str, @zm6(name = "discovered_organizations") List<DiscoveredOrganization> list) {
        str.getClass();
        list.getClass();
        return new DiscoveredOrganizationsResponseData(str, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoveredOrganizationsResponseData)) {
            return false;
        }
        DiscoveredOrganizationsResponseData discoveredOrganizationsResponseData = (DiscoveredOrganizationsResponseData) obj;
        return rg6.d(this.emailAddress, discoveredOrganizationsResponseData.emailAddress) && rg6.d(this.discoveredOrganizations, discoveredOrganizationsResponseData.discoveredOrganizations);
    }

    public final List<DiscoveredOrganization> getDiscoveredOrganizations() {
        return this.discoveredOrganizations;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public int hashCode() {
        return this.discoveredOrganizations.hashCode() + (this.emailAddress.hashCode() * 31);
    }

    public String toString() {
        return "DiscoveredOrganizationsResponseData(emailAddress=" + this.emailAddress + ", discoveredOrganizations=" + this.discoveredOrganizations + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.emailAddress);
        Iterator itQ = ch0.q(this.discoveredOrganizations, parcel);
        while (itQ.hasNext()) {
            ((DiscoveredOrganization) itQ.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<DiscoveredOrganizationsResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiscoveredOrganizationsResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(DiscoveredOrganization.CREATOR, parcel, arrayList, iG, 1);
            }
            return new DiscoveredOrganizationsResponseData(string, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiscoveredOrganizationsResponseData[] newArray(int i) {
            return new DiscoveredOrganizationsResponseData[i];
        }
    }
}
