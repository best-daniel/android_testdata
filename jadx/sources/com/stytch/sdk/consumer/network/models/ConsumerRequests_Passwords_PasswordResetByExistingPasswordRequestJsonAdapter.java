package com.stytch.sdk.consumer.network.models;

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
public final class ConsumerRequests_Passwords_PasswordResetByExistingPasswordRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_Passwords_PasswordResetByExistingPasswordRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email", "existing_password", "new_password", "session_duration_minutes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "email");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.Passwords.PasswordResetByExistingPasswordRequest fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("email", "email", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("existingPassword", "existing_password", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("newPassword", "new_password", ro6Var);
                }
            } else if (iK == 3 && (num = (Integer) this.intAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("email", "email", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("existingPassword", "existing_password", ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("newPassword", "new_password", ro6Var);
        }
        if (num != null) {
            return new ConsumerRequests.Passwords.PasswordResetByExistingPasswordRequest(str, str2, str3, num.intValue());
        }
        throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.Passwords.PasswordResetByExistingPasswordRequest passwordResetByExistingPasswordRequest) {
        pp6Var.getClass();
        if (passwordResetByExistingPasswordRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email");
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordRequest.getEmail());
        pp6Var.p("existing_password");
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordRequest.getExistingPassword());
        pp6Var.p("new_password");
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordRequest.getNewPassword());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(passwordResetByExistingPasswordRequest.getSessionDurationMinutes()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(87, "GeneratedJsonAdapter(ConsumerRequests.Passwords.PasswordResetByExistingPasswordRequest)");
    }
}
