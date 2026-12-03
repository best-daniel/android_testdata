package com.stytch.sdk.ui.b2b.screens.discovery;

import com.stytch.sdk.ui.b2b.data.B2BUIState;
import defpackage.db5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenViewModel$_discoveryScreenState$1", f = "DiscoveryScreenViewModel.kt", l = {}, m = "invokeSuspend")
public final class DiscoveryScreenViewModel$_discoveryScreenState$1 extends utb implements db5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public DiscoveryScreenViewModel$_discoveryScreenState$1(jf3<? super DiscoveryScreenViewModel$_discoveryScreenState$1> jf3Var) {
        super(4, jf3Var);
    }

    @Override // defpackage.db5
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (B2BUIState) obj3, (jf3<? super DiscoveryScreenState>) obj4);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label == 0) {
            mwc.g(obj);
            return DiscoveryScreenViewModelKt.discoveryScreenStateMapper(this.Z$0, this.Z$1, (B2BUIState) this.L$0);
        }
        oq3.j("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    public final Object invoke(boolean z, boolean z2, B2BUIState b2BUIState, jf3<? super DiscoveryScreenState> jf3Var) {
        DiscoveryScreenViewModel$_discoveryScreenState$1 discoveryScreenViewModel$_discoveryScreenState$1 = new DiscoveryScreenViewModel$_discoveryScreenState$1(jf3Var);
        discoveryScreenViewModel$_discoveryScreenState$1.Z$0 = z;
        discoveryScreenViewModel$_discoveryScreenState$1.Z$1 = z2;
        discoveryScreenViewModel$_discoveryScreenState$1.L$0 = b2BUIState;
        return discoveryScreenViewModel$_discoveryScreenState$1.invokeSuspend(iic.a);
    }
}
