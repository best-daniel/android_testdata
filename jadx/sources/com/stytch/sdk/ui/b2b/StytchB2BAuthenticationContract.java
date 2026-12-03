package com.stytch.sdk.ui.b2b;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.stytch.sdk.common.errors.StytchUIActivityFailed;
import com.stytch.sdk.common.errors.StytchUINoDataFromIntent;
import com.stytch.sdk.ui.b2b.data.AuthenticationResult;
import com.stytch.sdk.ui.b2b.data.StytchB2BUIConfig;
import defpackage.qb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchB2BAuthenticationContract extends qb {
    public static final int $stable = 0;

    @Override // defpackage.qb
    public Intent createIntent(Context context, StytchB2BUIConfig stytchB2BUIConfig) {
        context.getClass();
        stytchB2BUIConfig.getClass();
        return B2BAuthenticationActivity.Companion.createIntent$sdk_release(context, stytchB2BUIConfig);
    }

    @Override // defpackage.qb
    public AuthenticationResult parseResult(int i, Intent intent) {
        Bundle extras;
        AuthenticationResult authenticationResult;
        if (i != -1) {
            return new AuthenticationResult.Error(new StytchUIActivityFailed(i));
        }
        return (intent == null || (extras = intent.getExtras()) == null || (authenticationResult = (AuthenticationResult) extras.getParcelable("STYTCH_RESULT")) == null) ? new AuthenticationResult.Error(StytchUINoDataFromIntent.INSTANCE) : authenticationResult;
    }
}
