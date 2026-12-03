package com.stytch.sdk.common.extensions;

import defpackage.fcf;
import defpackage.sob;
import defpackage.z11;
import java.io.IOException;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class RequestBodyExtKt {
    public static final String asJsonString(RequestBody requestBody) throws IOException {
        if (requestBody != null) {
            z11 z11Var = new z11();
            requestBody.d(z11Var);
            try {
                String strC0 = z11Var.c0();
                if (!sob.K(strC0)) {
                    return strC0;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fcf.e(z11Var, th);
                    throw th2;
                }
            }
        }
        return "{}";
    }
}
