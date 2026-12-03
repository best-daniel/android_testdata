package com.stytch.sdk.b2b;

import android.content.Context;
import android.net.Uri;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.discovery.Discovery;
import com.stytch.sdk.b2b.discovery.DiscoveryImpl;
import com.stytch.sdk.b2b.magicLinks.B2BMagicLinks;
import com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl;
import com.stytch.sdk.b2b.member.Member;
import com.stytch.sdk.b2b.member.MemberImpl;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.MemberData;
import com.stytch.sdk.b2b.network.models.OrganizationData;
import com.stytch.sdk.b2b.oauth.OAuth;
import com.stytch.sdk.b2b.oauth.OAuthImpl;
import com.stytch.sdk.b2b.organization.Organization;
import com.stytch.sdk.b2b.organization.OrganizationImpl;
import com.stytch.sdk.b2b.otp.OTP;
import com.stytch.sdk.b2b.otp.OTPImpl;
import com.stytch.sdk.b2b.passwords.Passwords;
import com.stytch.sdk.b2b.passwords.PasswordsImpl;
import com.stytch.sdk.b2b.rbac.RBAC;
import com.stytch.sdk.b2b.rbac.RBACImpl;
import com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes;
import com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl;
import com.stytch.sdk.b2b.scim.SCIM;
import com.stytch.sdk.b2b.scim.SCIMImpl;
import com.stytch.sdk.b2b.searchManager.SearchManager;
import com.stytch.sdk.b2b.searchManager.SearchManagerImpl;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.b2b.sessions.B2BSessions;
import com.stytch.sdk.b2b.sessions.B2BSessionsImpl;
import com.stytch.sdk.b2b.sso.SSO;
import com.stytch.sdk.b2b.sso.SSOImpl;
import com.stytch.sdk.b2b.totp.TOTP;
import com.stytch.sdk.b2b.totp.TOTPImpl;
import com.stytch.sdk.common.ConfigurationManager;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.DeeplinkHandledStatus;
import com.stytch.sdk.common.DeeplinkTokenPair;
import com.stytch.sdk.common.InitializationStatus;
import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StorageHelper;
import com.stytch.sdk.common.StytchClientCommon;
import com.stytch.sdk.common.StytchClientOptions;
import com.stytch.sdk.common.StytchLazyDelegate;
import com.stytch.sdk.common.StytchLog;
import com.stytch.sdk.common.TokenType;
import com.stytch.sdk.common.dfp.DFP;
import com.stytch.sdk.common.dfp.DFPImpl;
import com.stytch.sdk.common.errors.StytchDeeplinkMissingTokenError;
import com.stytch.sdk.common.errors.StytchInternalError;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.events.EventsImpl;
import com.stytch.sdk.common.network.CommonApi;
import com.stytch.sdk.common.network.models.Vertical;
import defpackage.bb5;
import defpackage.dm6;
import defpackage.ev9;
import defpackage.fq6;
import defpackage.gbb;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.lta;
import defpackage.md9;
import defpackage.mwc;
import defpackage.nd9;
import defpackage.oq3;
import defpackage.qj1;
import defpackage.rg6;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.xpb;
import defpackage.yo9;
import defpackage.zh3;
import defpackage.zkb;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchB2BClient {
    static final /* synthetic */ fq6[] $$delegatedProperties;
    public static final int $stable;
    public static final StytchB2BClient INSTANCE;
    private static final ConfigurationManager configurationManager;
    private static final StytchLazyDelegate dfp$delegate;
    private static final StytchLazyDelegate discovery$delegate;
    private static final StytchLazyDelegate events$delegate;
    private static final zkb isInitialized;
    private static final StytchLazyDelegate magicLinks$delegate;
    private static final StytchLazyDelegate member$delegate;
    private static final StytchLazyDelegate oauth$delegate;
    private static final StytchLazyDelegate organization$delegate;
    private static final StytchLazyDelegate otp$delegate;
    private static final StytchLazyDelegate passwords$delegate;
    private static final StytchLazyDelegate rbac$delegate;
    private static final StytchLazyDelegate recoveryCodes$delegate;
    private static final StytchLazyDelegate scim$delegate;
    private static final StytchLazyDelegate searchManager$delegate;
    public static B2BSessionStorage sessionStorage;
    private static final StytchLazyDelegate sessions$delegate;
    private static final StytchLazyDelegate sso$delegate;
    private static final StytchLazyDelegate totp$delegate;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class StytchB2BClientCommonConfiguration implements StytchClientCommon {
        private final CommonApi commonApi;
        private final Vertical expectedVertical;
        private Function1 onFinishedInitialization;

        public StytchB2BClientCommonConfiguration(Function1 function1) {
            function1.getClass();
            this.onFinishedInitialization = function1;
            this.commonApi = StytchB2BApi.INSTANCE;
            this.expectedVertical = Vertical.B2B;
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public CommonApi getCommonApi() {
            return this.commonApi;
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public Vertical getExpectedVertical() {
            return this.expectedVertical;
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public Function1 getOnFinishedInitialization() {
            return this.onFinishedInitialization;
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public String getSessionToken() {
            return StytchB2BClient.INSTANCE.getSessionStorage$sdk_release().getSessionToken();
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public void logEvent(String str, Map<String, ? extends Object> map, Exception exc) {
            str.getClass();
            StytchB2BClient.INSTANCE.getEvents$sdk_release().logEvent(str, map, exc);
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public dm6 rehydrateSession() {
            StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
            return wye.e(stytchB2BClient.getConfigurationManager$sdk_release().getExternalScope$sdk_release(), stytchB2BClient.getConfigurationManager$sdk_release().getDispatchers$sdk_release().getIo(), null, new StytchB2BClient$StytchB2BClientCommonConfiguration$rehydrateSession$1(null), 2);
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public void setOnFinishedInitialization(Function1 function1) {
            function1.getClass();
            this.onFinishedInitialization = function1;
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public void smsAutofillCallback(String str, Integer num) {
            String organizationId;
            MemberData member;
            String memberId;
            StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
            OrganizationData organization = stytchB2BClient.getSessionStorage$sdk_release().getOrganization();
            if (organization == null || (organizationId = organization.getOrganizationId()) == null || (member = stytchB2BClient.getSessionStorage$sdk_release().getMember()) == null || (memberId = member.getMemberId()) == null || str == null) {
                return;
            }
            wye.e(stytchB2BClient.getConfigurationManager$sdk_release().getExternalScope$sdk_release(), stytchB2BClient.getConfigurationManager$sdk_release().getDispatchers$sdk_release().getIo(), null, new StytchB2BClient$StytchB2BClientCommonConfiguration$smsAutofillCallback$1(organizationId, memberId, str, num, null), 2);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.StytchB2BClient$handle$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.StytchB2BClient$handle$2", f = "StytchB2BClient.kt", l = {540, 552, 570, 584, 598}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ B2BRedirectType $redirectType;
        final /* synthetic */ int $sessionDurationMinutes;
        final /* synthetic */ String $token;
        final /* synthetic */ TokenType $tokenType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TokenType tokenType, String str, int i, B2BRedirectType b2BRedirectType, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$tokenType = tokenType;
            this.$token = str;
            this.$sessionDurationMinutes = i;
            this.$redirectType = b2BRedirectType;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$tokenType, this.$token, this.$sessionDurationMinutes, this.$redirectType, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super DeeplinkHandledStatus> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
        
            if (r15 == r7) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
        
            if (r15 == r7) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x011a, code lost:
        
            if (r15 == r7) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x015b, code lost:
        
            if (r15 == r7) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x019b, code lost:
        
            if (r15 == r7) goto L56;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 461
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.b2b.StytchB2BClient.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.StytchB2BClient$handle$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.StytchB2BClient$handle$3", f = "StytchB2BClient.kt", l = {634}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ int $sessionDurationMinutes;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Uri uri, int i, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$uri = uri;
            this.$sessionDurationMinutes = i;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$uri, this.$sessionDurationMinutes, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Uri uri = this.$uri;
                int i2 = this.$sessionDurationMinutes;
                this.label = 1;
                obj = StytchB2BClient.handle(uri, i2, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            this.$callback.invoke((DeeplinkHandledStatus) obj);
            return iic.a;
        }
    }

    static {
        StytchB2BClient stytchB2BClient = INSTANCE;
        md9 md9Var = new md9(stytchB2BClient, StytchB2BClient.class, "magicLinks", "getMagicLinks()Lcom/stytch/sdk/b2b/magicLinks/B2BMagicLinks;", 0);
        yo9.a.getClass();
        $$delegatedProperties = new fq6[]{md9Var, new md9(stytchB2BClient, StytchB2BClient.class, "sessions", "getSessions()Lcom/stytch/sdk/b2b/sessions/B2BSessions;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "organization", "getOrganization()Lcom/stytch/sdk/b2b/organization/Organization;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "member", "getMember()Lcom/stytch/sdk/b2b/member/Member;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "passwords", "getPasswords()Lcom/stytch/sdk/b2b/passwords/Passwords;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "discovery", "getDiscovery()Lcom/stytch/sdk/b2b/discovery/Discovery;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "sso", "getSso()Lcom/stytch/sdk/b2b/sso/SSO;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "dfp", "getDfp()Lcom/stytch/sdk/common/dfp/DFP;", 0), new nd9(StytchB2BClient.class, "events", "getEvents$sdk_release()Lcom/stytch/sdk/common/events/Events;"), new md9(stytchB2BClient, StytchB2BClient.class, "otp", "getOtp()Lcom/stytch/sdk/b2b/otp/OTP;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "totp", "getTotp()Lcom/stytch/sdk/b2b/totp/TOTP;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "recoveryCodes", "getRecoveryCodes()Lcom/stytch/sdk/b2b/recoveryCodes/RecoveryCodes;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "oauth", "getOauth()Lcom/stytch/sdk/b2b/oauth/OAuth;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "rbac", "getRbac()Lcom/stytch/sdk/b2b/rbac/RBAC;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "searchManager", "getSearchManager()Lcom/stytch/sdk/b2b/searchManager/SearchManager;", 0), new md9(stytchB2BClient, StytchB2BClient.class, "scim", "getScim()Lcom/stytch/sdk/b2b/scim/SCIM;", 0)};
        INSTANCE = new StytchB2BClient();
        ConfigurationManager configurationManager2 = new ConfigurationManager();
        configurationManager = configurationManager2;
        isInitialized = qj1.c(configurationManager2.isInitialized$sdk_release());
        StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
        magicLinks$delegate = new StytchLazyDelegate(new StytchB2BClient$magicLinks$2(stytchB2BApi), new xpb(12));
        sessions$delegate = new StytchLazyDelegate(new StytchB2BClient$sessions$2(stytchB2BApi), new xpb(3));
        organization$delegate = new StytchLazyDelegate(new StytchB2BClient$organization$2(stytchB2BApi), new xpb(4));
        member$delegate = new StytchLazyDelegate(new StytchB2BClient$member$2(stytchB2BApi), new xpb(5));
        passwords$delegate = new StytchLazyDelegate(new StytchB2BClient$passwords$2(stytchB2BApi), new xpb(6));
        discovery$delegate = new StytchLazyDelegate(new StytchB2BClient$discovery$2(stytchB2BApi), new xpb(7));
        sso$delegate = new StytchLazyDelegate(new StytchB2BClient$sso$2(stytchB2BApi), new xpb(8));
        dfp$delegate = new StytchLazyDelegate(new StytchB2BClient$dfp$2(stytchB2BApi), new xpb(9));
        events$delegate = new StytchLazyDelegate(new StytchB2BClient$events$2(stytchB2BApi), new xpb(10));
        otp$delegate = new StytchLazyDelegate(new StytchB2BClient$otp$2(stytchB2BApi), new xpb(11));
        totp$delegate = new StytchLazyDelegate(new StytchB2BClient$totp$2(stytchB2BApi), new xpb(13));
        recoveryCodes$delegate = new StytchLazyDelegate(new StytchB2BClient$recoveryCodes$2(stytchB2BApi), new xpb(14));
        oauth$delegate = new StytchLazyDelegate(new StytchB2BClient$oauth$2(stytchB2BApi), new xpb(15));
        rbac$delegate = new StytchLazyDelegate(new StytchB2BClient$rbac$2(stytchB2BApi), new xpb(0));
        searchManager$delegate = new StytchLazyDelegate(new StytchB2BClient$searchManager$2(stytchB2BApi), new xpb(1));
        scim$delegate = new StytchLazyDelegate(new StytchB2BClient$scim$2(stytchB2BApi), new xpb(2));
        $stable = 8;
    }

    private StytchB2BClient() {
    }

    public static final boolean canHandle(Uri uri) {
        uri.getClass();
        return B2BTokenType.Companion.fromString(uri.getQueryParameter(ConstantsKt.QUERY_TOKEN_TYPE)) != B2BTokenType.UNKNOWN;
    }

    public static final void configure(Context context, String str, StytchClientOptions stytchClientOptions, Function1 function1) throws StytchInternalError {
        Object ev9Var;
        context.getClass();
        str.getClass();
        stytchClientOptions.getClass();
        function1.getClass();
        StytchB2BClient stytchB2BClient = INSTANCE;
        try {
            ConfigurationManager configurationManager2 = configurationManager;
            if (configurationManager2.isAlreadyConfiguredFor(str, stytchClientOptions)) {
                StytchLog.INSTANCE.w("StytchB2BClient is already configured. You should only call configure once, at application start.");
            }
            StorageHelper storageHelper = StorageHelper.INSTANCE;
            dm6 dm6VarInitialize = storageHelper.initialize(context);
            stytchB2BClient.setSessionStorage$sdk_release(sessionStorage != null ? stytchB2BClient.getSessionStorage$sdk_release() : new B2BSessionStorage(storageHelper));
            configurationManager2.configure(new StytchB2BClientCommonConfiguration(new lta(18, stytchB2BClient, function1)), context, str, stytchClientOptions, dm6VarInitialize);
            ev9Var = iic.a;
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        Throwable thA = gv9.a(ev9Var);
        if (thA == null) {
            return;
        }
        StytchInternalError stytchInternalError = new StytchInternalError(thA, "Failed to initialize the SDK");
        INSTANCE.getEvents$sdk_release().logEvent("client_initialization_failure", null, stytchInternalError);
        throw stytchInternalError;
    }

    public static /* synthetic */ void configure$default(Context context, StytchClientOptions stytchClientOptions, Function1 function1, int i, Object obj) throws StytchInternalError {
        if ((i & 2) != 0) {
            stytchClientOptions = new StytchClientOptions(null, null, 0, false, 15, null);
        }
        if ((i & 4) != 0) {
            function1 = new gbb(12);
        }
        configure(context, stytchClientOptions, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$0(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$1(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$2(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$3(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$4(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$5(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$6(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$7(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$9$lambda$8(StytchB2BClient stytchB2BClient, Function1 function1, InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        stytchB2BClient.getSessionStorage$sdk_release().emitCurrent();
        function1.invoke(initializationStatus);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DFPImpl dfp_delegate$lambda$18() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new DFPImpl(configurationManager2.getDfpProvider$sdk_release(), configurationManager2.getDispatchers$sdk_release(), configurationManager2.getExternalScope$sdk_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiscoveryImpl discovery_delegate$lambda$16() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new DiscoveryImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.Discovery.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventsImpl events_delegate$lambda$19() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new EventsImpl(configurationManager2.getDeviceInfo$sdk_release(), configurationManager2.getAppSessionId$sdk_release(), configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), StytchB2BApi.Events.INSTANCE);
    }

    public static final DFP getDfp() {
        return (DFP) dfp$delegate.getValue(INSTANCE, $$delegatedProperties[7]);
    }

    public static final Discovery getDiscovery() {
        return (Discovery) discovery$delegate.getValue(INSTANCE, $$delegatedProperties[5]);
    }

    public static final B2BAuthMethod getLastAuthMethodUsed() {
        return INSTANCE.getSessionStorage$sdk_release().getLastAuthMethodUsed$sdk_release();
    }

    public static final B2BMagicLinks getMagicLinks() {
        return (B2BMagicLinks) magicLinks$delegate.getValue(INSTANCE, $$delegatedProperties[0]);
    }

    public static final Member getMember() {
        return (Member) member$delegate.getValue(INSTANCE, $$delegatedProperties[3]);
    }

    public static final OAuth getOauth() {
        return (OAuth) oauth$delegate.getValue(INSTANCE, $$delegatedProperties[12]);
    }

    public static final Organization getOrganization() {
        return (Organization) organization$delegate.getValue(INSTANCE, $$delegatedProperties[2]);
    }

    public static final OTP getOtp() {
        return (OTP) otp$delegate.getValue(INSTANCE, $$delegatedProperties[9]);
    }

    public static final PKCECodePair getPKCECodePair() {
        return configurationManager.getPkcePairManager$sdk_release().getPKCECodePair();
    }

    public static final Passwords getPasswords() {
        return (Passwords) passwords$delegate.getValue(INSTANCE, $$delegatedProperties[4]);
    }

    public static final RBAC getRbac() {
        return (RBAC) rbac$delegate.getValue(INSTANCE, $$delegatedProperties[13]);
    }

    public static final RecoveryCodes getRecoveryCodes() {
        return (RecoveryCodes) recoveryCodes$delegate.getValue(INSTANCE, $$delegatedProperties[11]);
    }

    public static final SCIM getScim() {
        return (SCIM) scim$delegate.getValue(INSTANCE, $$delegatedProperties[15]);
    }

    public static final SearchManager getSearchManager() {
        return (SearchManager) searchManager$delegate.getValue(INSTANCE, $$delegatedProperties[14]);
    }

    public static final B2BSessions getSessions() {
        return (B2BSessions) sessions$delegate.getValue(INSTANCE, $$delegatedProperties[1]);
    }

    public static final SSO getSso() {
        return (SSO) sso$delegate.getValue(INSTANCE, $$delegatedProperties[6]);
    }

    public static final TOTP getTotp() {
        return (TOTP) totp$delegate.getValue(INSTANCE, $$delegatedProperties[10]);
    }

    public static final Object handle(Uri uri, int i, jf3<? super DeeplinkHandledStatus> jf3Var) {
        StytchB2BApi.INSTANCE.assertInitialized$sdk_release();
        DeeplinkTokenPair deeplink = parseDeeplink(uri);
        TokenType tokenTypeComponent1 = deeplink.component1();
        String strComponent2 = deeplink.component2();
        return (strComponent2 == null || strComponent2.length() == 0) ? new DeeplinkHandledStatus.NotHandled(new StytchDeeplinkMissingTokenError()) : wye.g(configurationManager.getDispatchers$sdk_release().getIo(), new AnonymousClass2(tokenTypeComponent1, strComponent2, i, deeplink.component3(), null), jf3Var);
    }

    public static final zkb isInitialized() {
        return isInitialized;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B2BMagicLinksImpl magicLinks_delegate$lambda$11() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new B2BMagicLinksImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.MagicLinks.Email.INSTANCE, StytchB2BApi.MagicLinks.Discovery.INSTANCE, configurationManager2.getPkcePairManager$sdk_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberImpl member_delegate$lambda$14() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new MemberImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.Member.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OAuthImpl oauth_delegate$lambda$23() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new OAuthImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.OAuth.INSTANCE, configurationManager2.getPkcePairManager$sdk_release(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrganizationImpl organization_delegate$lambda$13() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new OrganizationImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.Organization.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OTPImpl otp_delegate$lambda$20() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new OTPImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.OTP.INSTANCE);
    }

    public static final DeeplinkTokenPair parseDeeplink(Uri uri) {
        uri.getClass();
        return new DeeplinkTokenPair(B2BTokenType.Companion.fromString(uri.getQueryParameter(ConstantsKt.QUERY_TOKEN_TYPE)), uri.getQueryParameter(ConstantsKt.QUERY_TOKEN), B2BRedirectType.Companion.fromString(uri.getQueryParameter(ConstantsKt.QUERY_REDIRECT_TYPE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PasswordsImpl passwords_delegate$lambda$15() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new PasswordsImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.Passwords.INSTANCE, StytchB2BApi.Passwords.Discovery.INSTANCE, configurationManager2.getPkcePairManager$sdk_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RBACImpl rbac_delegate$lambda$24() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new RBACImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoveryCodesImpl recoveryCodes_delegate$lambda$22() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new RecoveryCodesImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.RecoveryCodes.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SCIMImpl scim_delegate$lambda$26() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new SCIMImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), StytchB2BApi.SCIM.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchManagerImpl searchManager_delegate$lambda$25() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new SearchManagerImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), StytchB2BApi.SearchManager.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B2BSessionsImpl sessions_delegate$lambda$12() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new B2BSessionsImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.Sessions.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SSOImpl sso_delegate$lambda$17() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new SSOImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.SSO.INSTANCE, configurationManager2.getPkcePairManager$sdk_release(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TOTPImpl totp_delegate$lambda$21() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new TOTPImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchB2BApi.TOTP.INSTANCE);
    }

    public final ConfigurationManager getConfigurationManager$sdk_release() {
        return configurationManager;
    }

    public final Events getEvents$sdk_release() {
        return (Events) events$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final B2BSessionStorage getSessionStorage$sdk_release() {
        B2BSessionStorage b2BSessionStorage = sessionStorage;
        if (b2BSessionStorage != null) {
            return b2BSessionStorage;
        }
        rg6.l("sessionStorage");
        throw null;
    }

    public final void setSessionStorage$sdk_release(B2BSessionStorage b2BSessionStorage) {
        b2BSessionStorage.getClass();
        sessionStorage = b2BSessionStorage;
    }

    public final void startSmsRetriever$sdk_release(int i) {
        configurationManager.getSmsRetriever$sdk_release().start(i);
    }

    public static /* synthetic */ void getDfp$annotations() {
    }

    public static /* synthetic */ void getDiscovery$annotations() {
    }

    public static /* synthetic */ void getLastAuthMethodUsed$annotations() {
    }

    public static /* synthetic */ void getMagicLinks$annotations() {
    }

    public static /* synthetic */ void getMember$annotations() {
    }

    public static /* synthetic */ void getOauth$annotations() {
    }

    public static /* synthetic */ void getOrganization$annotations() {
    }

    public static /* synthetic */ void getOtp$annotations() {
    }

    public static /* synthetic */ void getPasswords$annotations() {
    }

    public static /* synthetic */ void getRbac$annotations() {
    }

    public static /* synthetic */ void getRecoveryCodes$annotations() {
    }

    public static /* synthetic */ void getScim$annotations() {
    }

    public static /* synthetic */ void getSearchManager$annotations() {
    }

    public static /* synthetic */ void getSessions$annotations() {
    }

    public static /* synthetic */ void getSso$annotations() {
    }

    public static /* synthetic */ void getTotp$annotations() {
    }

    public static /* synthetic */ void isInitialized$annotations() {
    }

    public static /* synthetic */ void configure$default(Context context, Function1 function1, int i, Object obj) throws StytchInternalError {
        if ((i & 2) != 0) {
            function1 = new gbb(7);
        }
        configure(context, function1);
    }

    public static /* synthetic */ void configure$default(Context context, StytchClientOptions stytchClientOptions, int i, Object obj) throws StytchInternalError {
        if ((i & 2) != 0) {
            stytchClientOptions = new StytchClientOptions(null, null, 0, false, 15, null);
        }
        configure(context, stytchClientOptions);
    }

    public static /* synthetic */ void configure$default(Context context, String str, Function1 function1, int i, Object obj) throws StytchInternalError {
        if ((i & 4) != 0) {
            function1 = new gbb(10);
        }
        configure(context, str, function1);
    }

    public static /* synthetic */ void configure$default(Context context, String str, StytchClientOptions stytchClientOptions, int i, Object obj) throws StytchInternalError {
        if ((i & 4) != 0) {
            stytchClientOptions = new StytchClientOptions(null, null, 0, false, 15, null);
        }
        configure(context, str, stytchClientOptions);
    }

    public static /* synthetic */ void configure$default(Context context, String str, StytchClientOptions stytchClientOptions, Function1 function1, int i, Object obj) throws StytchInternalError {
        if ((i & 4) != 0) {
            stytchClientOptions = new StytchClientOptions(null, null, 0, false, 15, null);
        }
        if ((i & 8) != 0) {
            function1 = new gbb(6);
        }
        configure(context, str, stytchClientOptions, function1);
    }

    public static final void handle(Uri uri, int i, Function1 function1) {
        uri.getClass();
        function1.getClass();
        ConfigurationManager configurationManager2 = configurationManager;
        wye.e(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release().getUi(), null, new AnonymousClass3(uri, i, function1, null), 2);
    }

    public static final void configure(Context context, StytchClientOptions stytchClientOptions, Function1 function1) throws StytchInternalError {
        context.getClass();
        stytchClientOptions.getClass();
        function1.getClass();
        String string = context.getString(R.string.STYTCH_PUBLIC_TOKEN);
        string.getClass();
        configure(context, string, stytchClientOptions, function1);
    }

    public static final void configure(Context context, Function1 function1) throws StytchInternalError {
        context.getClass();
        function1.getClass();
        String string = context.getString(R.string.STYTCH_PUBLIC_TOKEN);
        string.getClass();
        configure(context, string, new StytchClientOptions(null, null, 0, false, 15, null), function1);
    }

    public static final void configure(Context context, StytchClientOptions stytchClientOptions) throws StytchInternalError {
        context.getClass();
        stytchClientOptions.getClass();
        String string = context.getString(R.string.STYTCH_PUBLIC_TOKEN);
        string.getClass();
        configure(context, string, stytchClientOptions, new gbb(5));
    }

    public static final void configure(Context context, String str, Function1 function1) throws StytchInternalError {
        context.getClass();
        str.getClass();
        function1.getClass();
        configure(context, str, new StytchClientOptions(null, null, 0, false, 15, null), function1);
    }

    public static final void configure(Context context, String str, StytchClientOptions stytchClientOptions) throws StytchInternalError {
        context.getClass();
        str.getClass();
        stytchClientOptions.getClass();
        configure(context, str, stytchClientOptions, new gbb(9));
    }

    public static final void configure(Context context, String str) throws StytchInternalError {
        context.getClass();
        str.getClass();
        configure(context, str, new StytchClientOptions(null, null, 0, false, 15, null), new gbb(11));
    }

    public static final void configure(Context context) throws StytchInternalError {
        context.getClass();
        String string = context.getString(R.string.STYTCH_PUBLIC_TOKEN);
        string.getClass();
        configure(context, string, new StytchClientOptions(null, null, 0, false, 15, null), new gbb(8));
    }
}
