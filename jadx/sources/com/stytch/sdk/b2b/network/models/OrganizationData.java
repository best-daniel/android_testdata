package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class OrganizationData implements Parcelable {
    private final List<AllowedAuthMethods> allowedAuthMethods;
    private final List<MfaMethod> allowedMfaMethods;
    private final Map<String, List<String>> allowedOauthTenants;
    private final AuthMethods authMethods;
    private final List<String> emailAllowedDomains;
    private final EmailInvites emailInvites;
    private final EmailJitProvisioning emailJitProvisioning;
    private final MfaMethods mfaMethods;
    private final MfaPolicy mfaPolicy;
    private final OAuthTenantJitProvisioning oauthTenantJitProvisioning;
    private final String organizationId;
    private final String organizationLogoUrl;
    private final String organizationName;
    private final String organizationSlug;
    private final List<RBACEmailImplicitRoleAssignment> rbacEmailImplicitRoleAssignment;
    private final List<SSOActiveConnection> ssoActiveConnections;
    private final String ssoDefaultConnectionId;
    private final SsoJitProvisioning ssoJitProvisioning;
    private final List<String> ssoJitProvisioningAllowedConnections;
    private final Map<String, Object> trustedMetadata;
    public static final Parcelable.Creator<OrganizationData> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public OrganizationData(@zm6(name = "organization_id") String str, @zm6(name = "organization_name") String str2, @zm6(name = "organization_slug") String str3, @zm6(name = "organization_logo_url") String str4, @zm6(name = "trusted_metadata") Map<String, ? extends Object> map, @zm6(name = "sso_default_connection_id") String str5, @zm6(name = "sso_jit_provisioning") SsoJitProvisioning ssoJitProvisioning, @zm6(name = "sso_jit_provisioning_allowed_connections") List<String> list, @zm6(name = "sso_active_connections") List<SSOActiveConnection> list2, @zm6(name = "email_allowed_domains") List<String> list3, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "oauth_tenant_jit_provisioning") OAuthTenantJitProvisioning oAuthTenantJitProvisioning, @zm6(name = "allowed_oauth_tenants") Map<String, ? extends List<String>> map2, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list4, @zm6(name = "mfa_methods") MfaMethods mfaMethods, @zm6(name = "allowed_mfa_methods") List<? extends MfaMethod> list5, @zm6(name = "mfa_policy") MfaPolicy mfaPolicy, @zm6(name = "rbac_email_implicit_role_assignments") List<RBACEmailImplicitRoleAssignment> list6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        map.getClass();
        this.organizationId = str;
        this.organizationName = str2;
        this.organizationSlug = str3;
        this.organizationLogoUrl = str4;
        this.trustedMetadata = map;
        this.ssoDefaultConnectionId = str5;
        this.ssoJitProvisioning = ssoJitProvisioning;
        this.ssoJitProvisioningAllowedConnections = list;
        this.ssoActiveConnections = list2;
        this.emailAllowedDomains = list3;
        this.emailJitProvisioning = emailJitProvisioning;
        this.emailInvites = emailInvites;
        this.oauthTenantJitProvisioning = oAuthTenantJitProvisioning;
        this.allowedOauthTenants = map2;
        this.authMethods = authMethods;
        this.allowedAuthMethods = list4;
        this.mfaMethods = mfaMethods;
        this.allowedMfaMethods = list5;
        this.mfaPolicy = mfaPolicy;
        this.rbacEmailImplicitRoleAssignment = list6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrganizationData copy$default(OrganizationData organizationData, String str, String str2, String str3, String str4, Map map, String str5, SsoJitProvisioning ssoJitProvisioning, List list, List list2, List list3, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, OAuthTenantJitProvisioning oAuthTenantJitProvisioning, Map map2, AuthMethods authMethods, List list4, MfaMethods mfaMethods, List list5, MfaPolicy mfaPolicy, List list6, int i, Object obj) {
        List list7;
        MfaPolicy mfaPolicy2;
        String str6 = (i & 1) != 0 ? organizationData.organizationId : str;
        String str7 = (i & 2) != 0 ? organizationData.organizationName : str2;
        String str8 = (i & 4) != 0 ? organizationData.organizationSlug : str3;
        String str9 = (i & 8) != 0 ? organizationData.organizationLogoUrl : str4;
        Map map3 = (i & 16) != 0 ? organizationData.trustedMetadata : map;
        String str10 = (i & 32) != 0 ? organizationData.ssoDefaultConnectionId : str5;
        SsoJitProvisioning ssoJitProvisioning2 = (i & 64) != 0 ? organizationData.ssoJitProvisioning : ssoJitProvisioning;
        List list8 = (i & 128) != 0 ? organizationData.ssoJitProvisioningAllowedConnections : list;
        List list9 = (i & 256) != 0 ? organizationData.ssoActiveConnections : list2;
        List list10 = (i & 512) != 0 ? organizationData.emailAllowedDomains : list3;
        EmailJitProvisioning emailJitProvisioning2 = (i & 1024) != 0 ? organizationData.emailJitProvisioning : emailJitProvisioning;
        EmailInvites emailInvites2 = (i & 2048) != 0 ? organizationData.emailInvites : emailInvites;
        OAuthTenantJitProvisioning oAuthTenantJitProvisioning2 = (i & 4096) != 0 ? organizationData.oauthTenantJitProvisioning : oAuthTenantJitProvisioning;
        Map map4 = (i & 8192) != 0 ? organizationData.allowedOauthTenants : map2;
        String str11 = str6;
        AuthMethods authMethods2 = (i & 16384) != 0 ? organizationData.authMethods : authMethods;
        List list11 = (i & 32768) != 0 ? organizationData.allowedAuthMethods : list4;
        MfaMethods mfaMethods2 = (i & 65536) != 0 ? organizationData.mfaMethods : mfaMethods;
        List list12 = (i & 131072) != 0 ? organizationData.allowedMfaMethods : list5;
        MfaPolicy mfaPolicy3 = (i & 262144) != 0 ? organizationData.mfaPolicy : mfaPolicy;
        if ((i & 524288) != 0) {
            mfaPolicy2 = mfaPolicy3;
            list7 = organizationData.rbacEmailImplicitRoleAssignment;
        } else {
            list7 = list6;
            mfaPolicy2 = mfaPolicy3;
        }
        return organizationData.copy(str11, str7, str8, str9, map3, str10, ssoJitProvisioning2, list8, list9, list10, emailJitProvisioning2, emailInvites2, oAuthTenantJitProvisioning2, map4, authMethods2, list11, mfaMethods2, list12, mfaPolicy2, list7);
    }

    public final String component1() {
        return this.organizationId;
    }

    public final List<String> component10() {
        return this.emailAllowedDomains;
    }

    public final EmailJitProvisioning component11() {
        return this.emailJitProvisioning;
    }

    public final EmailInvites component12() {
        return this.emailInvites;
    }

    public final OAuthTenantJitProvisioning component13() {
        return this.oauthTenantJitProvisioning;
    }

    public final Map<String, List<String>> component14() {
        return this.allowedOauthTenants;
    }

    public final AuthMethods component15() {
        return this.authMethods;
    }

    public final List<AllowedAuthMethods> component16() {
        return this.allowedAuthMethods;
    }

    public final MfaMethods component17() {
        return this.mfaMethods;
    }

    public final List<MfaMethod> component18() {
        return this.allowedMfaMethods;
    }

    public final MfaPolicy component19() {
        return this.mfaPolicy;
    }

    public final String component2() {
        return this.organizationName;
    }

    public final List<RBACEmailImplicitRoleAssignment> component20() {
        return this.rbacEmailImplicitRoleAssignment;
    }

    public final String component3() {
        return this.organizationSlug;
    }

    public final String component4() {
        return this.organizationLogoUrl;
    }

    public final Map<String, Object> component5() {
        return this.trustedMetadata;
    }

    public final String component6() {
        return this.ssoDefaultConnectionId;
    }

    public final SsoJitProvisioning component7() {
        return this.ssoJitProvisioning;
    }

    public final List<String> component8() {
        return this.ssoJitProvisioningAllowedConnections;
    }

    public final List<SSOActiveConnection> component9() {
        return this.ssoActiveConnections;
    }

    public final OrganizationData copy(@zm6(name = "organization_id") String str, @zm6(name = "organization_name") String str2, @zm6(name = "organization_slug") String str3, @zm6(name = "organization_logo_url") String str4, @zm6(name = "trusted_metadata") Map<String, ? extends Object> map, @zm6(name = "sso_default_connection_id") String str5, @zm6(name = "sso_jit_provisioning") SsoJitProvisioning ssoJitProvisioning, @zm6(name = "sso_jit_provisioning_allowed_connections") List<String> list, @zm6(name = "sso_active_connections") List<SSOActiveConnection> list2, @zm6(name = "email_allowed_domains") List<String> list3, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "oauth_tenant_jit_provisioning") OAuthTenantJitProvisioning oAuthTenantJitProvisioning, @zm6(name = "allowed_oauth_tenants") Map<String, ? extends List<String>> map2, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list4, @zm6(name = "mfa_methods") MfaMethods mfaMethods, @zm6(name = "allowed_mfa_methods") List<? extends MfaMethod> list5, @zm6(name = "mfa_policy") MfaPolicy mfaPolicy, @zm6(name = "rbac_email_implicit_role_assignments") List<RBACEmailImplicitRoleAssignment> list6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        map.getClass();
        return new OrganizationData(str, str2, str3, str4, map, str5, ssoJitProvisioning, list, list2, list3, emailJitProvisioning, emailInvites, oAuthTenantJitProvisioning, map2, authMethods, list4, mfaMethods, list5, mfaPolicy, list6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrganizationData)) {
            return false;
        }
        OrganizationData organizationData = (OrganizationData) obj;
        return rg6.d(this.organizationId, organizationData.organizationId) && rg6.d(this.organizationName, organizationData.organizationName) && rg6.d(this.organizationSlug, organizationData.organizationSlug) && rg6.d(this.organizationLogoUrl, organizationData.organizationLogoUrl) && rg6.d(this.trustedMetadata, organizationData.trustedMetadata) && rg6.d(this.ssoDefaultConnectionId, organizationData.ssoDefaultConnectionId) && this.ssoJitProvisioning == organizationData.ssoJitProvisioning && rg6.d(this.ssoJitProvisioningAllowedConnections, organizationData.ssoJitProvisioningAllowedConnections) && rg6.d(this.ssoActiveConnections, organizationData.ssoActiveConnections) && rg6.d(this.emailAllowedDomains, organizationData.emailAllowedDomains) && this.emailJitProvisioning == organizationData.emailJitProvisioning && this.emailInvites == organizationData.emailInvites && this.oauthTenantJitProvisioning == organizationData.oauthTenantJitProvisioning && rg6.d(this.allowedOauthTenants, organizationData.allowedOauthTenants) && this.authMethods == organizationData.authMethods && rg6.d(this.allowedAuthMethods, organizationData.allowedAuthMethods) && this.mfaMethods == organizationData.mfaMethods && rg6.d(this.allowedMfaMethods, organizationData.allowedMfaMethods) && this.mfaPolicy == organizationData.mfaPolicy && rg6.d(this.rbacEmailImplicitRoleAssignment, organizationData.rbacEmailImplicitRoleAssignment);
    }

    public final List<AllowedAuthMethods> getAllowedAuthMethods() {
        return this.allowedAuthMethods;
    }

    public final List<MfaMethod> getAllowedMfaMethods() {
        return this.allowedMfaMethods;
    }

    public final Map<String, List<String>> getAllowedOauthTenants() {
        return this.allowedOauthTenants;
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

    public final MfaMethods getMfaMethods() {
        return this.mfaMethods;
    }

    public final MfaPolicy getMfaPolicy() {
        return this.mfaPolicy;
    }

    public final OAuthTenantJitProvisioning getOauthTenantJitProvisioning() {
        return this.oauthTenantJitProvisioning;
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

    public final List<RBACEmailImplicitRoleAssignment> getRbacEmailImplicitRoleAssignment() {
        return this.rbacEmailImplicitRoleAssignment;
    }

    public final List<SSOActiveConnection> getSsoActiveConnections() {
        return this.ssoActiveConnections;
    }

    public final String getSsoDefaultConnectionId() {
        return this.ssoDefaultConnectionId;
    }

    public final SsoJitProvisioning getSsoJitProvisioning() {
        return this.ssoJitProvisioning;
    }

    public final List<String> getSsoJitProvisioningAllowedConnections() {
        return this.ssoJitProvisioningAllowedConnections;
    }

    public final Map<String, Object> getTrustedMetadata() {
        return this.trustedMetadata;
    }

    public int hashCode() {
        int iJ = ksb.j(this.trustedMetadata, ksb.h(ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.organizationName), 31, this.organizationSlug), 31, this.organizationLogoUrl), 31);
        String str = this.ssoDefaultConnectionId;
        int iHashCode = (iJ + (str == null ? 0 : str.hashCode())) * 31;
        SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
        int iHashCode2 = (iHashCode + (ssoJitProvisioning == null ? 0 : ssoJitProvisioning.hashCode())) * 31;
        List<String> list = this.ssoJitProvisioningAllowedConnections;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<SSOActiveConnection> list2 = this.ssoActiveConnections;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.emailAllowedDomains;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
        int iHashCode6 = (iHashCode5 + (emailJitProvisioning == null ? 0 : emailJitProvisioning.hashCode())) * 31;
        EmailInvites emailInvites = this.emailInvites;
        int iHashCode7 = (iHashCode6 + (emailInvites == null ? 0 : emailInvites.hashCode())) * 31;
        OAuthTenantJitProvisioning oAuthTenantJitProvisioning = this.oauthTenantJitProvisioning;
        int iHashCode8 = (iHashCode7 + (oAuthTenantJitProvisioning == null ? 0 : oAuthTenantJitProvisioning.hashCode())) * 31;
        Map<String, List<String>> map = this.allowedOauthTenants;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        AuthMethods authMethods = this.authMethods;
        int iHashCode10 = (iHashCode9 + (authMethods == null ? 0 : authMethods.hashCode())) * 31;
        List<AllowedAuthMethods> list4 = this.allowedAuthMethods;
        int iHashCode11 = (iHashCode10 + (list4 == null ? 0 : list4.hashCode())) * 31;
        MfaMethods mfaMethods = this.mfaMethods;
        int iHashCode12 = (iHashCode11 + (mfaMethods == null ? 0 : mfaMethods.hashCode())) * 31;
        List<MfaMethod> list5 = this.allowedMfaMethods;
        int iHashCode13 = (iHashCode12 + (list5 == null ? 0 : list5.hashCode())) * 31;
        MfaPolicy mfaPolicy = this.mfaPolicy;
        int iHashCode14 = (iHashCode13 + (mfaPolicy == null ? 0 : mfaPolicy.hashCode())) * 31;
        List<RBACEmailImplicitRoleAssignment> list6 = this.rbacEmailImplicitRoleAssignment;
        return iHashCode14 + (list6 != null ? list6.hashCode() : 0);
    }

    public String toString() {
        String str = this.organizationId;
        String str2 = this.organizationName;
        String str3 = this.organizationSlug;
        String str4 = this.organizationLogoUrl;
        Map<String, Object> map = this.trustedMetadata;
        String str5 = this.ssoDefaultConnectionId;
        SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
        List<String> list = this.ssoJitProvisioningAllowedConnections;
        List<SSOActiveConnection> list2 = this.ssoActiveConnections;
        List<String> list3 = this.emailAllowedDomains;
        EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
        EmailInvites emailInvites = this.emailInvites;
        OAuthTenantJitProvisioning oAuthTenantJitProvisioning = this.oauthTenantJitProvisioning;
        Map<String, List<String>> map2 = this.allowedOauthTenants;
        AuthMethods authMethods = this.authMethods;
        List<AllowedAuthMethods> list4 = this.allowedAuthMethods;
        MfaMethods mfaMethods = this.mfaMethods;
        List<MfaMethod> list5 = this.allowedMfaMethods;
        MfaPolicy mfaPolicy = this.mfaPolicy;
        List<RBACEmailImplicitRoleAssignment> list6 = this.rbacEmailImplicitRoleAssignment;
        StringBuilder sbO = ch0.o("OrganizationData(organizationId=", str, ", organizationName=", str2, ", organizationSlug=");
        qq6.o(sbO, str3, ", organizationLogoUrl=", str4, ", trustedMetadata=");
        sbO.append(map);
        sbO.append(", ssoDefaultConnectionId=");
        sbO.append(str5);
        sbO.append(", ssoJitProvisioning=");
        sbO.append(ssoJitProvisioning);
        sbO.append(", ssoJitProvisioningAllowedConnections=");
        sbO.append(list);
        sbO.append(", ssoActiveConnections=");
        sbO.append(list2);
        sbO.append(", emailAllowedDomains=");
        sbO.append(list3);
        sbO.append(", emailJitProvisioning=");
        sbO.append(emailJitProvisioning);
        sbO.append(", emailInvites=");
        sbO.append(emailInvites);
        sbO.append(", oauthTenantJitProvisioning=");
        sbO.append(oAuthTenantJitProvisioning);
        sbO.append(", allowedOauthTenants=");
        sbO.append(map2);
        sbO.append(", authMethods=");
        sbO.append(authMethods);
        sbO.append(", allowedAuthMethods=");
        sbO.append(list4);
        sbO.append(", mfaMethods=");
        sbO.append(mfaMethods);
        sbO.append(", allowedMfaMethods=");
        sbO.append(list5);
        sbO.append(", mfaPolicy=");
        sbO.append(mfaPolicy);
        sbO.append(", rbacEmailImplicitRoleAssignment=");
        sbO.append(list6);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.organizationId);
        parcel.writeString(this.organizationName);
        parcel.writeString(this.organizationSlug);
        parcel.writeString(this.organizationLogoUrl);
        Map<String, Object> map = this.trustedMetadata;
        parcel.writeInt(map.size());
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeValue(entry.getValue());
        }
        parcel.writeString(this.ssoDefaultConnectionId);
        SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
        if (ssoJitProvisioning == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(ssoJitProvisioning.name());
        }
        parcel.writeStringList(this.ssoJitProvisioningAllowedConnections);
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
        OAuthTenantJitProvisioning oAuthTenantJitProvisioning = this.oauthTenantJitProvisioning;
        if (oAuthTenantJitProvisioning == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(oAuthTenantJitProvisioning.name());
        }
        Map<String, List<String>> map2 = this.allowedOauthTenants;
        if (map2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map2.size());
            for (Map.Entry<String, List<String>> entry2 : map2.entrySet()) {
                parcel.writeString(entry2.getKey());
                parcel.writeStringList(entry2.getValue());
            }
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
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<AllowedAuthMethods> it2 = list2.iterator();
            while (it2.hasNext()) {
                parcel.writeString(it2.next().name());
            }
        }
        MfaMethods mfaMethods = this.mfaMethods;
        if (mfaMethods == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(mfaMethods.name());
        }
        List<MfaMethod> list3 = this.allowedMfaMethods;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list3.size());
            Iterator<MfaMethod> it3 = list3.iterator();
            while (it3.hasNext()) {
                parcel.writeString(it3.next().name());
            }
        }
        MfaPolicy mfaPolicy = this.mfaPolicy;
        if (mfaPolicy == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(mfaPolicy.name());
        }
        List<RBACEmailImplicitRoleAssignment> list4 = this.rbacEmailImplicitRoleAssignment;
        if (list4 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list4.size());
        Iterator<RBACEmailImplicitRoleAssignment> it4 = list4.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OrganizationData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            LinkedHashMap linkedHashMap;
            String str;
            ArrayList arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap2.put(parcel.readString(), parcel.readValue(OrganizationData.class.getClassLoader()));
            }
            String string5 = parcel.readString();
            SsoJitProvisioning ssoJitProvisioningValueOf = parcel.readInt() == 0 ? null : SsoJitProvisioning.valueOf(parcel.readString());
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                int iG = 0;
                while (iG != i3) {
                    iG = dwd.g(SSOActiveConnection.CREATOR, parcel, arrayList, iG, 1);
                }
            }
            SsoJitProvisioning ssoJitProvisioning = ssoJitProvisioningValueOf;
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            EmailJitProvisioning emailJitProvisioningValueOf = parcel.readInt() == 0 ? null : EmailJitProvisioning.valueOf(parcel.readString());
            EmailInvites emailInvitesValueOf = parcel.readInt() == 0 ? null : EmailInvites.valueOf(parcel.readString());
            OAuthTenantJitProvisioning oAuthTenantJitProvisioningValueOf = parcel.readInt() == 0 ? null : OAuthTenantJitProvisioning.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                int i4 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i4);
                int i5 = 0;
                while (true) {
                    str = string;
                    if (i5 == i4) {
                        break;
                    }
                    linkedHashMap.put(parcel.readString(), parcel.createStringArrayList());
                    i5++;
                    string = str;
                    string2 = string2;
                }
            } else {
                linkedHashMap = null;
                str = string;
            }
            String str2 = string2;
            AuthMethods authMethodsValueOf = parcel.readInt() == 0 ? null : AuthMethods.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i6 = parcel.readInt();
                arrayList2 = new ArrayList(i6);
                int i7 = 0;
                while (i7 != i6) {
                    arrayList2.add(AllowedAuthMethods.valueOf(parcel.readString()));
                    i7++;
                    authMethodsValueOf = authMethodsValueOf;
                }
            }
            AuthMethods authMethods = authMethodsValueOf;
            MfaMethods mfaMethodsValueOf = parcel.readInt() == 0 ? null : MfaMethods.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i8 = parcel.readInt();
                arrayList3 = new ArrayList(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    arrayList3.add(MfaMethod.valueOf(parcel.readString()));
                }
            }
            MfaPolicy mfaPolicyValueOf = parcel.readInt() == 0 ? null : MfaPolicy.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i10 = parcel.readInt();
                arrayList4 = new ArrayList(i10);
                int iG2 = 0;
                while (iG2 != i10) {
                    iG2 = dwd.g(RBACEmailImplicitRoleAssignment.CREATOR, parcel, arrayList4, iG2, 1);
                    i10 = i10;
                    string4 = string4;
                }
            }
            return new OrganizationData(str, str2, string3, string4, linkedHashMap2, string5, ssoJitProvisioning, arrayListCreateStringArrayList, arrayList, arrayListCreateStringArrayList2, emailJitProvisioningValueOf, emailInvitesValueOf, oAuthTenantJitProvisioningValueOf, linkedHashMap, authMethods, arrayList2, mfaMethodsValueOf, arrayList3, mfaPolicyValueOf, arrayList4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrganizationData[] newArray(int i) {
            return new OrganizationData[i];
        }
    }
}
