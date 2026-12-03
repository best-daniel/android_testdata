package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.BuildConfig;
import defpackage.in6;
import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = BuildConfig.DEBUG)
public enum OAuthTenantJitProvisioning {
    ALL_ALLOWED,
    RESTRICTED,
    NOT_ALLOWED;

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());

    public static pq4 getEntries() {
        return $ENTRIES;
    }
}
