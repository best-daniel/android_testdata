package com.stytch.sdk.ui.b2c.data;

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
public final class OAuthOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<OAuthOptions> constructorRef;
    private final cn6 listOfOAuthProviderAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public OAuthOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("loginRedirectURL", "signupRedirectURL", "providers");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginRedirectURL");
        this.listOfOAuthProviderAdapter = m18Var.a(idf.i(List.class, OAuthProvider.class), fn4Var, "providers");
    }

    @Override // defpackage.cn6
    public OAuthOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        List list = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -2;
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                list = (List) this.listOfOAuthProviderAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("providers", "providers", ro6Var);
                }
                i &= -5;
            } else {
                continue;
            }
        }
        ro6Var.h();
        if (i == -8) {
            list.getClass();
            return new OAuthOptions(str, str2, list);
        }
        Constructor<OAuthOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = OAuthOptions.class.getDeclaredConstructor(String.class, String.class, List.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        OAuthOptions oAuthOptionsNewInstance = declaredConstructor.newInstance(str, str2, list, Integer.valueOf(i), null);
        oAuthOptionsNewInstance.getClass();
        return oAuthOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OAuthOptions oAuthOptions) {
        pp6Var.getClass();
        if (oAuthOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("loginRedirectURL");
        this.nullableStringAdapter.toJson(pp6Var, oAuthOptions.getLoginRedirectURL());
        pp6Var.p("signupRedirectURL");
        this.nullableStringAdapter.toJson(pp6Var, oAuthOptions.getSignupRedirectURL());
        pp6Var.p("providers");
        this.listOfOAuthProviderAdapter.toJson(pp6Var, oAuthOptions.getProviders());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(34, "GeneratedJsonAdapter(OAuthOptions)");
    }
}
