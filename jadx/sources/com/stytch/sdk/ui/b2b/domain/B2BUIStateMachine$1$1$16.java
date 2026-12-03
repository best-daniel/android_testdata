package com.stytch.sdk.ui.b2b.domain;

import com.stytch.sdk.ui.b2b.data.HandleStepUpAuthentication;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.uo1;
import defpackage.utb;
import defpackage.vkb;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.domain.B2BUIStateMachine$1$1$16", f = "B2BUIStateMachine.kt", l = {}, m = "invokeSuspend")
public final class B2BUIStateMachine$1$1$16 extends utb implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public B2BUIStateMachine$1$1$16(jf3<? super B2BUIStateMachine$1$1$16> jf3Var) {
        super(3, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(HandleStepUpAuthentication handleStepUpAuthentication, vkb vkbVar, jf3<? super uo1> jf3Var) {
        B2BUIStateMachine$1$1$16 b2BUIStateMachine$1$1$16 = new B2BUIStateMachine$1$1$16(jf3Var);
        b2BUIStateMachine$1$1$16.L$0 = handleStepUpAuthentication;
        b2BUIStateMachine$1$1$16.L$1 = vkbVar;
        return b2BUIStateMachine$1$1$16.invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        return MFAReducersKt.handleResponseThatNeedsAdditionalAuthentication((vkb) this.L$1, ((HandleStepUpAuthentication) this.L$0).getResponse());
    }
}
