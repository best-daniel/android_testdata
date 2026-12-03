package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BUIAction;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetAuthFlowType;
import com.stytch.sdk.ui.b2b.data.SetIsSearchingForOrganizationBySlug;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.domain.B2BUIStateMachine;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.utils.B2BUIViewModelFactory;
import defpackage.am9;
import defpackage.bb5;
import defpackage.e31;
import defpackage.etc;
import defpackage.fv3;
import defpackage.iic;
import defpackage.ijf;
import defpackage.jf3;
import defpackage.jtc;
import defpackage.kq3;
import defpackage.ktc;
import defpackage.l9a;
import defpackage.mwc;
import defpackage.nof;
import defpackage.oq3;
import defpackage.q84;
import defpackage.si3;
import defpackage.st2;
import defpackage.u25;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x25;
import defpackage.xh3;
import defpackage.y1;
import defpackage.yo9;
import defpackage.zh3;
import defpackage.zkb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BAuthenticationViewModel extends etc {
    private final zkb stateFlow;
    private final B2BUIStateMachine stateMachine;
    private final jtc viewModelHelperFactory;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.B2BAuthenticationViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.B2BAuthenticationViewModel$1", f = "B2BAuthenticationViewModel.kt", l = {47}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ l9a $savedStateHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(l9a l9aVar, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$savedStateHandle = l9aVar;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BAuthenticationViewModel.this.new AnonymousClass1(this.$savedStateHandle, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                u25 state = B2BAuthenticationViewModel.this.stateMachine.getState();
                final l9a l9aVar = this.$savedStateHandle;
                x25 x25Var = new x25() { // from class: com.stytch.sdk.ui.b2b.B2BAuthenticationViewModel.1.1
                    public final Object emit(B2BUIState b2BUIState, jf3<? super iic> jf3Var) {
                        l9aVar.b(b2BUIState, B2BUIState.SAVED_STATE_KEY);
                        return iic.a;
                    }

                    @Override // defpackage.x25
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, jf3 jf3Var) {
                        return emit((B2BUIState) obj2, (jf3<? super iic>) jf3Var);
                    }
                };
                this.label = 1;
                Object objCollect = state.collect(x25Var, this);
                zh3 zh3Var = zh3.a;
                if (objCollect == zh3Var) {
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

    public B2BAuthenticationViewModel(l9a l9aVar, B2BUIStateMachine b2BUIStateMachine, zkb zkbVar, StytchB2BProductConfig stytchB2BProductConfig) {
        l9aVar.getClass();
        b2BUIStateMachine.getClass();
        zkbVar.getClass();
        stytchB2BProductConfig.getClass();
        this.stateMachine = b2BUIStateMachine;
        this.stateFlow = zkbVar;
        this.viewModelHelperFactory = new B2BUIViewModelFactory(zkbVar, new B2BAuthenticationViewModel$viewModelHelperFactory$1(b2BUIStateMachine), stytchB2BProductConfig);
        wye.e(nof.c(this), null, null, new AnonymousClass1(l9aVar, null), 3);
        dispatch$sdk_release(new SetAuthFlowType(stytchB2BProductConfig.getAuthFlowType()));
        if (stytchB2BProductConfig.getAuthFlowType() == AuthFlowType.DISCOVERY && ((B2BUIState) zkbVar.getValue()).getCurrentRoute() == null) {
            dispatch$sdk_release(new SetNextRoute(Routes.Main.INSTANCE));
        }
    }

    public final <T extends etc> T createViewModel$sdk_release(Class<T> cls) {
        cls.getClass();
        return (T) this.viewModelHelperFactory.create(cls);
    }

    public final void dispatch$sdk_release(B2BUIAction b2BUIAction) {
        b2BUIAction.getClass();
        wye.e(nof.c(this), null, null, new B2BAuthenticationViewModel$dispatch$1(this, b2BUIAction, null), 3);
    }

    public final zkb getStateFlow() {
        return this.stateFlow;
    }

    public final void performInitialOrgBySlugSearch$sdk_release(String str) {
        str.getClass();
        dispatch$sdk_release(new SetIsSearchingForOrganizationBySlug(true));
        st2 st2VarC = nof.c(this);
        fv3 fv3Var = q84.a;
        wye.e(st2VarC, ut3.c, null, new B2BAuthenticationViewModel$performInitialOrgBySlugSearch$1(str, this, null), 2);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final B2BAuthenticationViewModel create$lambda$1$lambda$0(StytchB2BProductConfig stytchB2BProductConfig, si3 si3Var) {
            si3Var.getClass();
            l9a l9aVarC = ijf.c(si3Var);
            am9 am9VarA = l9aVarC.a(B2BUIState.SAVED_STATE_KEY, new B2BUIState(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, stytchB2BProductConfig.getMfaProductInclude(), null, false, null, 491519, null));
            return new B2BAuthenticationViewModel(l9aVarC, new B2BUIStateMachine((B2BUIState) am9VarA.a.getValue()), am9VarA, stytchB2BProductConfig);
        }

        public final ktc create(StytchB2BProductConfig stytchB2BProductConfig) {
            stytchB2BProductConfig.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(B2BAuthenticationViewModel.class), new y1(stytchB2BProductConfig, 10));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
