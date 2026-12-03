package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import defpackage.ksb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseGetRedirectUrlKt {
    public static final String getRedirectUrl() {
        return ksb.p(StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getPublicToken$sdk_release(), "://b2b-ui");
    }
}
