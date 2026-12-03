package com.stytch.sdk.ui.shared.components;

import defpackage.bb5;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zmf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.shared.components.FormFieldStatusKt$FormFieldStatus$1$1", f = "FormFieldStatus.kt", l = {hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
public final class FormFieldStatusKt$FormFieldStatus$1$1 extends utb implements bb5 {
    final /* synthetic */ ma5 $autoDismiss;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormFieldStatusKt$FormFieldStatus$1$1(ma5 ma5Var, jf3<? super FormFieldStatusKt$FormFieldStatus$1$1> jf3Var) {
        super(2, jf3Var);
        this.$autoDismiss = ma5Var;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new FormFieldStatusKt$FormFieldStatus$1$1(this.$autoDismiss, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((FormFieldStatusKt$FormFieldStatus$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            if (this.$autoDismiss != null) {
                this.label = 1;
                Object objD = zmf.d(5000L, this);
                zh3 zh3Var = zh3.a;
                if (objD == zh3Var) {
                    return zh3Var;
                }
            }
            return iic.a;
        }
        if (i != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        this.$autoDismiss.invoke();
        return iic.a;
    }
}
