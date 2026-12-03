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
public final class B2BRequests_SSO_SAMLCreateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.SSO.SAMLCreateRequest> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_SSO_SAMLCreateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("display_name");
        this.nullableStringAdapter = m18Var.a(String.class, fn4.a, "displayName");
    }

    @Override // defpackage.cn6
    public B2BRequests.SSO.SAMLCreateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i = -2;
            }
        }
        ro6Var.h();
        if (i == -2) {
            return new B2BRequests.SSO.SAMLCreateRequest(str);
        }
        Constructor<B2BRequests.SSO.SAMLCreateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.SSO.SAMLCreateRequest.class.getDeclaredConstructor(String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BRequests.SSO.SAMLCreateRequest sAMLCreateRequestNewInstance = declaredConstructor.newInstance(str, Integer.valueOf(i), null);
        sAMLCreateRequestNewInstance.getClass();
        return sAMLCreateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SSO.SAMLCreateRequest sAMLCreateRequest) {
        pp6Var.getClass();
        if (sAMLCreateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("display_name");
        this.nullableStringAdapter.toJson(pp6Var, sAMLCreateRequest.getDisplayName());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(55, "GeneratedJsonAdapter(B2BRequests.SSO.SAMLCreateRequest)");
    }
}
