package com.stytch.sdk.ui.b2b.screens.discovery;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.usecases.UseDiscoveryIntermediateSessionExchange;
import com.stytch.sdk.ui.b2b.usecases.UseDiscoveryOrganizationCreate;
import com.stytch.sdk.ui.b2b.usecases.UseSSOStart;
import defpackage.anf;
import defpackage.bb5;
import defpackage.clb;
import defpackage.ev9;
import defpackage.fv3;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.n4b;
import defpackage.nof;
import defpackage.oq3;
import defpackage.q84;
import defpackage.qj1;
import defpackage.r60;
import defpackage.st2;
import defpackage.u25;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.z68;
import defpackage.zh3;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DiscoveryScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final u25 _discoveryScreenState;
    private final zkb discoveryScreenState;
    private final z68 isCreatingStateFlow;
    private final z68 isExchangingStateFlow;
    private final zkb state;
    private final UseDiscoveryIntermediateSessionExchange useDiscoveryIntermediateSessionExchange;
    private final UseDiscoveryOrganizationCreate useDiscoveryOrganizationCreate;
    private final UseSSOStart useSSOStart;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenViewModel$createOrganization$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenViewModel$createOrganization$1", f = "DiscoveryScreenViewModel.kt", l = {50}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryScreenViewModel.this.new AnonymousClass1(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objM87invokeIoAF18A;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                UseDiscoveryOrganizationCreate useDiscoveryOrganizationCreate = DiscoveryScreenViewModel.this.useDiscoveryOrganizationCreate;
                this.label = 1;
                objM87invokeIoAF18A = useDiscoveryOrganizationCreate.m87invokeIoAF18A(this);
                zh3 zh3Var = zh3.a;
                if (objM87invokeIoAF18A == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                objM87invokeIoAF18A = ((gv9) obj).a;
            }
            DiscoveryScreenViewModel discoveryScreenViewModel = DiscoveryScreenViewModel.this;
            if (!(objM87invokeIoAF18A instanceof ev9)) {
                discoveryScreenViewModel.isCreatingStateFlow.setValue(Boolean.FALSE);
            }
            DiscoveryScreenViewModel discoveryScreenViewModel2 = DiscoveryScreenViewModel.this;
            if (gv9.a(objM87invokeIoAF18A) != null) {
                discoveryScreenViewModel2.isCreatingStateFlow.setValue(Boolean.FALSE);
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenViewModel$exchangeSessionForOrganization$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenViewModel$exchangeSessionForOrganization$1", f = "DiscoveryScreenViewModel.kt", l = {62}, m = "invokeSuspend")
    public static final class C02151 extends utb implements bb5 {
        final /* synthetic */ String $organizationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02151(String str, jf3<? super C02151> jf3Var) {
            super(2, jf3Var);
            this.$organizationId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryScreenViewModel.this.new C02151(this.$organizationId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02151) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objM86invokegIAlus;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                UseDiscoveryIntermediateSessionExchange useDiscoveryIntermediateSessionExchange = DiscoveryScreenViewModel.this.useDiscoveryIntermediateSessionExchange;
                String str = this.$organizationId;
                this.label = 1;
                objM86invokegIAlus = useDiscoveryIntermediateSessionExchange.m86invokegIAlus(str, this);
                zh3 zh3Var = zh3.a;
                if (objM86invokegIAlus == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                objM86invokegIAlus = ((gv9) obj).a;
            }
            DiscoveryScreenViewModel discoveryScreenViewModel = DiscoveryScreenViewModel.this;
            if (!(objM86invokegIAlus instanceof ev9)) {
                discoveryScreenViewModel.isExchangingStateFlow.setValue(Boolean.FALSE);
            }
            DiscoveryScreenViewModel discoveryScreenViewModel2 = DiscoveryScreenViewModel.this;
            if (gv9.a(objM86invokegIAlus) != null) {
                discoveryScreenViewModel2.isExchangingStateFlow.setValue(Boolean.FALSE);
            }
            return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useSSOStart = new UseSSOStart();
        this.useDiscoveryIntermediateSessionExchange = new UseDiscoveryIntermediateSessionExchange(stytchB2BProductConfig, new DiscoveryScreenViewModel$useDiscoveryIntermediateSessionExchange$1(this));
        this.useDiscoveryOrganizationCreate = new UseDiscoveryOrganizationCreate(new DiscoveryScreenViewModel$useDiscoveryOrganizationCreate$1(this));
        Boolean bool = Boolean.FALSE;
        clb clbVarA = anf.a(bool);
        this.isCreatingStateFlow = clbVarA;
        clb clbVarA2 = anf.a(bool);
        this.isExchangingStateFlow = clbVarA2;
        r60 r60Var = new r60(5, new u25[]{clbVarA, clbVarA2, zkbVar}, new DiscoveryScreenViewModel$_discoveryScreenState$1(null));
        this._discoveryScreenState = r60Var;
        this.discoveryScreenState = qj1.h(r60Var, nof.c(this), n4b.b, DiscoveryScreenViewModelKt.discoveryScreenStateMapper(false, false, (B2BUIState) zkbVar.getValue()));
    }

    private final void createOrganization() {
        this.isCreatingStateFlow.setValue(Boolean.TRUE);
        st2 st2VarC = nof.c(this);
        fv3 fv3Var = q84.a;
        wye.e(st2VarC, ut3.c, null, new AnonymousClass1(null), 2);
    }

    private final void exchangeSessionForOrganization(String str) {
        this.isExchangingStateFlow.setValue(Boolean.TRUE);
        st2 st2VarC = nof.c(this);
        fv3 fv3Var = q84.a;
        wye.e(st2VarC, ut3.c, null, new C02151(str, null), 2);
    }

    public final zkb getDiscoveryScreenState() {
        return this.discoveryScreenState;
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handle(DiscoveryScreenActions discoveryScreenActions) {
        discoveryScreenActions.getClass();
        if (discoveryScreenActions.equals(DiscoveryScreenActions.ResetEverything.INSTANCE)) {
            dispatch$sdk_release(ResetEverything.INSTANCE);
            return;
        }
        if (discoveryScreenActions instanceof DiscoveryScreenActions.CreateOrganization) {
            createOrganization();
            return;
        }
        if (discoveryScreenActions instanceof DiscoveryScreenActions.ExchangeSessionForOrganization) {
            exchangeSessionForOrganization(((DiscoveryScreenActions.ExchangeSessionForOrganization) discoveryScreenActions).getOrganizationId());
        } else if (!(discoveryScreenActions instanceof DiscoveryScreenActions.StartSSO)) {
            x21.d();
        } else {
            DiscoveryScreenActions.StartSSO startSSO = (DiscoveryScreenActions.StartSSO) discoveryScreenActions;
            this.useSSOStart.invoke(startSSO.getContext(), startSSO.getConnectionId());
        }
    }
}
