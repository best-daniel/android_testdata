package com.stytch.sdk.ui.b2b.screens.passwordReset;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import defpackage.fv3;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.ob5;
import defpackage.oq3;
import defpackage.q84;
import defpackage.ut3;
import defpackage.wye;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class PasswordResetScreenViewModel$usePasswordStrengthCheck$2 extends ob5 implements Function3 {
    public PasswordResetScreenViewModel$usePasswordStrengthCheck$2(Object obj) {
        super(3, 0, PasswordResetScreenViewModel.class, obj, "request", "request-0E7RQCE$sdk_release(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m77invoke0E7RQCE(((Boolean) obj).booleanValue(), (Function1) obj2, (jf3) obj3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    public final Object m77invoke0E7RQCE(boolean z, Function1 function1, jf3<? super gv9> jf3Var) {
        PasswordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1 passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1;
        if (jf3Var instanceof PasswordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1) {
            passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1 = (PasswordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1) jf3Var;
            int i = passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1.label = i - Integer.MIN_VALUE;
            } else {
                passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1 = new PasswordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1(this, jf3Var);
            }
        } else {
            passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1 = new PasswordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1(this, jf3Var);
        }
        Object objG = passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1.result;
        int i2 = passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1.label;
        if (i2 == 0) {
            mwc.g(objG);
            BaseViewModel baseViewModel = (BaseViewModel) this.receiver;
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            PasswordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$$inlined$request0E7RQCE$sdk_release$1 passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$$inlined$request0E7RQCE$sdk_release$1 = new PasswordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$$inlined$request0E7RQCE$sdk_release$1(z, baseViewModel, function1, null);
            passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1.label = 1;
            objG = wye.g(ut3Var, passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$$inlined$request0E7RQCE$sdk_release$1, passwordResetScreenViewModel$usePasswordStrengthCheck$2$invoke0E7RQCE$1);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        gv9 gv9Var = (gv9) objG;
        Object obj = gv9Var.a;
        return gv9Var;
    }
}
