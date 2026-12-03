package com.stytch.sdk.ui.b2b.screens.passwordSetNew;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class PasswordSetNewScreenKt$PasswordSetNewScreen$1$1 extends ob5 implements Function1 {
    public PasswordSetNewScreenKt$PasswordSetNewScreen$1$1(Object obj) {
        super(1, 0, PasswordSetNewScreenViewModel.class, obj, "handle", "handle(Lcom/stytch/sdk/ui/b2b/screens/passwordSetNew/PasswordSetNewAction;)V");
    }

    public final void invoke(PasswordSetNewAction passwordSetNewAction) {
        passwordSetNewAction.getClass();
        ((PasswordSetNewScreenViewModel) this.receiver).handle(passwordSetNewAction);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PasswordSetNewAction) obj);
        return iic.a;
    }
}
