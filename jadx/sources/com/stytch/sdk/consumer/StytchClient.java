package com.stytch.sdk.consumer;

import android.content.Context;
import android.net.Uri;
import com.stytch.sdk.R;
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
import com.stytch.sdk.common.dfp.DFP;
import com.stytch.sdk.common.dfp.DFPImpl;
import com.stytch.sdk.common.errors.StytchInternalError;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.events.EventsImpl;
import com.stytch.sdk.common.network.CommonApi;
import com.stytch.sdk.common.network.models.Vertical;
import com.stytch.sdk.consumer.biometrics.Biometrics;
import com.stytch.sdk.consumer.biometrics.BiometricsImpl;
import com.stytch.sdk.consumer.biometrics.BiometricsProviderImpl;
import com.stytch.sdk.consumer.crypto.CryptoWallet;
import com.stytch.sdk.consumer.crypto.CryptoWalletImpl;
import com.stytch.sdk.consumer.magicLinks.MagicLinks;
import com.stytch.sdk.consumer.magicLinks.MagicLinksImpl;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.oauth.OAuth;
import com.stytch.sdk.consumer.oauth.OAuthImpl;
import com.stytch.sdk.consumer.otp.OTP;
import com.stytch.sdk.consumer.otp.OTPImpl;
import com.stytch.sdk.consumer.passkeys.Passkeys;
import com.stytch.sdk.consumer.passkeys.PasskeysImpl;
import com.stytch.sdk.consumer.passwords.Passwords;
import com.stytch.sdk.consumer.passwords.PasswordsImpl;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import com.stytch.sdk.consumer.sessions.Sessions;
import com.stytch.sdk.consumer.sessions.SessionsImpl;
import com.stytch.sdk.consumer.totp.TOTP;
import com.stytch.sdk.consumer.totp.TOTPImpl;
import com.stytch.sdk.consumer.userManagement.UserManagement;
import com.stytch.sdk.consumer.userManagement.UserManagementImpl;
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
public final class StytchClient {
    static final /* synthetic */ fq6[] $$delegatedProperties;
    public static final int $stable;
    public static final StytchClient INSTANCE;
    private static final StytchLazyDelegate biometrics$delegate;
    private static final ConfigurationManager configurationManager;
    private static final StytchLazyDelegate crypto$delegate;
    private static final StytchLazyDelegate dfp$delegate;
    private static final StytchLazyDelegate events$delegate;
    private static final zkb isInitialized;
    private static final StytchLazyDelegate magicLinks$delegate;
    private static final StytchLazyDelegate oauth$delegate;
    private static final StytchLazyDelegate otps$delegate;
    private static final StytchLazyDelegate passkeys$delegate;
    private static final StytchLazyDelegate passwords$delegate;
    public static ConsumerSessionStorage sessionStorage;
    private static final StytchLazyDelegate sessions$delegate;
    private static final StytchLazyDelegate totp$delegate;
    private static final StytchLazyDelegate user$delegate;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class StytchClientCommonConfiguration implements StytchClientCommon {
        private final CommonApi commonApi;
        private final Vertical expectedVertical;
        private Function1 onFinishedInitialization;

        public StytchClientCommonConfiguration(Function1 function1) {
            function1.getClass();
            this.onFinishedInitialization = function1;
            this.commonApi = StytchApi.INSTANCE;
            this.expectedVertical = Vertical.CONSUMER;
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
            return StytchClient.INSTANCE.getSessionStorage$sdk_release().getSessionToken();
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public void logEvent(String str, Map<String, ? extends Object> map, Exception exc) {
            str.getClass();
            StytchClient.INSTANCE.getEvents$sdk_release().logEvent(str, map, exc);
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public dm6 rehydrateSession() {
            StytchClient stytchClient = StytchClient.INSTANCE;
            return wye.e(stytchClient.getConfigurationManager$sdk_release().getExternalScope$sdk_release(), stytchClient.getConfigurationManager$sdk_release().getDispatchers$sdk_release().getIo(), null, new StytchClient$StytchClientCommonConfiguration$rehydrateSession$1(null), 2);
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public void setOnFinishedInitialization(Function1 function1) {
            function1.getClass();
            this.onFinishedInitialization = function1;
        }

        @Override // com.stytch.sdk.common.StytchClientCommon
        public void smsAutofillCallback(String str, Integer num) {
            if (str == null) {
                return;
            }
            StytchClient stytchClient = StytchClient.INSTANCE;
            String methodId = stytchClient.getSessionStorage$sdk_release().getMethodId();
            if (methodId == null) {
                return;
            }
            wye.e(stytchClient.getConfigurationManager$sdk_release().getExternalScope$sdk_release(), stytchClient.getConfigurationManager$sdk_release().getDispatchers$sdk_release().getIo(), null, new StytchClient$StytchClientCommonConfiguration$smsAutofillCallback$1(str, methodId, num, null), 2);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.StytchClient$handle$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.StytchClient$handle$2", f = "StytchClient.kt", l = {485, 494}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ int $sessionDurationMinutes;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.consumer.StytchClient$handle$2$WhenMappings */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ConsumerTokenType.values().length];
                try {
                    iArr[ConsumerTokenType.MAGIC_LINKS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ConsumerTokenType.OAUTH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ConsumerTokenType.RESET_PASSWORD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Uri uri, int i, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$uri = uri;
            this.$sessionDurationMinutes = i;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$uri, this.$sessionDurationMinutes, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super DeeplinkHandledStatus> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b4, code lost:
        
            if (r13 == r5) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ea, code lost:
        
            if (r13 == r5) goto L31;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.StytchClient.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.StytchClient$handle$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.StytchClient$handle$3", f = "StytchClient.kt", l = {535}, m = "invokeSuspend")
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
                obj = StytchClient.handle(uri, i2, this);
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
        StytchClient stytchClient = INSTANCE;
        md9 md9Var = new md9(stytchClient, StytchClient.class, "magicLinks", "getMagicLinks()Lcom/stytch/sdk/consumer/magicLinks/MagicLinks;", 0);
        yo9.a.getClass();
        $$delegatedProperties = new fq6[]{md9Var, new md9(stytchClient, StytchClient.class, "otps", "getOtps()Lcom/stytch/sdk/consumer/otp/OTP;", 0), new md9(stytchClient, StytchClient.class, "passwords", "getPasswords()Lcom/stytch/sdk/consumer/passwords/Passwords;", 0), new md9(stytchClient, StytchClient.class, "sessions", "getSessions()Lcom/stytch/sdk/consumer/sessions/Sessions;", 0), new md9(stytchClient, StytchClient.class, "biometrics", "getBiometrics()Lcom/stytch/sdk/consumer/biometrics/Biometrics;", 0), new md9(stytchClient, StytchClient.class, "user", "getUser()Lcom/stytch/sdk/consumer/userManagement/UserManagement;", 0), new md9(stytchClient, StytchClient.class, "oauth", "getOauth()Lcom/stytch/sdk/consumer/oauth/OAuth;", 0), new md9(stytchClient, StytchClient.class, "passkeys", "getPasskeys()Lcom/stytch/sdk/consumer/passkeys/Passkeys;", 0), new md9(stytchClient, StytchClient.class, "dfp", "getDfp()Lcom/stytch/sdk/common/dfp/DFP;", 0), new md9(stytchClient, StytchClient.class, "crypto", "getCrypto()Lcom/stytch/sdk/consumer/crypto/CryptoWallet;", 0), new md9(stytchClient, StytchClient.class, "totp", "getTotp()Lcom/stytch/sdk/consumer/totp/TOTP;", 0), new nd9(StytchClient.class, "events", "getEvents$sdk_release()Lcom/stytch/sdk/common/events/Events;")};
        INSTANCE = new StytchClient();
        ConfigurationManager configurationManager2 = new ConfigurationManager();
        configurationManager = configurationManager2;
        isInitialized = qj1.c(configurationManager2.isInitialized$sdk_release());
        StytchApi stytchApi = StytchApi.INSTANCE;
        magicLinks$delegate = new StytchLazyDelegate(new StytchClient$magicLinks$2(stytchApi), new xpb(17));
        otps$delegate = new StytchLazyDelegate(new StytchClient$otps$2(stytchApi), new xpb(22));
        passwords$delegate = new StytchLazyDelegate(new StytchClient$passwords$2(stytchApi), new xpb(23));
        sessions$delegate = new StytchLazyDelegate(new StytchClient$sessions$2(stytchApi), new xpb(24));
        biometrics$delegate = new StytchLazyDelegate(new StytchClient$biometrics$2(stytchApi), new xpb(25));
        user$delegate = new StytchLazyDelegate(new StytchClient$user$2(stytchApi), new xpb(26));
        oauth$delegate = new StytchLazyDelegate(new StytchClient$oauth$2(stytchApi), new xpb(27));
        passkeys$delegate = new StytchLazyDelegate(new StytchClient$passkeys$2(stytchApi), new xpb(28));
        dfp$delegate = new StytchLazyDelegate(new StytchClient$dfp$2(stytchApi), new xpb(18));
        crypto$delegate = new StytchLazyDelegate(new StytchClient$crypto$2(stytchApi), new xpb(19));
        totp$delegate = new StytchLazyDelegate(new StytchClient$totp$2(stytchApi), new xpb(20));
        events$delegate = new StytchLazyDelegate(new StytchClient$events$2(stytchApi), new xpb(21));
        $stable = 8;
    }

    private StytchClient() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BiometricsImpl biometrics_delegate$lambda$15() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new BiometricsImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StorageHelper.INSTANCE, StytchApi.Biometrics.INSTANCE, new BiometricsProviderImpl(), new StytchClient$biometrics$3$1(null));
    }

    public static final boolean canHandle(Uri uri) {
        uri.getClass();
        return ConsumerTokenType.Companion.fromString(uri.getQueryParameter(ConstantsKt.QUERY_TOKEN_TYPE)) != ConsumerTokenType.UNKNOWN;
    }

    public static final void configure(Context context, String str, StytchClientOptions stytchClientOptions, Function1 function1) throws StytchInternalError {
        Object ev9Var;
        context.getClass();
        str.getClass();
        stytchClientOptions.getClass();
        function1.getClass();
        StytchClient stytchClient = INSTANCE;
        try {
            ConfigurationManager configurationManager2 = configurationManager;
            if (configurationManager2.isAlreadyConfiguredFor(str, stytchClientOptions)) {
                StytchLog.INSTANCE.w("StytchClient is already configured. You should only call configure once, at application start.");
            }
            StorageHelper storageHelper = StorageHelper.INSTANCE;
            dm6 dm6VarInitialize = storageHelper.initialize(context);
            stytchClient.setSessionStorage$sdk_release(sessionStorage != null ? stytchClient.getSessionStorage$sdk_release() : new ConsumerSessionStorage(storageHelper));
            configurationManager2.configure(new StytchClientCommonConfiguration(new lta(19, stytchClient, function1)), context, str, stytchClientOptions, dm6VarInitialize);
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
            function1 = new gbb(20);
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
    public static final iic configure$lambda$9$lambda$8(StytchClient stytchClient, Function1 function1, InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        stytchClient.getSessionStorage$sdk_release().emitCurrent();
        function1.invoke(initializationStatus);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CryptoWalletImpl crypto_delegate$lambda$20() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new CryptoWalletImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.Crypto.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DFPImpl dfp_delegate$lambda$19() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new DFPImpl(configurationManager2.getDfpProvider$sdk_release(), configurationManager2.getDispatchers$sdk_release(), configurationManager2.getExternalScope$sdk_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventsImpl events_delegate$lambda$22() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new EventsImpl(configurationManager2.getDeviceInfo$sdk_release(), configurationManager2.getAppSessionId$sdk_release(), configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), StytchApi.Events.INSTANCE);
    }

    public static final Biometrics getBiometrics() {
        return (Biometrics) biometrics$delegate.getValue(INSTANCE, $$delegatedProperties[4]);
    }

    public static final CryptoWallet getCrypto() {
        return (CryptoWallet) crypto$delegate.getValue(INSTANCE, $$delegatedProperties[9]);
    }

    public static final DFP getDfp() {
        return (DFP) dfp$delegate.getValue(INSTANCE, $$delegatedProperties[8]);
    }

    public static final ConsumerAuthMethod getLastAuthMethodUsed() {
        return INSTANCE.getSessionStorage$sdk_release().getLastAuthMethodUsed$sdk_release();
    }

    public static final MagicLinks getMagicLinks() {
        return (MagicLinks) magicLinks$delegate.getValue(INSTANCE, $$delegatedProperties[0]);
    }

    public static final OAuth getOauth() {
        return (OAuth) oauth$delegate.getValue(INSTANCE, $$delegatedProperties[6]);
    }

    public static final OTP getOtps() {
        return (OTP) otps$delegate.getValue(INSTANCE, $$delegatedProperties[1]);
    }

    public static final PKCECodePair getPKCECodePair() {
        return configurationManager.getPkcePairManager$sdk_release().getPKCECodePair();
    }

    public static final Passkeys getPasskeys() {
        return (Passkeys) passkeys$delegate.getValue(INSTANCE, $$delegatedProperties[7]);
    }

    public static final Passwords getPasswords() {
        return (Passwords) passwords$delegate.getValue(INSTANCE, $$delegatedProperties[2]);
    }

    public static final Sessions getSessions() {
        return (Sessions) sessions$delegate.getValue(INSTANCE, $$delegatedProperties[3]);
    }

    public static final TOTP getTotp() {
        return (TOTP) totp$delegate.getValue(INSTANCE, $$delegatedProperties[10]);
    }

    public static final UserManagement getUser() {
        return (UserManagement) user$delegate.getValue(INSTANCE, $$delegatedProperties[5]);
    }

    public static final void handle(Uri uri, int i, Function1 function1) {
        uri.getClass();
        function1.getClass();
        ConfigurationManager configurationManager2 = configurationManager;
        wye.e(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release().getUi(), null, new AnonymousClass3(uri, i, function1, null), 2);
    }

    public static final zkb isInitialized() {
        return isInitialized;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MagicLinksImpl magicLinks_delegate$lambda$11() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new MagicLinksImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.MagicLinks.Email.INSTANCE, configurationManager2.getPkcePairManager$sdk_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OAuthImpl oauth_delegate$lambda$17() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new OAuthImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.OAuth.INSTANCE, configurationManager2.getPkcePairManager$sdk_release(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OTPImpl otps_delegate$lambda$12() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new OTPImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.OTP.INSTANCE);
    }

    public static final DeeplinkTokenPair parseDeeplink(Uri uri) {
        uri.getClass();
        return new DeeplinkTokenPair(ConsumerTokenType.Companion.fromString(uri.getQueryParameter(ConstantsKt.QUERY_TOKEN_TYPE)), uri.getQueryParameter(ConstantsKt.QUERY_TOKEN), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PasskeysImpl passkeys_delegate$lambda$18() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new PasskeysImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.WebAuthn.INSTANCE, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PasswordsImpl passwords_delegate$lambda$13() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new PasswordsImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.Passwords.INSTANCE, configurationManager2.getPkcePairManager$sdk_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionsImpl sessions_delegate$lambda$14() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new SessionsImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.Sessions.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TOTPImpl totp_delegate$lambda$21() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new TOTPImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.TOTP.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserManagementImpl user_delegate$lambda$16() {
        ConfigurationManager configurationManager2 = configurationManager;
        return new UserManagementImpl(configurationManager2.getExternalScope$sdk_release(), configurationManager2.getDispatchers$sdk_release(), INSTANCE.getSessionStorage$sdk_release(), StytchApi.UserManagement.INSTANCE);
    }

    public final ConfigurationManager getConfigurationManager$sdk_release() {
        return configurationManager;
    }

    public final Events getEvents$sdk_release() {
        return (Events) events$delegate.getValue(this, $$delegatedProperties[11]);
    }

    public final ConsumerSessionStorage getSessionStorage$sdk_release() {
        ConsumerSessionStorage consumerSessionStorage = sessionStorage;
        if (consumerSessionStorage != null) {
            return consumerSessionStorage;
        }
        rg6.l("sessionStorage");
        throw null;
    }

    public final void setSessionStorage$sdk_release(ConsumerSessionStorage consumerSessionStorage) {
        consumerSessionStorage.getClass();
        sessionStorage = consumerSessionStorage;
    }

    public final void startSmsRetriever$sdk_release(int i) {
        configurationManager.getSmsRetriever$sdk_release().start(i);
    }

    public static /* synthetic */ void getBiometrics$annotations() {
    }

    public static /* synthetic */ void getCrypto$annotations() {
    }

    public static /* synthetic */ void getDfp$annotations() {
    }

    public static /* synthetic */ void getLastAuthMethodUsed$annotations() {
    }

    public static /* synthetic */ void getMagicLinks$annotations() {
    }

    public static /* synthetic */ void getOauth$annotations() {
    }

    public static /* synthetic */ void getOtps$annotations() {
    }

    public static /* synthetic */ void getPasskeys$annotations() {
    }

    public static /* synthetic */ void getPasswords$annotations() {
    }

    public static /* synthetic */ void getSessions$annotations() {
    }

    public static /* synthetic */ void getTotp$annotations() {
    }

    public static /* synthetic */ void getUser$annotations() {
    }

    public static /* synthetic */ void isInitialized$annotations() {
    }

    public static final Object handle(Uri uri, int i, jf3<? super DeeplinkHandledStatus> jf3Var) {
        StytchApi.INSTANCE.assertInitialized$sdk_release();
        return wye.g(configurationManager.getDispatchers$sdk_release().getIo(), new AnonymousClass2(uri, i, null), jf3Var);
    }

    public static /* synthetic */ void configure$default(Context context, Function1 function1, int i, Object obj) throws StytchInternalError {
        if ((i & 2) != 0) {
            function1 = new gbb(19);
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
            function1 = new gbb(17);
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
            function1 = new gbb(16);
        }
        configure(context, str, stytchClientOptions, function1);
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
        configure(context, string, stytchClientOptions, new gbb(14));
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
        configure(context, str, stytchClientOptions, new gbb(18));
    }

    public static final void configure(Context context, String str) throws StytchInternalError {
        context.getClass();
        str.getClass();
        configure(context, str, new StytchClientOptions(null, null, 0, false, 15, null), new gbb(13));
    }

    public static final void configure(Context context) throws StytchInternalError {
        context.getClass();
        String string = context.getString(R.string.STYTCH_PUBLIC_TOKEN);
        string.getClass();
        configure(context, string, new StytchClientOptions(null, null, 0, false, 15, null), new gbb(15));
    }
}
