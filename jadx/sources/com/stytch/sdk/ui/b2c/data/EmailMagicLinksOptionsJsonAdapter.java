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
public final class EmailMagicLinksOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<EmailMagicLinksOptions> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public EmailMagicLinksOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("loginExpirationMinutes", "signupExpirationMinutes", "loginTemplateId", "signupTemplateId");
        fn4 fn4Var = fn4.a;
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "loginExpirationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginTemplateId");
    }

    @Override // defpackage.cn6
    public EmailMagicLinksOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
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
            } else if (iK == 3) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -16) {
            return new EmailMagicLinksOptions(num, num2, str, str2);
        }
        Constructor<EmailMagicLinksOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = EmailMagicLinksOptions.class.getDeclaredConstructor(Integer.class, Integer.class, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        EmailMagicLinksOptions emailMagicLinksOptionsNewInstance = declaredConstructor.newInstance(num, num2, str, str2, Integer.valueOf(i), null);
        emailMagicLinksOptionsNewInstance.getClass();
        return emailMagicLinksOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, EmailMagicLinksOptions emailMagicLinksOptions) {
        pp6Var.getClass();
        if (emailMagicLinksOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("loginExpirationMinutes");
        this.nullableIntAdapter.toJson(pp6Var, emailMagicLinksOptions.getLoginExpirationMinutes());
        pp6Var.p("signupExpirationMinutes");
        this.nullableIntAdapter.toJson(pp6Var, emailMagicLinksOptions.getSignupExpirationMinutes());
        pp6Var.p("loginTemplateId");
        this.nullableStringAdapter.toJson(pp6Var, emailMagicLinksOptions.getLoginTemplateId());
        pp6Var.p("signupTemplateId");
        this.nullableStringAdapter.toJson(pp6Var, emailMagicLinksOptions.getSignupTemplateId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(44, "GeneratedJsonAdapter(EmailMagicLinksOptions)");
    }
}
