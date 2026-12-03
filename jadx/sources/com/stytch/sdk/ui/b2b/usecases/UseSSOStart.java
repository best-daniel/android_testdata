package com.stytch.sdk.ui.b2b.usecases;

import android.app.Activity;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.sso.SSO;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseSSOStart {
    public static final int $stable = 0;

    public final void invoke(Activity activity, String str) {
        activity.getClass();
        str.getClass();
        StytchB2BClient.getSso().start(new SSO.StartParams(activity, 5552, str, UseGetRedirectUrlKt.getRedirectUrl(), UseGetRedirectUrlKt.getRedirectUrl()));
    }
}
