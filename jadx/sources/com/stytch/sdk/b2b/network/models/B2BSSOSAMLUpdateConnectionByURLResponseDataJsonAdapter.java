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
public final class B2BSSOSAMLUpdateConnectionByURLResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 sAMLConnectionAdapter;

    public B2BSSOSAMLUpdateConnectionByURLResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connection");
        this.sAMLConnectionAdapter = m18Var.a(SAMLConnection.class, fn4.a, "connection");
    }

    @Override // defpackage.cn6
    public B2BSSOSAMLUpdateConnectionByURLResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        SAMLConnection sAMLConnection = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (sAMLConnection = (SAMLConnection) this.sAMLConnectionAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("connection", "connection", ro6Var);
            }
        }
        ro6Var.h();
        if (sAMLConnection != null) {
            return new B2BSSOSAMLUpdateConnectionByURLResponseData(sAMLConnection);
        }
        throw lmc.f("connection", "connection", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSSOSAMLUpdateConnectionByURLResponseData b2BSSOSAMLUpdateConnectionByURLResponseData) {
        pp6Var.getClass();
        if (b2BSSOSAMLUpdateConnectionByURLResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connection");
        this.sAMLConnectionAdapter.toJson(pp6Var, b2BSSOSAMLUpdateConnectionByURLResponseData.getConnection());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(65, "GeneratedJsonAdapter(B2BSSOSAMLUpdateConnectionByURLResponseData)");
    }
}
