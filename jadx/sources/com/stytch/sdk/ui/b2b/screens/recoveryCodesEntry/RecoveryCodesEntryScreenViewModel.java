package com.stytch.sdk.ui.b2b.screens.recoveryCodesEntry;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.usecases.UseRecoveryCodesRecover;
import defpackage.bb5;
import defpackage.nof;
import defpackage.x21;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class RecoveryCodesEntryScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb state;
    private final UseRecoveryCodesRecover useRecoveryCodesRecover;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecoveryCodesEntryScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useRecoveryCodesRecover = new UseRecoveryCodesRecover(nof.c(this), zkbVar, stytchB2BProductConfig, new RecoveryCodesEntryScreenViewModel$useRecoveryCodesRecover$1(this));
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handle(RecoveryCodesEntryAction recoveryCodesEntryAction) {
        recoveryCodesEntryAction.getClass();
        if (recoveryCodesEntryAction instanceof RecoveryCodesEntryAction.Recover) {
            this.useRecoveryCodesRecover.invoke(((RecoveryCodesEntryAction.Recover) recoveryCodesEntryAction).getCode());
        } else {
            x21.d();
        }
    }
}
