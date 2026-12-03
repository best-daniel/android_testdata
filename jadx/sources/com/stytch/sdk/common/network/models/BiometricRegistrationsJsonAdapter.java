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
public final class BiometricRegistrationsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public BiometricRegistrationsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("biometric_registration_id", "verified");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "id");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "verified");
    }

    @Override // defpackage.cn6
    public BiometricRegistrations fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Boolean bool = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("id", "biometric_registration_id", ro6Var);
                }
            } else if (iK == 1 && (bool = (Boolean) this.booleanAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("verified", "verified", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("id", "biometric_registration_id", ro6Var);
        }
        if (bool != null) {
            return new BiometricRegistrations(str, bool.booleanValue());
        }
        throw lmc.f("verified", "verified", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, BiometricRegistrations biometricRegistrations) {
        pp6Var.getClass();
        if (biometricRegistrations == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("biometric_registration_id");
        this.stringAdapter.toJson(pp6Var, biometricRegistrations.getId());
        pp6Var.p("verified");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(biometricRegistrations.getVerified()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(44, "GeneratedJsonAdapter(BiometricRegistrations)");
    }
}
