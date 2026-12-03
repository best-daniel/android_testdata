package com.stytch.sdk.b2b.sso;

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
@kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$OIDCImpl$updateConnection$3", f = "SSOImpl.kt", l = {371}, m = "invokeSuspend")
public final class SSOImpl$OIDCImpl$updateConnection$3 extends utb implements bb5 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ SSO.OIDC.UpdateParameters $parameters;
    Object L$0;
    int label;
    final /* synthetic */ SSOImpl.OIDCImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSOImpl$OIDCImpl$updateConnection$3(Function1 function1, SSOImpl.OIDCImpl oIDCImpl, SSO.OIDC.UpdateParameters updateParameters, jf3<? super SSOImpl$OIDCImpl$updateConnection$3> jf3Var) {
        super(2, jf3Var);
        this.$callback = function1;
        this.this$0 = oIDCImpl;
        this.$parameters = updateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new SSOImpl$OIDCImpl$updateConnection$3(this.$callback, this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((SSOImpl$OIDCImpl$updateConnection$3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            Function1 function2 = this.$callback;
            SSOImpl.OIDCImpl oIDCImpl = this.this$0;
            SSO.OIDC.UpdateParameters updateParameters = this.$parameters;
            this.L$0 = function2;
            this.label = 1;
            Object objUpdateConnection = oIDCImpl.updateConnection(updateParameters, this);
            zh3 zh3Var = zh3.a;
            if (objUpdateConnection == zh3Var) {
                return zh3Var;
            }
            obj = objUpdateConnection;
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
