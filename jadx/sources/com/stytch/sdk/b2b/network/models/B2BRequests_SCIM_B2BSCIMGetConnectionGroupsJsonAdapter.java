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
public final class B2BRequests_SCIM_B2BSCIMGetConnectionGroupsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_SCIM_B2BSCIMGetConnectionGroupsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("limit", "cursor");
        fn4 fn4Var = fn4.a;
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "limit");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "cursor");
    }

    @Override // defpackage.cn6
    public B2BRequests.SCIM.B2BSCIMGetConnectionGroups fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
            } else if (iK == 1) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        return new B2BRequests.SCIM.B2BSCIMGetConnectionGroups(num, str);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SCIM.B2BSCIMGetConnectionGroups b2BSCIMGetConnectionGroups) {
        pp6Var.getClass();
        if (b2BSCIMGetConnectionGroups == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("limit");
        this.nullableIntAdapter.toJson(pp6Var, b2BSCIMGetConnectionGroups.getLimit());
        pp6Var.p("cursor");
        this.nullableStringAdapter.toJson(pp6Var, b2BSCIMGetConnectionGroups.getCursor());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(65, "GeneratedJsonAdapter(B2BRequests.SCIM.B2BSCIMGetConnectionGroups)");
    }
}
