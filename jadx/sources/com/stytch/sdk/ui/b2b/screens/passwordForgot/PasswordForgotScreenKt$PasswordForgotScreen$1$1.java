package com.stytch.sdk.ui.b2b.screens.passwordForgot;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class PasswordForgotScreenKt$PasswordForgotScreen$1$1 extends ob5 implements Function1 {
    public PasswordForgotScreenKt$PasswordForgotScreen$1$1(Object obj) {
        super(1, 0, PasswordForgotScreenViewModel.class, obj, "handle", "handle(Lcom/stytch/sdk/ui/b2b/screens/passwordForgot/PasswordForgotAction;)V");
    }

    public final void invoke(PasswordForgotAction passwordForgotAction) {
        passwordForgotAction.getClass();
        ((PasswordForgotScreenViewModel) this.receiver).handle(passwordForgotAction);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PasswordForgotAction) obj);
        return iic.a;
    }
}
