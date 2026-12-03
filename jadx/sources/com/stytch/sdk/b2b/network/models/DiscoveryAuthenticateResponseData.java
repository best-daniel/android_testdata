package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class DiscoveryAuthenticateResponseData implements Parcelable {
    private final List<DiscoveredOrganization> discoveredOrganizations;
    private final String emailAddress;
    private final String intermediateSessionToken;
    public static final Parcelable.Creator<DiscoveryAuthenticateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public DiscoveryAuthenticateResponseData(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str, @zm6(name = "email_address") String str2, @zm6(name = "discovered_organizations") List<DiscoveredOrganization> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.intermediateSessionToken = str;
        this.emailAddress = str2;
        this.discoveredOrganizations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoveryAuthenticateResponseData copy$default(DiscoveryAuthenticateResponseData discoveryAuthenticateResponseData, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = discoveryAuthenticateResponseData.intermediateSessionToken;
        }
        if ((i & 2) != 0) {
            str2 = discoveryAuthenticateResponseData.emailAddress;
        }
        if ((i & 4) != 0) {
            list = discoveryAuthenticateResponseData.discoveredOrganizations;
        }
        return discoveryAuthenticateResponseData.copy(str, str2, list);
    }

    public final String component1() {
        return this.intermediateSessionToken;
    }

    public final String component2() {
        return this.emailAddress;
    }

    public final List<DiscoveredOrganization> component3() {
        return this.discoveredOrganizations;
    }

    public final DiscoveryAuthenticateResponseData copy(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str, @zm6(name = "email_address") String str2, @zm6(name = "discovered_organizations") List<DiscoveredOrganization> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        return new DiscoveryAuthenticateResponseData(str, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoveryAuthenticateResponseData)) {
            return false;
        }
        DiscoveryAuthenticateResponseData discoveryAuthenticateResponseData = (DiscoveryAuthenticateResponseData) obj;
        return rg6.d(this.intermediateSessionToken, discoveryAuthenticateResponseData.intermediateSessionToken) && rg6.d(this.emailAddress, discoveryAuthenticateResponseData.emailAddress) && rg6.d(this.discoveredOrganizations, discoveryAuthenticateResponseData.discoveredOrganizations);
    }

    public final List<DiscoveredOrganization> getDiscoveredOrganizations() {
        return this.discoveredOrganizations;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getIntermediateSessionToken() {
        return this.intermediateSessionToken;
    }

    public int hashCode() {
        return this.discoveredOrganizations.hashCode() + ksb.h(this.intermediateSessionToken.hashCode() * 31, 31, this.emailAddress);
    }

    public String toString() {
        String str = this.intermediateSessionToken;
        String str2 = this.emailAddress;
        return ih1.k(ch0.o("DiscoveryAuthenticateResponseData(intermediateSessionToken=", str, ", emailAddress=", str2, ", discoveredOrganizations="), this.discoveredOrganizations, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.intermediateSessionToken);
        parcel.writeString(this.emailAddress);
        Iterator itQ = ch0.q(this.discoveredOrganizations, parcel);
        while (itQ.hasNext()) {
            ((DiscoveredOrganization) itQ.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<DiscoveryAuthenticateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiscoveryAuthenticateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(DiscoveredOrganization.CREATOR, parcel, arrayList, iG, 1);
            }
            return new DiscoveryAuthenticateResponseData(string, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiscoveryAuthenticateResponseData[] newArray(int i) {
            return new DiscoveryAuthenticateResponseData[i];
        }
    }
}
