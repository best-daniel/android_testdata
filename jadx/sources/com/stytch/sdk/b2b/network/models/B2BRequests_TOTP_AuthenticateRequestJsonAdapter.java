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
public final class B2BRequests_TOTP_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.TOTP.AuthenticateRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableBooleanAdapter;
    private final cn6 nullableSetMFAEnrollmentAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_TOTP_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "member_id", "code", "set_mfa_enrollment", "set_default_mfa", "session_duration_minutes", ConstantsKt.PREFERENCES_NAME_IST);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableSetMFAEnrollmentAdapter = m18Var.a(SetMFAEnrollment.class, fn4Var, "setMFAEnrollment");
        this.nullableBooleanAdapter = m18Var.a(Boolean.class, fn4Var, "setDefaultMfaMethod");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
    }

    @Override // defpackage.cn6
    public B2BRequests.TOTP.AuthenticateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        SetMFAEnrollment setMFAEnrollment = null;
        Boolean bool = null;
        Integer num = null;
        String str4 = null;
        while (true) {
            String str5 = str;
            if (!ro6Var.l()) {
                String str6 = str2;
                ro6Var.h();
                if (i == -89) {
                    if (str5 == null) {
                        throw lmc.f("organizationId", "organization_id", ro6Var);
                    }
                    if (str6 == null) {
                        throw lmc.f("memberId", "member_id", ro6Var);
                    }
                    if (str3 == null) {
                        throw lmc.f("code", "code", ro6Var);
                    }
                    if (num == null) {
                        throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    String str7 = str4;
                    int iIntValue = num.intValue();
                    return new B2BRequests.TOTP.AuthenticateRequest(str5, str6, str3, setMFAEnrollment, bool, iIntValue, str7);
                }
                Constructor<B2BRequests.TOTP.AuthenticateRequest> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    Class cls = Integer.TYPE;
                    declaredConstructor = B2BRequests.TOTP.AuthenticateRequest.class.getDeclaredConstructor(String.class, String.class, String.class, SetMFAEnrollment.class, Boolean.class, cls, String.class, cls, lmc.c);
                    this.constructorRef = declaredConstructor;
                    declaredConstructor.getClass();
                }
                Constructor<B2BRequests.TOTP.AuthenticateRequest> constructor = declaredConstructor;
                if (str5 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (str3 == null) {
                    throw lmc.f("code", "code", ro6Var);
                }
                if (num == null) {
                    throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
                B2BRequests.TOTP.AuthenticateRequest authenticateRequestNewInstance = constructor.newInstance(str5, str6, str3, setMFAEnrollment, bool, num, str4, Integer.valueOf(i), null);
                authenticateRequestNewInstance.getClass();
                return authenticateRequestNewInstance;
            }
            String str8 = str2;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str2 = str8;
                    str = str5;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str2 = str8;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    str = str5;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("code", "code", ro6Var);
                    }
                    str2 = str8;
                    str = str5;
                    break;
                case 3:
                    setMFAEnrollment = (SetMFAEnrollment) this.nullableSetMFAEnrollmentAdapter.fromJson(ro6Var);
                    i &= -9;
                    str2 = str8;
                    str = str5;
                    break;
                case 4:
                    bool = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                    i &= -17;
                    str2 = str8;
                    str = str5;
                    break;
                case 5:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    str2 = str8;
                    str = str5;
                    break;
                case 6:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -65;
                    str2 = str8;
                    str = str5;
                    break;
                default:
                    str2 = str8;
                    str = str5;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.TOTP.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getOrganizationId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getMemberId());
        pp6Var.p("code");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getCode());
        pp6Var.p("set_mfa_enrollment");
        this.nullableSetMFAEnrollmentAdapter.toJson(pp6Var, authenticateRequest.getSetMFAEnrollment());
        pp6Var.p("set_default_mfa");
        this.nullableBooleanAdapter.toJson(pp6Var, authenticateRequest.getSetDefaultMfaMethod());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(authenticateRequest.getSessionDurationMinutes()));
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, authenticateRequest.getIntermediateSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(58, "GeneratedJsonAdapter(B2BRequests.TOTP.AuthenticateRequest)");
    }
}
