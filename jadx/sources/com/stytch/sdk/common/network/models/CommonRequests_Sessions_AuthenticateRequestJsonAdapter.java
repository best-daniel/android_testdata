package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonRequests_Sessions_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableIntAdapter;
    private final po6 options;

    public CommonRequests_Sessions_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("session_duration_minutes");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4.a, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public CommonRequests.Sessions.AuthenticateRequest fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        return new CommonRequests.Sessions.AuthenticateRequest(num);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, CommonRequests.Sessions.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("session_duration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, authenticateRequest.getSessionDurationMinutes());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(65, "GeneratedJsonAdapter(CommonRequests.Sessions.AuthenticateRequest)");
    }
}
