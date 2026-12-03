package com.stytch.sdk.b2b.network.models;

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
public final class MemberOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 stringAdapter;

    public MemberOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("mfa_phone_number");
        this.stringAdapter = m18Var.a(String.class, fn4.a, "mfaPhoneNumber");
    }

    @Override // defpackage.cn6
    public MemberOptions fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (str = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("mfaPhoneNumber", "mfa_phone_number", ro6Var);
            }
        }
        ro6Var.h();
        if (str != null) {
            return new MemberOptions(str);
        }
        throw lmc.f("mfaPhoneNumber", "mfa_phone_number", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, MemberOptions memberOptions) {
        pp6Var.getClass();
        if (memberOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("mfa_phone_number");
        this.stringAdapter.toJson(pp6Var, memberOptions.getMfaPhoneNumber());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(35, "GeneratedJsonAdapter(MemberOptions)");
    }
}
