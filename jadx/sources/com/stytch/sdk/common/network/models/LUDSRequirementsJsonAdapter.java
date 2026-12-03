package com.stytch.sdk.common.network.models;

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
public final class LUDSRequirementsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 intAdapter;
    private final po6 options;

    public LUDSRequirementsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("has_lower_case", "has_upper_case", "has_digit", "has_symbol", "missing_complexity", "missing_characters");
        Class cls = Boolean.TYPE;
        fn4 fn4Var = fn4.a;
        this.booleanAdapter = m18Var.a(cls, fn4Var, "hasLowerCase");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "missingComplexity");
    }

    @Override // defpackage.cn6
    public LUDSRequirements fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Integer num = null;
        Integer num2 = null;
        while (true) {
            Boolean bool5 = bool;
            Boolean bool6 = bool2;
            Boolean bool7 = bool3;
            Boolean bool8 = bool4;
            Integer num3 = num;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (bool5 == null) {
                    throw lmc.f("hasLowerCase", "has_lower_case", ro6Var);
                }
                boolean zBooleanValue = bool5.booleanValue();
                if (bool6 == null) {
                    throw lmc.f("hasUpperCase", "has_upper_case", ro6Var);
                }
                boolean zBooleanValue2 = bool6.booleanValue();
                if (bool7 == null) {
                    throw lmc.f("hasDigit", "has_digit", ro6Var);
                }
                boolean zBooleanValue3 = bool7.booleanValue();
                if (bool8 == null) {
                    throw lmc.f("hasSymbol", "has_symbol", ro6Var);
                }
                boolean zBooleanValue4 = bool8.booleanValue();
                if (num3 == null) {
                    throw lmc.f("missingComplexity", "missing_complexity", ro6Var);
                }
                int iIntValue = num3.intValue();
                if (num2 != null) {
                    return new LUDSRequirements(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, iIntValue, num2.intValue());
                }
                throw lmc.f("missingCharacters", "missing_characters", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    bool = bool5;
                    bool2 = bool6;
                    bool3 = bool7;
                    bool4 = bool8;
                    num = num3;
                    break;
                case 0:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("hasLowerCase", "has_lower_case", ro6Var);
                    }
                    bool2 = bool6;
                    bool3 = bool7;
                    bool4 = bool8;
                    num = num3;
                    break;
                case 1:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("hasUpperCase", "has_upper_case", ro6Var);
                    }
                    bool = bool5;
                    bool3 = bool7;
                    bool4 = bool8;
                    num = num3;
                    break;
                    break;
                case 2:
                    bool3 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool3 == null) {
                        throw lmc.l("hasDigit", "has_digit", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    bool4 = bool8;
                    num = num3;
                    break;
                    break;
                case 3:
                    bool4 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool4 == null) {
                        throw lmc.l("hasSymbol", "has_symbol", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    bool3 = bool7;
                    num = num3;
                    break;
                    break;
                case 4:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("missingComplexity", "missing_complexity", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    bool3 = bool7;
                    bool4 = bool8;
                    break;
                    break;
                case 5:
                    num2 = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num2 == null) {
                        throw lmc.l("missingCharacters", "missing_characters", ro6Var);
                    }
                    bool = bool5;
                    bool2 = bool6;
                    bool3 = bool7;
                    bool4 = bool8;
                    num = num3;
                    break;
                default:
                    bool = bool5;
                    bool2 = bool6;
                    bool3 = bool7;
                    bool4 = bool8;
                    num = num3;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, LUDSRequirements lUDSRequirements) {
        pp6Var.getClass();
        if (lUDSRequirements == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("has_lower_case");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(lUDSRequirements.getHasLowerCase()));
        pp6Var.p("has_upper_case");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(lUDSRequirements.getHasUpperCase()));
        pp6Var.p("has_digit");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(lUDSRequirements.getHasDigit()));
        pp6Var.p("has_symbol");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(lUDSRequirements.getHasSymbol()));
        pp6Var.p("missing_complexity");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(lUDSRequirements.getMissingComplexity()));
        pp6Var.p("missing_characters");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(lUDSRequirements.getMissingCharacters()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(38, "GeneratedJsonAdapter(LUDSRequirements)");
    }
}
