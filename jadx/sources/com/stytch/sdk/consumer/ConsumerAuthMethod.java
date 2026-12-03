package com.stytch.sdk.consumer;

import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum ConsumerAuthMethod {
    BIOMETRICS,
    CRYPTO,
    EMAIL_MAGIC_LINKS,
    GOOGLE_ONE_TAP,
    OAUTH,
    OTP,
    PASSKEYS,
    PASSWORDS,
    TOTP;

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());

    public static pq4 getEntries() {
        return $ENTRIES;
    }
}
