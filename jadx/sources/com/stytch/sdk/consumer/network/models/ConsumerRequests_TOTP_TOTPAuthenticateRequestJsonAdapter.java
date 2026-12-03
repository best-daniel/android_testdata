package com.stytch.sdk.consumer.network.models;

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
public final class ConsumerRequests_TOTP_TOTPAuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_TOTP_TOTPAuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("totp_code", "session_duration_minutes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "totpCode");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.TOTP.TOTPAuthenticateRequest fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Integer num = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("totpCode", "totp_code", ro6Var);
                }
            } else if (iK == 1 && (num = (Integer) this.intAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("totpCode", "totp_code", ro6Var);
        }
        if (num != null) {
            return new ConsumerRequests.TOTP.TOTPAuthenticateRequest(str, num.intValue());
        }
        throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.TOTP.TOTPAuthenticateRequest tOTPAuthenticateRequest) {
        pp6Var.getClass();
        if (tOTPAuthenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("totp_code");
        this.stringAdapter.toJson(pp6Var, tOTPAuthenticateRequest.getTotpCode());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(tOTPAuthenticateRequest.getSessionDurationMinutes()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(67, "GeneratedJsonAdapter(ConsumerRequests.TOTP.TOTPAuthenticateRequest)");
    }
}
