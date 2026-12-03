package com.stytch.sdk.ui.b2b.domain;

import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.UpdatePhoneNumberState;
import defpackage.bjc;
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
@kq3(c = "com.stytch.sdk.ui.b2b.domain.B2BUIStateMachine$1$1$3", f = "B2BUIStateMachine.kt", l = {}, m = "invokeSuspend")
public final class B2BUIStateMachine$1$1$3 extends utb implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public B2BUIStateMachine$1$1$3(jf3<? super B2BUIStateMachine$1$1$3> jf3Var) {
        super(3, jf3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B2BUIState invokeSuspend$lambda$0(UpdatePhoneNumberState updatePhoneNumberState, B2BUIState b2BUIState) {
        return B2BUIState.copy$default(b2BUIState, null, false, null, null, updatePhoneNumberState.getPhoneNumberState(), null, null, null, null, null, null, null, null, null, null, null, null, false, null, 524271, null);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(UpdatePhoneNumberState updatePhoneNumberState, vkb vkbVar, jf3<? super uo1> jf3Var) {
        B2BUIStateMachine$1$1$3 b2BUIStateMachine$1$1$3 = new B2BUIStateMachine$1$1$3(jf3Var);
        b2BUIStateMachine$1$1$3.L$0 = updatePhoneNumberState;
        b2BUIStateMachine$1$1$3.L$1 = vkbVar;
        return b2BUIStateMachine$1$1$3.invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        UpdatePhoneNumberState updatePhoneNumberState = (UpdatePhoneNumberState) this.L$0;
        vkb vkbVar = (vkb) this.L$1;
        a aVar = new a(updatePhoneNumberState, 9);
        vkbVar.getClass();
        return new bjc(aVar);
    }
}
