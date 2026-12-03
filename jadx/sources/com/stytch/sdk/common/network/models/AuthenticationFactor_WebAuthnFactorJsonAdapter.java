package com.stytch.sdk.common.network.models;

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
public final class AuthenticationFactor_WebAuthnFactorJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 stringAdapter;

    public AuthenticationFactor_WebAuthnFactorJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("webauthn_registration_id", "domain", "user_agent");
        this.stringAdapter = m18Var.a(String.class, fn4.a, "webauthnRegistrationId");
    }

    @Override // defpackage.cn6
    public AuthenticationFactor.WebAuthnFactor fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("webauthnRegistrationId", "webauthn_registration_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("domain", "domain", ro6Var);
                }
            } else if (iK == 2 && (str3 = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("userAgent", "user_agent", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("webauthnRegistrationId", "webauthn_registration_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("domain", "domain", ro6Var);
        }
        if (str3 != null) {
            return new AuthenticationFactor.WebAuthnFactor(str, str2, str3);
        }
        throw lmc.f("userAgent", "user_agent", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, AuthenticationFactor.WebAuthnFactor webAuthnFactor) {
        pp6Var.getClass();
        if (webAuthnFactor == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("webauthn_registration_id");
        this.stringAdapter.toJson(pp6Var, webAuthnFactor.getWebauthnRegistrationId());
        pp6Var.p("domain");
        this.stringAdapter.toJson(pp6Var, webAuthnFactor.getDomain());
        pp6Var.p("user_agent");
        this.stringAdapter.toJson(pp6Var, webAuthnFactor.getUserAgent());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(57, "GeneratedJsonAdapter(AuthenticationFactor.WebAuthnFactor)");
    }
}
