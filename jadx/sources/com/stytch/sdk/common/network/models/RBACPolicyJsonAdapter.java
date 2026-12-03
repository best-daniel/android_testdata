package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fmc;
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
public final class RBACPolicyJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfRBACPolicyResourceAdapter;
    private final cn6 listOfRBACPolicyRoleAdapter;
    private final po6 options;

    public RBACPolicyJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("roles", "resources");
        fmc fmcVarI = idf.i(List.class, RBACPolicyRole.class);
        fn4 fn4Var = fn4.a;
        this.listOfRBACPolicyRoleAdapter = m18Var.a(fmcVarI, fn4Var, "roles");
        this.listOfRBACPolicyResourceAdapter = m18Var.a(idf.i(List.class, RBACPolicyResource.class), fn4Var, "resources");
    }

    @Override // defpackage.cn6
    public RBACPolicy fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        List list2 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.listOfRBACPolicyRoleAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("roles", "roles", ro6Var);
                }
            } else if (iK == 1 && (list2 = (List) this.listOfRBACPolicyResourceAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("resources", "resources", ro6Var);
            }
        }
        ro6Var.h();
        if (list == null) {
            throw lmc.f("roles", "roles", ro6Var);
        }
        if (list2 != null) {
            return new RBACPolicy(list, list2);
        }
        throw lmc.f("resources", "resources", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, RBACPolicy rBACPolicy) {
        pp6Var.getClass();
        if (rBACPolicy == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("roles");
        this.listOfRBACPolicyRoleAdapter.toJson(pp6Var, rBACPolicy.getRoles());
        pp6Var.p("resources");
        this.listOfRBACPolicyResourceAdapter.toJson(pp6Var, rBACPolicy.getResources());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(32, "GeneratedJsonAdapter(RBACPolicy)");
    }
}
