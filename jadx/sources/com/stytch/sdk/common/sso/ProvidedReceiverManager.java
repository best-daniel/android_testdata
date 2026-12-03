package com.stytch.sdk.common.sso;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.NoBrowserFound;
import com.stytch.sdk.common.errors.NoURIFound;
import com.stytch.sdk.common.errors.StytchError;
import com.stytch.sdk.common.errors.UnknownOAuthOrSSOError;
import com.stytch.sdk.common.errors.UserCanceled;
import defpackage.g23;
import defpackage.jf3;
import defpackage.lb8;
import defpackage.lr8;
import defpackage.sb;
import defpackage.x21;
import defpackage.xb;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ProvidedReceiverManager {
    private static g23 activity;
    private static jf3<? super StytchResult<String>> continuation;
    private static xb launcher;
    public static final ProvidedReceiverManager INSTANCE = new ProvidedReceiverManager();
    public static final int $stable = 8;

    private ProvidedReceiverManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    public static final void configureReceiver$lambda$2(ActivityResult activityResult) {
        StytchError unknownOAuthOrSSOError;
        Object error;
        Bundle extras;
        Serializable serializable;
        Uri data;
        String queryParameter;
        activityResult.getClass();
        int i = activityResult.a;
        Intent intent = activityResult.b;
        if (i == -1) {
            error = (intent == null || (data = intent.getData()) == null || (queryParameter = data.getQueryParameter(ConstantsKt.QUERY_TOKEN)) == null) ? new StytchResult.Error(NoURIFound.INSTANCE) : new StytchResult.Success(queryParameter);
        } else {
            if (intent == null || (extras = intent.getExtras()) == null || (serializable = extras.getSerializable(SSOError.SSO_EXCEPTION)) == null) {
                unknownOAuthOrSSOError = new UnknownOAuthOrSSOError(activityResult);
            } else {
                SSOError sSOError = (SSOError) serializable;
                if (sSOError instanceof SSOError.UserCanceled) {
                    unknownOAuthOrSSOError = UserCanceled.INSTANCE;
                } else if (sSOError instanceof SSOError.NoBrowserFound) {
                    unknownOAuthOrSSOError = NoBrowserFound.INSTANCE;
                } else {
                    if (!(sSOError instanceof SSOError.NoURIFound)) {
                        x21.d();
                        return;
                    }
                    unknownOAuthOrSSOError = NoURIFound.INSTANCE;
                }
                if (unknownOAuthOrSSOError == null) {
                    unknownOAuthOrSSOError = new UnknownOAuthOrSSOError(activityResult);
                }
            }
            error = new StytchResult.Error(unknownOAuthOrSSOError);
        }
        jf3<? super StytchResult<String>> jf3Var = continuation;
        if (jf3Var != null) {
            jf3Var.resumeWith(error);
        }
        continuation = null;
    }

    public final void configureReceiver$sdk_release(g23 g23Var) {
        activity = g23Var;
        launcher = g23Var != null ? g23Var.registerForActivityResult(new sb(4), new lb8(13)) : null;
        if (g23Var == null) {
            continuation = null;
        }
    }

    public final lr8 getReceiverConfiguration$sdk_release(jf3<? super StytchResult<String>> jf3Var) {
        jf3Var.getClass();
        continuation = jf3Var;
        return new lr8(activity, launcher);
    }
}
