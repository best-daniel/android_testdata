package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.WebAuthNRegistrations;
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
public final class WebAuthnUpdateResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 stringAdapter;
    private final cn6 webAuthNRegistrationsAdapter;

    public WebAuthnUpdateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "webauthn_registration");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.webAuthNRegistrationsAdapter = m18Var.a(WebAuthNRegistrations.class, fn4Var, "webauthnRegistration");
    }

    @Override // defpackage.cn6
    public WebAuthnUpdateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        WebAuthNRegistrations webAuthNRegistrations = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("statusCode", "status_code", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("requestId", "request_id", ro6Var);
                }
            } else if (iK == 2 && (webAuthNRegistrations = (WebAuthNRegistrations) this.webAuthNRegistrationsAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("webauthnRegistration", "webauthn_registration", ro6Var);
            }
        }
        ro6Var.h();
        if (num == null) {
            throw lmc.f("statusCode", "status_code", ro6Var);
        }
        int iIntValue = num.intValue();
        if (str == null) {
            throw lmc.f("requestId", "request_id", ro6Var);
        }
        if (webAuthNRegistrations != null) {
            return new WebAuthnUpdateResponseData(iIntValue, str, webAuthNRegistrations);
        }
        throw lmc.f("webauthnRegistration", "webauthn_registration", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, WebAuthnUpdateResponseData webAuthnUpdateResponseData) {
        pp6Var.getClass();
        if (webAuthnUpdateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(webAuthnUpdateResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, webAuthnUpdateResponseData.getRequestId());
        pp6Var.p("webauthn_registration");
        this.webAuthNRegistrationsAdapter.toJson(pp6Var, webAuthnUpdateResponseData.getWebauthnRegistration());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(48, "GeneratedJsonAdapter(WebAuthnUpdateResponseData)");
    }
}
