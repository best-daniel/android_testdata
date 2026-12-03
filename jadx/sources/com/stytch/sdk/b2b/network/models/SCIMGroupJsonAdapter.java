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
public final class SCIMGroupJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 stringAdapter;

    public SCIMGroupJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "connection_id", "group_id", "group_name");
        this.stringAdapter = m18Var.a(String.class, fn4.a, "organizationId");
    }

    @Override // defpackage.cn6
    public SCIMGroup fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("organizationId", "organization_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("connectionId", "connection_id", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("groupId", "group_id", ro6Var);
                }
            } else if (iK == 3 && (str4 = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("groupName", "group_name", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("organizationId", "organization_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("connectionId", "connection_id", ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("groupId", "group_id", ro6Var);
        }
        if (str4 != null) {
            return new SCIMGroup(str, str2, str3, str4);
        }
        throw lmc.f("groupName", "group_name", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SCIMGroup sCIMGroup) {
        pp6Var.getClass();
        if (sCIMGroup == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, sCIMGroup.getOrganizationId());
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, sCIMGroup.getConnectionId());
        pp6Var.p("group_id");
        this.stringAdapter.toJson(pp6Var, sCIMGroup.getGroupId());
        pp6Var.p("group_name");
        this.stringAdapter.toJson(pp6Var, sCIMGroup.getGroupName());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(31, "GeneratedJsonAdapter(SCIMGroup)");
    }
}
