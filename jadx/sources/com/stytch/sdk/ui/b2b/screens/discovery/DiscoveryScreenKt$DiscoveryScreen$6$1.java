package com.stytch.sdk.ui.b2b.screens.discovery;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class DiscoveryScreenKt$DiscoveryScreen$6$1 extends ob5 implements Function1 {
    public DiscoveryScreenKt$DiscoveryScreen$6$1(Object obj) {
        super(1, 0, DiscoveryScreenViewModel.class, obj, "handle", "handle(Lcom/stytch/sdk/ui/b2b/screens/discovery/DiscoveryScreenActions;)V");
    }

    public final void invoke(DiscoveryScreenActions discoveryScreenActions) {
        discoveryScreenActions.getClass();
        ((DiscoveryScreenViewModel) this.receiver).handle(discoveryScreenActions);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DiscoveryScreenActions) obj);
        return iic.a;
    }
}
