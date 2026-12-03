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
public final class CreateResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final cn6 nullableBooleanAdapter;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 sessionDataAdapter;
    private final cn6 stringAdapter;
    private final cn6 userDataAdapter;

    public CreateResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("method_id", "request_id", "status_code", "reset_sessions", "session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "user", "email_id", "user_id", "user_device");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "methodId");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "statusCode");
        this.nullableBooleanAdapter = m18Var.a(Boolean.class, fn4Var, "resetSessions");
        this.sessionDataAdapter = m18Var.a(SessionData.class, fn4Var, "session");
        this.userDataAdapter = m18Var.a(UserData.class, fn4Var, "user");
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "userDevice");
    }

    @Override // defpackage.cn6
    public CreateResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        SessionData sessionData = null;
        String str3 = null;
        String str4 = null;
        UserData userData = null;
        String str5 = null;
        String str6 = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (true) {
            Integer num2 = num;
            String str7 = str;
            String str8 = str2;
            Boolean bool2 = bool;
            SessionData sessionData2 = sessionData;
            String str9 = str3;
            String str10 = str4;
            UserData userData2 = userData;
            String str11 = str5;
            String str12 = str6;
            SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str8 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (sessionData2 == null) {
                    throw lmc.f("session", "session", ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (userData2 == null) {
                    throw lmc.f("user", "user", ro6Var);
                }
                if (str11 == null) {
                    throw lmc.f("emailId", "email_id", ro6Var);
                }
                if (str12 != null) {
                    return new CreateResponse(str7, str8, iIntValue, bool2, sessionData2, str9, str10, userData2, str11, str12, sDKDeviceHistory2);
                }
                throw lmc.f("userId", "user_id", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                case 0:
                    str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    num = num2;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 2:
                    Integer num3 = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num3 == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    num = num3;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 3:
                    bool = (Boolean) this.nullableBooleanAdapter.fromJson(ro6Var);
                    num = num2;
                    str = str7;
                    str2 = str8;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                case 4:
                    sessionData = (SessionData) this.sessionDataAdapter.fromJson(ro6Var);
                    if (sessionData == null) {
                        throw lmc.l("session", "session", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 5:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 6:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 7:
                    userData = (UserData) this.userDataAdapter.fromJson(ro6Var);
                    if (userData == null) {
                        throw lmc.l("user", "user", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 8:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("emailId", "email_id", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 9:
                    str6 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str6 == null) {
                        throw lmc.l("userId", "user_id", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 10:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    break;
                default:
                    num = num2;
                    str = str7;
                    str2 = str8;
                    bool = bool2;
                    sessionData = sessionData2;
                    str3 = str9;
                    str4 = str10;
                    userData = userData2;
                    str5 = str11;
                    str6 = str12;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, CreateResponse createResponse) {
        pp6Var.getClass();
        if (createResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("method_id");
        this.nullableStringAdapter.toJson(pp6Var, createResponse.getMethodId());
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, createResponse.getRequestId());
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(createResponse.getStatusCode()));
        pp6Var.p("reset_sessions");
        this.nullableBooleanAdapter.toJson(pp6Var, createResponse.getResetSessions());
        pp6Var.p("session");
        this.sessionDataAdapter.toJson(pp6Var, createResponse.getSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, createResponse.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, createResponse.getSessionToken());
        pp6Var.p("user");
        this.userDataAdapter.toJson(pp6Var, createResponse.getUser());
        pp6Var.p("email_id");
        this.stringAdapter.toJson(pp6Var, createResponse.getEmailId());
        pp6Var.p("user_id");
        this.stringAdapter.toJson(pp6Var, createResponse.getUserId());
        pp6Var.p("user_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, createResponse.getUserDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(CreateResponse)");
    }
}
