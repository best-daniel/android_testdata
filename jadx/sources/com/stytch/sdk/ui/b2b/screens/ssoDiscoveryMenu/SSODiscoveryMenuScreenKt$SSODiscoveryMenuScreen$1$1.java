package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class SSODiscoveryMenuScreenKt$SSODiscoveryMenuScreen$1$1 extends ob5 implements Function1 {
    public SSODiscoveryMenuScreenKt$SSODiscoveryMenuScreen$1$1(Object obj) {
        super(1, 0, SSODiscoveryMenuScreenViewModel.class, obj, "handle", "handle(Lcom/stytch/sdk/ui/b2b/screens/ssoDiscoveryMenu/SSODiscoveryMenuScreenAction;)V");
    }

    public final void invoke(SSODiscoveryMenuScreenAction sSODiscoveryMenuScreenAction) {
        sSODiscoveryMenuScreenAction.getClass();
        ((SSODiscoveryMenuScreenViewModel) this.receiver).handle(sSODiscoveryMenuScreenAction);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SSODiscoveryMenuScreenAction) obj);
        return iic.a;
    }
}
