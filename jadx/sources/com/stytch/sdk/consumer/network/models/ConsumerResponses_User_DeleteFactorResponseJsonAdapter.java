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
public final class ConsumerResponses_User_DeleteFactorResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 deleteAuthenticationFactorDataAdapter;
    private final po6 options;

    public ConsumerResponses_User_DeleteFactorResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("data");
        this.deleteAuthenticationFactorDataAdapter = m18Var.a(DeleteAuthenticationFactorData.class, fn4.a, "data");
    }

    @Override // defpackage.cn6
    public ConsumerResponses.User.DeleteFactorResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        DeleteAuthenticationFactorData deleteAuthenticationFactorData = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (deleteAuthenticationFactorData = (DeleteAuthenticationFactorData) this.deleteAuthenticationFactorDataAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("data_", "data", ro6Var);
            }
        }
        ro6Var.h();
        if (deleteAuthenticationFactorData != null) {
            return new ConsumerResponses.User.DeleteFactorResponse(deleteAuthenticationFactorData);
        }
        throw lmc.f("data_", "data", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerResponses.User.DeleteFactorResponse deleteFactorResponse) {
        pp6Var.getClass();
        if (deleteFactorResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("data");
        this.deleteAuthenticationFactorDataAdapter.toJson(pp6Var, deleteFactorResponse.getData$sdk_release());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(65, "GeneratedJsonAdapter(ConsumerResponses.User.DeleteFactorResponse)");
    }
}
