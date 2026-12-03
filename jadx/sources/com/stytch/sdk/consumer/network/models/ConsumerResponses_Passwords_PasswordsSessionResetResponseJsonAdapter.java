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
public final class ConsumerResponses_Passwords_PasswordsSessionResetResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 passwordsSessionResetResponseDataAdapter;

    public ConsumerResponses_Passwords_PasswordsSessionResetResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("data");
        this.passwordsSessionResetResponseDataAdapter = m18Var.a(PasswordsSessionResetResponseData.class, fn4.a, "data");
    }

    @Override // defpackage.cn6
    public ConsumerResponses.Passwords.PasswordsSessionResetResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        PasswordsSessionResetResponseData passwordsSessionResetResponseData = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (passwordsSessionResetResponseData = (PasswordsSessionResetResponseData) this.passwordsSessionResetResponseDataAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("data_", "data", ro6Var);
            }
        }
        ro6Var.h();
        if (passwordsSessionResetResponseData != null) {
            return new ConsumerResponses.Passwords.PasswordsSessionResetResponse(passwordsSessionResetResponseData);
        }
        throw lmc.f("data_", "data", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerResponses.Passwords.PasswordsSessionResetResponse passwordsSessionResetResponse) {
        pp6Var.getClass();
        if (passwordsSessionResetResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("data");
        this.passwordsSessionResetResponseDataAdapter.toJson(pp6Var, passwordsSessionResetResponse.getData$sdk_release());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(79, "GeneratedJsonAdapter(ConsumerResponses.Passwords.PasswordsSessionResetResponse)");
    }
}
