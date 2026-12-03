package com.stytch.sdk.common.extensions;

import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ResponseExtKt {
    private static final int HTTP_UNAUTHORIZED = 403;

    public static final boolean requiresCaptcha(Response response) {
        response.getClass();
        return response.d == HTTP_UNAUTHORIZED;
    }
}
