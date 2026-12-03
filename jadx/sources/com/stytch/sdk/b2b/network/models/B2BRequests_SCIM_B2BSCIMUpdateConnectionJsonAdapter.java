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
public final class B2BRequests_SCIM_B2BSCIMUpdateConnectionJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableListOfSCIMGroupImplicitRoleAssignmentAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_SCIM_B2BSCIMUpdateConnectionJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connection_id", "display_name", "identity_provider", "scim_group_implicit_role_assignments");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "connectionId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "displayName");
        this.nullableListOfSCIMGroupImplicitRoleAssignmentAdapter = m18Var.a(idf.i(List.class, SCIMGroupImplicitRoleAssignment.class), fn4Var, "scimGroupImplicitRoleAssignments");
    }

    @Override // defpackage.cn6
    public B2BRequests.SCIM.B2BSCIMUpdateConnection fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("connectionId", "connection_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 2) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 3) {
                list = (List) this.nullableListOfSCIMGroupImplicitRoleAssignmentAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        if (str != null) {
            return new B2BRequests.SCIM.B2BSCIMUpdateConnection(str, str2, str3, list);
        }
        throw lmc.f("connectionId", "connection_id", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SCIM.B2BSCIMUpdateConnection b2BSCIMUpdateConnection) {
        pp6Var.getClass();
        if (b2BSCIMUpdateConnection == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, b2BSCIMUpdateConnection.getConnectionId());
        pp6Var.p("display_name");
        this.nullableStringAdapter.toJson(pp6Var, b2BSCIMUpdateConnection.getDisplayName());
        pp6Var.p("identity_provider");
        this.nullableStringAdapter.toJson(pp6Var, b2BSCIMUpdateConnection.getIdentityProvider());
        pp6Var.p("scim_group_implicit_role_assignments");
        this.nullableListOfSCIMGroupImplicitRoleAssignmentAdapter.toJson(pp6Var, b2BSCIMUpdateConnection.getScimGroupImplicitRoleAssignments());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(62, "GeneratedJsonAdapter(B2BRequests.SCIM.B2BSCIMUpdateConnection)");
    }
}
