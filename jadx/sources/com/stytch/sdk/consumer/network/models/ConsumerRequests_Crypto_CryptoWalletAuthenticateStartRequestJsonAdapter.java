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
public final class ConsumerRequests_Crypto_CryptoWalletAuthenticateStartRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 cryptoWalletTypeAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_Crypto_CryptoWalletAuthenticateStartRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("crypto_wallet_address", "crypto_wallet_type");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "cryptoWalletAddress");
        this.cryptoWalletTypeAdapter = m18Var.a(CryptoWalletType.class, fn4Var, "cryptoWalletType");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.Crypto.CryptoWalletAuthenticateStartRequest fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        CryptoWalletType cryptoWalletType = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("cryptoWalletAddress", "crypto_wallet_address", ro6Var);
                }
            } else if (iK == 1 && (cryptoWalletType = (CryptoWalletType) this.cryptoWalletTypeAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("cryptoWalletType", "crypto_wallet_type", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("cryptoWalletAddress", "crypto_wallet_address", ro6Var);
        }
        if (cryptoWalletType != null) {
            return new ConsumerRequests.Crypto.CryptoWalletAuthenticateStartRequest(str, cryptoWalletType);
        }
        throw lmc.f("cryptoWalletType", "crypto_wallet_type", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.Crypto.CryptoWalletAuthenticateStartRequest cryptoWalletAuthenticateStartRequest) {
        pp6Var.getClass();
        if (cryptoWalletAuthenticateStartRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("crypto_wallet_address");
        this.stringAdapter.toJson(pp6Var, cryptoWalletAuthenticateStartRequest.getCryptoWalletAddress());
        pp6Var.p("crypto_wallet_type");
        this.cryptoWalletTypeAdapter.toJson(pp6Var, cryptoWalletAuthenticateStartRequest.getCryptoWalletType());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(82, "GeneratedJsonAdapter(ConsumerRequests.Crypto.CryptoWalletAuthenticateStartRequest)");
    }
}
