package com.stytch.sdk.ui.b2b.screens.discovery;

import android.app.Activity;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.extensions.DiscoveredOrganizationExtKt;
import defpackage.bb5;
import defpackage.bn4;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.ykb;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenKt$DiscoveryScreen$2$1", f = "DiscoveryScreen.kt", l = {}, m = "invokeSuspend")
public final class DiscoveryScreenKt$DiscoveryScreen$2$1 extends utb implements bb5 {
    final /* synthetic */ StytchB2BProductConfig $config;
    final /* synthetic */ Activity $context;
    final /* synthetic */ ykb $discoveryScreenState;
    final /* synthetic */ boolean $shouldDirectLoginConfigEnabled;
    final /* synthetic */ DiscoveryScreenViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryScreenKt$DiscoveryScreen$2$1(ykb ykbVar, StytchB2BProductConfig stytchB2BProductConfig, boolean z, DiscoveryScreenViewModel discoveryScreenViewModel, Activity activity, jf3<? super DiscoveryScreenKt$DiscoveryScreen$2$1> jf3Var) {
        super(2, jf3Var);
        this.$discoveryScreenState = ykbVar;
        this.$config = stytchB2BProductConfig;
        this.$shouldDirectLoginConfigEnabled = z;
        this.$viewModel = discoveryScreenViewModel;
        this.$context = activity;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new DiscoveryScreenKt$DiscoveryScreen$2$1(this.$discoveryScreenState, this.$config, this.$shouldDirectLoginConfigEnabled, this.$viewModel, this.$context, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((DiscoveryScreenKt$DiscoveryScreen$2$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        List<DiscoveredOrganization> discoveredOrganizations = ((DiscoveryScreenState) this.$discoveryScreenState.getValue()).getDiscoveredOrganizations();
        if (discoveredOrganizations == null) {
            discoveredOrganizations = bn4.a;
        }
        DiscoveredOrganization discoveredOrganizationShouldAllowDirectLoginToOrganization = DiscoveredOrganizationExtKt.shouldAllowDirectLoginToOrganization(discoveredOrganizations, this.$config.getDirectLoginForSingleMembership());
        if (discoveredOrganizationShouldAllowDirectLoginToOrganization != null && this.$shouldDirectLoginConfigEnabled) {
            DiscoveryScreenKt.DiscoveryScreen$handleDiscoveryOrganizationStart(this.$viewModel, this.$context, this.$discoveryScreenState, discoveredOrganizationShouldAllowDirectLoginToOrganization);
        }
        return iic.a;
    }
}
