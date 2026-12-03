package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.ui.b2b.data.B2BUIAction;
import com.stytch.sdk.ui.b2b.domain.B2BUIStateMachine;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.ob5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class B2BAuthenticationViewModel$viewModelHelperFactory$1 extends ob5 implements bb5 {
    public B2BAuthenticationViewModel$viewModelHelperFactory$1(Object obj) {
        super(2, 0, B2BUIStateMachine.class, obj, "dispatch", "dispatch(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
    }

    @Override // defpackage.bb5
    public final Object invoke(B2BUIAction b2BUIAction, jf3<? super iic> jf3Var) {
        return ((B2BUIStateMachine) this.receiver).dispatch(b2BUIAction, jf3Var);
    }
}
