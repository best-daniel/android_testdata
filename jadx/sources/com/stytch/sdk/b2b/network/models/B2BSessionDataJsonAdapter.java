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
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BSessionDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 dateAdapter;
    private final cn6 listOfB2BAuthenticationFactorAdapter;
    private final cn6 listOfStringAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BSessionDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("member_session_id", "member_id", "organization_id", "started_at", "last_accessed_at", "expires_at", "authentication_factors", "custom_claims", "roles");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "memberSessionId");
        this.dateAdapter = m18Var.a(Date.class, fn4Var, "startedAt");
        this.listOfB2BAuthenticationFactorAdapter = m18Var.a(idf.i(List.class, B2BAuthenticationFactor.class), fn4Var, "authenticationFactors");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "customClaims");
        this.listOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "roles");
    }

    @Override // defpackage.cn6
    public B2BSessionData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Date date = null;
        Date date2 = null;
        Date date3 = null;
        List list = null;
        Map map = null;
        List list2 = null;
        while (true) {
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            Date date4 = date;
            Date date5 = date2;
            Date date6 = date3;
            List list3 = list;
            Map map2 = map;
            List list4 = list2;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str4 == null) {
                    throw lmc.f("memberSessionId", "member_session_id", ro6Var);
                }
                if (str5 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (date4 == null) {
                    throw lmc.f("startedAt", "started_at", ro6Var);
                }
                if (date5 == null) {
                    throw lmc.f("lastAccessedAt", "last_accessed_at", ro6Var);
                }
                if (date6 == null) {
                    throw lmc.f("expiresAt", "expires_at", ro6Var);
                }
                if (list3 == null) {
                    throw lmc.f("authenticationFactors", "authentication_factors", ro6Var);
                }
                if (list4 != null) {
                    return new B2BSessionData(str4, str5, str6, date4, date5, date6, list3, map2, list4);
                }
                throw lmc.f("roles", "roles", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("memberSessionId", "member_session_id", ro6Var);
                    }
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    str = str4;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str = str4;
                    str2 = str5;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
                    break;
                case 3:
                    date = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date == null) {
                        throw lmc.l("startedAt", "started_at", ro6Var);
                    }
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
                    break;
                case 4:
                    Date date7 = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date7 == null) {
                        throw lmc.l("lastAccessedAt", "last_accessed_at", ro6Var);
                    }
                    date2 = date7;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
                    break;
                case 5:
                    Date date8 = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date8 == null) {
                        throw lmc.l("expiresAt", "expires_at", ro6Var);
                    }
                    date3 = date8;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
                    break;
                case 6:
                    list = (List) this.listOfB2BAuthenticationFactorAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("authenticationFactors", "authentication_factors", ro6Var);
                    }
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    map = map2;
                    list2 = list4;
                    break;
                    break;
                case 7:
                    map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    list2 = list4;
                    break;
                case 8:
                    list2 = (List) this.listOfStringAdapter.fromJson(ro6Var);
                    if (list2 == null) {
                        throw lmc.l("roles", "roles", ro6Var);
                    }
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    break;
                    break;
                default:
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    list = list3;
                    map = map2;
                    list2 = list4;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSessionData b2BSessionData) {
        pp6Var.getClass();
        if (b2BSessionData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("member_session_id");
        this.stringAdapter.toJson(pp6Var, b2BSessionData.getMemberSessionId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, b2BSessionData.getMemberId());
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, b2BSessionData.getOrganizationId());
        pp6Var.p("started_at");
        this.dateAdapter.toJson(pp6Var, b2BSessionData.getStartedAt());
        pp6Var.p("last_accessed_at");
        this.dateAdapter.toJson(pp6Var, b2BSessionData.getLastAccessedAt());
        pp6Var.p("expires_at");
        this.dateAdapter.toJson(pp6Var, b2BSessionData.getExpiresAt());
        pp6Var.p("authentication_factors");
        this.listOfB2BAuthenticationFactorAdapter.toJson(pp6Var, b2BSessionData.getAuthenticationFactors());
        pp6Var.p("custom_claims");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, b2BSessionData.getCustomClaims());
        pp6Var.p("roles");
        this.listOfStringAdapter.toJson(pp6Var, b2BSessionData.getRoles());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(B2BSessionData)");
    }
}
