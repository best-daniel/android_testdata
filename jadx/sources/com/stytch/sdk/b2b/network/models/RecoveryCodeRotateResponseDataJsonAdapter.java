package com.stytch.sdk.b2b.network.models;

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
public final class RecoveryCodeRotateResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final cn6 listOfStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public RecoveryCodeRotateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "recovery_codes");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.listOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "recoveryCodes");
    }

    @Override // defpackage.cn6
    public RecoveryCodeRotateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        List list = null;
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
            } else if (iK == 2 && (list = (List) this.listOfStringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("recoveryCodes", "recovery_codes", ro6Var);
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
        if (list != null) {
            return new RecoveryCodeRotateResponseData(iIntValue, str, list);
        }
        throw lmc.f("recoveryCodes", "recovery_codes", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, RecoveryCodeRotateResponseData recoveryCodeRotateResponseData) {
        pp6Var.getClass();
        if (recoveryCodeRotateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(recoveryCodeRotateResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, recoveryCodeRotateResponseData.getRequestId());
        pp6Var.p("recovery_codes");
        this.listOfStringAdapter.toJson(pp6Var, recoveryCodeRotateResponseData.getRecoveryCodes());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(52, "GeneratedJsonAdapter(RecoveryCodeRotateResponseData)");
    }
}
