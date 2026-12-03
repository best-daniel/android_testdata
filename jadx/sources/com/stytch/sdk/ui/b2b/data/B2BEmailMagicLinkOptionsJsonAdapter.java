package com.stytch.sdk.ui.b2b.data;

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
public final class B2BEmailMagicLinkOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BEmailMagicLinkOptions> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BEmailMagicLinkOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("loginTemplateId", "signupTemplateId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4.a, "loginTemplateId");
    }

    @Override // defpackage.cn6
    public B2BEmailMagicLinkOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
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
            }
        }
        ro6Var.h();
        if (i == -4) {
            return new B2BEmailMagicLinkOptions(str, str2);
        }
        Constructor<B2BEmailMagicLinkOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BEmailMagicLinkOptions.class.getDeclaredConstructor(String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BEmailMagicLinkOptions b2BEmailMagicLinkOptionsNewInstance = declaredConstructor.newInstance(str, str2, Integer.valueOf(i), null);
        b2BEmailMagicLinkOptionsNewInstance.getClass();
        return b2BEmailMagicLinkOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions) {
        pp6Var.getClass();
        if (b2BEmailMagicLinkOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("loginTemplateId");
        this.nullableStringAdapter.toJson(pp6Var, b2BEmailMagicLinkOptions.getLoginTemplateId());
        pp6Var.p("signupTemplateId");
        this.nullableStringAdapter.toJson(pp6Var, b2BEmailMagicLinkOptions.getSignupTemplateId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(46, "GeneratedJsonAdapter(B2BEmailMagicLinkOptions)");
    }
}
