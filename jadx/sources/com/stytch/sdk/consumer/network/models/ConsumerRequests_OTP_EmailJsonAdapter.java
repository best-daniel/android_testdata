package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.Locale;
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
public final class ConsumerRequests_OTP_EmailJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.OTP.Email> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_OTP_EmailJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email", "expiration_minutes", "login_template_id", "signup_template_id", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "email");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "expirationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginTemplateId");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.OTP.Email fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        Locale locale = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("email", "email", ro6Var);
                }
            } else if (iK == 1) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
            } else if (iK == 2) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 3) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 4) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i = -17;
            }
        }
        ro6Var.h();
        if (i == -17) {
            Locale locale2 = locale;
            String str4 = str3;
            String str5 = str2;
            Integer num2 = num;
            String str6 = str;
            if (str6 != null) {
                return new ConsumerRequests.OTP.Email(str6, num2, str5, str4, locale2);
            }
            throw lmc.f("email", "email", ro6Var);
        }
        Locale locale3 = locale;
        String str7 = str3;
        String str8 = str2;
        Integer num3 = num;
        String str9 = str;
        Constructor<ConsumerRequests.OTP.Email> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.OTP.Email.class.getDeclaredConstructor(String.class, Integer.class, String.class, String.class, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str9 == null) {
            throw lmc.f("email", "email", ro6Var);
        }
        ConsumerRequests.OTP.Email emailNewInstance = declaredConstructor.newInstance(str9, num3, str8, str7, locale3, Integer.valueOf(i), null);
        emailNewInstance.getClass();
        return emailNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.OTP.Email email) {
        pp6Var.getClass();
        if (email == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email");
        this.stringAdapter.toJson(pp6Var, email.getEmail());
        pp6Var.p("expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, email.getExpirationMinutes());
        pp6Var.p("login_template_id");
        this.nullableStringAdapter.toJson(pp6Var, email.getLoginTemplateId());
        pp6Var.p("signup_template_id");
        this.nullableStringAdapter.toJson(pp6Var, email.getSignupTemplateId());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, email.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(48, "GeneratedJsonAdapter(ConsumerRequests.OTP.Email)");
    }
}
