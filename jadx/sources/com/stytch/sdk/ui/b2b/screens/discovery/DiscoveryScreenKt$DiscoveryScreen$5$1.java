package com.stytch.sdk.ui.b2b.screens.discovery;

import android.app.Activity;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import defpackage.iic;
import defpackage.ob5;
import defpackage.qg6;
import defpackage.ykb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class DiscoveryScreenKt$DiscoveryScreen$5$1 extends ob5 implements Function1 {
    final /* synthetic */ Activity $context;
    final /* synthetic */ ykb $discoveryScreenState;
    final /* synthetic */ DiscoveryScreenViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryScreenKt$DiscoveryScreen$5$1(DiscoveryScreenViewModel discoveryScreenViewModel, Activity activity, ykb ykbVar) {
        super(1, qg6.class, "handleDiscoveryOrganizationStart", "DiscoveryScreen$handleDiscoveryOrganizationStart(Lcom/stytch/sdk/ui/b2b/screens/discovery/DiscoveryScreenViewModel;Landroid/app/Activity;Landroidx/compose/runtime/State;Lcom/stytch/sdk/b2b/network/models/DiscoveredOrganization;)V", 0);
        this.$viewModel = discoveryScreenViewModel;
        this.$context = activity;
        this.$discoveryScreenState = ykbVar;
    }

    public final void invoke(DiscoveredOrganization discoveredOrganization) {
        discoveredOrganization.getClass();
        DiscoveryScreenKt.DiscoveryScreen$handleDiscoveryOrganizationStart(this.$viewModel, this.$context, this.$discoveryScreenState, discoveredOrganization);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DiscoveredOrganization) obj);
        return iic.a;
    }
}
