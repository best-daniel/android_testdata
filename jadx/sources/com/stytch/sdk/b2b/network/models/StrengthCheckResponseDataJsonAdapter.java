package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.network.models.Feedback;
import com.stytch.sdk.common.network.models.LUDSRequirements;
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
public final class StrengthCheckResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 feedbackAdapter;
    private final cn6 intAdapter;
    private final cn6 lUDSRequirementsAdapter;
    private final po6 options;
    private final cn6 strengthPolicyAdapter;

    public StrengthCheckResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("valid_password", "score", "breached_password", "strength_policy", "breach_detection_on_create", "zxcvbn_feedback", "luds_feedback");
        Class cls = Boolean.TYPE;
        fn4 fn4Var = fn4.a;
        this.booleanAdapter = m18Var.a(cls, fn4Var, "validPassword");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "score");
        this.strengthPolicyAdapter = m18Var.a(StrengthPolicy.class, fn4Var, "strengthPolicy");
        this.feedbackAdapter = m18Var.a(Feedback.class, fn4Var, "zxcvbnFeedback");
        this.lUDSRequirementsAdapter = m18Var.a(LUDSRequirements.class, fn4Var, "ludsFeedback");
    }

    @Override // defpackage.cn6
    public StrengthCheckResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        Integer num = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        StrengthPolicy strengthPolicy = null;
        Feedback feedback = null;
        LUDSRequirements lUDSRequirements = null;
        while (true) {
            Boolean bool4 = bool;
            Integer num2 = num;
            Boolean bool5 = bool2;
            Boolean bool6 = bool3;
            StrengthPolicy strengthPolicy2 = strengthPolicy;
            Feedback feedback2 = feedback;
            if (!ro6Var.l()) {
                LUDSRequirements lUDSRequirements2 = lUDSRequirements;
                ro6Var.h();
                if (bool4 == null) {
                    throw lmc.f("validPassword", "valid_password", ro6Var);
                }
                boolean zBooleanValue = bool4.booleanValue();
                if (num2 == null) {
                    throw lmc.f("score", "score", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (bool5 == null) {
                    throw lmc.f("breachedPassword", "breached_password", ro6Var);
                }
                boolean zBooleanValue2 = bool5.booleanValue();
                if (strengthPolicy2 == null) {
                    throw lmc.f("strengthPolicy", "strength_policy", ro6Var);
                }
                if (bool6 == null) {
                    throw lmc.f("breachDetectionOnCreate", "breach_detection_on_create", ro6Var);
                }
                boolean zBooleanValue3 = bool6.booleanValue();
                if (feedback2 == null) {
                    throw lmc.f("zxcvbnFeedback", "zxcvbn_feedback", ro6Var);
                }
                if (lUDSRequirements2 != null) {
                    return new StrengthCheckResponseData(zBooleanValue, iIntValue, zBooleanValue2, strengthPolicy2, zBooleanValue3, feedback2, lUDSRequirements2);
                }
                throw lmc.f("ludsFeedback", "luds_feedback", ro6Var);
            }
            LUDSRequirements lUDSRequirements3 = lUDSRequirements;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    bool = bool4;
                    num = num2;
                    bool2 = bool5;
                    bool3 = bool6;
                    lUDSRequirements = lUDSRequirements3;
                    strengthPolicy = strengthPolicy2;
                    feedback = feedback2;
                    break;
                case 0:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("validPassword", "valid_password", ro6Var);
                    }
                    num = num2;
                    bool2 = bool5;
                    bool3 = bool6;
                    lUDSRequirements = lUDSRequirements3;
                    strengthPolicy = strengthPolicy2;
                    feedback = feedback2;
                    break;
                case 1:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("score", "score", ro6Var);
                    }
                    bool = bool4;
                    bool2 = bool5;
                    bool3 = bool6;
                    lUDSRequirements = lUDSRequirements3;
                    strengthPolicy = strengthPolicy2;
                    feedback = feedback2;
                    break;
                    break;
                case 2:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("breachedPassword", "breached_password", ro6Var);
                    }
                    bool = bool4;
                    num = num2;
                    bool3 = bool6;
                    lUDSRequirements = lUDSRequirements3;
                    strengthPolicy = strengthPolicy2;
                    feedback = feedback2;
                    break;
                    break;
                case 3:
                    strengthPolicy = (StrengthPolicy) this.strengthPolicyAdapter.fromJson(ro6Var);
                    if (strengthPolicy == null) {
                        throw lmc.l("strengthPolicy", "strength_policy", ro6Var);
                    }
                    bool = bool4;
                    num = num2;
                    bool2 = bool5;
                    bool3 = bool6;
                    lUDSRequirements = lUDSRequirements3;
                    feedback = feedback2;
                    break;
                    break;
                case 4:
                    bool3 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool3 == null) {
                        throw lmc.l("breachDetectionOnCreate", "breach_detection_on_create", ro6Var);
                    }
                    bool = bool4;
                    num = num2;
                    bool2 = bool5;
                    lUDSRequirements = lUDSRequirements3;
                    strengthPolicy = strengthPolicy2;
                    feedback = feedback2;
                    break;
                    break;
                case 5:
                    feedback = (Feedback) this.feedbackAdapter.fromJson(ro6Var);
                    if (feedback == null) {
                        throw lmc.l("zxcvbnFeedback", "zxcvbn_feedback", ro6Var);
                    }
                    bool = bool4;
                    num = num2;
                    bool2 = bool5;
                    bool3 = bool6;
                    lUDSRequirements = lUDSRequirements3;
                    strengthPolicy = strengthPolicy2;
                    break;
                    break;
                case 6:
                    lUDSRequirements = (LUDSRequirements) this.lUDSRequirementsAdapter.fromJson(ro6Var);
                    if (lUDSRequirements == null) {
                        throw lmc.l("ludsFeedback", "luds_feedback", ro6Var);
                    }
                    bool = bool4;
                    num = num2;
                    bool2 = bool5;
                    bool3 = bool6;
                    strengthPolicy = strengthPolicy2;
                    feedback = feedback2;
                    break;
                    break;
                default:
                    bool = bool4;
                    num = num2;
                    bool2 = bool5;
                    bool3 = bool6;
                    lUDSRequirements = lUDSRequirements3;
                    strengthPolicy = strengthPolicy2;
                    feedback = feedback2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, StrengthCheckResponseData strengthCheckResponseData) {
        pp6Var.getClass();
        if (strengthCheckResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("valid_password");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(strengthCheckResponseData.getValidPassword()));
        pp6Var.p("score");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(strengthCheckResponseData.getScore()));
        pp6Var.p("breached_password");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(strengthCheckResponseData.getBreachedPassword()));
        pp6Var.p("strength_policy");
        this.strengthPolicyAdapter.toJson(pp6Var, strengthCheckResponseData.getStrengthPolicy());
        pp6Var.p("breach_detection_on_create");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(strengthCheckResponseData.getBreachDetectionOnCreate()));
        pp6Var.p("zxcvbn_feedback");
        this.feedbackAdapter.toJson(pp6Var, strengthCheckResponseData.getZxcvbnFeedback());
        pp6Var.p("luds_feedback");
        this.lUDSRequirementsAdapter.toJson(pp6Var, strengthCheckResponseData.getLudsFeedback());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(47, "GeneratedJsonAdapter(StrengthCheckResponseData)");
    }
}
