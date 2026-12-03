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
public final class B2BSCIMUpdateConnectionResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 sCIMConnectionAdapter;
    private final cn6 stringAdapter;

    public B2BSCIMUpdateConnectionResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connection", "status_code", "request_id");
        fn4 fn4Var = fn4.a;
        this.sCIMConnectionAdapter = m18Var.a(SCIMConnection.class, fn4Var, "connection");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
    }

    @Override // defpackage.cn6
    public B2BSCIMUpdateConnectionResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        SCIMConnection sCIMConnection = null;
        Integer num = null;
        String str = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                sCIMConnection = (SCIMConnection) this.sCIMConnectionAdapter.fromJson(ro6Var);
                if (sCIMConnection == null) {
                    throw lmc.l("connection", "connection", ro6Var);
                }
            } else if (iK == 1) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("statusCode", "status_code", ro6Var);
                }
            } else if (iK == 2 && (str = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("requestId", "request_id", ro6Var);
            }
        }
        ro6Var.h();
        if (sCIMConnection == null) {
            throw lmc.f("connection", "connection", ro6Var);
        }
        if (num == null) {
            throw lmc.f("statusCode", "status_code", ro6Var);
        }
        int iIntValue = num.intValue();
        if (str != null) {
            return new B2BSCIMUpdateConnectionResponseData(sCIMConnection, iIntValue, str);
        }
        throw lmc.f("requestId", "request_id", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSCIMUpdateConnectionResponseData b2BSCIMUpdateConnectionResponseData) {
        pp6Var.getClass();
        if (b2BSCIMUpdateConnectionResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connection");
        this.sCIMConnectionAdapter.toJson(pp6Var, b2BSCIMUpdateConnectionResponseData.getConnection());
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(b2BSCIMUpdateConnectionResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, b2BSCIMUpdateConnectionResponseData.getRequestId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(57, "GeneratedJsonAdapter(B2BSCIMUpdateConnectionResponseData)");
    }
}
