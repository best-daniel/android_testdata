package com.stytch.sdk.ui.b2b;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.BaseViewModel", f = "BaseViewModel.kt", l = {75}, m = "request-gIAlu-s$sdk_release")
public final class BaseViewModel$request$1<T> extends kf3 {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$request$1(BaseViewModel baseViewModel, jf3<? super BaseViewModel$request$1> jf3Var) {
        super(jf3Var);
        this.this$0 = baseViewModel;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM40requestgIAlus$sdk_release = this.this$0.m40requestgIAlus$sdk_release(null, this);
        return objM40requestgIAlus$sdk_release == zh3.a ? objM40requestgIAlus$sdk_release : new gv9(objM40requestgIAlus$sdk_release);
    }
}
