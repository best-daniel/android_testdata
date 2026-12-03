package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.ui.b2b.data.B2BUIAction;
import defpackage.bb5;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.BaseViewModel$dispatch$1", f = "BaseViewModel.kt", l = {hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
public final class BaseViewModel$dispatch$1 extends utb implements bb5 {
    final /* synthetic */ B2BUIAction $action;
    int label;
    final /* synthetic */ BaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$dispatch$1(BaseViewModel baseViewModel, B2BUIAction b2BUIAction, jf3<? super BaseViewModel$dispatch$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = baseViewModel;
        this.$action = b2BUIAction;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new BaseViewModel$dispatch$1(this.this$0, this.$action, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((BaseViewModel$dispatch$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            bb5 bb5Var = this.this$0.dispatchAction;
            B2BUIAction b2BUIAction = this.$action;
            this.label = 1;
            Object objInvoke = bb5Var.invoke(b2BUIAction, this);
            zh3 zh3Var = zh3.a;
            if (objInvoke == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }
}
