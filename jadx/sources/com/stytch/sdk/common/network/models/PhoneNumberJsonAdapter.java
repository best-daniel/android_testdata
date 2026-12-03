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
public final class PhoneNumberJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public PhoneNumberJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("phone_number", "phone_id", "verified");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "phoneNumber");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "verified");
    }

    @Override // defpackage.cn6
    public PhoneNumber fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Boolean bool = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("phoneNumber", "phone_number", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("id", "phone_id", ro6Var);
                }
            } else if (iK == 2 && (bool = (Boolean) this.booleanAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("verified", "verified", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("phoneNumber", "phone_number", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("id", "phone_id", ro6Var);
        }
        if (bool != null) {
            return new PhoneNumber(str, str2, bool.booleanValue());
        }
        throw lmc.f("verified", "verified", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, PhoneNumber phoneNumber) {
        pp6Var.getClass();
        if (phoneNumber == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("phone_number");
        this.stringAdapter.toJson(pp6Var, phoneNumber.getPhoneNumber());
        pp6Var.p("phone_id");
        this.stringAdapter.toJson(pp6Var, phoneNumber.getId());
        pp6Var.p("verified");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(phoneNumber.getVerified()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(33, "GeneratedJsonAdapter(PhoneNumber)");
    }
}
