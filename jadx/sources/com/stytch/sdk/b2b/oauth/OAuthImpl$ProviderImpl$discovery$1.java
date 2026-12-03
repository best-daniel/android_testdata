package com.stytch.sdk.b2b.oauth;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.sso.ProvidedReceiverManager;
import defpackage.jf3;
import defpackage.lr8;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class OAuthImpl$ProviderImpl$discovery$1 extends ob5 implements Function1 {
    public OAuthImpl$ProviderImpl$discovery$1(Object obj) {
        super(1, 0, ProvidedReceiverManager.class, obj, "getReceiverConfiguration", "getReceiverConfiguration$sdk_release(Lkotlin/coroutines/Continuation;)Lkotlin/Pair;");
    }

    @Override // kotlin.jvm.functions.Function1
    public final lr8 invoke(jf3<? super StytchResult<String>> jf3Var) {
        jf3Var.getClass();
        return ((ProvidedReceiverManager) this.receiver).getReceiverConfiguration$sdk_release(jf3Var);
    }
}
