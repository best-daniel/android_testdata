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
public final class ProviderJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<Provider> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ProviderJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("provider_subject", "provider_type", "profile_picture_url");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "providerSubject");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "profilePictureUrl");
    }

    @Override // defpackage.cn6
    public Provider fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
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
                    throw lmc.l("providerSubject", "provider_subject", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("providerType", "provider_type", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i = -5;
            }
        }
        ro6Var.h();
        if (i == -5) {
            if (str == null) {
                throw lmc.f("providerSubject", "provider_subject", ro6Var);
            }
            if (str2 != null) {
                return new Provider(str, str2, str3);
            }
            throw lmc.f("providerType", "provider_type", ro6Var);
        }
        Constructor<Provider> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = Provider.class.getDeclaredConstructor(String.class, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("providerSubject", "provider_subject", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("providerType", "provider_type", ro6Var);
        }
        Provider providerNewInstance = declaredConstructor.newInstance(str, str2, str3, Integer.valueOf(i), null);
        providerNewInstance.getClass();
        return providerNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, Provider provider) {
        pp6Var.getClass();
        if (provider == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("provider_subject");
        this.stringAdapter.toJson(pp6Var, provider.getProviderSubject());
        pp6Var.p("provider_type");
        this.stringAdapter.toJson(pp6Var, provider.getProviderType());
        pp6Var.p("profile_picture_url");
        this.nullableStringAdapter.toJson(pp6Var, provider.getProfilePictureUrl());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(30, "GeneratedJsonAdapter(Provider)");
    }
}
