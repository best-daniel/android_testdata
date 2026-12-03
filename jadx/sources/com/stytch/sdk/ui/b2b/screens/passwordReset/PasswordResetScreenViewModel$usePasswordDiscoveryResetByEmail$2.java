package com.stytch.sdk.ui.b2b.screens.passwordReset;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import defpackage.bb5;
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

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2 extends ob5 implements bb5 {
    public PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2(Object obj) {
        super(2, 0, PasswordResetScreenViewModel.class, obj, "request", "request-gIAlu-s$sdk_release(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.bb5
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name and merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, jf3<? super gv9> jf3Var) {
        PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1 passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1;
        if (jf3Var instanceof PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1) {
            passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1 = (PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1) jf3Var;
            int i = passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1.label = i - Integer.MIN_VALUE;
            } else {
                passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1 = new PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1(this, jf3Var);
            }
        } else {
            passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1 = new PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1(this, jf3Var);
        }
        Object objG = passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1.result;
        int i2 = passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1.label;
        if (i2 == 0) {
            mwc.g(objG);
            BaseViewModel baseViewModel = (BaseViewModel) this.receiver;
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$$inlined$requestgIAlus$sdk_release$1 passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$$inlined$requestgIAlus$sdk_release$1 = new PasswordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$$inlined$requestgIAlus$sdk_release$1(true, baseViewModel, function1, null);
            passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1.label = 1;
            objG = wye.g(ut3Var, passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$$inlined$requestgIAlus$sdk_release$1, passwordResetScreenViewModel$usePasswordDiscoveryResetByEmail$2$invokegIAlus$1);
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
