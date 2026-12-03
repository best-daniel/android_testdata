package com.stytch.sdk.ui.b2b.screens.emailConfirmation;

import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;

/* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2$invoke-gIAlu-s$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2", f = "EmailConfirmationScreenViewModel.kt", l = {109}, m = "invoke-gIAlu-s")
public final class EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2$invokegIAlus$1 extends kf3 {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2$invokegIAlus$1(EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2 emailConfirmationScreenViewModel$useSendCorrectPasswordReset$2, jf3<? super EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2$invokegIAlus$1> jf3Var) {
        super(jf3Var);
        this.this$0 = emailConfirmationScreenViewModel$useSendCorrectPasswordReset$2;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(null, this);
    }
}
