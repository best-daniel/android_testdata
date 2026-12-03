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
public final class PasswordsExistingPasswordResetResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final po6 options;
    private final cn6 sessionDataAdapter;
    private final cn6 stringAdapter;
    private final cn6 userDataAdapter;

    public PasswordsExistingPasswordResetResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("user_device", "session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "user");
        fn4 fn4Var = fn4.a;
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "userDevice");
        this.sessionDataAdapter = m18Var.a(SessionData.class, fn4Var, "session");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "sessionJwt");
        this.userDataAdapter = m18Var.a(UserData.class, fn4Var, "user");
    }

    @Override // defpackage.cn6
    public PasswordsExistingPasswordResetResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        SDKDeviceHistory sDKDeviceHistory = null;
        SessionData sessionData = null;
        String str = null;
        String str2 = null;
        UserData userData = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
            } else if (iK == 1) {
                sessionData = (SessionData) this.sessionDataAdapter.fromJson(ro6Var);
                if (sessionData == null) {
                    throw lmc.l("session", "session", ro6Var);
                }
            } else if (iK == 2) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
            } else if (iK == 3) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
            } else if (iK == 4 && (userData = (UserData) this.userDataAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("user", "user", ro6Var);
            }
        }
        ro6Var.h();
        if (sessionData == null) {
            throw lmc.f("session", "session", ro6Var);
        }
        if (str == null) {
            throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
        }
        if (userData != null) {
            return new PasswordsExistingPasswordResetResponseData(sDKDeviceHistory, sessionData, str, str2, userData);
        }
        throw lmc.f("user", "user", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, PasswordsExistingPasswordResetResponseData passwordsExistingPasswordResetResponseData) {
        pp6Var.getClass();
        if (passwordsExistingPasswordResetResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("user_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, passwordsExistingPasswordResetResponseData.getUserDevice());
        pp6Var.p("session");
        this.sessionDataAdapter.toJson(pp6Var, passwordsExistingPasswordResetResponseData.getSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, passwordsExistingPasswordResetResponseData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, passwordsExistingPasswordResetResponseData.getSessionToken());
        pp6Var.p("user");
        this.userDataAdapter.toJson(pp6Var, passwordsExistingPasswordResetResponseData.getUser());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(64, "GeneratedJsonAdapter(PasswordsExistingPasswordResetResponseData)");
    }
}
