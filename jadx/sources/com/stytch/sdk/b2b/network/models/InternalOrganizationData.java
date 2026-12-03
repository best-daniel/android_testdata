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
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class InternalOrganizationData implements Parcelable {
    private final List<AllowedAuthMethods> allowedAuthMethods;
    private final AuthMethods authMethods;
    private final List<String> emailAllowedDomains;
    private final EmailInvites emailInvites;
    private final EmailJitProvisioning emailJitProvisioning;
    private final String organizationId;
    private final String organizationLogoUrl;
    private final String organizationName;
    private final String organizationSlug;
    private final List<SSOActiveConnection> ssoActiveConnections;
    private final String ssoDefaultConnectionId;
    public static final Parcelable.Creator<InternalOrganizationData> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public InternalOrganizationData(@zm6(name = "organization_id") String str, @zm6(name = "organization_name") String str2, @zm6(name = "organization_logo_url") String str3, @zm6(name = "organization_slug") String str4, @zm6(name = "sso_active_connections") List<SSOActiveConnection> list, @zm6(name = "sso_default_connection_id") String str5, @zm6(name = "email_allowed_domains") List<String> list2, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list3) {
        ih1.x(str, str2, str4);
        this.organizationId = str;
        this.organizationName = str2;
        this.organizationLogoUrl = str3;
        this.organizationSlug = str4;
        this.ssoActiveConnections = list;
        this.ssoDefaultConnectionId = str5;
        this.emailAllowedDomains = list2;
        this.emailJitProvisioning = emailJitProvisioning;
        this.emailInvites = emailInvites;
        this.authMethods = authMethods;
        this.allowedAuthMethods = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InternalOrganizationData copy$default(InternalOrganizationData internalOrganizationData, String str, String str2, String str3, String str4, List list, String str5, List list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalOrganizationData.organizationId;
        }
        if ((i & 2) != 0) {
            str2 = internalOrganizationData.organizationName;
        }
        if ((i & 4) != 0) {
            str3 = internalOrganizationData.organizationLogoUrl;
        }
        if ((i & 8) != 0) {
            str4 = internalOrganizationData.organizationSlug;
        }
        if ((i & 16) != 0) {
            list = internalOrganizationData.ssoActiveConnections;
        }
        if ((i & 32) != 0) {
            str5 = internalOrganizationData.ssoDefaultConnectionId;
        }
        if ((i & 64) != 0) {
            list2 = internalOrganizationData.emailAllowedDomains;
        }
        if ((i & 128) != 0) {
            emailJitProvisioning = internalOrganizationData.emailJitProvisioning;
        }
        if ((i & 256) != 0) {
            emailInvites = internalOrganizationData.emailInvites;
        }
        if ((i & 512) != 0) {
            authMethods = internalOrganizationData.authMethods;
        }
        if ((i & 1024) != 0) {
            list3 = internalOrganizationData.allowedAuthMethods;
        }
        AuthMethods authMethods2 = authMethods;
        List list4 = list3;
        EmailJitProvisioning emailJitProvisioning2 = emailJitProvisioning;
        EmailInvites emailInvites2 = emailInvites;
        String str6 = str5;
        List list5 = list2;
        List list6 = list;
        String str7 = str3;
        return internalOrganizationData.copy(str, str2, str7, str4, list6, str6, list5, emailJitProvisioning2, emailInvites2, authMethods2, list4);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final AuthMethods component10() {
        return this.authMethods;
    }

    public final List<AllowedAuthMethods> component11() {
        return this.allowedAuthMethods;
    }

    public final String component2() {
        return this.organizationName;
    }

    public final String component3() {
        return this.organizationLogoUrl;
    }

    public final String component4() {
        return this.organizationSlug;
    }

    public final List<SSOActiveConnection> component5() {
        return this.ssoActiveConnections;
    }

    public final String component6() {
        return this.ssoDefaultConnectionId;
    }

    public final List<String> component7() {
        return this.emailAllowedDomains;
    }

    public final EmailJitProvisioning component8() {
        return this.emailJitProvisioning;
    }

    public final EmailInvites component9() {
        return this.emailInvites;
    }

    public final InternalOrganizationData copy(@zm6(name = "organization_id") String str, @zm6(name = "organization_name") String str2, @zm6(name = "organization_logo_url") String str3, @zm6(name = "organization_slug") String str4, @zm6(name = "sso_active_connections") List<SSOActiveConnection> list, @zm6(name = "sso_default_connection_id") String str5, @zm6(name = "email_allowed_domains") List<String> list2, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list3) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        return new InternalOrganizationData(str, str2, str3, str4, list, str5, list2, emailJitProvisioning, emailInvites, authMethods, list3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalOrganizationData)) {
            return false;
        }
        InternalOrganizationData internalOrganizationData = (InternalOrganizationData) obj;
        return rg6.d(this.organizationId, internalOrganizationData.organizationId) && rg6.d(this.organizationName, internalOrganizationData.organizationName) && rg6.d(this.organizationLogoUrl, internalOrganizationData.organizationLogoUrl) && rg6.d(this.organizationSlug, internalOrganizationData.organizationSlug) && rg6.d(this.ssoActiveConnections, internalOrganizationData.ssoActiveConnections) && rg6.d(this.ssoDefaultConnectionId, internalOrganizationData.ssoDefaultConnectionId) && rg6.d(this.emailAllowedDomains, internalOrganizationData.emailAllowedDomains) && this.emailJitProvisioning == internalOrganizationData.emailJitProvisioning && this.emailInvites == internalOrganizationData.emailInvites && this.authMethods == internalOrganizationData.authMethods && rg6.d(this.allowedAuthMethods, internalOrganizationData.allowedAuthMethods);
    }

    public final List<AllowedAuthMethods> getAllowedAuthMethods() {
        return this.allowedAuthMethods;
    }

    public final AuthMethods getAuthMethods() {
        return this.authMethods;
    }

    public final List<String> getEmailAllowedDomains() {
        return this.emailAllowedDomains;
    }

    public final EmailInvites getEmailInvites() {
        return this.emailInvites;
    }

    public final EmailJitProvisioning getEmailJitProvisioning() {
        return this.emailJitProvisioning;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final String getOrganizationLogoUrl() {
        return this.organizationLogoUrl;
    }

    public final String getOrganizationName() {
        return this.organizationName;
    }

    public final String getOrganizationSlug() {
        return this.organizationSlug;
    }

    public final List<SSOActiveConnection> getSsoActiveConnections() {
        return this.ssoActiveConnections;
    }

    public final String getSsoDefaultConnectionId() {
        return this.ssoDefaultConnectionId;
    }

    public int hashCode() {
        int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.organizationName);
        String str = this.organizationLogoUrl;
        int iH2 = ksb.h((iH + (str == null ? 0 : str.hashCode())) * 31, 31, this.organizationSlug);
        List<SSOActiveConnection> list = this.ssoActiveConnections;
        int iHashCode = (iH2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.ssoDefaultConnectionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.emailAllowedDomains;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
        int iHashCode4 = (iHashCode3 + (emailJitProvisioning == null ? 0 : emailJitProvisioning.hashCode())) * 31;
        EmailInvites emailInvites = this.emailInvites;
        int iHashCode5 = (iHashCode4 + (emailInvites == null ? 0 : emailInvites.hashCode())) * 31;
        AuthMethods authMethods = this.authMethods;
        int iHashCode6 = (iHashCode5 + (authMethods == null ? 0 : authMethods.hashCode())) * 31;
        List<AllowedAuthMethods> list3 = this.allowedAuthMethods;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.organizationName;
        String str3 = this.organizationLogoUrl;
        String str4 = this.organizationSlug;
        List<SSOActiveConnection> list = this.ssoActiveConnections;
        String str5 = this.ssoDefaultConnectionId;
        List<String> list2 = this.emailAllowedDomains;
        EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
        EmailInvites emailInvites = this.emailInvites;
        AuthMethods authMethods = this.authMethods;
        List<AllowedAuthMethods> list3 = this.allowedAuthMethods;
        StringBuilder sbO = ch0.o("InternalOrganizationData(organizationId=", str, ", organizationName=", str2, ", organizationLogoUrl=");
        qq6.o(sbO, str3, ", organizationSlug=", str4, ", ssoActiveConnections=");
        sbO.append(list);
        sbO.append(", ssoDefaultConnectionId=");
        sbO.append(str5);
        sbO.append(", emailAllowedDomains=");
        sbO.append(list2);
        sbO.append(", emailJitProvisioning=");
        sbO.append(emailJitProvisioning);
        sbO.append(", emailInvites=");
        sbO.append(emailInvites);
        sbO.append(", authMethods=");
        sbO.append(authMethods);
        sbO.append(", allowedAuthMethods=");
        return ih1.k(sbO, list3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.organizationName);
        parcel.writeString(this.organizationLogoUrl);
        parcel.writeString(this.organizationSlug);
        List<SSOActiveConnection> list = this.ssoActiveConnections;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<SSOActiveConnection> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i);
            }
        }
        parcel.writeString(this.ssoDefaultConnectionId);
        parcel.writeStringList(this.emailAllowedDomains);
        EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
        if (emailJitProvisioning == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(emailJitProvisioning.name());
        }
        EmailInvites emailInvites = this.emailInvites;
        if (emailInvites == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(emailInvites.name());
        }
        AuthMethods authMethods = this.authMethods;
        if (authMethods == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(authMethods.name());
        }
        List<AllowedAuthMethods> list2 = this.allowedAuthMethods;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        Iterator<AllowedAuthMethods> it2 = list2.iterator();
        while (it2.hasNext()) {
            parcel.writeString(it2.next().name());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<InternalOrganizationData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InternalOrganizationData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                int iG = 0;
                while (iG != i) {
                    iG = dwd.g(SSOActiveConnection.CREATOR, parcel, arrayList, iG, 1);
                }
            }
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            EmailJitProvisioning emailJitProvisioningValueOf = parcel.readInt() == 0 ? null : EmailJitProvisioning.valueOf(parcel.readString());
            EmailInvites emailInvitesValueOf = parcel.readInt() == 0 ? null : EmailInvites.valueOf(parcel.readString());
            AuthMethods authMethodsValueOf = parcel.readInt() == 0 ? null : AuthMethods.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i2 = parcel.readInt();
                arrayList2 = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList2.add(AllowedAuthMethods.valueOf(parcel.readString()));
                }
            }
            return new InternalOrganizationData(string, string2, string3, string4, arrayList, string5, arrayListCreateStringArrayList, emailJitProvisioningValueOf, emailInvitesValueOf, authMethodsValueOf, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InternalOrganizationData[] newArray(int i) {
            return new InternalOrganizationData[i];
        }
    }
}
