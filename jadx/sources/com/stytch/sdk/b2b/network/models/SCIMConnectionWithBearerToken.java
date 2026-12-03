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
public final class SCIMConnectionWithBearerToken implements BaseSCIMConnection, Parcelable {
    private final String baseUrl;
    private final String bearerToken;
    private final Date bearerTokenExpiresAt;
    private final String connectionId;
    private final String displayName;
    private final String identityProvider;
    private final String organizationId;
    private final List<SCIMGroupImplicitRoleAssignment> scimGroupImplicitRoleAssignments;
    private final String status;
    public static final Parcelable.Creator<SCIMConnectionWithBearerToken> CREATOR = new Creator();
    public static final int $stable = 8;

    public SCIMConnectionWithBearerToken(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "display_name") String str4, @zm6(name = "identity_provider") String str5, @zm6(name = "base_url") String str6, @zm6(name = "scim_group_implicit_role_assignments") List<SCIMGroupImplicitRoleAssignment> list, @zm6(name = "bearer_token") String str7, @zm6(name = "bearer_token_expires_at") Date date) {
        ih1.t(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        str7.getClass();
        date.getClass();
        this.organizationId = str;
        this.connectionId = str2;
        this.status = str3;
        this.displayName = str4;
        this.identityProvider = str5;
        this.baseUrl = str6;
        this.scimGroupImplicitRoleAssignments = list;
        this.bearerToken = str7;
        this.bearerTokenExpiresAt = date;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SCIMConnectionWithBearerToken copy$default(SCIMConnectionWithBearerToken sCIMConnectionWithBearerToken, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sCIMConnectionWithBearerToken.organizationId;
        }
        if ((i & 2) != 0) {
            str2 = sCIMConnectionWithBearerToken.connectionId;
        }
        if ((i & 4) != 0) {
            str3 = sCIMConnectionWithBearerToken.status;
        }
        if ((i & 8) != 0) {
            str4 = sCIMConnectionWithBearerToken.displayName;
        }
        if ((i & 16) != 0) {
            str5 = sCIMConnectionWithBearerToken.identityProvider;
        }
        if ((i & 32) != 0) {
            str6 = sCIMConnectionWithBearerToken.baseUrl;
        }
        if ((i & 64) != 0) {
            list = sCIMConnectionWithBearerToken.scimGroupImplicitRoleAssignments;
        }
        if ((i & 128) != 0) {
            str7 = sCIMConnectionWithBearerToken.bearerToken;
        }
        if ((i & 256) != 0) {
            date = sCIMConnectionWithBearerToken.bearerTokenExpiresAt;
        }
        String str8 = str7;
        Date date2 = date;
        String str9 = str6;
        List list2 = list;
        String str10 = str5;
        String str11 = str3;
        return sCIMConnectionWithBearerToken.copy(str, str2, str11, str4, str10, str9, list2, str8, date2);
    }

    public final String component1() {
        return this.organizationId;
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
        return this.bearerToken;
    }

    public final Date component9() {
        return this.bearerTokenExpiresAt;
    }

    public final SCIMConnectionWithBearerToken copy(@zm6(name = "organization_id") String str, @zm6(name = "connection_id") String str2, String str3, @zm6(name = "display_name") String str4, @zm6(name = "identity_provider") String str5, @zm6(name = "base_url") String str6, @zm6(name = "scim_group_implicit_role_assignments") List<SCIMGroupImplicitRoleAssignment> list, @zm6(name = "bearer_token") String str7, @zm6(name = "bearer_token_expires_at") Date date) {
        ih1.t(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        str7.getClass();
        date.getClass();
        return new SCIMConnectionWithBearerToken(str, str2, str3, str4, str5, str6, list, str7, date);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SCIMConnectionWithBearerToken)) {
            return false;
        }
        SCIMConnectionWithBearerToken sCIMConnectionWithBearerToken = (SCIMConnectionWithBearerToken) obj;
        return rg6.d(this.organizationId, sCIMConnectionWithBearerToken.organizationId) && rg6.d(this.connectionId, sCIMConnectionWithBearerToken.connectionId) && rg6.d(this.status, sCIMConnectionWithBearerToken.status) && rg6.d(this.displayName, sCIMConnectionWithBearerToken.displayName) && rg6.d(this.identityProvider, sCIMConnectionWithBearerToken.identityProvider) && rg6.d(this.baseUrl, sCIMConnectionWithBearerToken.baseUrl) && rg6.d(this.scimGroupImplicitRoleAssignments, sCIMConnectionWithBearerToken.scimGroupImplicitRoleAssignments) && rg6.d(this.bearerToken, sCIMConnectionWithBearerToken.bearerToken) && rg6.d(this.bearerTokenExpiresAt, sCIMConnectionWithBearerToken.bearerTokenExpiresAt);
    }

    @Override // com.stytch.sdk.b2b.network.models.BaseSCIMConnection
    public String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getBearerToken() {
        return this.bearerToken;
    }

    public final Date getBearerTokenExpiresAt() {
        return this.bearerTokenExpiresAt;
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
        return this.bearerTokenExpiresAt.hashCode() + ksb.h(ch0.b(ksb.h(ksb.h(ksb.h(ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.connectionId), 31, this.status), 31, this.displayName), 31, this.identityProvider), 31, this.baseUrl), 31, this.scimGroupImplicitRoleAssignments), 31, this.bearerToken);
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.connectionId;
        String str3 = this.status;
        String str4 = this.displayName;
        String str5 = this.identityProvider;
        String str6 = this.baseUrl;
        List<SCIMGroupImplicitRoleAssignment> list = this.scimGroupImplicitRoleAssignments;
        String str7 = this.bearerToken;
        Date date = this.bearerTokenExpiresAt;
        StringBuilder sbO = ch0.o("SCIMConnectionWithBearerToken(organizationId=", str, ", connectionId=", str2, ", status=");
        qq6.o(sbO, str3, ", displayName=", str4, ", identityProvider=");
        qq6.o(sbO, str5, ", baseUrl=", str6, ", scimGroupImplicitRoleAssignments=");
        sbO.append(list);
        sbO.append(", bearerToken=");
        sbO.append(str7);
        sbO.append(", bearerTokenExpiresAt=");
        sbO.append(date);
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
        parcel.writeString(this.bearerToken);
        parcel.writeSerializable(this.bearerTokenExpiresAt);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SCIMConnectionWithBearerToken> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMConnectionWithBearerToken createFromParcel(Parcel parcel) {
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
            return new SCIMConnectionWithBearerToken(string, string2, string3, string4, string5, string6, arrayList, parcel.readString(), (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SCIMConnectionWithBearerToken[] newArray(int i) {
            return new SCIMConnectionWithBearerToken[i];
        }
    }
}
