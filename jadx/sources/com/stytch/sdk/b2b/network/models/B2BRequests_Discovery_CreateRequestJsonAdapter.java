package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class B2BRequests_Discovery_CreateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Discovery.CreateRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableAuthMethodsAdapter;
    private final cn6 nullableEmailInvitesAdapter;
    private final cn6 nullableEmailJitProvisioningAdapter;
    private final cn6 nullableListOfAllowedAuthMethodsAdapter;
    private final cn6 nullableListOfStringAdapter;
    private final cn6 nullableSsoJitProvisioningAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_Discovery_CreateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a(ConstantsKt.PREFERENCES_NAME_IST, "session_duration_minutes", "organization_name", "organization_slug", "organization_logo_url", "sso_jit_provisioning", "email_allowed_domains", "email_jit_provisioning", "email_invites", "auth_methods", "allowed_auth_methods");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableSsoJitProvisioningAdapter = m18Var.a(SsoJitProvisioning.class, fn4Var, "ssoJitProvisioning");
        this.nullableListOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "emailAllowedDomains");
        this.nullableEmailJitProvisioningAdapter = m18Var.a(EmailJitProvisioning.class, fn4Var, "emailJitProvisioning");
        this.nullableEmailInvitesAdapter = m18Var.a(EmailInvites.class, fn4Var, "emailInvites");
        this.nullableAuthMethodsAdapter = m18Var.a(AuthMethods.class, fn4Var, "authMethods");
        this.nullableListOfAllowedAuthMethodsAdapter = m18Var.a(idf.i(List.class, AllowedAuthMethods.class), fn4Var, "allowedAuthMethods");
    }

    @Override // defpackage.cn6
    public B2BRequests.Discovery.CreateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        byte b = -1;
        String str = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        SsoJitProvisioning ssoJitProvisioning = null;
        List list = null;
        EmailJitProvisioning emailJitProvisioning = null;
        EmailInvites emailInvites = null;
        AuthMethods authMethods = null;
        List list2 = null;
        while (ro6Var.l()) {
            String str5 = str;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    b = -2;
                    continue;
                case 1:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    break;
                case 2:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 3:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 4:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 5:
                    ssoJitProvisioning = (SsoJitProvisioning) this.nullableSsoJitProvisioningAdapter.fromJson(ro6Var);
                    break;
                case 6:
                    list = (List) this.nullableListOfStringAdapter.fromJson(ro6Var);
                    break;
                case 7:
                    emailJitProvisioning = (EmailJitProvisioning) this.nullableEmailJitProvisioningAdapter.fromJson(ro6Var);
                    break;
                case 8:
                    emailInvites = (EmailInvites) this.nullableEmailInvitesAdapter.fromJson(ro6Var);
                    break;
                case 9:
                    authMethods = (AuthMethods) this.nullableAuthMethodsAdapter.fromJson(ro6Var);
                    break;
                case 10:
                    list2 = (List) this.nullableListOfAllowedAuthMethodsAdapter.fromJson(ro6Var);
                    break;
            }
            str = str5;
        }
        String str6 = str;
        ro6Var.h();
        if (b == -2) {
            if (num == null) {
                throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
            EmailInvites emailInvites2 = emailInvites;
            EmailJitProvisioning emailJitProvisioning2 = emailJitProvisioning;
            List list3 = list;
            SsoJitProvisioning ssoJitProvisioning2 = ssoJitProvisioning;
            String str7 = str4;
            return new B2BRequests.Discovery.CreateRequest(str6, num.intValue(), str2, str3, str7, ssoJitProvisioning2, list3, emailJitProvisioning2, emailInvites2, authMethods, list2);
        }
        String str8 = str3;
        String str9 = str2;
        EmailInvites emailInvites3 = emailInvites;
        EmailJitProvisioning emailJitProvisioning3 = emailJitProvisioning;
        List list4 = list;
        SsoJitProvisioning ssoJitProvisioning3 = ssoJitProvisioning;
        String str10 = str4;
        Constructor<B2BRequests.Discovery.CreateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = B2BRequests.Discovery.CreateRequest.class.getDeclaredConstructor(String.class, cls2, String.class, String.class, String.class, SsoJitProvisioning.class, List.class, EmailJitProvisioning.class, EmailInvites.class, AuthMethods.class, List.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<B2BRequests.Discovery.CreateRequest> constructor = declaredConstructor;
        if (num == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        B2BRequests.Discovery.CreateRequest createRequestNewInstance = constructor.newInstance(str6, num, str9, str8, str10, ssoJitProvisioning3, list4, emailJitProvisioning3, emailInvites3, authMethods, list2, Integer.valueOf(b), null);
        createRequestNewInstance.getClass();
        return createRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Discovery.CreateRequest createRequest) {
        pp6Var.getClass();
        if (createRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, createRequest.getIntermediateSessionToken());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(createRequest.getSessionDurationMinutes()));
        pp6Var.p("organization_name");
        this.nullableStringAdapter.toJson(pp6Var, createRequest.getOrganizationName());
        pp6Var.p("organization_slug");
        this.nullableStringAdapter.toJson(pp6Var, createRequest.getOrganizationSlug());
        pp6Var.p("organization_logo_url");
        this.nullableStringAdapter.toJson(pp6Var, createRequest.getOrganizationLogoUrl());
        pp6Var.p("sso_jit_provisioning");
        this.nullableSsoJitProvisioningAdapter.toJson(pp6Var, createRequest.getSsoJitProvisioning());
        pp6Var.p("email_allowed_domains");
        this.nullableListOfStringAdapter.toJson(pp6Var, createRequest.getEmailAllowedDomains());
        pp6Var.p("email_jit_provisioning");
        this.nullableEmailJitProvisioningAdapter.toJson(pp6Var, createRequest.getEmailJitProvisioning());
        pp6Var.p("email_invites");
        this.nullableEmailInvitesAdapter.toJson(pp6Var, createRequest.getEmailInvites());
        pp6Var.p("auth_methods");
        this.nullableAuthMethodsAdapter.toJson(pp6Var, createRequest.getAuthMethods());
        pp6Var.p("allowed_auth_methods");
        this.nullableListOfAllowedAuthMethodsAdapter.toJson(pp6Var, createRequest.getAllowedAuthMethods());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(57, "GeneratedJsonAdapter(B2BRequests.Discovery.CreateRequest)");
    }
}
