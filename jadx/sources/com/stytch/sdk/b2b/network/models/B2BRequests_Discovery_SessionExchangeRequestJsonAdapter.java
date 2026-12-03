package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class B2BRequests_Discovery_SessionExchangeRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Discovery.SessionExchangeRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Discovery_SessionExchangeRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a(ConstantsKt.PREFERENCES_NAME_IST, "organization_id", "session_duration_minutes");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public B2BRequests.Discovery.SessionExchangeRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Integer num = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i = -2;
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("organizationId", "organization_id", ro6Var);
                }
            } else if (iK == 2 && (num = (Integer) this.intAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
        }
        ro6Var.h();
        if (i == -2) {
            if (str2 == null) {
                throw lmc.f("organizationId", "organization_id", ro6Var);
            }
            if (num != null) {
                return new B2BRequests.Discovery.SessionExchangeRequest(str, str2, num.intValue());
            }
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        Constructor<B2BRequests.Discovery.SessionExchangeRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = B2BRequests.Discovery.SessionExchangeRequest.class.getDeclaredConstructor(String.class, String.class, cls, cls, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str2 == null) {
            throw lmc.f("organizationId", "organization_id", ro6Var);
        }
        if (num == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        B2BRequests.Discovery.SessionExchangeRequest sessionExchangeRequestNewInstance = declaredConstructor.newInstance(str, str2, num, Integer.valueOf(i), null);
        sessionExchangeRequestNewInstance.getClass();
        return sessionExchangeRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Discovery.SessionExchangeRequest sessionExchangeRequest) {
        pp6Var.getClass();
        if (sessionExchangeRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, sessionExchangeRequest.getIntermediateSessionToken());
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, sessionExchangeRequest.getOrganizationId());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(sessionExchangeRequest.getSessionDurationMinutes()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(66, "GeneratedJsonAdapter(B2BRequests.Discovery.SessionExchangeRequest)");
    }
}
