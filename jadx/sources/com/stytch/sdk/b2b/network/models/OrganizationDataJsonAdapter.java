package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OrganizationDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 mapOfStringNullableAnyAdapter;
    private final cn6 nullableAuthMethodsAdapter;
    private final cn6 nullableEmailInvitesAdapter;
    private final cn6 nullableEmailJitProvisioningAdapter;
    private final cn6 nullableListOfAllowedAuthMethodsAdapter;
    private final cn6 nullableListOfMfaMethodAdapter;
    private final cn6 nullableListOfRBACEmailImplicitRoleAssignmentAdapter;
    private final cn6 nullableListOfSSOActiveConnectionAdapter;
    private final cn6 nullableListOfStringAdapter;
    private final cn6 nullableMapOfStringListOfStringAdapter;
    private final cn6 nullableMfaMethodsAdapter;
    private final cn6 nullableMfaPolicyAdapter;
    private final cn6 nullableOAuthTenantJitProvisioningAdapter;
    private final cn6 nullableSsoJitProvisioningAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public OrganizationDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "organization_name", "organization_slug", "organization_logo_url", "trusted_metadata", "sso_default_connection_id", "sso_jit_provisioning", "sso_jit_provisioning_allowed_connections", "sso_active_connections", "email_allowed_domains", "email_jit_provisioning", "email_invites", "oauth_tenant_jit_provisioning", "allowed_oauth_tenants", "auth_methods", "allowed_auth_methods", "mfa_methods", "allowed_mfa_methods", "mfa_policy", "rbac_email_implicit_role_assignments");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.mapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "trustedMetadata");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "ssoDefaultConnectionId");
        this.nullableSsoJitProvisioningAdapter = m18Var.a(SsoJitProvisioning.class, fn4Var, "ssoJitProvisioning");
        this.nullableListOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "ssoJitProvisioningAllowedConnections");
        this.nullableListOfSSOActiveConnectionAdapter = m18Var.a(idf.i(List.class, SSOActiveConnection.class), fn4Var, "ssoActiveConnections");
        this.nullableEmailJitProvisioningAdapter = m18Var.a(EmailJitProvisioning.class, fn4Var, "emailJitProvisioning");
        this.nullableEmailInvitesAdapter = m18Var.a(EmailInvites.class, fn4Var, "emailInvites");
        this.nullableOAuthTenantJitProvisioningAdapter = m18Var.a(OAuthTenantJitProvisioning.class, fn4Var, "oauthTenantJitProvisioning");
        this.nullableMapOfStringListOfStringAdapter = m18Var.a(idf.i(Map.class, String.class, idf.i(List.class, String.class)), fn4Var, "allowedOauthTenants");
        this.nullableAuthMethodsAdapter = m18Var.a(AuthMethods.class, fn4Var, "authMethods");
        this.nullableListOfAllowedAuthMethodsAdapter = m18Var.a(idf.i(List.class, AllowedAuthMethods.class), fn4Var, "allowedAuthMethods");
        this.nullableMfaMethodsAdapter = m18Var.a(MfaMethods.class, fn4Var, "mfaMethods");
        this.nullableListOfMfaMethodAdapter = m18Var.a(idf.i(List.class, MfaMethod.class), fn4Var, "allowedMfaMethods");
        this.nullableMfaPolicyAdapter = m18Var.a(MfaPolicy.class, fn4Var, "mfaPolicy");
        this.nullableListOfRBACEmailImplicitRoleAssignmentAdapter = m18Var.a(idf.i(List.class, RBACEmailImplicitRoleAssignment.class), fn4Var, "rbacEmailImplicitRoleAssignment");
    }

    @Override // defpackage.cn6
    public OrganizationData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Map map = null;
        String str5 = null;
        SsoJitProvisioning ssoJitProvisioning = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        EmailJitProvisioning emailJitProvisioning = null;
        EmailInvites emailInvites = null;
        OAuthTenantJitProvisioning oAuthTenantJitProvisioning = null;
        Map map2 = null;
        AuthMethods authMethods = null;
        List list4 = null;
        MfaMethods mfaMethods = null;
        List list5 = null;
        MfaPolicy mfaPolicy = null;
        List list6 = null;
        while (true) {
            String str6 = str;
            String str7 = str2;
            String str8 = str3;
            String str9 = str4;
            Map map3 = map;
            String str10 = str5;
            SsoJitProvisioning ssoJitProvisioning2 = ssoJitProvisioning;
            List list7 = list;
            if (!ro6Var.l()) {
                List list8 = list2;
                ro6Var.h();
                if (str6 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("organizationName", "organization_name", ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("organizationSlug", "organization_slug", ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("organizationLogoUrl", "organization_logo_url", ro6Var);
                }
                if (map3 != null) {
                    return new OrganizationData(str6, str7, str8, str9, map3, str10, ssoJitProvisioning2, list7, list8, list3, emailJitProvisioning, emailInvites, oAuthTenantJitProvisioning, map2, authMethods, list4, mfaMethods, list5, mfaPolicy, list6);
                }
                throw lmc.f("trustedMetadata", "trusted_metadata", ro6Var);
            }
            List list9 = list2;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    list2 = list9;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                    break;
                case 1:
                    String str11 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str11 == null) {
                        throw lmc.l("organizationName", "organization_name", ro6Var);
                    }
                    str2 = str11;
                    list2 = list9;
                    str = str6;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                    break;
                case 2:
                    String str12 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str12 == null) {
                        throw lmc.l("organizationSlug", "organization_slug", ro6Var);
                    }
                    str3 = str12;
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("organizationLogoUrl", "organization_logo_url", ro6Var);
                    }
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                    break;
                case 4:
                    map = (Map) this.mapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    if (map == null) {
                        throw lmc.l("trustedMetadata", "trusted_metadata", ro6Var);
                    }
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                    break;
                case 5:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 6:
                    ssoJitProvisioning = (SsoJitProvisioning) this.nullableSsoJitProvisioningAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    list = list7;
                    break;
                case 7:
                    list = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    break;
                case 8:
                    list2 = (List) this.nullableListOfSSOActiveConnectionAdapter.fromJson(ro6Var);
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 9:
                    list3 = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 10:
                    emailJitProvisioning = (EmailJitProvisioning) this.nullableEmailJitProvisioningAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 11:
                    emailInvites = (EmailInvites) this.nullableEmailInvitesAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 12:
                    oAuthTenantJitProvisioning = (OAuthTenantJitProvisioning) this.nullableOAuthTenantJitProvisioningAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 13:
                    map2 = (Map) this.nullableMapOfStringListOfStringAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 14:
                    authMethods = (AuthMethods) this.nullableAuthMethodsAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 15:
                    list4 = (List) this.nullableListOfAllowedAuthMethodsAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 16:
                    mfaMethods = (MfaMethods) this.nullableMfaMethodsAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 17:
                    list5 = (List) this.nullableListOfMfaMethodAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 18:
                    mfaPolicy = (MfaPolicy) this.nullableMfaPolicyAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                case 19:
                    list6 = (List) this.nullableListOfRBACEmailImplicitRoleAssignmentAdapter.fromJson(ro6Var);
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
                default:
                    list2 = list9;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    map = map3;
                    str5 = str10;
                    ssoJitProvisioning = ssoJitProvisioning2;
                    list = list7;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OrganizationData organizationData) {
        pp6Var.getClass();
        if (organizationData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, organizationData.getOrganizationId());
        pp6Var.p("organization_name");
        this.stringAdapter.toJson(pp6Var, organizationData.getOrganizationName());
        pp6Var.p("organization_slug");
        this.stringAdapter.toJson(pp6Var, organizationData.getOrganizationSlug());
        pp6Var.p("organization_logo_url");
        this.stringAdapter.toJson(pp6Var, organizationData.getOrganizationLogoUrl());
        pp6Var.p("trusted_metadata");
        this.mapOfStringNullableAnyAdapter.toJson(pp6Var, organizationData.getTrustedMetadata());
        pp6Var.p("sso_default_connection_id");
        this.nullableStringAdapter.toJson(pp6Var, organizationData.getSsoDefaultConnectionId());
        pp6Var.p("sso_jit_provisioning");
        this.nullableSsoJitProvisioningAdapter.toJson(pp6Var, organizationData.getSsoJitProvisioning());
        pp6Var.p("sso_jit_provisioning_allowed_connections");
        this.nullableListOfStringAdapter.toJson(pp6Var, organizationData.getSsoJitProvisioningAllowedConnections());
        pp6Var.p("sso_active_connections");
        this.nullableListOfSSOActiveConnectionAdapter.toJson(pp6Var, organizationData.getSsoActiveConnections());
        pp6Var.p("email_allowed_domains");
        this.nullableListOfStringAdapter.toJson(pp6Var, organizationData.getEmailAllowedDomains());
        pp6Var.p("email_jit_provisioning");
        this.nullableEmailJitProvisioningAdapter.toJson(pp6Var, organizationData.getEmailJitProvisioning());
        pp6Var.p("email_invites");
        this.nullableEmailInvitesAdapter.toJson(pp6Var, organizationData.getEmailInvites());
        pp6Var.p("oauth_tenant_jit_provisioning");
        this.nullableOAuthTenantJitProvisioningAdapter.toJson(pp6Var, organizationData.getOauthTenantJitProvisioning());
        pp6Var.p("allowed_oauth_tenants");
        this.nullableMapOfStringListOfStringAdapter.toJson(pp6Var, organizationData.getAllowedOauthTenants());
        pp6Var.p("auth_methods");
        this.nullableAuthMethodsAdapter.toJson(pp6Var, organizationData.getAuthMethods());
        pp6Var.p("allowed_auth_methods");
        this.nullableListOfAllowedAuthMethodsAdapter.toJson(pp6Var, organizationData.getAllowedAuthMethods());
        pp6Var.p("mfa_methods");
        this.nullableMfaMethodsAdapter.toJson(pp6Var, organizationData.getMfaMethods());
        pp6Var.p("allowed_mfa_methods");
        this.nullableListOfMfaMethodAdapter.toJson(pp6Var, organizationData.getAllowedMfaMethods());
        pp6Var.p("mfa_policy");
        this.nullableMfaPolicyAdapter.toJson(pp6Var, organizationData.getMfaPolicy());
        pp6Var.p("rbac_email_implicit_role_assignments");
        this.nullableListOfRBACEmailImplicitRoleAssignmentAdapter.toJson(pp6Var, organizationData.getRbacEmailImplicitRoleAssignment());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(38, "GeneratedJsonAdapter(OrganizationData)");
    }
}
