package com.stytch.sdk.ui.b2c;

import defpackage.g23;
import defpackage.ktc;
import defpackage.ma5;
import defpackage.mv6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class AuthenticationActivity$special$$inlined$viewModels$default$1 extends mv6 implements ma5 {
    final /* synthetic */ g23 $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationActivity$special$$inlined$viewModels$default$1(g23 g23Var) {
        super(0);
        this.$this_viewModels = g23Var;
    }

    @Override // defpackage.ma5
    public final ktc invoke() {
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }
}
