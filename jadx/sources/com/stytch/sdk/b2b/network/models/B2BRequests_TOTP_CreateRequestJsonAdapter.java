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
public final class B2BRequests_TOTP_CreateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.TOTP.CreateRequest> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_TOTP_CreateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "member_id", "expiration_minutes", ConstantsKt.PREFERENCES_NAME_IST);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "expirationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
    }

    @Override // defpackage.cn6
    public B2BRequests.TOTP.CreateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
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
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("memberId", "member_id", ro6Var);
                }
            } else if (iK == 2) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -13) {
            if (str == null) {
                throw lmc.f("organizationId", "organization_id", ro6Var);
            }
            if (str2 != null) {
                return new B2BRequests.TOTP.CreateRequest(str, str2, num, str3);
            }
            throw lmc.f("memberId", "member_id", ro6Var);
        }
        Constructor<B2BRequests.TOTP.CreateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.TOTP.CreateRequest.class.getDeclaredConstructor(String.class, String.class, Integer.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("organizationId", "organization_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("memberId", "member_id", ro6Var);
        }
        B2BRequests.TOTP.CreateRequest createRequestNewInstance = declaredConstructor.newInstance(str, str2, num, str3, Integer.valueOf(i), null);
        createRequestNewInstance.getClass();
        return createRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.TOTP.CreateRequest createRequest) {
        pp6Var.getClass();
        if (createRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, createRequest.getOrganizationId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, createRequest.getMemberId());
        pp6Var.p("expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, createRequest.getExpirationMinutes());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, createRequest.getIntermediateSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(52, "GeneratedJsonAdapter(B2BRequests.TOTP.CreateRequest)");
    }
}
