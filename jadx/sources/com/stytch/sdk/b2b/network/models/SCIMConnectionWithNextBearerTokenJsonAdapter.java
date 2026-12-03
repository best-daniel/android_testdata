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
public final class SCIMConnectionWithNextBearerTokenJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfSCIMGroupImplicitRoleAssignmentAdapter;
    private final cn6 nullableDateAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public SCIMConnectionWithNextBearerTokenJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "connection_id", "status", "display_name", "identity_provider", "base_url", "scim_group_implicit_role_assignments", "next_bearer_token", "next_bearer_token_expires_at", "bearer_token_last_four", "bearer_token_expires_at");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.listOfSCIMGroupImplicitRoleAssignmentAdapter = m18Var.a(idf.i(List.class, SCIMGroupImplicitRoleAssignment.class), fn4Var, "scimGroupImplicitRoleAssignments");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "nextBearerToken");
        this.nullableDateAdapter = m18Var.a(Date.class, fn4Var, "nextBearerTokenExpiresAt");
    }

    @Override // defpackage.cn6
    public SCIMConnectionWithNextBearerToken fromJson(ro6 ro6Var) {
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
        String str8 = null;
        Date date2 = null;
        while (true) {
            String str9 = str;
            String str10 = str2;
            String str11 = str3;
            String str12 = str4;
            String str13 = str5;
            String str14 = str6;
            List list2 = list;
            String str15 = str7;
            Date date3 = date;
            String str16 = str8;
            if (!ro6Var.l()) {
                Date date4 = date2;
                ro6Var.h();
                if (str9 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("connectionId", "connection_id", ro6Var);
                }
                if (str11 == null) {
                    throw lmc.f("status", "status", ro6Var);
                }
                if (str12 == null) {
                    throw lmc.f("displayName", "display_name", ro6Var);
                }
                if (str13 == null) {
                    throw lmc.f("identityProvider", "identity_provider", ro6Var);
                }
                if (str14 == null) {
                    throw lmc.f("baseUrl", "base_url", ro6Var);
                }
                if (list2 != null) {
                    return new SCIMConnectionWithNextBearerToken(str9, str10, str11, str12, str13, str14, list2, str15, date3, str16, date4);
                }
                throw lmc.f("scimGroupImplicitRoleAssignments", "scim_group_implicit_role_assignments", ro6Var);
            }
            Date date5 = date2;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    date2 = date5;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("connectionId", "connection_id", ro6Var);
                    }
                    date2 = date5;
                    str = str9;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("status", "status", ro6Var);
                    }
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("displayName", "display_name", ro6Var);
                    }
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                    break;
                case 4:
                    String str17 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str17 == null) {
                        throw lmc.l("identityProvider", "identity_provider", ro6Var);
                    }
                    str5 = str17;
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                    break;
                case 5:
                    String str18 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str18 == null) {
                        throw lmc.l("baseUrl", "base_url", ro6Var);
                    }
                    str6 = str18;
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                    break;
                case 6:
                    list = (List) this.listOfSCIMGroupImplicitRoleAssignmentAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("scimGroupImplicitRoleAssignments", "scim_group_implicit_role_assignments", ro6Var);
                    }
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                    break;
                case 7:
                    str7 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    date = date3;
                    str8 = str16;
                    break;
                case 8:
                    date = (Date) this.nullableDateAdapter.fromJson(ro6Var);
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    str8 = str16;
                    break;
                case 9:
                    str8 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    break;
                case 10:
                    date2 = (Date) this.nullableDateAdapter.fromJson(ro6Var);
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
                default:
                    date2 = date5;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    list = list2;
                    str7 = str15;
                    date = date3;
                    str8 = str16;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SCIMConnectionWithNextBearerToken sCIMConnectionWithNextBearerToken) {
        pp6Var.getClass();
        if (sCIMConnectionWithNextBearerToken == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getOrganizationId());
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getConnectionId());
        pp6Var.p("status");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getStatus());
        pp6Var.p("display_name");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getDisplayName());
        pp6Var.p("identity_provider");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getIdentityProvider());
        pp6Var.p("base_url");
        this.stringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getBaseUrl());
        pp6Var.p("scim_group_implicit_role_assignments");
        this.listOfSCIMGroupImplicitRoleAssignmentAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getScimGroupImplicitRoleAssignments());
        pp6Var.p("next_bearer_token");
        this.nullableStringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getNextBearerToken());
        pp6Var.p("next_bearer_token_expires_at");
        this.nullableDateAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getNextBearerTokenExpiresAt());
        pp6Var.p("bearer_token_last_four");
        this.nullableStringAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getBearerTokenLastFour());
        pp6Var.p("bearer_token_expires_at");
        this.nullableDateAdapter.toJson(pp6Var, sCIMConnectionWithNextBearerToken.getBearerTokenExpiresAt());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(55, "GeneratedJsonAdapter(SCIMConnectionWithNextBearerToken)");
    }
}
