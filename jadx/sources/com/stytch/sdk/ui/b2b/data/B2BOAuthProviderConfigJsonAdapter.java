package com.stytch.sdk.ui.b2b.data;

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
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BOAuthProviderConfigJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 b2BOAuthProvidersAdapter;
    private volatile Constructor<B2BOAuthProviderConfig> constructorRef;
    private final cn6 listOfStringAdapter;
    private final cn6 mapOfStringStringAdapter;
    private final po6 options;

    public B2BOAuthProviderConfigJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("type", "customScopes", "providerParams");
        fn4 fn4Var = fn4.a;
        this.b2BOAuthProvidersAdapter = m18Var.a(B2BOAuthProviders.class, fn4Var, "type");
        this.listOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "customScopes");
        this.mapOfStringStringAdapter = m18Var.a(idf.i(Map.class, String.class, String.class), fn4Var, "providerParams");
    }

    @Override // defpackage.cn6
    public B2BOAuthProviderConfig fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        B2BOAuthProviders b2BOAuthProviders = null;
        List list = null;
        Map map = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                b2BOAuthProviders = (B2BOAuthProviders) this.b2BOAuthProvidersAdapter.fromJson(ro6Var);
                if (b2BOAuthProviders == null) {
                    throw lmc.l("type", "type", ro6Var);
                }
            } else if (iK == 1) {
                list = (List) this.listOfStringAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("customScopes", "customScopes", ro6Var);
                }
                i &= -3;
            } else if (iK == 2) {
                map = (Map) this.mapOfStringStringAdapter.fromJson(ro6Var);
                if (map == null) {
                    throw lmc.l("providerParams", "providerParams", ro6Var);
                }
                i &= -5;
            } else {
                continue;
            }
        }
        ro6Var.h();
        if (i == -7) {
            if (b2BOAuthProviders == null) {
                throw lmc.f("type", "type", ro6Var);
            }
            list.getClass();
            map.getClass();
            return new B2BOAuthProviderConfig(b2BOAuthProviders, list, map);
        }
        Constructor<B2BOAuthProviderConfig> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BOAuthProviderConfig.class.getDeclaredConstructor(B2BOAuthProviders.class, List.class, Map.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (b2BOAuthProviders == null) {
            throw lmc.f("type", "type", ro6Var);
        }
        B2BOAuthProviderConfig b2BOAuthProviderConfigNewInstance = declaredConstructor.newInstance(b2BOAuthProviders, list, map, Integer.valueOf(i), null);
        b2BOAuthProviderConfigNewInstance.getClass();
        return b2BOAuthProviderConfigNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BOAuthProviderConfig b2BOAuthProviderConfig) {
        pp6Var.getClass();
        if (b2BOAuthProviderConfig == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("type");
        this.b2BOAuthProvidersAdapter.toJson(pp6Var, b2BOAuthProviderConfig.getType());
        pp6Var.p("customScopes");
        this.listOfStringAdapter.toJson(pp6Var, b2BOAuthProviderConfig.getCustomScopes());
        pp6Var.p("providerParams");
        this.mapOfStringStringAdapter.toJson(pp6Var, b2BOAuthProviderConfig.getProviderParams());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(44, "GeneratedJsonAdapter(B2BOAuthProviderConfig)");
    }
}
