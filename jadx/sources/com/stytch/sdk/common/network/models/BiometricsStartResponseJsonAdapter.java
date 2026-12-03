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
public final class BiometricsStartResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public BiometricsStartResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "biometric_registration_id", "challenge");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
    }

    @Override // defpackage.cn6
    public BiometricsStartResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("statusCode", "status_code", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("requestId", "request_id", ro6Var);
                }
            } else if (iK == 2) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("biometricRegistrationId", "biometric_registration_id", ro6Var);
                }
            } else if (iK == 3 && (str3 = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("challenge", "challenge", ro6Var);
            }
        }
        ro6Var.h();
        if (num == null) {
            throw lmc.f("statusCode", "status_code", ro6Var);
        }
        int iIntValue = num.intValue();
        if (str == null) {
            throw lmc.f("requestId", "request_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("biometricRegistrationId", "biometric_registration_id", ro6Var);
        }
        if (str3 != null) {
            return new BiometricsStartResponse(iIntValue, str, str2, str3);
        }
        throw lmc.f("challenge", "challenge", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, BiometricsStartResponse biometricsStartResponse) {
        pp6Var.getClass();
        if (biometricsStartResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(biometricsStartResponse.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, biometricsStartResponse.getRequestId());
        pp6Var.p("biometric_registration_id");
        this.stringAdapter.toJson(pp6Var, biometricsStartResponse.getBiometricRegistrationId());
        pp6Var.p("challenge");
        this.stringAdapter.toJson(pp6Var, biometricsStartResponse.getChallenge());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(45, "GeneratedJsonAdapter(BiometricsStartResponse)");
    }
}
