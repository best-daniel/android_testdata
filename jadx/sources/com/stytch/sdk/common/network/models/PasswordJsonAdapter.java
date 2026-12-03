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
public final class PasswordJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public PasswordJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("password_id", "requires_reset");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "passwordId");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "requiresReset");
    }

    @Override // defpackage.cn6
    public Password fromJson(ro6 ro6Var) {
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
                    throw lmc.l("passwordId", "password_id", ro6Var);
                }
            } else if (iK == 1 && (bool = (Boolean) this.booleanAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("requiresReset", "requires_reset", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("passwordId", "password_id", ro6Var);
        }
        if (bool != null) {
            return new Password(str, bool.booleanValue());
        }
        throw lmc.f("requiresReset", "requires_reset", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, Password password) {
        pp6Var.getClass();
        if (password == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("password_id");
        this.stringAdapter.toJson(pp6Var, password.getPasswordId());
        pp6Var.p("requires_reset");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(password.getRequiresReset()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(30, "GeneratedJsonAdapter(Password)");
    }
}
