package com.kakao.sdk.user;

import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.model.AuthError;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import defpackage.ao6;
import defpackage.ev9;
import defpackage.k5;
import defpackage.mq6;
import defpackage.rg6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class LoginBridgeActivity$Companion$resultReceiver$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        Object ev9Var;
        OAuthToken oAuthToken;
        Serializable serializable;
        Object ev9Var2;
        super.onReceiveResult(i, bundle);
        if (bundle == null) {
            new ClientError(ClientErrorCause.Unknown, "Result data is null");
            throw null;
        }
        String string = bundle.getString("key_oauth_token");
        if (string != null) {
            try {
                ao6 ao6Var = mq6.a;
                ao6Var.getClass();
                ev9Var = (OAuthToken) ao6Var.b(string, OAuthToken.Companion.serializer());
            } catch (Throwable th) {
                ev9Var = new ev9(th);
            }
            if (ev9Var instanceof ev9) {
                ev9Var = null;
            }
            oAuthToken = (OAuthToken) ev9Var;
        } else {
            oAuthToken = null;
        }
        if (oAuthToken != null) {
            throw null;
        }
        int i2 = LoginBridgeActivity.Y;
        String string2 = bundle.getString("key_error_type");
        if (rg6.d(string2, AuthError.class.getName())) {
            String string3 = bundle.getString("key_error");
            if (string3 != null) {
                try {
                    ao6 ao6Var2 = mq6.a;
                    ao6Var2.getClass();
                    ev9Var2 = (AuthError) ao6Var2.b(string3, AuthError.Companion.serializer());
                } catch (Throwable th2) {
                    ev9Var2 = new ev9(th2);
                }
                if (ev9Var2 instanceof ev9) {
                    ev9Var2 = null;
                }
                if (((AuthError) ev9Var2) != null) {
                    throw null;
                }
                return;
            }
            return;
        }
        if (!rg6.d(string2, ClientError.class.getName())) {
            new Throwable(bundle.getString("key_error_message"));
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            serializable = k5.g(bundle, "key_error_cause", ClientErrorCause.class);
        } else {
            serializable = bundle.getSerializable("key_error_cause");
            if (!ClientErrorCause.class.isInstance(serializable)) {
                serializable = null;
            }
        }
        ClientErrorCause clientErrorCause = (ClientErrorCause) serializable;
        String string4 = bundle.getString("key_error_message");
        if (string4 == null) {
            string4 = "Unknown client error";
        }
        if (clientErrorCause == null) {
            return;
        }
        new ClientError(clientErrorCause, string4);
        throw null;
    }
}
