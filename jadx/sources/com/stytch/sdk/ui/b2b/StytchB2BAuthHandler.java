package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.ui.b2b.data.StytchB2BUIConfig;
import defpackage.g23;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchB2BAuthHandler implements StytchB2BAuth {
    public static final int $stable = 8;
    private final /* synthetic */ StytchB2BAuthImpl $$delegate_0;
    private final g23 activity;
    private final Function1 onAuthenticated;

    public StytchB2BAuthHandler(g23 g23Var, Function1 function1) {
        g23Var.getClass();
        function1.getClass();
        this.$$delegate_0 = new StytchB2BAuthImpl(g23Var.getActivityResultRegistry(), g23Var, function1);
        this.activity = g23Var;
        this.onAuthenticated = function1;
    }

    @Override // com.stytch.sdk.ui.b2b.StytchB2BAuth
    public void authenticate(StytchB2BUIConfig stytchB2BUIConfig) {
        stytchB2BUIConfig.getClass();
        this.$$delegate_0.authenticate(stytchB2BUIConfig);
    }
}
