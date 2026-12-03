package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.UpdateEmailState;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.zkb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseUpdateMemberEmailShouldBeValidated {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final zkb state;

    public UseUpdateMemberEmailShouldBeValidated(zkb zkbVar, Function1 function1) {
        zkbVar.getClass();
        function1.getClass();
        this.state = zkbVar;
        this.dispatch = function1;
    }

    public final void invoke(boolean z) {
        Function1 function1 = this.dispatch;
        EmailState emailState = ((B2BUIState) this.state.getValue()).getEmailState();
        zkb zkbVar = this.state;
        function1.invoke(new UpdateEmailState(EmailState.copy$default(emailState, null, null, z ? Boolean.valueOf(StringExtensionsKt.isValidEmailAddress(((B2BUIState) zkbVar.getValue()).getEmailState().getEmailAddress())) : ((B2BUIState) zkbVar.getValue()).getEmailState().getValidEmail(), null, null, false, z, 59, null)));
    }
}
