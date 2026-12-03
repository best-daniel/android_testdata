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
public final class ConsumerRequests_Crypto_CryptoWalletAuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 cryptoWalletTypeAdapter;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_Crypto_CryptoWalletAuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("crypto_wallet_address", "crypto_wallet_type", "signature", "session_duration_minutes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "cryptoWalletAddress");
        this.cryptoWalletTypeAdapter = m18Var.a(CryptoWalletType.class, fn4Var, "cryptoWalletType");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.Crypto.CryptoWalletAuthenticateRequest fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        CryptoWalletType cryptoWalletType = null;
        String str2 = null;
        Integer num = null;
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
            } else if (iK == 1) {
                cryptoWalletType = (CryptoWalletType) this.cryptoWalletTypeAdapter.fromJson(ro6Var);
                if (cryptoWalletType == null) {
                    throw lmc.l("cryptoWalletType", "crypto_wallet_type", ro6Var);
                }
            } else if (iK == 2) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("signature", "signature", ro6Var);
                }
            } else if (iK == 3 && (num = (Integer) this.intAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("cryptoWalletAddress", "crypto_wallet_address", ro6Var);
        }
        if (cryptoWalletType == null) {
            throw lmc.f("cryptoWalletType", "crypto_wallet_type", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("signature", "signature", ro6Var);
        }
        if (num != null) {
            return new ConsumerRequests.Crypto.CryptoWalletAuthenticateRequest(str, cryptoWalletType, str2, num.intValue());
        }
        throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.Crypto.CryptoWalletAuthenticateRequest cryptoWalletAuthenticateRequest) {
        pp6Var.getClass();
        if (cryptoWalletAuthenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("crypto_wallet_address");
        this.stringAdapter.toJson(pp6Var, cryptoWalletAuthenticateRequest.getCryptoWalletAddress());
        pp6Var.p("crypto_wallet_type");
        this.cryptoWalletTypeAdapter.toJson(pp6Var, cryptoWalletAuthenticateRequest.getCryptoWalletType());
        pp6Var.p("signature");
        this.stringAdapter.toJson(pp6Var, cryptoWalletAuthenticateRequest.getSignature());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(cryptoWalletAuthenticateRequest.getSessionDurationMinutes()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(77, "GeneratedJsonAdapter(ConsumerRequests.Crypto.CryptoWalletAuthenticateRequest)");
    }
}
