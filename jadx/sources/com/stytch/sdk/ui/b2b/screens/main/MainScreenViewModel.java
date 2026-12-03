package com.stytch.sdk.ui.b2b.screens.main;

import com.stytch.sdk.b2b.network.models.B2BSearchMemberResponseData;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.data.SetLoading;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.StytchB2BProduct;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.usecases.UseEffectiveAuthConfig;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPDiscoverySend;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPLoginOrSignup;
import com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoverySend;
import com.stytch.sdk.ui.b2b.usecases.UseMagicLinksEmailLoginOrSignup;
import com.stytch.sdk.ui.b2b.usecases.UseNonMemberPasswordReset;
import com.stytch.sdk.ui.b2b.usecases.UseOAuthStart;
import com.stytch.sdk.ui.b2b.usecases.UsePasswordAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UsePasswordDiscoveryAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseSSOStart;
import com.stytch.sdk.ui.b2b.usecases.UseSearchMember;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberEmailAddress;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberEmailShouldBeValidated;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberPassword;
import defpackage.bb5;
import defpackage.ev9;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jv2;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.n4b;
import defpackage.nof;
import defpackage.oq3;
import defpackage.qj1;
import defpackage.sob;
import defpackage.u25;
import defpackage.utb;
import defpackage.wye;
import defpackage.x21;
import defpackage.x25;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MainScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final boolean enableEml;
    private final boolean enableOtp;
    private final zkb mainScreenState;
    private final zkb state;
    private final UseEmailOTPDiscoverySend useEmailOTPDiscoverySend;
    private final UseEmailOTPLoginOrSignup useEmailOTPLoginOrSignup;
    private final UseEffectiveAuthConfig useGetEffectiveAuthConfig;
    private final UseMagicLinksDiscoverySend useMagicLinksDiscoverySend;
    private final UseMagicLinksEmailLoginOrSignup useMagicLinksEmailLoginOrSignup;
    private final UseNonMemberPasswordReset useNonMemberPasswordReset;
    private final UseOAuthStart useOAuthStart;
    private final UsePasswordDiscoveryAuthenticate usePasswordDiscoveryAuthenticate;
    private final UsePasswordAuthenticate usePasswordsAuthenticate;
    private final UseSSOStart useSSOStart;
    private final UseSearchMember useSearchMember;
    private final UseUpdateMemberEmailAddress useUpdateMemberEmailAddress;
    private final UseUpdateMemberEmailShouldBeValidated useUpdateMemberEmailShouldBeValidated;
    private final UseUpdateMemberPassword useUpdateMemberPassword;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel$handleEmailPasswordSubmit$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel$handleEmailPasswordSubmit$1", f = "MainScreenViewModel.kt", l = {86}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $emailAddress;
        final /* synthetic */ InternalOrganizationData $organization;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InternalOrganizationData internalOrganizationData, String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$organization = internalOrganizationData;
            this.$emailAddress = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MainScreenViewModel.this.new AnonymousClass1(this.$organization, this.$emailAddress, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objM90invoke0E7RQCE;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                MainScreenViewModel.this.dispatch$sdk_release(new SetLoading(true));
                InternalOrganizationData internalOrganizationData = this.$organization;
                MainScreenViewModel mainScreenViewModel = MainScreenViewModel.this;
                if (internalOrganizationData != null) {
                    UseSearchMember useSearchMember = mainScreenViewModel.useSearchMember;
                    String str = this.$emailAddress;
                    String organizationId = this.$organization.getOrganizationId();
                    this.label = 1;
                    objM90invoke0E7RQCE = useSearchMember.m90invoke0E7RQCE(str, organizationId, this);
                    zh3 zh3Var = zh3.a;
                    if (objM90invoke0E7RQCE == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    mainScreenViewModel.usePasswordDiscoveryAuthenticate.invoke();
                }
                return iic.a;
            }
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            objM90invoke0E7RQCE = ((gv9) obj).a;
            MainScreenViewModel mainScreenViewModel2 = MainScreenViewModel.this;
            if (!(objM90invoke0E7RQCE instanceof ev9)) {
                mainScreenViewModel2.dispatch$sdk_release(new SetLoading(false));
                if (((B2BSearchMemberResponseData) objM90invoke0E7RQCE).getMember() != null) {
                    mainScreenViewModel2.usePasswordsAuthenticate.invoke();
                } else {
                    mainScreenViewModel2.useNonMemberPasswordReset.invoke();
                }
            }
            MainScreenViewModel mainScreenViewModel3 = MainScreenViewModel.this;
            if (gv9.a(objM90invoke0E7RQCE) != null) {
                mainScreenViewModel3.dispatch$sdk_release(new SetLoading(false));
            }
            return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainScreenViewModel(final zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useGetEffectiveAuthConfig = new UseEffectiveAuthConfig(zkbVar, stytchB2BProductConfig);
        this.useUpdateMemberEmailAddress = new UseUpdateMemberEmailAddress(zkbVar, new MainScreenViewModel$useUpdateMemberEmailAddress$1(this));
        this.useUpdateMemberPassword = new UseUpdateMemberPassword(zkbVar, new MainScreenViewModel$useUpdateMemberPassword$1(this));
        this.useMagicLinksEmailLoginOrSignup = new UseMagicLinksEmailLoginOrSignup(nof.c(this), zkbVar, new MainScreenViewModel$useMagicLinksEmailLoginOrSignup$1(this), stytchB2BProductConfig, new MainScreenViewModel$useMagicLinksEmailLoginOrSignup$2(this));
        this.useMagicLinksDiscoverySend = new UseMagicLinksDiscoverySend(nof.c(this), stytchB2BProductConfig, zkbVar, new MainScreenViewModel$useMagicLinksDiscoverySend$1(this), new MainScreenViewModel$useMagicLinksDiscoverySend$2(this));
        this.useSSOStart = new UseSSOStart();
        this.useOAuthStart = new UseOAuthStart(zkbVar);
        this.useSearchMember = new UseSearchMember(new MainScreenViewModel$useSearchMember$1(this));
        this.usePasswordsAuthenticate = new UsePasswordAuthenticate(nof.c(this), zkbVar, new MainScreenViewModel$usePasswordsAuthenticate$1(this), stytchB2BProductConfig, new MainScreenViewModel$usePasswordsAuthenticate$2(this));
        this.usePasswordDiscoveryAuthenticate = new UsePasswordDiscoveryAuthenticate(nof.c(this), zkbVar, new MainScreenViewModel$usePasswordDiscoveryAuthenticate$1(this), new MainScreenViewModel$usePasswordDiscoveryAuthenticate$2(this));
        this.useNonMemberPasswordReset = new UseNonMemberPasswordReset(nof.c(this), zkbVar, new MainScreenViewModel$useNonMemberPasswordReset$1(this), stytchB2BProductConfig, new MainScreenViewModel$useNonMemberPasswordReset$2(this));
        this.useUpdateMemberEmailShouldBeValidated = new UseUpdateMemberEmailShouldBeValidated(zkbVar, new MainScreenViewModel$useUpdateMemberEmailShouldBeValidated$1(this));
        this.useEmailOTPLoginOrSignup = new UseEmailOTPLoginOrSignup(nof.c(this), zkbVar, new MainScreenViewModel$useEmailOTPLoginOrSignup$1(this), stytchB2BProductConfig, new MainScreenViewModel$useEmailOTPLoginOrSignup$2(this));
        this.useEmailOTPDiscoverySend = new UseEmailOTPDiscoverySend(nof.c(this), zkbVar, new MainScreenViewModel$useEmailOTPDiscoverySend$1(this), stytchB2BProductConfig, new MainScreenViewModel$useEmailOTPDiscoverySend$2(this));
        this.enableEml = stytchB2BProductConfig.getProducts().contains(StytchB2BProduct.EMAIL_MAGIC_LINKS);
        this.enableOtp = stytchB2BProductConfig.getProducts().contains(StytchB2BProduct.EMAIL_OTP);
        this.mainScreenState = qj1.h(new u25() { // from class: com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class AnonymousClass2<T> implements x25 {
                final /* synthetic */ x25 $this_unsafeFlow;
                final /* synthetic */ MainScreenViewModel this$0;

                /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @kq3(c = "com.stytch.sdk.ui.b2b.screens.main.MainScreenViewModel$special$$inlined$map$1$2", f = "MainScreenViewModel.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(x25 x25Var, MainScreenViewModel mainScreenViewModel) {
                    this.$this_unsafeFlow = x25Var;
                    this.this$0 = mainScreenViewModel;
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
                        MainScreenState mainScreenState = this.this$0.toMainScreenState((B2BUIState) obj);
                        anonymousClass1.label = 1;
                        Object objEmit = x25Var.emit(mainScreenState, anonymousClass1);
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
        }, nof.c(this), n4b.b, toMainScreenState((B2BUIState) zkbVar.getValue()));
    }

    private final void handleEmailPasswordSubmit() {
        String emailAddress = ((B2BUIState) this.state.getValue()).getEmailState().getEmailAddress();
        InternalOrganizationData activeOrganization = ((B2BUIState) this.state.getValue()).getActiveOrganization();
        if (sob.K(emailAddress)) {
            return;
        }
        wye.e(nof.c(this), null, null, new AnonymousClass1(activeOrganization, emailAddress, null), 3);
    }

    private final void handleEmailSubmit() {
        if (((B2BUIState) this.state.getValue()).getActiveOrganization() == null && ((B2BUIState) this.state.getValue()).getMfaPrimaryInfoState() == null) {
            boolean z = this.enableEml;
            if (z && this.enableOtp) {
                dispatch$sdk_release(new SetNextRoute(Routes.EmailMethodSelection.INSTANCE));
                return;
            } else if (z) {
                this.useMagicLinksDiscoverySend.invoke();
                return;
            } else {
                if (this.enableOtp) {
                    this.useEmailOTPDiscoverySend.invoke();
                    return;
                }
                return;
            }
        }
        boolean z2 = this.enableEml;
        if (z2 && this.enableOtp) {
            dispatch$sdk_release(new SetNextRoute(Routes.EmailMethodSelection.INSTANCE));
        } else if (z2) {
            this.useMagicLinksEmailLoginOrSignup.invoke();
        } else if (this.enableOtp) {
            this.useEmailOTPLoginOrSignup.invoke();
        }
    }

    private final void handleSSODiscovery() {
        dispatch$sdk_release(new SetNextRoute(Routes.SSODiscoveryEmail.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MainScreenState toMainScreenState(B2BUIState b2BUIState) {
        return new MainScreenState(b2BUIState.getPrimaryAuthMethods(), b2BUIState.getEmailState(), b2BUIState.getPasswordState(), b2BUIState.getAuthFlowType(), b2BUIState.getActiveOrganization(), jv2.v0(this.useGetEffectiveAuthConfig.getProducts()), jv2.v0(this.useGetEffectiveAuthConfig.getOauthProviderSettings()));
    }

    public final zkb getMainScreenState() {
        return this.mainScreenState;
    }

    public final void handle(MainScreenAction mainScreenAction) {
        mainScreenAction.getClass();
        if (mainScreenAction instanceof MainScreenAction.HandleEmailSubmit) {
            handleEmailSubmit();
            return;
        }
        if (mainScreenAction instanceof MainScreenAction.HandlePasswordSubmit) {
            handleEmailPasswordSubmit();
            return;
        }
        if (mainScreenAction instanceof MainScreenAction.StartSSO) {
            MainScreenAction.StartSSO startSSO = (MainScreenAction.StartSSO) mainScreenAction;
            this.useSSOStart.invoke(startSSO.getContext(), startSSO.getConnectionId());
            return;
        }
        if (mainScreenAction instanceof MainScreenAction.StartSSODiscovery) {
            handleSSODiscovery();
            return;
        }
        if (mainScreenAction instanceof MainScreenAction.StartOAuth) {
            MainScreenAction.StartOAuth startOAuth = (MainScreenAction.StartOAuth) mainScreenAction;
            this.useOAuthStart.invoke(startOAuth.getContext(), startOAuth.getProviderConfig());
            return;
        }
        if (mainScreenAction instanceof MainScreenAction.SetEmailShouldBeValidated) {
            this.useUpdateMemberEmailShouldBeValidated.invoke(true);
            return;
        }
        if (mainScreenAction instanceof MainScreenAction.UpdateMemberEmailAddress) {
            this.useUpdateMemberEmailAddress.invoke(((MainScreenAction.UpdateMemberEmailAddress) mainScreenAction).getEmailAddress());
            return;
        }
        if (mainScreenAction instanceof MainScreenAction.UpdateMemberPassword) {
            this.useUpdateMemberPassword.invoke(((MainScreenAction.UpdateMemberPassword) mainScreenAction).getPassword());
            return;
        }
        if (mainScreenAction.equals(MainScreenAction.GoToPasswordAuthenticate.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.PasswordAuthenticate.INSTANCE));
            return;
        }
        if (mainScreenAction.equals(MainScreenAction.GoToPasswordForgot.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.PasswordForgot.INSTANCE));
        } else if (mainScreenAction instanceof MainScreenAction.SetB2BError) {
            dispatch$sdk_release(new SetB2BError(((MainScreenAction.SetB2BError) mainScreenAction).getError()));
        } else {
            x21.d();
        }
    }
}
