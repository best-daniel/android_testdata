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
public final class B2BRequests_RecoveryCodes_RecoverRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.RecoveryCodes.RecoverRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_RecoveryCodes_RecoverRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "member_id", "session_duration_minutes", "recovery_code", ConstantsKt.PREFERENCES_NAME_IST);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
    }

    @Override // defpackage.cn6
    public B2BRequests.RecoveryCodes.RecoverRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        int i = -1;
        while (true) {
            String str5 = str;
            if (!ro6Var.l()) {
                String str6 = str2;
                ro6Var.h();
                if (i == -17) {
                    if (str5 == null) {
                        throw lmc.f("organizationId", "organization_id", ro6Var);
                    }
                    if (str6 == null) {
                        throw lmc.f("memberId", "member_id", ro6Var);
                    }
                    if (num == null) {
                        throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    String str7 = str4;
                    String str8 = str3;
                    int iIntValue = num.intValue();
                    if (str8 != null) {
                        return new B2BRequests.RecoveryCodes.RecoverRequest(str5, str6, iIntValue, str8, str7);
                    }
                    throw lmc.f("recoveryCode", "recovery_code", ro6Var);
                }
                String str9 = str4;
                String str10 = str3;
                Constructor<B2BRequests.RecoveryCodes.RecoverRequest> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    Class cls = Integer.TYPE;
                    declaredConstructor = B2BRequests.RecoveryCodes.RecoverRequest.class.getDeclaredConstructor(String.class, String.class, cls, String.class, String.class, cls, lmc.c);
                    this.constructorRef = declaredConstructor;
                    declaredConstructor.getClass();
                }
                Constructor<B2BRequests.RecoveryCodes.RecoverRequest> constructor = declaredConstructor;
                if (str5 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (num == null) {
                    throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("recoveryCode", "recovery_code", ro6Var);
                }
                B2BRequests.RecoveryCodes.RecoverRequest recoverRequestNewInstance = constructor.newInstance(str5, str6, num, str10, str9, Integer.valueOf(i), null);
                recoverRequestNewInstance.getClass();
                return recoverRequestNewInstance;
            }
            int iK = ro6Var.K(this.options);
            String str11 = str2;
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("organizationId", "organization_id", ro6Var);
                }
                str2 = str11;
            } else if (iK == 1) {
                String str12 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str12 == null) {
                    throw lmc.l("memberId", "member_id", ro6Var);
                }
                str2 = str12;
                str = str5;
            } else if (iK == 2) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
            } else if (iK == 3) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("recoveryCode", "recovery_code", ro6Var);
                }
            } else if (iK == 4) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                str = str5;
                str2 = str11;
                i = -17;
            }
            str = str5;
            str2 = str11;
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.RecoveryCodes.RecoverRequest recoverRequest) {
        pp6Var.getClass();
        if (recoverRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, recoverRequest.getOrganizationId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, recoverRequest.getMemberId());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(recoverRequest.getSessionDurationMinutes()));
        pp6Var.p("recovery_code");
        this.stringAdapter.toJson(pp6Var, recoverRequest.getRecoveryCode());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, recoverRequest.getIntermediateSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(62, "GeneratedJsonAdapter(B2BRequests.RecoveryCodes.RecoverRequest)");
    }
}
