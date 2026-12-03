package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_SCIM_B2BSCIMCreateConnectionJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_SCIM_B2BSCIMCreateConnectionJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("display_name", "identity_provider");
        this.nullableStringAdapter = m18Var.a(String.class, fn4.a, "displayName");
    }

    @Override // defpackage.cn6
    public B2BRequests.SCIM.B2BSCIMCreateConnection fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        return new B2BRequests.SCIM.B2BSCIMCreateConnection(str, str2);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SCIM.B2BSCIMCreateConnection b2BSCIMCreateConnection) {
        pp6Var.getClass();
        if (b2BSCIMCreateConnection == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("display_name");
        this.nullableStringAdapter.toJson(pp6Var, b2BSCIMCreateConnection.getDisplayName());
        pp6Var.p("identity_provider");
        this.nullableStringAdapter.toJson(pp6Var, b2BSCIMCreateConnection.getIdentityProvider());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(62, "GeneratedJsonAdapter(B2BRequests.SCIM.B2BSCIMCreateConnection)");
    }
}
