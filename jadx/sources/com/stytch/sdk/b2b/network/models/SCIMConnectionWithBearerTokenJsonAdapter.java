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
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SCIMConnectionWithBearerTokenJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 dateAdapter;
    private final cn6 listOfSCIMGroupImplicitRoleAssignmentAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public SCIMConnectionWithBearerTokenJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "connection_id", "status", "display_name", "identity_provider", "base_url", "scim_group_implicit_role_assignments", "bearer_token", "bearer_token_expires_at");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.listOfSCIMGroupImplicitRoleAssignmentAdapter = m18Var.a(idf.i(List.class, SCIMGroupImplicitRoleAssignment.class), fn4Var, "scimGroupImplicitRoleAssignments");
        this.dateAdapter = m18Var.a(Date.class, fn4Var, "bearerTokenExpiresAt");
    }

    @Override // defpackage.cn6
    public SCIMConnectionWithBearerToken fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        List list = null;
        String str7 = null;
        Date date = null;
        while (true) {
            String str8 = str;
            String str9 = str2;
            String str10 = str3;
            String str11 = str4;
            String str12 = str5;
            String str13 = str6;
            List list2 = list;
            String str14 = str7;
            Date date2 = date;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str8 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("connectionId", "connection_id", ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("status", "status", ro6Var);
                }
                if (str11 == null) {
                    throw lmc.f("displayName", "display_name", ro6Var);
                }
                if (str12 == null) {
                    throw lmc.f("identityProvider", "identity_provider", ro6Var);
                }
                if (str13 == null) {
                    throw lmc.f("baseUrl", "base_url", ro6Var);
                }
                if (list2 == null) {
                    throw lmc.f("scimGroupImplicitRoleAssignments", "scim_group_implicit_role_assignments", ro6Var);
                }
                if (str14 == null) {
                    throw lmc.f("bearerToken", "bearer_token", ro6Var);
                }
                if (date2 != null) {
                    return new SCIMConnectionWithBearerToken(str8, str9, str10, str11, str12, str13, list2, str14, date2);
                }
                throw lmc.f("bearerTokenExpiresAt", "bearer_token_expires_at", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("connectionId", "connection_id", ro6Var);
                    }
                    str = str8;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("status", "status", ro6Var);
                    }
                    str = str8;
                    str2 = str9;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("displayName", "display_name", ro6Var);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
                    break;
                case 4:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("identityProvider", "identity_provider", ro6Var);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
                    break;
                case 5:
                    str6 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str6 == null) {
                        throw lmc.l("baseUrl", "base_url", ro6Var);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
                    break;
                case 6:
                    List list3 = (List) this.listOfSCIMGroupImplicitRoleAssignmentAdapter.fromJson(ro6Var);
                    if (list3 == null) {
                        throw lmc.l("scimGroupImplicitRoleAssignments", "scim_group_implicit_role_assignments", ro6Var);
                    }
                    list = list3;
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    date = date2;
                    break;
                    break;
                case 7:
                    String str15 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str15 == null) {
                        throw lmc.l("bearerToken", "bearer_token", ro6Var);
                    }
                    str7 = str15;
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    date = date2;
                    break;
                    break;
                case 8:
                    date = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date == null) {
                        throw lmc.l("bearerTokenExpiresAt", "bearer_token_expires_at", ro6Var);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    break;
                    break;
                default:
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    list = list2;
                    str7 = str14;
                    date = date2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SCIMConnectionWithBearerToken sCIMConnectionWithBearerToken) {
        pp6Var.getClass();
        if (sCIMConnectionWithBearerToken == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getOrganizationId());
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getConnectionId());
        pp6Var.p("status");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getStatus());
        pp6Var.p("display_name");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getDisplayName());
        pp6Var.p("identity_provider");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getIdentityProvider());
        pp6Var.p("base_url");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getBaseUrl());
        pp6Var.p("scim_group_implicit_role_assignments");
        this.listOfSCIMGroupImplicitRoleAssignmentAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getScimGroupImplicitRoleAssignments());
        pp6Var.p("bearer_token");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getBearerToken());
        pp6Var.p("bearer_token_expires_at");
        this.dateAdapter.toJson(pp6Var, sCIMConnectionWithBearerToken.getBearerTokenExpiresAt());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(51, "GeneratedJsonAdapter(SCIMConnectionWithBearerToken)");
    }
}
