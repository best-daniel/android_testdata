package com.stytch.sdk.ui.b2c;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchUIActivityFailed;
import com.stytch.sdk.common.errors.StytchUINoDataFromIntent;
import com.stytch.sdk.ui.b2c.data.StytchUIConfig;
import defpackage.qb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchAuthenticationContract extends qb {
    public static final int $stable = 0;

    @Override // defpackage.qb
    public Intent createIntent(Context context, StytchUIConfig stytchUIConfig) {
        context.getClass();
        stytchUIConfig.getClass();
        return AuthenticationActivity.Companion.createIntent$sdk_release(context, stytchUIConfig);
    }

    @Override // defpackage.qb
    public StytchResult<?> parseResult(int i, Intent intent) {
        Bundle extras;
        StytchResult<?> stytchResult;
        if (i != -1) {
            return new StytchResult.Error(new StytchUIActivityFailed(i));
        }
        return (intent == null || (extras = intent.getExtras()) == null || (stytchResult = (StytchResult) extras.getParcelable("STYTCH_RESULT")) == null) ? new StytchResult.Error(StytchUINoDataFromIntent.INSTANCE) : stytchResult;
    }
}
