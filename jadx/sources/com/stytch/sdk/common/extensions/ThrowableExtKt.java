package com.stytch.sdk.common.extensions;

import com.stytch.sdk.common.StytchLog;
import com.stytch.sdk.common.errors.StytchAPIUnreachableError;
import com.stytch.sdk.common.errors.StytchError;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ThrowableExtKt {
    public static final StytchError toStytchError(Throwable th) {
        th.getClass();
        if (th instanceof StytchError) {
            return (StytchError) th;
        }
        if (th instanceof HttpException) {
            return HttpExceptionExtKt.toStytchError((HttpException) th);
        }
        th.printStackTrace();
        StytchLog.INSTANCE.w("Network Error");
        String message = th.getMessage();
        if (message == null) {
            message = "Invalid or no response from server";
        }
        return new StytchAPIUnreachableError(message, th);
    }
}
