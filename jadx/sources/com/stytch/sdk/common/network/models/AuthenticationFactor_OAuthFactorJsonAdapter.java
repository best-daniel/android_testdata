package com.stytch.sdk.common.network.models;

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
public final class AuthenticationFactor_OAuthFactorJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<AuthenticationFactor.OAuthFactor> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public AuthenticationFactor_OAuthFactorJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("id", "email_id", "provider_subject");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "id");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "emailId");
    }

    @Override // defpackage.cn6
    public AuthenticationFactor.OAuthFactor fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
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
                i = -3;
            } else if (iK == 2 && (str3 = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("providerSubject", "provider_subject", ro6Var);
            }
        }
        ro6Var.h();
        if (i == -3) {
            if (str == null) {
                throw lmc.f("id", "id", ro6Var);
            }
            if (str3 != null) {
                return new AuthenticationFactor.OAuthFactor(str, str2, str3);
            }
            throw lmc.f("providerSubject", "provider_subject", ro6Var);
        }
        Constructor<AuthenticationFactor.OAuthFactor> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = AuthenticationFactor.OAuthFactor.class.getDeclaredConstructor(String.class, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("id", "id", ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("providerSubject", "provider_subject", ro6Var);
        }
        AuthenticationFactor.OAuthFactor oAuthFactorNewInstance = declaredConstructor.newInstance(str, str2, str3, Integer.valueOf(i), null);
        oAuthFactorNewInstance.getClass();
        return oAuthFactorNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, AuthenticationFactor.OAuthFactor oAuthFactor) {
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
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(54, "GeneratedJsonAdapter(AuthenticationFactor.OAuthFactor)");
    }
}
