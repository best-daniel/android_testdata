package com.stytch.sdk.common.network.models;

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
public final class RBACPolicyRoleJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfRBACPermissionAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public RBACPolicyRoleJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("role_id", "description", "permissions");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "roleId");
        this.listOfRBACPermissionAdapter = m18Var.a(idf.i(List.class, RBACPermission.class), fn4Var, "permissions");
    }

    @Override // defpackage.cn6
    public RBACPolicyRole fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("roleId", "role_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("description", "description", ro6Var);
                }
            } else if (iK == 2 && (list = (List) this.listOfRBACPermissionAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("permissions", "permissions", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("roleId", "role_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("description", "description", ro6Var);
        }
        if (list != null) {
            return new RBACPolicyRole(str, str2, list);
        }
        throw lmc.f("permissions", "permissions", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, RBACPolicyRole rBACPolicyRole) {
        pp6Var.getClass();
        if (rBACPolicyRole == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("role_id");
        this.stringAdapter.toJson(pp6Var, rBACPolicyRole.getRoleId());
        pp6Var.p("description");
        this.stringAdapter.toJson(pp6Var, rBACPolicyRole.getDescription());
        pp6Var.p("permissions");
        this.listOfRBACPermissionAdapter.toJson(pp6Var, rBACPolicyRole.getPermissions());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(RBACPolicyRole)");
    }
}
