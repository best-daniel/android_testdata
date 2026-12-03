package com.stytch.sdk.ui.b2b.screens.discovery;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.ykb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenKt$DiscoveryScreen$3$1", f = "DiscoveryScreen.kt", l = {}, m = "invokeSuspend")
public final class DiscoveryScreenKt$DiscoveryScreen$3$1 extends utb implements bb5 {
    final /* synthetic */ ykb $discoveryScreenState;
    final /* synthetic */ boolean $shouldAutomaticallyCreateOrganization;
    final /* synthetic */ DiscoveryScreenViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryScreenKt$DiscoveryScreen$3$1(boolean z, ykb ykbVar, DiscoveryScreenViewModel discoveryScreenViewModel, jf3<? super DiscoveryScreenKt$DiscoveryScreen$3$1> jf3Var) {
        super(2, jf3Var);
        this.$shouldAutomaticallyCreateOrganization = z;
        this.$discoveryScreenState = ykbVar;
        this.$viewModel = discoveryScreenViewModel;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new DiscoveryScreenKt$DiscoveryScreen$3$1(this.$shouldAutomaticallyCreateOrganization, this.$discoveryScreenState, this.$viewModel, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((DiscoveryScreenKt$DiscoveryScreen$3$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        if (this.$shouldAutomaticallyCreateOrganization) {
            DiscoveryScreenKt.DiscoveryScreen$handleDiscoveryOrganizationCreate(this.$discoveryScreenState, this.$viewModel);
        }
        return iic.a;
    }
}
