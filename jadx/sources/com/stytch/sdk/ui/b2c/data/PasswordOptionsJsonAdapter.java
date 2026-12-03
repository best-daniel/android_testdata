package com.stytch.sdk.ui.b2c.data;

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
public final class PasswordOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<PasswordOptions> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public PasswordOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("loginExpirationMinutes", "resetPasswordExpirationMinutes", "resetPasswordTemplateId");
        fn4 fn4Var = fn4.a;
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "loginExpirationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "resetPasswordTemplateId");
    }

    @Override // defpackage.cn6
    public PasswordOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        Integer num2 = null;
        String str = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                i &= -2;
            } else if (iK == 1) {
                num2 = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -5;
            }
        }
        ro6Var.h();
        if (i == -8) {
            return new PasswordOptions(num, num2, str);
        }
        Constructor<PasswordOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = PasswordOptions.class.getDeclaredConstructor(Integer.class, Integer.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        PasswordOptions passwordOptionsNewInstance = declaredConstructor.newInstance(num, num2, str, Integer.valueOf(i), null);
        passwordOptionsNewInstance.getClass();
        return passwordOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, PasswordOptions passwordOptions) {
        pp6Var.getClass();
        if (passwordOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("loginExpirationMinutes");
        this.nullableIntAdapter.toJson(pp6Var, passwordOptions.getLoginExpirationMinutes());
        pp6Var.p("resetPasswordExpirationMinutes");
        this.nullableIntAdapter.toJson(pp6Var, passwordOptions.getResetPasswordExpirationMinutes());
        pp6Var.p("resetPasswordTemplateId");
        this.nullableStringAdapter.toJson(pp6Var, passwordOptions.getResetPasswordTemplateId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(PasswordOptions)");
    }
}
