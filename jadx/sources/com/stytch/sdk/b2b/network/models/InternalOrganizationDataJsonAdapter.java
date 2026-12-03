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

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class InternalOrganizationDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableAuthMethodsAdapter;
    private final cn6 nullableEmailInvitesAdapter;
    private final cn6 nullableEmailJitProvisioningAdapter;
    private final cn6 nullableListOfAllowedAuthMethodsAdapter;
    private final cn6 nullableListOfSSOActiveConnectionAdapter;
    private final cn6 nullableListOfStringAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public InternalOrganizationDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "organization_name", "organization_logo_url", "organization_slug", "sso_active_connections", "sso_default_connection_id", "email_allowed_domains", "email_jit_provisioning", "email_invites", "auth_methods", "allowed_auth_methods");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "organizationLogoUrl");
        this.nullableListOfSSOActiveConnectionAdapter = m18Var.a(idf.i(List.class, SSOActiveConnection.class), fn4Var, "ssoActiveConnections");
        this.nullableListOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "emailAllowedDomains");
        this.nullableEmailJitProvisioningAdapter = m18Var.a(EmailJitProvisioning.class, fn4Var, "emailJitProvisioning");
        this.nullableEmailInvitesAdapter = m18Var.a(EmailInvites.class, fn4Var, "emailInvites");
        this.nullableAuthMethodsAdapter = m18Var.a(AuthMethods.class, fn4Var, "authMethods");
        this.nullableListOfAllowedAuthMethodsAdapter = m18Var.a(idf.i(List.class, AllowedAuthMethods.class), fn4Var, "allowedAuthMethods");
    }

    @Override // defpackage.cn6
    public InternalOrganizationData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        List list = null;
        String str5 = null;
        List list2 = null;
        EmailJitProvisioning emailJitProvisioning = null;
        EmailInvites emailInvites = null;
        AuthMethods authMethods = null;
        List list3 = null;
        while (true) {
            String str6 = str;
            String str7 = str2;
            String str8 = str3;
            if (!ro6Var.l()) {
                String str9 = str4;
                ro6Var.h();
                if (str6 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("organizationName", "organization_name", ro6Var);
                }
                if (str9 != null) {
                    return new InternalOrganizationData(str6, str7, str8, str9, list, str5, list2, emailJitProvisioning, emailInvites, authMethods, list3);
                }
                throw lmc.f("organizationSlug", "organization_slug", ro6Var);
            }
            String str10 = str4;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str4 = str10;
                    str2 = str7;
                    str3 = str8;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("organizationName", "organization_name", ro6Var);
                    }
                    str4 = str10;
                    str = str6;
                    str3 = str8;
                    break;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("organizationSlug", "organization_slug", ro6Var);
                    }
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 4:
                    list = (List) this.nullableListOfSSOActiveConnectionAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 5:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 6:
                    list2 = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 7:
                    emailJitProvisioning = (EmailJitProvisioning) this.nullableEmailJitProvisioningAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 8:
                    emailInvites = (EmailInvites) this.nullableEmailInvitesAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 9:
                    authMethods = (AuthMethods) this.nullableAuthMethodsAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                case 10:
                    list3 = (List) this.nullableListOfAllowedAuthMethodsAdapter.fromJson(ro6Var);
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
                default:
                    str4 = str10;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, InternalOrganizationData internalOrganizationData) {
        pp6Var.getClass();
        if (internalOrganizationData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, internalOrganizationData.getOrganizationId());
        pp6Var.p("organization_name");
        this.stringAdapter.toJson(pp6Var, internalOrganizationData.getOrganizationName());
        pp6Var.p("organization_logo_url");
        this.nullableStringAdapter.toJson(pp6Var, internalOrganizationData.getOrganizationLogoUrl());
        pp6Var.p("organization_slug");
        this.stringAdapter.toJson(pp6Var, internalOrganizationData.getOrganizationSlug());
        pp6Var.p("sso_active_connections");
        this.nullableListOfSSOActiveConnectionAdapter.toJson(pp6Var, internalOrganizationData.getSsoActiveConnections());
        pp6Var.p("sso_default_connection_id");
        this.nullableStringAdapter.toJson(pp6Var, internalOrganizationData.getSsoDefaultConnectionId());
        pp6Var.p("email_allowed_domains");
        this.nullableListOfStringAdapter.toJson(pp6Var, internalOrganizationData.getEmailAllowedDomains());
        pp6Var.p("email_jit_provisioning");
        this.nullableEmailJitProvisioningAdapter.toJson(pp6Var, internalOrganizationData.getEmailJitProvisioning());
        pp6Var.p("email_invites");
        this.nullableEmailInvitesAdapter.toJson(pp6Var, internalOrganizationData.getEmailInvites());
        pp6Var.p("auth_methods");
        this.nullableAuthMethodsAdapter.toJson(pp6Var, internalOrganizationData.getAuthMethods());
        pp6Var.p("allowed_auth_methods");
        this.nullableListOfAllowedAuthMethodsAdapter.toJson(pp6Var, internalOrganizationData.getAllowedAuthMethods());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(46, "GeneratedJsonAdapter(InternalOrganizationData)");
    }
}
