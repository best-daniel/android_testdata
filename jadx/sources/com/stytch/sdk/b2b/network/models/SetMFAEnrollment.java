package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.BuildConfig;
import com.stytch.sdk.common.utils.IEnumValue;
import defpackage.in6;
import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = BuildConfig.DEBUG)
public enum SetMFAEnrollment implements IEnumValue {
    ENROLL("enroll"),
    UNENROLL("unenroll");

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
    private final String jsonName;

    SetMFAEnrollment(String str) {
        this.jsonName = str;
    }

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    @Override // com.stytch.sdk.common.utils.IEnumValue
    public String getJsonName() {
        return this.jsonName;
    }
}
