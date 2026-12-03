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
public final class B2BRequests_Session_ExchangeRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Session.ExchangeRequest> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableLocaleAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Session_ExchangeRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "locale", "session_duration_minutes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public B2BRequests.Session.ExchangeRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Locale locale = null;
        Integer num = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("organizationId", "organization_id", ro6Var);
                }
            } else if (iK == 1) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                i &= -5;
            }
        }
        ro6Var.h();
        if (i == -7) {
            if (str != null) {
                return new B2BRequests.Session.ExchangeRequest(str, locale, num);
            }
            throw lmc.f("organizationId", "organization_id", ro6Var);
        }
        Constructor<B2BRequests.Session.ExchangeRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Session.ExchangeRequest.class.getDeclaredConstructor(String.class, Locale.class, Integer.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("organizationId", "organization_id", ro6Var);
        }
        B2BRequests.Session.ExchangeRequest exchangeRequestNewInstance = declaredConstructor.newInstance(str, locale, num, Integer.valueOf(i), null);
        exchangeRequestNewInstance.getClass();
        return exchangeRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Session.ExchangeRequest exchangeRequest) {
        pp6Var.getClass();
        if (exchangeRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, exchangeRequest.getOrganizationId());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, exchangeRequest.getLocale());
        pp6Var.p("session_duration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, exchangeRequest.getSessionDurationMinutes());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(57, "GeneratedJsonAdapter(B2BRequests.Session.ExchangeRequest)");
    }
}
