package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class OAuthDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final cn6 oAuthProviderValuesAdapter;
    private final po6 options;
    private final cn6 sessionDataAdapter;
    private final cn6 stringAdapter;
    private final cn6 userDataAdapter;

    public OAuthDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "user", "oauth_user_registration_id", "provider_subject", "provider_type", "provider_values");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.sessionDataAdapter = m18Var.a(SessionData.class, fn4Var, "session");
        this.userDataAdapter = m18Var.a(UserData.class, fn4Var, "user");
        this.oAuthProviderValuesAdapter = m18Var.a(OAuthData.OAuthProviderValues.class, fn4Var, "providerValues");
    }

    @Override // defpackage.cn6
    public OAuthData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        SessionData sessionData = null;
        String str2 = null;
        String str3 = null;
        UserData userData = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        OAuthData.OAuthProviderValues oAuthProviderValues = null;
        while (true) {
            Integer num2 = num;
            String str7 = str;
            SessionData sessionData2 = sessionData;
            String str8 = str2;
            String str9 = str3;
            UserData userData2 = userData;
            String str10 = str4;
            String str11 = str5;
            String str12 = str6;
            OAuthData.OAuthProviderValues oAuthProviderValues2 = oAuthProviderValues;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (str7 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (sessionData2 == null) {
                    throw lmc.f("session", "session", ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (userData2 == null) {
                    throw lmc.f("user", "user", ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("oauthUserRegistrationId", "oauth_user_registration_id", ro6Var);
                }
                if (str11 == null) {
                    throw lmc.f("providerSubject", "provider_subject", ro6Var);
                }
                if (str12 == null) {
                    throw lmc.f("providerType", "provider_type", ro6Var);
                }
                if (oAuthProviderValues2 != null) {
                    return new OAuthData(iIntValue, str7, sessionData2, str8, str9, userData2, str10, str11, str12, oAuthProviderValues2);
                }
                throw lmc.f("providerValues", "provider_values", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                case 0:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                case 1:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    num = num2;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 2:
                    sessionData = (SessionData) this.sessionDataAdapter.fromJson(ro6Var);
                    if (sessionData == null) {
                        throw lmc.l("session", "session", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 3:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 4:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 5:
                    userData = (UserData) this.userDataAdapter.fromJson(ro6Var);
                    if (userData == null) {
                        throw lmc.l("user", "user", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 6:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("oauthUserRegistrationId", "oauth_user_registration_id", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 7:
                    String str13 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str13 == null) {
                        throw lmc.l("providerSubject", "provider_subject", ro6Var);
                    }
                    str5 = str13;
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 8:
                    String str14 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str14 == null) {
                        throw lmc.l("providerType", "provider_type", ro6Var);
                    }
                    str6 = str14;
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
                    break;
                case 9:
                    oAuthProviderValues = (OAuthData.OAuthProviderValues) this.oAuthProviderValuesAdapter.fromJson(ro6Var);
                    if (oAuthProviderValues == null) {
                        throw lmc.l("providerValues", "provider_values", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    break;
                    break;
                default:
                    num = num2;
                    str = str7;
                    sessionData = sessionData2;
                    str2 = str8;
                    str3 = str9;
                    userData = userData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    oAuthProviderValues = oAuthProviderValues2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OAuthData oAuthData) {
        pp6Var.getClass();
        if (oAuthData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(oAuthData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, oAuthData.getRequestId());
        pp6Var.p("session");
        this.sessionDataAdapter.toJson(pp6Var, oAuthData.getSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, oAuthData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, oAuthData.getSessionToken());
        pp6Var.p("user");
        this.userDataAdapter.toJson(pp6Var, oAuthData.getUser());
        pp6Var.p("oauth_user_registration_id");
        this.stringAdapter.toJson(pp6Var, oAuthData.getOauthUserRegistrationId());
        pp6Var.p("provider_subject");
        this.stringAdapter.toJson(pp6Var, oAuthData.getProviderSubject());
        pp6Var.p("provider_type");
        this.stringAdapter.toJson(pp6Var, oAuthData.getProviderType());
        pp6Var.p("provider_values");
        this.oAuthProviderValuesAdapter.toJson(pp6Var, oAuthData.getProviderValues());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(31, "GeneratedJsonAdapter(OAuthData)");
    }
}
