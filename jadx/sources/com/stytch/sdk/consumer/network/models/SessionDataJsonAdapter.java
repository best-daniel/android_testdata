package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.AuthenticationFactor;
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
public final class SessionDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 attributesDataAdapter;
    private final cn6 dateAdapter;
    private final cn6 listOfAuthenticationFactorAdapter;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public SessionDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("attributes", "custom_claims", "expires_at", "last_accessed_at", "session_id", "started_at", "user_id", "authentication_factors");
        fn4 fn4Var = fn4.a;
        this.attributesDataAdapter = m18Var.a(SessionData.AttributesData.class, fn4Var, "attributes");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "customClaims");
        this.dateAdapter = m18Var.a(Date.class, fn4Var, "expiresAt");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "sessionId");
        this.listOfAuthenticationFactorAdapter = m18Var.a(idf.i(List.class, AuthenticationFactor.class), fn4Var, "authenticationFactors");
    }

    @Override // defpackage.cn6
    public SessionData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        SessionData.AttributesData attributesData = null;
        Map map = null;
        Date date = null;
        Date date2 = null;
        String str = null;
        Date date3 = null;
        String str2 = null;
        List list = null;
        while (true) {
            SessionData.AttributesData attributesData2 = attributesData;
            Map map2 = map;
            Date date4 = date;
            Date date5 = date2;
            String str3 = str;
            Date date6 = date3;
            String str4 = str2;
            if (!ro6Var.l()) {
                List list2 = list;
                ro6Var.h();
                if (attributesData2 == null) {
                    throw lmc.f("attributes", "attributes", ro6Var);
                }
                if (date4 == null) {
                    throw lmc.f("expiresAt", "expires_at", ro6Var);
                }
                if (date5 == null) {
                    throw lmc.f("lastAccessedAt", "last_accessed_at", ro6Var);
                }
                if (str3 == null) {
                    throw lmc.f("sessionId", "session_id", ro6Var);
                }
                if (date6 == null) {
                    throw lmc.f("startedAt", "started_at", ro6Var);
                }
                if (str4 == null) {
                    throw lmc.f("userId", "user_id", ro6Var);
                }
                if (list2 != null) {
                    return new SessionData(attributesData2, map2, date4, date5, str3, date6, str4, list2);
                }
                throw lmc.f("authenticationFactors", "authentication_factors", ro6Var);
            }
            List list3 = list;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    list = list3;
                    attributesData = attributesData2;
                    map = map2;
                    date = date4;
                    date2 = date5;
                    str = str3;
                    date3 = date6;
                    str2 = str4;
                    break;
                case 0:
                    attributesData = (SessionData.AttributesData) this.attributesDataAdapter.fromJson(ro6Var);
                    if (attributesData == null) {
                        throw lmc.l("attributes", "attributes", ro6Var);
                    }
                    list = list3;
                    map = map2;
                    date = date4;
                    date2 = date5;
                    str = str3;
                    date3 = date6;
                    str2 = str4;
                    break;
                    break;
                case 1:
                    map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                    list = list3;
                    attributesData = attributesData2;
                    date = date4;
                    date2 = date5;
                    str = str3;
                    date3 = date6;
                    str2 = str4;
                    break;
                case 2:
                    date = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date == null) {
                        throw lmc.l("expiresAt", "expires_at", ro6Var);
                    }
                    list = list3;
                    attributesData = attributesData2;
                    map = map2;
                    date2 = date5;
                    str = str3;
                    date3 = date6;
                    str2 = str4;
                    break;
                    break;
                case 3:
                    date2 = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date2 == null) {
                        throw lmc.l("lastAccessedAt", "last_accessed_at", ro6Var);
                    }
                    list = list3;
                    attributesData = attributesData2;
                    map = map2;
                    date = date4;
                    str = str3;
                    date3 = date6;
                    str2 = str4;
                    break;
                    break;
                case 4:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("sessionId", "session_id", ro6Var);
                    }
                    list = list3;
                    attributesData = attributesData2;
                    map = map2;
                    date = date4;
                    date2 = date5;
                    date3 = date6;
                    str2 = str4;
                    break;
                    break;
                case 5:
                    date3 = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date3 == null) {
                        throw lmc.l("startedAt", "started_at", ro6Var);
                    }
                    list = list3;
                    attributesData = attributesData2;
                    map = map2;
                    date = date4;
                    date2 = date5;
                    str = str3;
                    str2 = str4;
                    break;
                    break;
                case 6:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("userId", "user_id", ro6Var);
                    }
                    list = list3;
                    attributesData = attributesData2;
                    map = map2;
                    date = date4;
                    date2 = date5;
                    str = str3;
                    date3 = date6;
                    break;
                    break;
                case 7:
                    list = (List) this.listOfAuthenticationFactorAdapter.fromJson(ro6Var);
                    if (list == null) {
                        throw lmc.l("authenticationFactors", "authentication_factors", ro6Var);
                    }
                    attributesData = attributesData2;
                    map = map2;
                    date = date4;
                    date2 = date5;
                    str = str3;
                    date3 = date6;
                    str2 = str4;
                    break;
                default:
                    list = list3;
                    attributesData = attributesData2;
                    map = map2;
                    date = date4;
                    date2 = date5;
                    str = str3;
                    date3 = date6;
                    str2 = str4;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SessionData sessionData) {
        pp6Var.getClass();
        if (sessionData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("attributes");
        this.attributesDataAdapter.toJson(pp6Var, sessionData.getAttributes());
        pp6Var.p("custom_claims");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, sessionData.getCustomClaims());
        pp6Var.p("expires_at");
        this.dateAdapter.toJson(pp6Var, sessionData.getExpiresAt());
        pp6Var.p("last_accessed_at");
        this.dateAdapter.toJson(pp6Var, sessionData.getLastAccessedAt());
        pp6Var.p("session_id");
        this.stringAdapter.toJson(pp6Var, sessionData.getSessionId());
        pp6Var.p("started_at");
        this.dateAdapter.toJson(pp6Var, sessionData.getStartedAt());
        pp6Var.p("user_id");
        this.stringAdapter.toJson(pp6Var, sessionData.getUserId());
        pp6Var.p("authentication_factors");
        this.listOfAuthenticationFactorAdapter.toJson(pp6Var, sessionData.getAuthenticationFactors());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(33, "GeneratedJsonAdapter(SessionData)");
    }
}
