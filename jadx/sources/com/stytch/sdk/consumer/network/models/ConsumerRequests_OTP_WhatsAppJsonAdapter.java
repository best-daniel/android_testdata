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
public final class ConsumerRequests_OTP_WhatsAppJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.OTP.WhatsApp> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableLocaleAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_OTP_WhatsAppJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("phone_number", "expiration_minutes", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "phoneNumber");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "expirationMinutes");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.OTP.WhatsApp fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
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
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i = -5;
            }
        }
        ro6Var.h();
        if (i == -5) {
            if (str != null) {
                return new ConsumerRequests.OTP.WhatsApp(str, num, locale);
            }
            throw lmc.f("phoneNumber", "phone_number", ro6Var);
        }
        Constructor<ConsumerRequests.OTP.WhatsApp> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.OTP.WhatsApp.class.getDeclaredConstructor(String.class, Integer.class, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("phoneNumber", "phone_number", ro6Var);
        }
        ConsumerRequests.OTP.WhatsApp whatsAppNewInstance = declaredConstructor.newInstance(str, num, locale, Integer.valueOf(i), null);
        whatsAppNewInstance.getClass();
        return whatsAppNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.OTP.WhatsApp whatsApp) {
        pp6Var.getClass();
        if (whatsApp == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("phone_number");
        this.stringAdapter.toJson(pp6Var, whatsApp.getPhoneNumber());
        pp6Var.p("expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, whatsApp.getExpirationMinutes());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, whatsApp.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(51, "GeneratedJsonAdapter(ConsumerRequests.OTP.WhatsApp)");
    }
}
