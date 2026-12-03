package com.stytch.sdk.ui.b2c;

import com.stytch.sdk.ui.b2c.data.StytchUIConfig;
import defpackage.g23;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchAuthHandler implements StytchAuth {
    public static final int $stable = 8;
    private final /* synthetic */ StytchAuthImpl $$delegate_0;
    private final g23 activity;
    private final Function1 onAuthenticated;

    public StytchAuthHandler(g23 g23Var, Function1 function1) {
        g23Var.getClass();
        function1.getClass();
        this.$$delegate_0 = new StytchAuthImpl(g23Var.getActivityResultRegistry(), g23Var, function1);
        this.activity = g23Var;
        this.onAuthenticated = function1;
    }

    @Override // com.stytch.sdk.ui.b2c.StytchAuth
    public void authenticate(StytchUIConfig stytchUIConfig) {
        stytchUIConfig.getClass();
        this.$$delegate_0.authenticate(stytchUIConfig);
    }
}
