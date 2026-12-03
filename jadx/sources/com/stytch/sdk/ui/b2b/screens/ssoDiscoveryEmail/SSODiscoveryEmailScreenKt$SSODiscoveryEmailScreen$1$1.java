package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class SSODiscoveryEmailScreenKt$SSODiscoveryEmailScreen$1$1 extends ob5 implements Function1 {
    public SSODiscoveryEmailScreenKt$SSODiscoveryEmailScreen$1$1(Object obj) {
        super(1, 0, SSODiscoveryEmailScreenViewModel.class, obj, "handle", "handle(Lcom/stytch/sdk/ui/b2b/screens/ssoDiscoveryEmail/SSODiscoveryEmailScreenAction;)V");
    }

    public final void invoke(SSODiscoveryEmailScreenAction sSODiscoveryEmailScreenAction) {
        sSODiscoveryEmailScreenAction.getClass();
        ((SSODiscoveryEmailScreenViewModel) this.receiver).handle(sSODiscoveryEmailScreenAction);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SSODiscoveryEmailScreenAction) obj);
        return iic.a;
    }
}
