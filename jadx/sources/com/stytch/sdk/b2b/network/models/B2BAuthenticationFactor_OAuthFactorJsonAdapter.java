package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BAuthenticationFactor_OAuthFactorJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BAuthenticationFactor.OAuthFactor> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BAuthenticationFactor_OAuthFactorJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("id", "email_id", "provider_subject", "provider_tenant_id");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "id");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "emailId");
    }

    @Override // defpackage.cn6
    public B2BAuthenticationFactor.OAuthFactor fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("id", "id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("providerSubject", "provider_subject", ro6Var);
                }
            } else if (iK == 3) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -11) {
            if (str == null) {
                throw lmc.f("id", "id", ro6Var);
            }
            if (str3 != null) {
                return new B2BAuthenticationFactor.OAuthFactor(str, str2, str3, str4);
            }
            throw lmc.f("providerSubject", "provider_subject", ro6Var);
        }
        Constructor<B2BAuthenticationFactor.OAuthFactor> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BAuthenticationFactor.OAuthFactor.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("id", "id", ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("providerSubject", "provider_subject", ro6Var);
        }
        B2BAuthenticationFactor.OAuthFactor oAuthFactorNewInstance = declaredConstructor.newInstance(str, str2, str3, str4, Integer.valueOf(i), null);
        oAuthFactorNewInstance.getClass();
        return oAuthFactorNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BAuthenticationFactor.OAuthFactor oAuthFactor) {
        pp6Var.getClass();
        if (oAuthFactor == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("id");
        this.stringAdapter.toJson(pp6Var, oAuthFactor.getId());
        pp6Var.p("email_id");
        this.nullableStringAdapter.toJson(pp6Var, oAuthFactor.getEmailId());
        pp6Var.p("provider_subject");
        this.stringAdapter.toJson(pp6Var, oAuthFactor.getProviderSubject());
        pp6Var.p("provider_tenant_id");
        this.nullableStringAdapter.toJson(pp6Var, oAuthFactor.getProviderTenantId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(57, "GeneratedJsonAdapter(B2BAuthenticationFactor.OAuthFactor)");
    }
}
