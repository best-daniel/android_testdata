package com.stytch.sdk.ui.b2c.screens;

import com.stytch.sdk.ui.b2c.AuthenticationActivity;
import com.stytch.sdk.ui.b2c.data.EventState;
import defpackage.bb5;
import defpackage.fy0;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.pb8;
import defpackage.utb;
import defpackage.x21;
import defpackage.xh3;
import defpackage.z3b;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreen$Content$1$1", f = "OTPConfirmationScreen.kt", l = {68}, m = "invokeSuspend")
public final class OTPConfirmationScreen$Content$1$1 extends utb implements bb5 {
    final /* synthetic */ AuthenticationActivity $context;
    final /* synthetic */ pb8 $navigator;
    final /* synthetic */ OTPConfirmationScreenViewModel $viewModel;
    int label;
    final /* synthetic */ OTPConfirmationScreen this$0;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreen$Content$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreen$Content$1$1$1", f = "OTPConfirmationScreen.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ AuthenticationActivity $context;
        final /* synthetic */ pb8 $navigator;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AuthenticationActivity authenticationActivity, pb8 pb8Var, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$context = authenticationActivity;
            this.$navigator = pb8Var;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$navigator, jf3Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bb5
        public final Object invoke(EventState eventState, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(eventState, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            EventState eventState = (EventState) this.L$0;
            if (eventState instanceof EventState.Authenticated) {
                AuthenticationActivity.returnAuthenticationResult$sdk_release$default(this.$context, ((EventState.Authenticated) eventState).getResult(), false, 2, null);
            } else if (eventState instanceof EventState.NavigationRequested) {
                this.$navigator.c(((EventState.NavigationRequested) eventState).getNavigationRoute().getScreen());
            } else {
                if (!(eventState instanceof EventState.Exit)) {
                    x21.d();
                    return null;
                }
                this.$context.exitWithoutAuthenticating$sdk_release();
            }
            return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPConfirmationScreen$Content$1$1(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, OTPConfirmationScreen oTPConfirmationScreen, AuthenticationActivity authenticationActivity, pb8 pb8Var, jf3<? super OTPConfirmationScreen$Content$1$1> jf3Var) {
        super(2, jf3Var);
        this.$viewModel = oTPConfirmationScreenViewModel;
        this.this$0 = oTPConfirmationScreen;
        this.$context = authenticationActivity;
        this.$navigator = pb8Var;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPConfirmationScreen$Content$1$1(this.$viewModel, this.this$0, this.$context, this.$navigator, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((OTPConfirmationScreen$Content$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            OTPConfirmationScreenViewModel.setInitialState$default(this.$viewModel, this.this$0.getResendParameters(), null, 2, null);
            z3b eventFlow = this.$viewModel.getEventFlow();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$navigator, null);
            this.label = 1;
            Object objD = fy0.d(eventFlow, anonymousClass1, this);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }
}
