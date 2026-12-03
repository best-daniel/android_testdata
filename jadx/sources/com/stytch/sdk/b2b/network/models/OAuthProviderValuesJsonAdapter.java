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
public final class OAuthProviderValuesJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<OAuthProviderValues> constructorRef;
    private final cn6 listOfStringAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public OAuthProviderValuesJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("access_token", "id_token", "refresh_token", "scopes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "accessToken");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "idToken");
        this.listOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "scopes");
    }

    @Override // defpackage.cn6
    public OAuthProviderValues fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("accessToken", "access_token", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                list = (List) this.listOfStringAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("scopes", "scopes", ro6Var);
                }
                i &= -9;
            } else {
                continue;
            }
        }
        ro6Var.h();
        if (i == -15) {
            if (str == null) {
                throw lmc.f("accessToken", "access_token", ro6Var);
            }
            list.getClass();
            return new OAuthProviderValues(str, str2, str3, list);
        }
        Constructor<OAuthProviderValues> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = OAuthProviderValues.class.getDeclaredConstructor(String.class, String.class, String.class, List.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("accessToken", "access_token", ro6Var);
        }
        OAuthProviderValues oAuthProviderValuesNewInstance = declaredConstructor.newInstance(str, str2, str3, list, Integer.valueOf(i), null);
        oAuthProviderValuesNewInstance.getClass();
        return oAuthProviderValuesNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OAuthProviderValues oAuthProviderValues) {
        pp6Var.getClass();
        if (oAuthProviderValues == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("access_token");
        this.stringAdapter.toJson(pp6Var, oAuthProviderValues.getAccessToken());
        pp6Var.p("id_token");
        this.nullableStringAdapter.toJson(pp6Var, oAuthProviderValues.getIdToken());
        pp6Var.p("refresh_token");
        this.nullableStringAdapter.toJson(pp6Var, oAuthProviderValues.getRefreshToken());
        pp6Var.p("scopes");
        this.listOfStringAdapter.toJson(pp6Var, oAuthProviderValues.getScopes());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(41, "GeneratedJsonAdapter(OAuthProviderValues)");
    }
}
