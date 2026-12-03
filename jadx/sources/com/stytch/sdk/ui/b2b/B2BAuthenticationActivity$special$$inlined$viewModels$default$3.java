package com.stytch.sdk.ui.b2b;

import defpackage.g23;
import defpackage.ma5;
import defpackage.mv6;
import defpackage.si3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BAuthenticationActivity$special$$inlined$viewModels$default$3 extends mv6 implements ma5 {
    final /* synthetic */ ma5 $extrasProducer;
    final /* synthetic */ g23 $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BAuthenticationActivity$special$$inlined$viewModels$default$3(ma5 ma5Var, g23 g23Var) {
        super(0);
        this.$extrasProducer = ma5Var;
        this.$this_viewModels = g23Var;
    }

    @Override // defpackage.ma5
    public final si3 invoke() {
        si3 si3Var;
        ma5 ma5Var = this.$extrasProducer;
        return (ma5Var == null || (si3Var = (si3) ma5Var.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : si3Var;
    }
}
