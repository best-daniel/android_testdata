package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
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
public final class BiometricsAuthDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final po6 options;
    private final cn6 sessionDataAdapter;
    private final cn6 stringAdapter;
    private final cn6 userDataAdapter;

    public BiometricsAuthDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "user", "biometric_registration_id", "user_device");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.sessionDataAdapter = m18Var.a(SessionData.class, fn4Var, "session");
        this.userDataAdapter = m18Var.a(UserData.class, fn4Var, "user");
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "userDevice");
    }

    @Override // defpackage.cn6
    public BiometricsAuthData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        SessionData sessionData = null;
        String str2 = null;
        String str3 = null;
        UserData userData = null;
        String str4 = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (true) {
            Integer num2 = num;
            String str5 = str;
            SessionData sessionData2 = sessionData;
            String str6 = str2;
            String str7 = str3;
            UserData userData2 = userData;
            if (!ro6Var.l()) {
                String str8 = str4;
                ro6Var.h();
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (str5 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (sessionData2 == null) {
                    throw lmc.f("session", "session", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (userData2 == null) {
                    throw lmc.f("user", "user", ro6Var);
                }
                if (str8 != null) {
                    return new BiometricsAuthData(iIntValue, str5, sessionData2, str6, str7, userData2, str8, sDKDeviceHistory);
                }
                throw lmc.f("biometricRegistrationId", "biometric_registration_id", ro6Var);
            }
            String str9 = str4;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num2;
                    str4 = str9;
                    str = str5;
                    sessionData = sessionData2;
                    str2 = str6;
                    str3 = str7;
                    userData = userData2;
                    break;
                case 0:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    str4 = str9;
                    str = str5;
                    sessionData = sessionData2;
                    str2 = str6;
                    str3 = str7;
                    userData = userData2;
                    break;
                case 1:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    num = num2;
                    str4 = str9;
                    sessionData = sessionData2;
                    str2 = str6;
                    str3 = str7;
                    userData = userData2;
                    break;
                    break;
                case 2:
                    sessionData = (SessionData) this.sessionDataAdapter.fromJson(ro6Var);
                    if (sessionData == null) {
                        throw lmc.l("session", "session", ro6Var);
                    }
                    num = num2;
                    str4 = str9;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    userData = userData2;
                    break;
                    break;
                case 3:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    num = num2;
                    str4 = str9;
                    str = str5;
                    sessionData = sessionData2;
                    str3 = str7;
                    userData = userData2;
                    break;
                    break;
                case 4:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    num = num2;
                    str4 = str9;
                    str = str5;
                    sessionData = sessionData2;
                    str2 = str6;
                    userData = userData2;
                    break;
                    break;
                case 5:
                    UserData userData3 = (UserData) this.userDataAdapter.fromJson(ro6Var);
                    if (userData3 == null) {
                        throw lmc.l("user", "user", ro6Var);
                    }
                    userData = userData3;
                    num = num2;
                    str4 = str9;
                    str = str5;
                    sessionData = sessionData2;
                    str2 = str6;
                    str3 = str7;
                    break;
                    break;
                case 6:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("biometricRegistrationId", "biometric_registration_id", ro6Var);
                    }
                    num = num2;
                    str = str5;
                    sessionData = sessionData2;
                    str2 = str6;
                    str3 = str7;
                    userData = userData2;
                    break;
                    break;
                case 7:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    num = num2;
                    str4 = str9;
                    str = str5;
                    sessionData = sessionData2;
                    str2 = str6;
                    str3 = str7;
                    userData = userData2;
                    break;
                default:
                    num = num2;
                    str4 = str9;
                    str = str5;
                    sessionData = sessionData2;
                    str2 = str6;
                    str3 = str7;
                    userData = userData2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, BiometricsAuthData biometricsAuthData) {
        pp6Var.getClass();
        if (biometricsAuthData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(biometricsAuthData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, biometricsAuthData.getRequestId());
        pp6Var.p("session");
        this.sessionDataAdapter.toJson(pp6Var, biometricsAuthData.getSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, biometricsAuthData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, biometricsAuthData.getSessionToken());
        pp6Var.p("user");
        this.userDataAdapter.toJson(pp6Var, biometricsAuthData.getUser());
        pp6Var.p("biometric_registration_id");
        this.stringAdapter.toJson(pp6Var, biometricsAuthData.getBiometricRegistrationId());
        pp6Var.p("user_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, biometricsAuthData.getUserDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(40, "GeneratedJsonAdapter(BiometricsAuthData)");
    }
}
