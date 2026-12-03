package com.stytch.sdk.ui.b2b.usecases;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseSearchMember", f = "UseSearchMember.kt", l = {14}, m = "invoke-0E7RQCE")
public final class UseSearchMember$invoke$1 extends kf3 {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UseSearchMember this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseSearchMember$invoke$1(UseSearchMember useSearchMember, jf3<? super UseSearchMember$invoke$1> jf3Var) {
        super(jf3Var);
        this.this$0 = useSearchMember;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM90invoke0E7RQCE = this.this$0.m90invoke0E7RQCE(null, null, this);
        return objM90invoke0E7RQCE == zh3.a ? objM90invoke0E7RQCE : new gv9(objM90invoke0E7RQCE);
    }
}
