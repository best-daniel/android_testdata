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
public final class NativeOAuthDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final po6 options;
    private final cn6 sessionDataAdapter;
    private final cn6 stringAdapter;
    private final cn6 userDataAdapter;

    public NativeOAuthDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "user", "user_created");
        fn4 fn4Var = fn4.a;
        this.sessionDataAdapter = m18Var.a(SessionData.class, fn4Var, "session");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "sessionJwt");
        this.userDataAdapter = m18Var.a(UserData.class, fn4Var, "user");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "userCreated");
    }

    @Override // defpackage.cn6
    public NativeOAuthData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        SessionData sessionData = null;
        String str = null;
        String str2 = null;
        UserData userData = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            Boolean bool2 = bool;
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                sessionData = (SessionData) this.sessionDataAdapter.fromJson(ro6Var);
                if (sessionData == null) {
                    throw lmc.l("session", "session", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
            } else if (iK == 2) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
            } else if (iK == 3) {
                userData = (UserData) this.userDataAdapter.fromJson(ro6Var);
                if (userData == null) {
                    throw lmc.l("user", "user", ro6Var);
                }
            } else if (iK == 4) {
                bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool == null) {
                    throw lmc.l("userCreated", "user_created", ro6Var);
                }
            }
            bool = bool2;
        }
        Boolean bool3 = bool;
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
        if (userData == null) {
            throw lmc.f("user", "user", ro6Var);
        }
        if (bool3 != null) {
            return new NativeOAuthData(sessionData, str, str2, userData, bool3.booleanValue());
        }
        throw lmc.f("userCreated", "user_created", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, NativeOAuthData nativeOAuthData) {
        pp6Var.getClass();
        if (nativeOAuthData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("session");
        this.sessionDataAdapter.toJson(pp6Var, nativeOAuthData.getSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, nativeOAuthData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, nativeOAuthData.getSessionToken());
        pp6Var.p("user");
        this.userDataAdapter.toJson(pp6Var, nativeOAuthData.getUser());
        pp6Var.p("user_created");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(nativeOAuthData.getUserCreated()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(NativeOAuthData)");
    }
}
