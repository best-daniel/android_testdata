package com.stytch.sdk.ui.b2b.screens.passwordAuthenticate;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.usecases.UsePasswordAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UsePasswordDiscoveryAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberEmailAddress;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberPassword;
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
public final class PasswordAuthenticateScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb passwordAuthenticateScreenState;
    private final zkb state;
    private final UsePasswordAuthenticate usePasswordAuthenticate;
    private final UsePasswordDiscoveryAuthenticate usePasswordDiscoveryAuthenticate;
    private final UseUpdateMemberEmailAddress useUpdateMemberEmailAddress;
    private final UseUpdateMemberPassword useUpdateMemberPassword;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordAuthenticateScreenViewModel(final zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useUpdateMemberPassword = new UseUpdateMemberPassword(zkbVar, new PasswordAuthenticateScreenViewModel$useUpdateMemberPassword$1(this));
        this.useUpdateMemberEmailAddress = new UseUpdateMemberEmailAddress(zkbVar, new PasswordAuthenticateScreenViewModel$useUpdateMemberEmailAddress$1(this));
        this.usePasswordAuthenticate = new UsePasswordAuthenticate(nof.c(this), zkbVar, new PasswordAuthenticateScreenViewModel$usePasswordAuthenticate$1(this), stytchB2BProductConfig, new PasswordAuthenticateScreenViewModel$usePasswordAuthenticate$2(this));
        this.usePasswordDiscoveryAuthenticate = new UsePasswordDiscoveryAuthenticate(nof.c(this), zkbVar, new PasswordAuthenticateScreenViewModel$usePasswordDiscoveryAuthenticate$1(this), new PasswordAuthenticateScreenViewModel$usePasswordDiscoveryAuthenticate$2(this));
        this.passwordAuthenticateScreenState = qj1.h(new u25() { // from class: com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class AnonymousClass2<T> implements x25 {
                final /* synthetic */ x25 $this_unsafeFlow;
                final /* synthetic */ PasswordAuthenticateScreenViewModel this$0;

                /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @kq3(c = "com.stytch.sdk.ui.b2b.screens.passwordAuthenticate.PasswordAuthenticateScreenViewModel$special$$inlined$map$1$2", f = "PasswordAuthenticateScreenViewModel.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(x25 x25Var, PasswordAuthenticateScreenViewModel passwordAuthenticateScreenViewModel) {
                    this.$this_unsafeFlow = x25Var;
                    this.this$0 = passwordAuthenticateScreenViewModel;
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
                        PasswordAuthenticateScreenState passwordAuthenticateScreenState = new PasswordAuthenticateScreenState(((B2BUIState) this.this$0.getState$sdk_release().getValue()).getEmailState(), ((B2BUIState) this.this$0.getState$sdk_release().getValue()).getPasswordState());
                        anonymousClass1.label = 1;
                        Object objEmit = x25Var.emit(passwordAuthenticateScreenState, anonymousClass1);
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
        }, nof.c(this), n4b.b, new PasswordAuthenticateScreenState(((B2BUIState) zkbVar.getValue()).getEmailState(), ((B2BUIState) zkbVar.getValue()).getPasswordState()));
    }

    private final void authenticatePassword() {
        if (((B2BUIState) this.state.getValue()).getActiveOrganization() == null) {
            this.usePasswordDiscoveryAuthenticate.invoke();
        } else {
            this.usePasswordAuthenticate.invoke();
        }
    }

    public final zkb getPasswordAuthenticateScreenState() {
        return this.passwordAuthenticateScreenState;
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handle(PasswordAuthenticateAction passwordAuthenticateAction) {
        passwordAuthenticateAction.getClass();
        if (passwordAuthenticateAction.equals(PasswordAuthenticateAction.Authenticate.INSTANCE)) {
            authenticatePassword();
            return;
        }
        if (passwordAuthenticateAction instanceof PasswordAuthenticateAction.UpdateMemberEmailAddress) {
            this.useUpdateMemberEmailAddress.invoke(((PasswordAuthenticateAction.UpdateMemberEmailAddress) passwordAuthenticateAction).getEmailAddress());
            return;
        }
        if (passwordAuthenticateAction instanceof PasswordAuthenticateAction.UpdateMemberPassword) {
            this.useUpdateMemberPassword.invoke(((PasswordAuthenticateAction.UpdateMemberPassword) passwordAuthenticateAction).getPassword());
            return;
        }
        if (passwordAuthenticateAction.equals(PasswordAuthenticateAction.GoToPasswordForgot.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.PasswordForgot.INSTANCE));
        } else if (passwordAuthenticateAction.equals(PasswordAuthenticateAction.ResetEverything.INSTANCE)) {
            dispatch$sdk_release(ResetEverything.INSTANCE);
        } else {
            x21.d();
        }
    }
}
