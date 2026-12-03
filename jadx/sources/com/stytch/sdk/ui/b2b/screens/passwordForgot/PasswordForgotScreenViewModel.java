package com.stytch.sdk.ui.b2b.screens.passwordForgot;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.usecases.UseSendCorrectPasswordReset;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberEmailAddress;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberEmailShouldBeValidated;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.n4b;
import defpackage.nof;
import defpackage.oq3;
import defpackage.qj1;
import defpackage.u25;
import defpackage.x21;
import defpackage.x25;
import defpackage.zh3;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordForgotScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb passwordForgotScreenState;
    private final zkb state;
    private final UseSendCorrectPasswordReset useSendCorrectPasswordReset;
    private final UseUpdateMemberEmailAddress useUpdateMemberEmailAddress;
    private final UseUpdateMemberEmailShouldBeValidated useUpdateMemberEmailShouldBeValidated;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordForgotScreenViewModel(final zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useUpdateMemberEmailAddress = new UseUpdateMemberEmailAddress(zkbVar, new PasswordForgotScreenViewModel$useUpdateMemberEmailAddress$1(this));
        this.useUpdateMemberEmailShouldBeValidated = new UseUpdateMemberEmailShouldBeValidated(zkbVar, new PasswordForgotScreenViewModel$useUpdateMemberEmailShouldBeValidated$1(this));
        this.useSendCorrectPasswordReset = new UseSendCorrectPasswordReset(nof.c(this), zkbVar, new PasswordForgotScreenViewModel$useSendCorrectPasswordReset$1(this), stytchB2BProductConfig, new PasswordForgotScreenViewModel$useSendCorrectPasswordReset$2(this), new PasswordForgotScreenViewModel$useSendCorrectPasswordReset$3(this));
        this.passwordForgotScreenState = qj1.h(new u25() { // from class: com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class AnonymousClass2<T> implements x25 {
                final /* synthetic */ x25 $this_unsafeFlow;
                final /* synthetic */ PasswordForgotScreenViewModel this$0;

                /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @kq3(c = "com.stytch.sdk.ui.b2b.screens.passwordForgot.PasswordForgotScreenViewModel$special$$inlined$map$1$2", f = "PasswordForgotScreenViewModel.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends kf3 {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(jf3 jf3Var) {
                        super(jf3Var);
                    }

                    @Override // defpackage.rp0
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(x25 x25Var, PasswordForgotScreenViewModel passwordForgotScreenViewModel) {
                    this.$this_unsafeFlow = x25Var;
                    this.this$0 = passwordForgotScreenViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.x25
                public final Object emit(Object obj, jf3 jf3Var) {
                    AnonymousClass1 anonymousClass1;
                    if (jf3Var instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) jf3Var;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(jf3Var);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(jf3Var);
                    }
                    Object obj2 = anonymousClass1.result;
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        mwc.g(obj2);
                        x25 x25Var = this.$this_unsafeFlow;
                        PasswordForgotScreenState passwordForgotScreenState = new PasswordForgotScreenState(((B2BUIState) this.this$0.getState$sdk_release().getValue()).getEmailState());
                        anonymousClass1.label = 1;
                        Object objEmit = x25Var.emit(passwordForgotScreenState, anonymousClass1);
                        zh3 zh3Var = zh3.a;
                        if (objEmit == zh3Var) {
                            return zh3Var;
                        }
                    } else {
                        if (i2 != 1) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mwc.g(obj2);
                    }
                    return iic.a;
                }
            }

            @Override // defpackage.u25
            public Object collect(x25 x25Var, jf3 jf3Var) {
                Object objCollect = zkbVar.collect(new AnonymousClass2(x25Var, this), jf3Var);
                return objCollect == zh3.a ? objCollect : iic.a;
            }
        }, nof.c(this), n4b.b, new PasswordForgotScreenState(((B2BUIState) zkbVar.getValue()).getEmailState()));
    }

    public final zkb getPasswordForgotScreenState() {
        return this.passwordForgotScreenState;
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handle(PasswordForgotAction passwordForgotAction) {
        passwordForgotAction.getClass();
        if (passwordForgotAction instanceof PasswordForgotAction.UpdateMemberEmailAddress) {
            this.useUpdateMemberEmailAddress.invoke(((PasswordForgotAction.UpdateMemberEmailAddress) passwordForgotAction).getEmailAddress());
            return;
        }
        if (passwordForgotAction.equals(PasswordForgotAction.SetEmailAddressShouldBeValidated.INSTANCE)) {
            this.useUpdateMemberEmailShouldBeValidated.invoke(true);
            return;
        }
        if (passwordForgotAction.equals(PasswordForgotAction.ResetEverything.INSTANCE)) {
            dispatch$sdk_release(ResetEverything.INSTANCE);
        } else if (passwordForgotAction.equals(PasswordForgotAction.Submit.INSTANCE)) {
            this.useSendCorrectPasswordReset.invoke();
        } else {
            x21.d();
        }
    }
}
