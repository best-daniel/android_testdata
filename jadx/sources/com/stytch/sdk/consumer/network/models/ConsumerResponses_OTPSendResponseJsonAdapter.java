package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.OTPSendResponseData;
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
public final class ConsumerResponses_OTPSendResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 oTPSendResponseDataAdapter;
    private final po6 options;

    public ConsumerResponses_OTPSendResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("data");
        this.oTPSendResponseDataAdapter = m18Var.a(OTPSendResponseData.class, fn4.a, "data");
    }

    @Override // defpackage.cn6
    public ConsumerResponses.OTPSendResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        OTPSendResponseData oTPSendResponseData = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (oTPSendResponseData = (OTPSendResponseData) this.oTPSendResponseDataAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("data_", "data", ro6Var);
            }
        }
        ro6Var.h();
        if (oTPSendResponseData != null) {
            return new ConsumerResponses.OTPSendResponse(oTPSendResponseData);
        }
        throw lmc.f("data_", "data", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerResponses.OTPSendResponse oTPSendResponse) {
        pp6Var.getClass();
        if (oTPSendResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("data");
        this.oTPSendResponseDataAdapter.toJson(pp6Var, oTPSendResponse.getData$sdk_release());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(55, "GeneratedJsonAdapter(ConsumerResponses.OTPSendResponse)");
    }
}
