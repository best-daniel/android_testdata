package com.stytch.sdk.ui.b2b;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.BaseViewModel", f = "BaseViewModel.kt", l = {38}, m = "request-0E7RQCE$sdk_release")
public final class BaseViewModel$request$2<T> extends kf3 {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$request$2(BaseViewModel baseViewModel, jf3<? super BaseViewModel$request$2> jf3Var) {
        super(jf3Var);
        this.this$0 = baseViewModel;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM39request0E7RQCE$sdk_release = this.this$0.m39request0E7RQCE$sdk_release(false, null, this);
        return objM39request0E7RQCE$sdk_release == zh3.a ? objM39request0E7RQCE$sdk_release : new gv9(objM39request0E7RQCE$sdk_release);
    }
}
