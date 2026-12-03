package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SCIMConnectionWithNextBearerToken implements BaseSCIMConnection, Parcelable {
    private final String baseUrl;
    private final Date bearerTokenExpiresAt;
    private final String bearerTokenLastFour;
    private final String connectionId;
    private final String displayName;
    private final String identityProvider;
    private final String nextBearerToken;
    private final Date nextBearerTokenExpiresAt;
    private final String organizationId;
    private final List<SCIMGroupImplicitRoleAssignment> scimGroupImplicitRoleAssignments;
    private final String status;
    public static final Parcelable.Creator<SCIMConnectionWithNextBearerToken> CREATOR = new Creator();
    public static final int $stable = 8;

    public SCIMConnectionWithNextBearerToken(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "display_name") String str4, @zm6(name = "identity_provider") String str5, @zm6(name = "base_url") String str6, @zm6(name = "scim_group_implicit_role_assignments") List<SCIMGroupImplicitRoleAssignment> list, @zm6(name = "next_bearer_token") String str7, @zm6(name = "next_bearer_token_expires_at") Date date, @zm6(name = "bearer_token_last_four") String str8, @zm6(name = "bearer_token_expires_at") Date date2) {
        ih1.t(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        this.organizationId = str;
        this.connectionId = str2;
        this.status = str3;
        this.displayName = str4;
        this.identityProvider = str5;
        this.baseUrl = str6;
        this.scimGroupImplicitRoleAssignments = list;
        this.nextBearerToken = str7;
        this.nextBearerTokenExpiresAt = date;
        this.bearerTokenLastFour = str8;
        this.bearerTokenExpiresAt = date2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SCIMConnectionWithNextBearerToken copy$default(SCIMConnectionWithNextBearerToken sCIMConnectionWithNextBearerToken, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, Date date, String str8, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sCIMConnectionWithNextBearerToken.organizationId;
        }
        if ((i & 2) != 0) {
            str2 = sCIMConnectionWithNextBearerToken.connectionId;
        }
        if ((i & 4) != 0) {
            str3 = sCIMConnectionWithNextBearerToken.status;
        }
        if ((i & 8) != 0) {
            str4 = sCIMConnectionWithNextBearerToken.displayName;
        }
        if ((i & 16) != 0) {
            str5 = sCIMConnectionWithNextBearerToken.identityProvider;
        }
        if ((i & 32) != 0) {
            str6 = sCIMConnectionWithNextBearerToken.baseUrl;
        }
        if ((i & 64) != 0) {
            list = sCIMConnectionWithNextBearerToken.scimGroupImplicitRoleAssignments;
        }
        if ((i & 128) != 0) {
            str7 = sCIMConnectionWithNextBearerToken.nextBearerToken;
        }
        if ((i & 256) != 0) {
            date = sCIMConnectionWithNextBearerToken.nextBearerTokenExpiresAt;
        }
        if ((i & 512) != 0) {
            str8 = sCIMConnectionWithNextBearerToken.bearerTokenLastFour;
        }
        if ((i & 1024) != 0) {
            date2 = sCIMConnectionWithNextBearerToken.bearerTokenExpiresAt;
        }
        String str9 = str8;
        Date date3 = date2;
        String str10 = str7;
        Date date4 = date;
        String str11 = str6;
        List list2 = list;
        String str12 = str5;
        String str13 = str3;
        return sCIMConnectionWithNextBearerToken.copy(str, str2, str13, str4, str12, str11, list2, str10, date4, str9, date3);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final String component10() {
        return this.bearerTokenLastFour;
    }

    public final Date component11() {
        return this.bearerTokenExpiresAt;
    }

    public final String component2() {
        return this.connectionId;
    }

    public final String component3() {
        return this.status;
    }

    public final String component4() {
        return this.displayName;
    }

    public final String component5() {
        return this.identityProvider;
    }

    public final String component6() {
        return this.baseUrl;
    }

    public final List<SCIMGroupImplicitRoleAssignment> component7() {
        return this.scimGroupImplicitRoleAssignments;
    }

    public final String component8() {
        return this.nextBearerToken;
    }

    public final Date component9() {
        return this.nextBearerTokenExpiresAt;
    }

    public final SCIMConnectionWithNextBearerToken copy(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "display_name") String str4, @zm6(name = "identity_provider") String str5, @zm6(name = "base_url") String str6, @zm6(name = "scim_group_implicit_role_assignments") List<SCIMGroupImplicitRoleAssignment> list, @zm6(name = "next_bearer_token") String str7, @zm6(name = "next_bearer_token_expires_at") Date date, @zm6(name = "bearer_token_last_four") String str8, @zm6(name = "bearer_token_expires_at") Date date2) {
        ih1.t(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        return new SCIMConnectionWithNextBearerToken(str, str2, str3, str4, str5, str6, list, str7, date, str8, date2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SCIMConnectionWithNextBearerToken)) {
            return false;
        }
        SCIMConnectionWithNextBearerToken sCIMConnectionWithNextBearerToken = (SCIMConnectionWithNextBearerToken) obj;
        return rg6.d(this.organizationId, sCIMConnectionWithNextBearerToken.organizationId) && rg6.d(this.connectionId, sCIMConnectionWithNextBearerToken.connectionId) && rg6.d(this.status, sCIMConnectionWithNextBearerToken.status) && rg6.d(this.displayName, sCIMConnectionWithNextBearerToken.displayName) && rg6.d(this.identityProvider, sCIMConnectionWithNextBearerToken.identityProvider) && rg6.d(this.baseUrl, sCIMConnectionWithNextBearerToken.baseUrl) && rg6.d(this.scimGroupImplicitRoleAssignments, sCIMConnectionWithNextBearerToken.scimGroupImplicitRoleAssignments) && rg6.d(this.nextBearerToken, sCIMConnectionWithNextBearerToken.nextBearerToken) && rg6.d(this.nextBearerTokenExpiresAt, sCIMConnectionWithNextBearerToken.nextBearerTokenExpiresAt) && rg6.d(this.bearerTokenLastFour, sCIMConnectionWithNextBearerToken.bearerTokenLastFour) && rg6.d(this.bearerTokenExpiresAt, sCIMConnectionWithNextBearerToken.bearerTokenExpiresAt);
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public String getBaseUrl() {
        return this.baseUrl;
    }

    public final Date getBearerTokenExpiresAt() {
        return this.bearerTokenExpiresAt;
    }

    public final String getBearerTokenLastFour() {
        return this.bearerTokenLastFour;
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public String getConnectionId() {
        return this.connectionId;
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public String getIdentityProvider() {
        return this.identityProvider;
    }

    public final String getNextBearerToken() {
        return this.nextBearerToken;
    }

    public final Date getNextBearerTokenExpiresAt() {
        return this.nextBearerTokenExpiresAt;
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public String getOrganizationId() {
        return this.organizationId;
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public List<SCIMGroupImplicitRoleAssignment> getScimGroupImplicitRoleAssignments() {
        return this.scimGroupImplicitRoleAssignments;
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iB = ch0.b(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.connectionId), 31, this.status), 31, this.displayName), 31, this.identityProvider), 31, this.baseUrl), 31, this.scimGroupImplicitRoleAssignments);
        String str = this.nextBearerToken;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.nextBearerTokenExpiresAt;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        String str2 = this.bearerTokenLastFour;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Date date2 = this.bearerTokenExpiresAt;
        return iHashCode3 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.connectionId;
        String str3 = this.status;
        String str4 = this.displayName;
        String str5 = this.identityProvider;
        String str6 = this.baseUrl;
        List<SCIMGroupImplicitRoleAssignment> list = this.scimGroupImplicitRoleAssignments;
        String str7 = this.nextBearerToken;
        Date date = this.nextBearerTokenExpiresAt;
        String str8 = this.bearerTokenLastFour;
        Date date2 = this.bearerTokenExpiresAt;
        StringBuilder sbO = ch0.o("SCIMConnectionWithNextBearerToken(organizationId=", str, ", connectionId=", str2, ", status=");
        qq6.o(sbO, str3, ", displayName=", str4, ", identityProvider=");
        qq6.o(sbO, str5, ", baseUrl=", str6, ", scimGroupImplicitRoleAssignments=");
        sbO.append(list);
        sbO.append(", nextBearerToken=");
        sbO.append(str7);
        sbO.append(", nextBearerTokenExpiresAt=");
        sbO.append(date);
        sbO.append(", bearerTokenLastFour=");
        sbO.append(str8);
        sbO.append(", bearerTokenExpiresAt=");
        sbO.append(date2);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.connectionId);
        parcel.writeString(this.status);
        parcel.writeString(this.displayName);
        parcel.writeString(this.identityProvider);
        parcel.writeString(this.baseUrl);
        Iterator itQ = ch0.q(this.scimGroupImplicitRoleAssignments, parcel);
        while (itQ.hasNext()) {
            ((SCIMGroupImplicitRoleAssignment) itQ.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.nextBearerToken);
        parcel.writeSerializable(this.nextBearerTokenExpiresAt);
        parcel.writeString(this.bearerTokenLastFour);
        parcel.writeSerializable(this.bearerTokenExpiresAt);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SCIMConnectionWithNextBearerToken> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMConnectionWithNextBearerToken createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(SCIMGroupImplicitRoleAssignment.CREATOR, parcel, arrayList, iG, 1);
            }
            return new SCIMConnectionWithNextBearerToken(string, string2, string3, string4, string5, string6, arrayList, parcel.readString(), (Date) parcel.readSerializable(), parcel.readString(), (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMConnectionWithNextBearerToken[] newArray(int i) {
            return new SCIMConnectionWithNextBearerToken[i];
        }
    }
}
