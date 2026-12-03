package com.stytch.sdk.b2b.network.models;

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
public final class B2BRequests_OTP_Email_Discovery_SendRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.OTP.Email.Discovery.SendRequest> constructorRef;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_OTP_Email_Discovery_SendRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "login_template_id", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "emailAddress");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginTemplateId");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.OTP.Email.Discovery.SendRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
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
                    throw lmc.l("emailAddress", "email_address", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i &= -5;
            }
        }
        ro6Var.h();
        if (i == -7) {
            if (str != null) {
                return new B2BRequests.OTP.Email.Discovery.SendRequest(str, str2, locale);
            }
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        Constructor<B2BRequests.OTP.Email.Discovery.SendRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.OTP.Email.Discovery.SendRequest.class.getDeclaredConstructor(String.class, String.class, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        B2BRequests.OTP.Email.Discovery.SendRequest sendRequestNewInstance = declaredConstructor.newInstance(str, str2, locale, Integer.valueOf(i), null);
        sendRequestNewInstance.getClass();
        return sendRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.OTP.Email.Discovery.SendRequest sendRequest) {
        pp6Var.getClass();
        if (sendRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, sendRequest.getEmailAddress());
        pp6Var.p("login_template_id");
        this.nullableStringAdapter.toJson(pp6Var, sendRequest.getLoginTemplateId());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, sendRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(65, "GeneratedJsonAdapter(B2BRequests.OTP.Email.Discovery.SendRequest)");
    }
}
