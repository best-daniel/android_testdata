package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.ui.b2b.data.AuthenticationResult;
import com.stytch.sdk.ui.b2b.navigation.Route;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.B2BAuthenticationActivity$render$1$1$1", f = "B2BAuthenticationActivity.kt", l = {}, m = "invokeSuspend")
public final class B2BAuthenticationActivity$render$1$1$1 extends utb implements bb5 {
    final /* synthetic */ Route $currentRoute;
    int label;
    final /* synthetic */ B2BAuthenticationActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BAuthenticationActivity$render$1$1$1(Route route, B2BAuthenticationActivity b2BAuthenticationActivity, jf3<? super B2BAuthenticationActivity$render$1$1$1> jf3Var) {
        super(2, jf3Var);
        this.$currentRoute = route;
        this.this$0 = b2BAuthenticationActivity;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new B2BAuthenticationActivity$render$1$1$1(this.$currentRoute, this.this$0, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((B2BAuthenticationActivity$render$1$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        if (rg6.d(this.$currentRoute, Routes.Success.INSTANCE)) {
            this.this$0.returnAuthenticationResult(AuthenticationResult.Authenticated.INSTANCE);
        }
        return iic.a;
    }
}
