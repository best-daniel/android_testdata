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
public final class B2BSSODiscoveryConnectionResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfSSOActiveConnectionAdapter;
    private final po6 options;

    public B2BSSODiscoveryConnectionResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connections");
        this.listOfSSOActiveConnectionAdapter = m18Var.a(idf.i(List.class, SSOActiveConnection.class), fn4.a, "connections");
    }

    @Override // defpackage.cn6
    public B2BSSODiscoveryConnectionResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (list = (List) this.listOfSSOActiveConnectionAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("connections", "connections", ro6Var);
            }
        }
        ro6Var.h();
        if (list != null) {
            return new B2BSSODiscoveryConnectionResponseData(list);
        }
        throw lmc.f("connections", "connections", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSSODiscoveryConnectionResponseData b2BSSODiscoveryConnectionResponseData) {
        pp6Var.getClass();
        if (b2BSSODiscoveryConnectionResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connections");
        this.listOfSSOActiveConnectionAdapter.toJson(pp6Var, b2BSSODiscoveryConnectionResponseData.getConnections());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(59, "GeneratedJsonAdapter(B2BSSODiscoveryConnectionResponseData)");
    }
}
