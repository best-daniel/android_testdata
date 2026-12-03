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
public final class ConsumerRequests_OTP_SMSJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private volatile Constructor<ConsumerRequests.OTP.SMS> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableLocaleAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_OTP_SMSJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("phone_number", "expiration_minutes", "enable_autofill", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "phoneNumber");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "expirationMinutes");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "enableAutofill");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.OTP.SMS fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        Boolean bool = Boolean.FALSE;
        ro6Var.c();
        Boolean bool2 = bool;
        String str = null;
        Integer num = null;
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
                    throw lmc.l("phoneNumber", "phone_number", ro6Var);
                }
            } else if (iK == 1) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
            } else if (iK == 2) {
                bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool2 == null) {
                    throw lmc.l("enableAutofill", "enable_autofill", ro6Var);
                }
                i &= -5;
            } else if (iK == 3) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -13) {
            if (str != null) {
                return new ConsumerRequests.OTP.SMS(str, num, bool2.booleanValue(), locale);
            }
            throw lmc.f("phoneNumber", "phone_number", ro6Var);
        }
        Constructor<ConsumerRequests.OTP.SMS> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.OTP.SMS.class.getDeclaredConstructor(String.class, Integer.class, Boolean.TYPE, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("phoneNumber", "phone_number", ro6Var);
        }
        ConsumerRequests.OTP.SMS smsNewInstance = declaredConstructor.newInstance(str, num, bool2, locale, Integer.valueOf(i), null);
        smsNewInstance.getClass();
        return smsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.OTP.SMS sms) {
        pp6Var.getClass();
        if (sms == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("phone_number");
        this.stringAdapter.toJson(pp6Var, sms.getPhoneNumber());
        pp6Var.p("expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, sms.getExpirationMinutes());
        pp6Var.p("enable_autofill");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(sms.getEnableAutofill()));
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, sms.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(46, "GeneratedJsonAdapter(ConsumerRequests.OTP.SMS)");
    }
}
