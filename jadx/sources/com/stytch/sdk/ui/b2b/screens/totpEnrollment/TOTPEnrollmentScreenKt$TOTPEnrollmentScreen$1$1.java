package com.stytch.sdk.ui.b2b.screens.totpEnrollment;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$1$1", f = "TOTPEnrollmentScreen.kt", l = {}, m = "invokeSuspend")
public final class TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$1$1 extends utb implements bb5 {
    final /* synthetic */ TOTPEnrollmentScreenViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$1$1(TOTPEnrollmentScreenViewModel tOTPEnrollmentScreenViewModel, jf3<? super TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$1$1> jf3Var) {
        super(2, jf3Var);
        this.$viewModel = tOTPEnrollmentScreenViewModel;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$1$1(this.$viewModel, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((TOTPEnrollmentScreenKt$TOTPEnrollmentScreen$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        this.$viewModel.onScreenLoad();
        return iic.a;
    }
}
