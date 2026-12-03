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
public final class B2BSearchMemberResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BSearchMemberResponseData> constructorRef;
    private final cn6 nullableInternalMemberDataAdapter;
    private final po6 options;

    public B2BSearchMemberResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("member");
        this.nullableInternalMemberDataAdapter = m18Var.a(InternalMemberData.class, fn4.a, "member");
    }

    @Override // defpackage.cn6
    public B2BSearchMemberResponseData fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        InternalMemberData internalMemberData = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                internalMemberData = (InternalMemberData) this.nullableInternalMemberDataAdapter.fromJson(ro6Var);
                i = -2;
            }
        }
        ro6Var.h();
        if (i == -2) {
            return new B2BSearchMemberResponseData(internalMemberData);
        }
        Constructor<B2BSearchMemberResponseData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BSearchMemberResponseData.class.getDeclaredConstructor(InternalMemberData.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BSearchMemberResponseData b2BSearchMemberResponseDataNewInstance = declaredConstructor.newInstance(internalMemberData, Integer.valueOf(i), null);
        b2BSearchMemberResponseDataNewInstance.getClass();
        return b2BSearchMemberResponseDataNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSearchMemberResponseData b2BSearchMemberResponseData) {
        pp6Var.getClass();
        if (b2BSearchMemberResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("member");
        this.nullableInternalMemberDataAdapter.toJson(pp6Var, b2BSearchMemberResponseData.getMember());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(49, "GeneratedJsonAdapter(B2BSearchMemberResponseData)");
    }
}
