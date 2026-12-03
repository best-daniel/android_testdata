package com.stytch.sdk.common.utils;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.EndpointOptions;
import defpackage.oe9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class GetApiUrlKt {
    public static final String getApiUrl(String str, EndpointOptions endpointOptions, boolean z) {
        endpointOptions.getClass();
        if (str == null) {
            str = z ? endpointOptions.getTestDomain() : endpointOptions.getLiveDomain();
        }
        return oe9.m("https://", str, ConstantsKt.API_URL_PATH);
    }
}
