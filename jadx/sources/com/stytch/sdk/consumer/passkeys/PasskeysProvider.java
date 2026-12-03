package com.stytch.sdk.consumer.passkeys;

import android.app.Activity;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.consumer.network.models.WebAuthnAuthenticateStartData;
import com.stytch.sdk.consumer.network.models.WebAuthnRegisterStartData;
import defpackage.ag9;
import defpackage.jf3;
import defpackage.oi3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface PasskeysProvider {
    Object createPublicKeyCredential(WebAuthnRegisterStartData webAuthnRegisterStartData, Passkeys.PasskeyCredentialOptions passkeyCredentialOptions, Activity activity, StytchDispatchers stytchDispatchers, jf3<? super oi3> jf3Var);

    Object getPublicKeyCredential(WebAuthnAuthenticateStartData webAuthnAuthenticateStartData, Passkeys.PasskeyCredentialOptions passkeyCredentialOptions, Activity activity, StytchDispatchers stytchDispatchers, jf3<? super ag9> jf3Var);
}
