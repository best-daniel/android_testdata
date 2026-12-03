package com.stytch.sdk.b2b.oauth;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.oauth.OAuthImpl$DiscoveryImpl$authenticate$3", f = "OAuthImpl.kt", l = {313}, m = "invokeSuspend")
public final class OAuthImpl$DiscoveryImpl$authenticate$3 extends utb implements bb5 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ OAuth.Discovery.DiscoveryAuthenticateParameters $parameters;
    Object L$0;
    int label;
    final /* synthetic */ OAuthImpl.DiscoveryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OAuthImpl$DiscoveryImpl$authenticate$3(Function1 function1, OAuthImpl.DiscoveryImpl discoveryImpl, OAuth.Discovery.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, jf3<? super OAuthImpl$DiscoveryImpl$authenticate$3> jf3Var) {
        super(2, jf3Var);
        this.$callback = function1;
        this.this$0 = discoveryImpl;
        this.$parameters = discoveryAuthenticateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OAuthImpl$DiscoveryImpl$authenticate$3(this.$callback, this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((OAuthImpl$DiscoveryImpl$authenticate$3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            Function1 function2 = this.$callback;
            OAuthImpl.DiscoveryImpl discoveryImpl = this.this$0;
            OAuth.Discovery.DiscoveryAuthenticateParameters discoveryAuthenticateParameters = this.$parameters;
            this.L$0 = function2;
            this.label = 1;
            Object objAuthenticate = discoveryImpl.authenticate(discoveryAuthenticateParameters, this);
            zh3 zh3Var = zh3.a;
            if (objAuthenticate == zh3Var) {
                return zh3Var;
            }
            obj = objAuthenticate;
            function1 = function2;
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = (Function1) this.L$0;
            mwc.g(obj);
        }
        function1.invoke(obj);
        return iic.a;
    }
}
