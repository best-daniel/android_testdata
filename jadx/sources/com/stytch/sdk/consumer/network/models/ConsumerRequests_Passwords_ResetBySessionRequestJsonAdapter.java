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
public final class ConsumerRequests_Passwords_ResetBySessionRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.Passwords.ResetBySessionRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableLocaleAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_Passwords_ResetBySessionRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("password", "session_duration_minutes", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "password");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.Passwords.ResetBySessionRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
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
                    throw lmc.l("password", "password", ro6Var);
                }
            } else if (iK == 1) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
            } else if (iK == 2) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i = -5;
            }
        }
        ro6Var.h();
        if (i == -5) {
            if (str == null) {
                throw lmc.f("password", "password", ro6Var);
            }
            if (num != null) {
                return new ConsumerRequests.Passwords.ResetBySessionRequest(str, num.intValue(), locale);
            }
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        Constructor<ConsumerRequests.Passwords.ResetBySessionRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = ConsumerRequests.Passwords.ResetBySessionRequest.class.getDeclaredConstructor(String.class, cls2, Locale.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("password", "password", ro6Var);
        }
        if (num == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        ConsumerRequests.Passwords.ResetBySessionRequest resetBySessionRequestNewInstance = declaredConstructor.newInstance(str, num, locale, Integer.valueOf(i), null);
        resetBySessionRequestNewInstance.getClass();
        return resetBySessionRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.Passwords.ResetBySessionRequest resetBySessionRequest) {
        pp6Var.getClass();
        if (resetBySessionRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("password");
        this.stringAdapter.toJson(pp6Var, resetBySessionRequest.getPassword());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(resetBySessionRequest.getSessionDurationMinutes()));
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetBySessionRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(70, "GeneratedJsonAdapter(ConsumerRequests.Passwords.ResetBySessionRequest)");
    }
}
