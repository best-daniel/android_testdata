package com.stytch.sdk.ui.b2b.screens.discovery;

import defpackage.iic;
import defpackage.ma5;
import defpackage.ob5;
import defpackage.qg6;
import defpackage.ykb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class DiscoveryScreenKt$DiscoveryScreen$4$1 extends ob5 implements ma5 {
    final /* synthetic */ ykb $discoveryScreenState;
    final /* synthetic */ DiscoveryScreenViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryScreenKt$DiscoveryScreen$4$1(ykb ykbVar, DiscoveryScreenViewModel discoveryScreenViewModel) {
        super(0, qg6.class, "handleDiscoveryOrganizationCreate", "DiscoveryScreen$handleDiscoveryOrganizationCreate(Landroidx/compose/runtime/State;Lcom/stytch/sdk/ui/b2b/screens/discovery/DiscoveryScreenViewModel;)V", 0);
        this.$discoveryScreenState = ykbVar;
        this.$viewModel = discoveryScreenViewModel;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m49invoke() {
        DiscoveryScreenKt.DiscoveryScreen$handleDiscoveryOrganizationCreate(this.$discoveryScreenState, this.$viewModel);
    }

    @Override // defpackage.ma5
    public /* bridge */ /* synthetic */ Object invoke() {
        m49invoke();
        return iic.a;
    }
}
