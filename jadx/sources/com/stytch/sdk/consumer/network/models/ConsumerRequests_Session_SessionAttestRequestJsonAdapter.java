package com.stytch.sdk.consumer.network.models;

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
public final class ConsumerRequests_Session_SessionAttestRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.Session.SessionAttestRequest> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_Session_SessionAttestRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("profile_id", ConstantsKt.QUERY_TOKEN, "session_duration_minutes", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "profileId");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "sessionDurationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "sessionJwt");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.Session.SessionAttestRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("profileId", "profile_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
                }
            } else if (iK == 2) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            } else if (iK == 4) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -29) {
            String str5 = str4;
            String str6 = str3;
            Integer num2 = num;
            String str7 = str2;
            String str8 = str;
            if (str8 == null) {
                throw lmc.f("profileId", "profile_id", ro6Var);
            }
            if (str7 != null) {
                return new ConsumerRequests.Session.SessionAttestRequest(str8, str7, num2, str6, str5);
            }
            throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
        }
        String str9 = str4;
        String str10 = str3;
        Integer num3 = num;
        String str11 = str2;
        String str12 = str;
        Constructor<ConsumerRequests.Session.SessionAttestRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.Session.SessionAttestRequest.class.getDeclaredConstructor(String.class, String.class, Integer.class, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str12 == null) {
            throw lmc.f("profileId", "profile_id", ro6Var);
        }
        if (str11 == null) {
            throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
        }
        ConsumerRequests.Session.SessionAttestRequest sessionAttestRequestNewInstance = declaredConstructor.newInstance(str12, str11, num3, str10, str9, Integer.valueOf(i), null);
        sessionAttestRequestNewInstance.getClass();
        return sessionAttestRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.Session.SessionAttestRequest sessionAttestRequest) {
        pp6Var.getClass();
        if (sessionAttestRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("profile_id");
        this.stringAdapter.toJson(pp6Var, sessionAttestRequest.getProfileId());
        pp6Var.p(ConstantsKt.QUERY_TOKEN);
        this.stringAdapter.toJson(pp6Var, sessionAttestRequest.getToken());
        pp6Var.p("session_duration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, sessionAttestRequest.getSessionDurationMinutes());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.nullableStringAdapter.toJson(pp6Var, sessionAttestRequest.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.nullableStringAdapter.toJson(pp6Var, sessionAttestRequest.getSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(67, "GeneratedJsonAdapter(ConsumerRequests.Session.SessionAttestRequest)");
    }
}
