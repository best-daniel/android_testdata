package com.stytch.sdk.common.extensions;

import com.stytch.sdk.common.StytchLog;
import com.stytch.sdk.common.errors.StytchAPIError;
import com.stytch.sdk.common.errors.StytchAPIErrorType;
import com.stytch.sdk.common.errors.StytchAPISchemaError;
import com.stytch.sdk.common.errors.StytchAPIUnreachableError;
import com.stytch.sdk.common.errors.StytchError;
import com.stytch.sdk.common.network.models.StytchErrorResponse;
import com.stytch.sdk.common.network.models.StytchSchemaError;
import defpackage.ih1;
import defpackage.lmc;
import defpackage.m18;
import defpackage.the;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpExceptionExtKt {
    public static final StytchError toStytchError(HttpException httpException) {
        httpException.getClass();
        int i = httpException.a;
        ResponseBody responseBody = httpException.b.c;
        Object obj = null;
        String strH = responseBody != null ? responseBody.h() : null;
        if (strH != null) {
            try {
                try {
                    obj = (StytchErrorResponse) new m18(new the(8)).a(StytchErrorResponse.class, lmc.a, null).fromJson(strH);
                } catch (Throwable unused) {
                    obj = (StytchSchemaError) new m18(new the(8)).a(StytchSchemaError.class, lmc.a, null).fromJson(strH);
                }
            } catch (Throwable unused2) {
            }
        }
        StytchLog.INSTANCE.w("http error code: " + i + ", errorResponse: " + obj);
        if (!(obj instanceof StytchErrorResponse)) {
            if (obj instanceof StytchSchemaError) {
                return new StytchAPISchemaError(ih1.h(((StytchSchemaError) obj).getBody(), "Request does not match expected schema: "));
            }
            String message = httpException.getMessage();
            if (message == null) {
                message = "Invalid or no response from server";
            }
            return new StytchAPIUnreachableError(message, httpException);
        }
        StytchErrorResponse stytchErrorResponse = (StytchErrorResponse) obj;
        StytchAPIErrorType stytchAPIErrorTypeFromString = StytchAPIErrorType.Companion.fromString(stytchErrorResponse.getErrorType());
        if (stytchAPIErrorTypeFromString != StytchAPIErrorType.UNKNOWN_ERROR) {
            strH = stytchErrorResponse.getErrorMessage();
        }
        if (strH == null) {
            strH = "";
        }
        return new StytchAPIError(stytchErrorResponse.getRequestId(), stytchAPIErrorTypeFromString, strH, stytchErrorResponse.getErrorUrl(), stytchErrorResponse.getStatusCode());
    }
}
