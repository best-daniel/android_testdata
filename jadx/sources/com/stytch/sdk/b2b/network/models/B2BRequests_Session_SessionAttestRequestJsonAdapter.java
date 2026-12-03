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
public final class B2BRequests_Session_SessionAttestRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Session.SessionAttestRequest> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Session_SessionAttestRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("profile_id", ConstantsKt.QUERY_TOKEN, "organization_id", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "profileId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
    }

    @Override // defpackage.cn6
    public B2BRequests.Session.SessionAttestRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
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
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            } else if (iK == 4) {
                str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -29) {
            String str6 = str5;
            String str7 = str4;
            String str8 = str3;
            String str9 = str2;
            String str10 = str;
            if (str10 == null) {
                throw lmc.f("profileId", "profile_id", ro6Var);
            }
            if (str9 != null) {
                return new B2BRequests.Session.SessionAttestRequest(str10, str9, str8, str7, str6);
            }
            throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
        }
        String str11 = str5;
        String str12 = str4;
        String str13 = str3;
        String str14 = str2;
        String str15 = str;
        Constructor<B2BRequests.Session.SessionAttestRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Session.SessionAttestRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str15 == null) {
            throw lmc.f("profileId", "profile_id", ro6Var);
        }
        if (str14 == null) {
            throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
        }
        B2BRequests.Session.SessionAttestRequest sessionAttestRequestNewInstance = declaredConstructor.newInstance(str15, str14, str13, str12, str11, Integer.valueOf(i), null);
        sessionAttestRequestNewInstance.getClass();
        return sessionAttestRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Session.SessionAttestRequest sessionAttestRequest) {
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
        pp6Var.p("organization_id");
        this.nullableStringAdapter.toJson(pp6Var, sessionAttestRequest.getOrganizationId());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.nullableStringAdapter.toJson(pp6Var, sessionAttestRequest.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.nullableStringAdapter.toJson(pp6Var, sessionAttestRequest.getSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(62, "GeneratedJsonAdapter(B2BRequests.Session.SessionAttestRequest)");
    }
}
