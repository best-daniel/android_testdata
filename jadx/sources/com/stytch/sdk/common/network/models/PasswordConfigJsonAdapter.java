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
public final class PasswordConfigJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final po6 options;

    public PasswordConfigJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("luds_complexity", "luds_minimum_count");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4.a, "ludsComplexity");
    }

    @Override // defpackage.cn6
    public PasswordConfig fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        Integer num2 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("ludsComplexity", "luds_complexity", ro6Var);
                }
            } else if (iK == 1 && (num2 = (Integer) this.intAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("ludsMinimumCount", "luds_minimum_count", ro6Var);
            }
        }
        ro6Var.h();
        if (num == null) {
            throw lmc.f("ludsComplexity", "luds_complexity", ro6Var);
        }
        int iIntValue = num.intValue();
        if (num2 != null) {
            return new PasswordConfig(iIntValue, num2.intValue());
        }
        throw lmc.f("ludsMinimumCount", "luds_minimum_count", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, PasswordConfig passwordConfig) {
        pp6Var.getClass();
        if (passwordConfig == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("luds_complexity");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(passwordConfig.getLudsComplexity()));
        pp6Var.p("luds_minimum_count");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(passwordConfig.getLudsMinimumCount()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(PasswordConfig)");
    }
}
