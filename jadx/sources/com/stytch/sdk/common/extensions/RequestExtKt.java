package com.stytch.sdk.common.extensions;

import com.stytch.sdk.common.annotations.DFPPAEnabled;
import defpackage.dh6;
import defpackage.lr8;
import java.nio.charset.Charset;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$3;
import okhttp3.internal.Internal;
import okhttp3.internal._UtilCommonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class RequestExtKt {
    public static final boolean isDFPPAEnabled(Request request) {
        request.getClass();
        dh6 dh6Var = (dh6) request.b(dh6.class);
        return (dh6Var != null ? (DFPPAEnabled) dh6Var.c.getAnnotation(DFPPAEnabled.class) : null) != null;
    }

    public static final Request toNewRequestWithParams(Request request, Map<String, String> map) throws JSONException {
        request.getClass();
        map.getClass();
        RequestBody requestBody = request.d;
        JSONObject jSONObject = new JSONObject(RequestBodyExtKt.asJsonString(requestBody));
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        String string = jSONObject.toString();
        string.getClass();
        int i = RequestBody.a;
        lr8 lr8VarA = Internal.a(requestBody != null ? requestBody.b() : null);
        Charset charset = (Charset) lr8VarA.a;
        MediaType mediaType = (MediaType) lr8VarA.b;
        byte[] bytes = string.getBytes(charset);
        bytes.getClass();
        int length = bytes.length;
        _UtilCommonKt.a(bytes.length, 0L, length);
        RequestBody$Companion$toRequestBody$3 requestBody$Companion$toRequestBody$3 = new RequestBody$Companion$toRequestBody$3(length, mediaType, bytes);
        Request.Builder builderA = request.a();
        builderA.b(request.b, requestBody$Companion$toRequestBody$3);
        return new Request(builderA);
    }
}
