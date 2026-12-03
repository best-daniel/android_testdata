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
public final class AuthenticationFactor_CryptoWalletFactorJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 stringAdapter;

    public AuthenticationFactor_CryptoWalletFactorJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("crypto_wallet_id", "crypto_wallet_address", "crypto_wallet_type");
        this.stringAdapter = m18Var.a(String.class, fn4.a, "cryptoWalletId");
    }

    @Override // defpackage.cn6
    public AuthenticationFactor.CryptoWalletFactor fromJson(ro6 ro6Var) {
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
                    throw lmc.l("cryptoWalletId", "crypto_wallet_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("cryptoWalletAddress", "crypto_wallet_address", ro6Var);
                }
            } else if (iK == 2 && (str3 = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("cryptoWalletType", "crypto_wallet_type", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("cryptoWalletId", "crypto_wallet_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("cryptoWalletAddress", "crypto_wallet_address", ro6Var);
        }
        if (str3 != null) {
            return new AuthenticationFactor.CryptoWalletFactor(str, str2, str3);
        }
        throw lmc.f("cryptoWalletType", "crypto_wallet_type", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, AuthenticationFactor.CryptoWalletFactor cryptoWalletFactor) {
        pp6Var.getClass();
        if (cryptoWalletFactor == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("crypto_wallet_id");
        this.stringAdapter.toJson(pp6Var, cryptoWalletFactor.getCryptoWalletId());
        pp6Var.p("crypto_wallet_address");
        this.stringAdapter.toJson(pp6Var, cryptoWalletFactor.getCryptoWalletAddress());
        pp6Var.p("crypto_wallet_type");
        this.stringAdapter.toJson(pp6Var, cryptoWalletFactor.getCryptoWalletType());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(61, "GeneratedJsonAdapter(AuthenticationFactor.CryptoWalletFactor)");
    }
}
