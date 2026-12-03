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
public final class TOTPRecoverResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final po6 options;
    private final cn6 sessionDataAdapter;
    private final cn6 stringAdapter;
    private final cn6 userDataAdapter;

    public TOTPRecoverResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("totp_id", "session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "user", "user_device");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "totpId");
        this.sessionDataAdapter = m18Var.a(SessionData.class, fn4Var, "session");
        this.userDataAdapter = m18Var.a(UserData.class, fn4Var, "user");
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "userDevice");
    }

    @Override // defpackage.cn6
    public TOTPRecoverResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        SessionData sessionData = null;
        String str2 = null;
        String str3 = null;
        UserData userData = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (ro6Var.l()) {
            String str4 = str;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("totpId", "totp_id", ro6Var);
                    }
                    continue;
                    break;
                case 1:
                    sessionData = (SessionData) this.sessionDataAdapter.fromJson(ro6Var);
                    if (sessionData == null) {
                        throw lmc.l("session", "session", ro6Var);
                    }
                    break;
                case 2:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    break;
                case 3:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    break;
                case 4:
                    userData = (UserData) this.userDataAdapter.fromJson(ro6Var);
                    if (userData == null) {
                        throw lmc.l("user", "user", ro6Var);
                    }
                    break;
                case 5:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    break;
            }
            str = str4;
        }
        String str5 = str;
        ro6Var.h();
        if (str5 == null) {
            throw lmc.f("totpId", "totp_id", ro6Var);
        }
        if (sessionData == null) {
            throw lmc.f("session", "session", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
        }
        if (userData != null) {
            return new TOTPRecoverResponseData(str5, sessionData, str2, str3, userData, sDKDeviceHistory);
        }
        throw lmc.f("user", "user", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, TOTPRecoverResponseData tOTPRecoverResponseData) {
        pp6Var.getClass();
        if (tOTPRecoverResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("totp_id");
        this.stringAdapter.toJson(pp6Var, tOTPRecoverResponseData.getTotpId());
        pp6Var.p("session");
        this.sessionDataAdapter.toJson(pp6Var, tOTPRecoverResponseData.getSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, tOTPRecoverResponseData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, tOTPRecoverResponseData.getSessionToken());
        pp6Var.p("user");
        this.userDataAdapter.toJson(pp6Var, tOTPRecoverResponseData.getUser());
        pp6Var.p("user_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, tOTPRecoverResponseData.getUserDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(45, "GeneratedJsonAdapter(TOTPRecoverResponseData)");
    }
}
