package com.stytch.sdk.b2b;

import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum B2BAuthMethod {
    EMAIL_MAGIC_LINKS,
    EMAIL_OTP,
    OAUTH,
    PASSWORDS,
    SSO;

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());

    public static pq4 getEntries() {
        return $ENTRIES;
    }
}
