package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.UpdatePasswordState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import defpackage.zkb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseUpdateMemberPassword {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final zkb state;

    public UseUpdateMemberPassword(zkb zkbVar, Function1 function1) {
        zkbVar.getClass();
        function1.getClass();
        this.state = zkbVar;
        this.dispatch = function1;
    }

    public final void invoke(String str) {
        str.getClass();
        this.dispatch.invoke(new UpdatePasswordState(PasswordState.copy$default(((B2BUIState) this.state.getValue()).getPasswordState(), null, str, false, null, 0, false, null, null, 253, null)));
    }
}
