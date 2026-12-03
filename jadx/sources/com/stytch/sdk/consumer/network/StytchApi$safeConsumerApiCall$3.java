package com.stytch.sdk.consumer.network;

import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.network.StytchApi$safeConsumerApiCall$3", f = "StytchApi.kt", l = {932}, m = "invokeSuspend")
public final class StytchApi$safeConsumerApiCall$3 extends utb implements Function1 {
    final /* synthetic */ Function1 $apiCall;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchApi$safeConsumerApiCall$3(Function1 function1, jf3<? super StytchApi$safeConsumerApiCall$3> jf3Var) {
        super(1, jf3Var);
        this.$apiCall = function1;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchApi$safeConsumerApiCall$3(this.$apiCall, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super T> jf3Var) {
        return ((StytchApi$safeConsumerApiCall$3) create(jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        Function1 function1 = this.$apiCall;
        this.label = 1;
        Object objInvoke = function1.invoke(this);
        zh3 zh3Var = zh3.a;
        return objInvoke == zh3Var ? zh3Var : objInvoke;
    }
}
