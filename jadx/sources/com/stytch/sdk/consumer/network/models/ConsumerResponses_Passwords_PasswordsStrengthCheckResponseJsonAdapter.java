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
public final class ConsumerResponses_Passwords_PasswordsStrengthCheckResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 strengthCheckResponseAdapter;

    public ConsumerResponses_Passwords_PasswordsStrengthCheckResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("data");
        this.strengthCheckResponseAdapter = m18Var.a(StrengthCheckResponse.class, fn4.a, "data");
    }

    @Override // defpackage.cn6
    public ConsumerResponses.Passwords.PasswordsStrengthCheckResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        StrengthCheckResponse strengthCheckResponse = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (strengthCheckResponse = (StrengthCheckResponse) this.strengthCheckResponseAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("data_", "data", ro6Var);
            }
        }
        ro6Var.h();
        if (strengthCheckResponse != null) {
            return new ConsumerResponses.Passwords.PasswordsStrengthCheckResponse(strengthCheckResponse);
        }
        throw lmc.f("data_", "data", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerResponses.Passwords.PasswordsStrengthCheckResponse passwordsStrengthCheckResponse) {
        pp6Var.getClass();
        if (passwordsStrengthCheckResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("data");
        this.strengthCheckResponseAdapter.toJson(pp6Var, passwordsStrengthCheckResponse.getData$sdk_release());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(80, "GeneratedJsonAdapter(ConsumerResponses.Passwords.PasswordsStrengthCheckResponse)");
    }
}
