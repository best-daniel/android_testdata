package com.stytch.sdk.consumer.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TOTPCreateResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public TOTPCreateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("totp_id", "secret", "qr_code", "recovery_codes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "totpId");
        this.listOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "recoveryCodes");
    }

    @Override // defpackage.cn6
    public TOTPCreateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("totpId", "totp_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("secret", "secret", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("qrCode", "qr_code", ro6Var);
                }
            } else if (iK == 3 && (list = (List) this.listOfStringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("recoveryCodes", "recovery_codes", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("totpId", "totp_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("secret", "secret", ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("qrCode", "qr_code", ro6Var);
        }
        if (list != null) {
            return new TOTPCreateResponseData(str, str2, str3, list);
        }
        throw lmc.f("recoveryCodes", "recovery_codes", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, TOTPCreateResponseData tOTPCreateResponseData) {
        pp6Var.getClass();
        if (tOTPCreateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("totp_id");
        this.stringAdapter.toJson(pp6Var, tOTPCreateResponseData.getTotpId());
        pp6Var.p("secret");
        this.stringAdapter.toJson(pp6Var, tOTPCreateResponseData.getSecret());
        pp6Var.p("qr_code");
        this.stringAdapter.toJson(pp6Var, tOTPCreateResponseData.getQrCode());
        pp6Var.p("recovery_codes");
        this.listOfStringAdapter.toJson(pp6Var, tOTPCreateResponseData.getRecoveryCodes());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(44, "GeneratedJsonAdapter(TOTPCreateResponseData)");
    }
}
