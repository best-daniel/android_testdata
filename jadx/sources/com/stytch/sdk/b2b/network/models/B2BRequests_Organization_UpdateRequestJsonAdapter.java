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
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_Organization_UpdateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Organization.UpdateRequest> constructorRef;
    private final cn6 nullableAuthMethodsAdapter;
    private final cn6 nullableEmailInvitesAdapter;
    private final cn6 nullableEmailJitProvisioningAdapter;
    private final cn6 nullableListOfAllowedAuthMethodsAdapter;
    private final cn6 nullableListOfMfaMethodAdapter;
    private final cn6 nullableListOfStringAdapter;
    private final cn6 nullableMfaMethodAdapter;
    private final cn6 nullableMfaMethodsAdapter;
    private final cn6 nullableMfaPolicyAdapter;
    private final cn6 nullableSsoJitProvisioningAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_Organization_UpdateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_name", "organization_slug", "organization_logo_url", "sso_default_connection_id", "sso_jit_provisioning", "sso_jit_provisioning_allowed_connections", "email_allowed_domains", "email_jit_provisioning", "email_invites", "auth_methods", "allowed_auth_methods", "mfa_methods", "allowed_mfa_methods", "mfa_policy", "rbac_email_implicit_role_assignments", "defaultMfaMethod");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "organizationName");
        this.nullableSsoJitProvisioningAdapter = m18Var.a(SsoJitProvisioning.class, fn4Var, "ssoJitProvisioning");
        this.nullableListOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "ssoJitProvisioningAllowedConnections");
        this.nullableEmailJitProvisioningAdapter = m18Var.a(EmailJitProvisioning.class, fn4Var, "emailJitProvisioning");
        this.nullableEmailInvitesAdapter = m18Var.a(EmailInvites.class, fn4Var, "emailInvites");
        this.nullableAuthMethodsAdapter = m18Var.a(AuthMethods.class, fn4Var, "authMethods");
        this.nullableListOfAllowedAuthMethodsAdapter = m18Var.a(idf.i(List.class, AllowedAuthMethods.class), fn4Var, "allowedAuthMethods");
        this.nullableMfaMethodsAdapter = m18Var.a(MfaMethods.class, fn4Var, "mfaMethods");
        this.nullableListOfMfaMethodAdapter = m18Var.a(idf.i(List.class, MfaMethod.class), fn4Var, "allowedMfaMethods");
        this.nullableMfaPolicyAdapter = m18Var.a(MfaPolicy.class, fn4Var, "mfaPolicy");
        this.nullableMfaMethodAdapter = m18Var.a(MfaMethod.class, fn4Var, "defaultMfaMethod");
    }

    @Override // defpackage.cn6
    public B2BRequests.Organization.UpdateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        SsoJitProvisioning ssoJitProvisioning = null;
        List list = null;
        List list2 = null;
        EmailJitProvisioning emailJitProvisioning = null;
        EmailInvites emailInvites = null;
        AuthMethods authMethods = null;
        List list3 = null;
        MfaMethods mfaMethods = null;
        List list4 = null;
        MfaPolicy mfaPolicy = null;
        List list5 = null;
        MfaMethod mfaMethod = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -2;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -3;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -9;
                    break;
                case 4:
                    ssoJitProvisioning = (SsoJitProvisioning) this.nullableSsoJitProvisioningAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    list = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    i &= -33;
                    break;
                case 6:
                    list2 = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    i &= -65;
                    break;
                case 7:
                    emailJitProvisioning = (EmailJitProvisioning) this.nullableEmailJitProvisioningAdapter.fromJson(ro6Var);
                    i &= -129;
                    break;
                case 8:
                    emailInvites = (EmailInvites) this.nullableEmailInvitesAdapter.fromJson(ro6Var);
                    i &= -257;
                    break;
                case 9:
                    authMethods = (AuthMethods) this.nullableAuthMethodsAdapter.fromJson(ro6Var);
                    i &= -513;
                    break;
                case 10:
                    list3 = (List) this.nullableListOfAllowedAuthMethodsAdapter.fromJson(ro6Var);
                    i &= -1025;
                    break;
                case 11:
                    mfaMethods = (MfaMethods) this.nullableMfaMethodsAdapter.fromJson(ro6Var);
                    i &= -2049;
                    break;
                case 12:
                    list4 = (List) this.nullableListOfMfaMethodAdapter.fromJson(ro6Var);
                    i &= -4097;
                    break;
                case 13:
                    mfaPolicy = (MfaPolicy) this.nullableMfaPolicyAdapter.fromJson(ro6Var);
                    i &= -8193;
                    break;
                case 14:
                    list5 = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    i &= -16385;
                    break;
                case 15:
                    mfaMethod = (MfaMethod) this.nullableMfaMethodAdapter.fromJson(ro6Var);
                    i &= -32769;
                    break;
            }
        }
        ro6Var.h();
        if (i == -65536) {
            EmailInvites emailInvites2 = emailInvites;
            EmailJitProvisioning emailJitProvisioning2 = emailJitProvisioning;
            List list6 = list2;
            List list7 = list;
            SsoJitProvisioning ssoJitProvisioning2 = ssoJitProvisioning;
            String str5 = str4;
            return new B2BRequests.Organization.UpdateRequest(str, str2, str3, str5, ssoJitProvisioning2, list7, list6, emailJitProvisioning2, emailInvites2, authMethods, list3, mfaMethods, list4, mfaPolicy, list5, mfaMethod);
        }
        EmailInvites emailInvites3 = emailInvites;
        EmailJitProvisioning emailJitProvisioning3 = emailJitProvisioning;
        List list8 = list2;
        List list9 = list;
        SsoJitProvisioning ssoJitProvisioning3 = ssoJitProvisioning;
        String str6 = str4;
        String str7 = str3;
        String str8 = str2;
        String str9 = str;
        Constructor<B2BRequests.Organization.UpdateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Organization.UpdateRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, SsoJitProvisioning.class, List.class, List.class, EmailJitProvisioning.class, EmailInvites.class, AuthMethods.class, List.class, MfaMethods.class, List.class, MfaPolicy.class, List.class, MfaMethod.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BRequests.Organization.UpdateRequest updateRequestNewInstance = declaredConstructor.newInstance(str9, str8, str7, str6, ssoJitProvisioning3, list9, list8, emailJitProvisioning3, emailInvites3, authMethods, list3, mfaMethods, list4, mfaPolicy, list5, mfaMethod, Integer.valueOf(i), null);
        updateRequestNewInstance.getClass();
        return updateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Organization.UpdateRequest updateRequest) {
        pp6Var.getClass();
        if (updateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_name");
        this.nullableStringAdapter.toJson(pp6Var, updateRequest.getOrganizationName());
        pp6Var.p("organization_slug");
        this.nullableStringAdapter.toJson(pp6Var, updateRequest.getOrganizationSlug());
        pp6Var.p("organization_logo_url");
        this.nullableStringAdapter.toJson(pp6Var, updateRequest.getOrganizationLogoUrl());
        pp6Var.p("sso_default_connection_id");
        this.nullableStringAdapter.toJson(pp6Var, updateRequest.getSsoDefaultConnectionId());
        pp6Var.p("sso_jit_provisioning");
        this.nullableSsoJitProvisioningAdapter.toJson(pp6Var, updateRequest.getSsoJitProvisioning());
        pp6Var.p("sso_jit_provisioning_allowed_connections");
        this.nullableListOfStringAdapter.toJson(pp6Var, updateRequest.getSsoJitProvisioningAllowedConnections());
        pp6Var.p("email_allowed_domains");
        this.nullableListOfStringAdapter.toJson(pp6Var, updateRequest.getEmailAllowedDomains());
        pp6Var.p("email_jit_provisioning");
        this.nullableEmailJitProvisioningAdapter.toJson(pp6Var, updateRequest.getEmailJitProvisioning());
        pp6Var.p("email_invites");
        this.nullableEmailInvitesAdapter.toJson(pp6Var, updateRequest.getEmailInvites());
        pp6Var.p("auth_methods");
        this.nullableAuthMethodsAdapter.toJson(pp6Var, updateRequest.getAuthMethods());
        pp6Var.p("allowed_auth_methods");
        this.nullableListOfAllowedAuthMethodsAdapter.toJson(pp6Var, updateRequest.getAllowedAuthMethods());
        pp6Var.p("mfa_methods");
        this.nullableMfaMethodsAdapter.toJson(pp6Var, updateRequest.getMfaMethods());
        pp6Var.p("allowed_mfa_methods");
        this.nullableListOfMfaMethodAdapter.toJson(pp6Var, updateRequest.getAllowedMfaMethods());
        pp6Var.p("mfa_policy");
        this.nullableMfaPolicyAdapter.toJson(pp6Var, updateRequest.getMfaPolicy());
        pp6Var.p("rbac_email_implicit_role_assignments");
        this.nullableListOfStringAdapter.toJson(pp6Var, updateRequest.getRbacEmailImplicitRoleAssignments());
        pp6Var.p("defaultMfaMethod");
        this.nullableMfaMethodAdapter.toJson(pp6Var, updateRequest.getDefaultMfaMethod());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(60, "GeneratedJsonAdapter(B2BRequests.Organization.UpdateRequest)");
    }
}
