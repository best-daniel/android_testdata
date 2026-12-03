package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BPasswordDiscoveryResetByEmailResponseData implements Parcelable {
    private final List<DiscoveredOrganization> discoveredOrganizations;
    private final String emailAddress;
    private final String intermediateSessionToken;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<B2BPasswordDiscoveryResetByEmailResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BPasswordDiscoveryResetByEmailResponseData(@zm6(name = "email_address") String str, @zm6(name = "discovered_organizations") List<DiscoveredOrganization> list, @zm6(name = "status_code") int i, @zm6(name = "request_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
        str.getClass();
        list.getClass();
        str2.getClass();
        str3.getClass();
        this.emailAddress = str;
        this.discoveredOrganizations = list;
        this.statusCode = i;
        this.requestId = str2;
        this.intermediateSessionToken = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BPasswordDiscoveryResetByEmailResponseData copy$default(B2BPasswordDiscoveryResetByEmailResponseData b2BPasswordDiscoveryResetByEmailResponseData, String str, List list, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = b2BPasswordDiscoveryResetByEmailResponseData.emailAddress;
        }
        if ((i2 & 2) != 0) {
            list = b2BPasswordDiscoveryResetByEmailResponseData.discoveredOrganizations;
        }
        if ((i2 & 4) != 0) {
            i = b2BPasswordDiscoveryResetByEmailResponseData.statusCode;
        }
        if ((i2 & 8) != 0) {
            str2 = b2BPasswordDiscoveryResetByEmailResponseData.requestId;
        }
        if ((i2 & 16) != 0) {
            str3 = b2BPasswordDiscoveryResetByEmailResponseData.intermediateSessionToken;
        }
        String str4 = str3;
        int i3 = i;
        return b2BPasswordDiscoveryResetByEmailResponseData.copy(str, list, i3, str2, str4);
    }

    public final String component1() {
        return this.emailAddress;
    }

    public final List<DiscoveredOrganization> component2() {
        return this.discoveredOrganizations;
    }

    public final int component3() {
        return this.statusCode;
    }

    public final String component4() {
        return this.requestId;
    }

    public final String component5() {
        return this.intermediateSessionToken;
    }

    public final B2BPasswordDiscoveryResetByEmailResponseData copy(@zm6(name = "email_address") String str, @zm6(name = "discovered_organizations") List<DiscoveredOrganization> list, @zm6(name = "status_code") int i, @zm6(name = "request_id") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
        str.getClass();
        list.getClass();
        str2.getClass();
        str3.getClass();
        return new B2BPasswordDiscoveryResetByEmailResponseData(str, list, i, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BPasswordDiscoveryResetByEmailResponseData)) {
            return false;
        }
        B2BPasswordDiscoveryResetByEmailResponseData b2BPasswordDiscoveryResetByEmailResponseData = (B2BPasswordDiscoveryResetByEmailResponseData) obj;
        return rg6.d(this.emailAddress, b2BPasswordDiscoveryResetByEmailResponseData.emailAddress) && rg6.d(this.discoveredOrganizations, b2BPasswordDiscoveryResetByEmailResponseData.discoveredOrganizations) && this.statusCode == b2BPasswordDiscoveryResetByEmailResponseData.statusCode && rg6.d(this.requestId, b2BPasswordDiscoveryResetByEmailResponseData.requestId) && rg6.d(this.intermediateSessionToken, b2BPasswordDiscoveryResetByEmailResponseData.intermediateSessionToken);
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

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.intermediateSessionToken.hashCode() + ksb.h(px3.c(this.statusCode, ch0.b(this.emailAddress.hashCode() * 31, 31, this.discoveredOrganizations), 31), 31, this.requestId);
    }

    public String toString() {
        String str = this.emailAddress;
        List<DiscoveredOrganization> list = this.discoveredOrganizations;
        int i = this.statusCode;
        String str2 = this.requestId;
        String str3 = this.intermediateSessionToken;
        StringBuilder sb = new StringBuilder("B2BPasswordDiscoveryResetByEmailResponseData(emailAddress=");
        sb.append(str);
        sb.append(", discoveredOrganizations=");
        sb.append(list);
        sb.append(", statusCode=");
        sb.append(i);
        sb.append(", requestId=");
        sb.append(str2);
        sb.append(", intermediateSessionToken=");
        return ch0.l(sb, str3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.emailAddress);
        Iterator itQ = ch0.q(this.discoveredOrganizations, parcel);
        while (itQ.hasNext()) {
            ((DiscoveredOrganization) itQ.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.intermediateSessionToken);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BPasswordDiscoveryResetByEmailResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BPasswordDiscoveryResetByEmailResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(DiscoveredOrganization.CREATOR, parcel, arrayList, iG, 1);
            }
            return new B2BPasswordDiscoveryResetByEmailResponseData(string, arrayList, parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BPasswordDiscoveryResetByEmailResponseData[] newArray(int i) {
            return new B2BPasswordDiscoveryResetByEmailResponseData[i];
        }
    }
}
