package com.stytch.sdk.ui.b2b.screens.passwordAuthenticate;

import com.stytch.sdk.ui.b2b.data.B2BUIAction;
import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class PasswordAuthenticateScreenViewModel$usePasswordDiscoveryAuthenticate$1 extends ob5 implements Function1 {
    public PasswordAuthenticateScreenViewModel$usePasswordDiscoveryAuthenticate$1(Object obj) {
        super(1, 0, PasswordAuthenticateScreenViewModel.class, obj, "dispatch", "dispatch$sdk_release(Lcom/stytch/sdk/ui/b2b/data/B2BUIAction;)V");
    }

    public final void invoke(B2BUIAction b2BUIAction) {
        b2BUIAction.getClass();
        ((PasswordAuthenticateScreenViewModel) this.receiver).dispatch$sdk_release(b2BUIAction);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((B2BUIAction) obj);
        return iic.a;
    }
}
