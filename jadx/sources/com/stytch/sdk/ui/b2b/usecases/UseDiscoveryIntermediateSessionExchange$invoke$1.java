package com.stytch.sdk.ui.b2b.usecases;

import defpackage.gv9;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseDiscoveryIntermediateSessionExchange", f = "UseDiscoveryIntermediateSessionExchange.kt", l = {14}, m = "invoke-gIAlu-s")
public final class UseDiscoveryIntermediateSessionExchange$invoke$1 extends kf3 {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UseDiscoveryIntermediateSessionExchange this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseDiscoveryIntermediateSessionExchange$invoke$1(UseDiscoveryIntermediateSessionExchange useDiscoveryIntermediateSessionExchange, jf3<? super UseDiscoveryIntermediateSessionExchange$invoke$1> jf3Var) {
        super(jf3Var);
        this.this$0 = useDiscoveryIntermediateSessionExchange;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM86invokegIAlus = this.this$0.m86invokegIAlus(null, this);
        return objM86invokegIAlus == zh3.a ? objM86invokegIAlus : new gv9(objM86invokegIAlus);
    }
}
