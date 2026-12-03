package com.stytch.sdk.consumer.oauth;

import android.app.Activity;
import android.os.Bundle;
import com.stytch.sdk.common.StytchDispatchers;
import defpackage.ae5;
import defpackage.dh5;
import defpackage.jf3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface GoogleCredentialManagerProvider {
    dh5 createTokenCredential(Bundle bundle);

    Object getSignInWithGoogleCredential(Activity activity, StytchDispatchers stytchDispatchers, String str, boolean z, String str2, jf3<? super ae5> jf3Var);
}
