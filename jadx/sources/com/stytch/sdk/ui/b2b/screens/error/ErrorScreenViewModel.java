package com.stytch.sdk.ui.b2b.screens.error;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import defpackage.bb5;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorScreenViewModel(zkb zkbVar, bb5 bb5Var) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        this.state = zkbVar;
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }
}
