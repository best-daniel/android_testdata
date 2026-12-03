package com.stytch.sdk.consumer.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TOTPRecoveryCodesResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfTOTPRecoveryAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public TOTPRecoveryCodesResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("user_id", "totps");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "userId");
        this.listOfTOTPRecoveryAdapter = m18Var.a(idf.i(List.class, TOTPRecovery.class), fn4Var, "totps");
    }

    @Override // defpackage.cn6
    public TOTPRecoveryCodesResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("userId", "user_id", ro6Var);
                }
            } else if (iK == 1 && (list = (List) this.listOfTOTPRecoveryAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("totps", "totps", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("userId", "user_id", ro6Var);
        }
        if (list != null) {
            return new TOTPRecoveryCodesResponseData(str, list);
        }
        throw lmc.f("totps", "totps", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, TOTPRecoveryCodesResponseData tOTPRecoveryCodesResponseData) {
        pp6Var.getClass();
        if (tOTPRecoveryCodesResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("user_id");
        this.stringAdapter.toJson(pp6Var, tOTPRecoveryCodesResponseData.getUserId());
        pp6Var.p("totps");
        this.listOfTOTPRecoveryAdapter.toJson(pp6Var, tOTPRecoveryCodesResponseData.getTotps());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(51, "GeneratedJsonAdapter(TOTPRecoveryCodesResponseData)");
    }
}
