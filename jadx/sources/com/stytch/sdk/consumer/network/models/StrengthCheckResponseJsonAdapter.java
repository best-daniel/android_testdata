package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.Feedback;
import com.stytch.sdk.common.network.models.StrengthPolicy;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StrengthCheckResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 feedbackAdapter;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 strengthPolicyAdapter;
    private final cn6 stringAdapter;

    public StrengthCheckResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("breached_password", "feedback", "request_id", "score", "status_code", "valid_password", "strength_policy");
        Class cls = Boolean.TYPE;
        fn4 fn4Var = fn4.a;
        this.booleanAdapter = m18Var.a(cls, fn4Var, "breachedPassword");
        this.feedbackAdapter = m18Var.a(Feedback.class, fn4Var, "feedback");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "score");
        this.strengthPolicyAdapter = m18Var.a(StrengthPolicy.class, fn4Var, "strengthPolicy");
    }

    @Override // defpackage.cn6
    public StrengthCheckResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        Integer num = null;
        Integer num2 = null;
        Feedback feedback = null;
        String str = null;
        Boolean bool2 = null;
        StrengthPolicy strengthPolicy = null;
        while (true) {
            Boolean bool3 = bool;
            Integer num3 = num;
            Integer num4 = num2;
            Feedback feedback2 = feedback;
            String str2 = str;
            Boolean bool4 = bool2;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (bool3 == null) {
                    throw lmc.f("breachedPassword", "breached_password", ro6Var);
                }
                boolean zBooleanValue = bool3.booleanValue();
                if (feedback2 == null) {
                    throw lmc.f("feedback", "feedback", ro6Var);
                }
                if (str2 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (num3 == null) {
                    throw lmc.f("score", "score", ro6Var);
                }
                int iIntValue = num3.intValue();
                if (num4 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue2 = num4.intValue();
                if (bool4 == null) {
                    throw lmc.f("validPassword", "valid_password", ro6Var);
                }
                boolean zBooleanValue2 = bool4.booleanValue();
                if (strengthPolicy != null) {
                    return new StrengthCheckResponse(zBooleanValue, feedback2, str2, iIntValue, iIntValue2, zBooleanValue2, strengthPolicy);
                }
                throw lmc.f("strengthPolicy", "strength_policy", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    bool = bool3;
                    num = num3;
                    num2 = num4;
                    feedback = feedback2;
                    str = str2;
                    bool2 = bool4;
                    break;
                case 0:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("breachedPassword", "breached_password", ro6Var);
                    }
                    num = num3;
                    num2 = num4;
                    feedback = feedback2;
                    str = str2;
                    bool2 = bool4;
                    break;
                case 1:
                    feedback = (Feedback) this.feedbackAdapter.fromJson(ro6Var);
                    if (feedback == null) {
                        throw lmc.l("feedback", "feedback", ro6Var);
                    }
                    bool = bool3;
                    num = num3;
                    num2 = num4;
                    str = str2;
                    bool2 = bool4;
                    break;
                    break;
                case 2:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    bool = bool3;
                    num = num3;
                    num2 = num4;
                    feedback = feedback2;
                    bool2 = bool4;
                    break;
                    break;
                case 3:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("score", "score", ro6Var);
                    }
                    bool = bool3;
                    num2 = num4;
                    feedback = feedback2;
                    str = str2;
                    bool2 = bool4;
                    break;
                    break;
                case 4:
                    num2 = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num2 == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    bool = bool3;
                    num = num3;
                    feedback = feedback2;
                    str = str2;
                    bool2 = bool4;
                    break;
                    break;
                case 5:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("validPassword", "valid_password", ro6Var);
                    }
                    bool = bool3;
                    num = num3;
                    num2 = num4;
                    feedback = feedback2;
                    str = str2;
                    break;
                    break;
                case 6:
                    strengthPolicy = (StrengthPolicy) this.strengthPolicyAdapter.fromJson(ro6Var);
                    if (strengthPolicy == null) {
                        throw lmc.l("strengthPolicy", "strength_policy", ro6Var);
                    }
                    bool = bool3;
                    num = num3;
                    num2 = num4;
                    feedback = feedback2;
                    str = str2;
                    bool2 = bool4;
                    break;
                default:
                    bool = bool3;
                    num = num3;
                    num2 = num4;
                    feedback = feedback2;
                    str = str2;
                    bool2 = bool4;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, StrengthCheckResponse strengthCheckResponse) {
        pp6Var.getClass();
        if (strengthCheckResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("breached_password");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(strengthCheckResponse.getBreachedPassword()));
        pp6Var.p("feedback");
        this.feedbackAdapter.toJson(pp6Var, strengthCheckResponse.getFeedback());
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, strengthCheckResponse.getRequestId());
        pp6Var.p("score");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(strengthCheckResponse.getScore()));
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(strengthCheckResponse.getStatusCode()));
        pp6Var.p("valid_password");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(strengthCheckResponse.getValidPassword()));
        pp6Var.p("strength_policy");
        this.strengthPolicyAdapter.toJson(pp6Var, strengthCheckResponse.getStrengthPolicy());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(43, "GeneratedJsonAdapter(StrengthCheckResponse)");
    }
}
