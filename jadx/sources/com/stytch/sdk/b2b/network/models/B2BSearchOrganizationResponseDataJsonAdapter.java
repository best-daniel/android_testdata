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
public final class B2BSearchOrganizationResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BSearchOrganizationResponseData> constructorRef;
    private final cn6 nullableInternalOrganizationDataAdapter;
    private final po6 options;

    public B2BSearchOrganizationResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization");
        this.nullableInternalOrganizationDataAdapter = m18Var.a(InternalOrganizationData.class, fn4.a, "organization");
    }

    @Override // defpackage.cn6
    public B2BSearchOrganizationResponseData fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        InternalOrganizationData internalOrganizationData = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                internalOrganizationData = (InternalOrganizationData) this.nullableInternalOrganizationDataAdapter.fromJson(ro6Var);
                i = -2;
            }
        }
        ro6Var.h();
        if (i == -2) {
            return new B2BSearchOrganizationResponseData(internalOrganizationData);
        }
        Constructor<B2BSearchOrganizationResponseData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BSearchOrganizationResponseData.class.getDeclaredConstructor(InternalOrganizationData.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BSearchOrganizationResponseData b2BSearchOrganizationResponseDataNewInstance = declaredConstructor.newInstance(internalOrganizationData, Integer.valueOf(i), null);
        b2BSearchOrganizationResponseDataNewInstance.getClass();
        return b2BSearchOrganizationResponseDataNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSearchOrganizationResponseData b2BSearchOrganizationResponseData) {
        pp6Var.getClass();
        if (b2BSearchOrganizationResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization");
        this.nullableInternalOrganizationDataAdapter.toJson(pp6Var, b2BSearchOrganizationResponseData.getOrganization());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(55, "GeneratedJsonAdapter(B2BSearchOrganizationResponseData)");
    }
}
