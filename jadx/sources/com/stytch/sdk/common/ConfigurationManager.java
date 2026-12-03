package com.stytch.sdk.common;

import android.app.Application;
import android.content.Context;
import com.stytch.sdk.common.ConfigurationManager;
import com.stytch.sdk.common.StytchClientCommon;
import com.stytch.sdk.common.dfp.CaptchaProviderImpl;
import com.stytch.sdk.common.dfp.DFPConfiguration;
import com.stytch.sdk.common.dfp.DFPProvider;
import com.stytch.sdk.common.dfp.DFPProviderImpl;
import com.stytch.sdk.common.dfp.DFPType;
import com.stytch.sdk.common.dfp.WebviewActivityProvider;
import com.stytch.sdk.common.extensions.ContextExtKt;
import com.stytch.sdk.common.network.CommonApi;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.common.network.models.DFPProtectedAuthMode;
import com.stytch.sdk.common.network.models.Vertical;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImpl;
import com.stytch.sdk.common.smsRetriever.StytchSMSRetriever;
import com.stytch.sdk.common.smsRetriever.StytchSMSRetrieverImpl;
import defpackage.anf;
import defpackage.bb5;
import defpackage.dm6;
import defpackage.f6f;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.kv2;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.ob5;
import defpackage.oq3;
import defpackage.qkf;
import defpackage.rg6;
import defpackage.utb;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.yl1;
import defpackage.z68;
import defpackage.zh3;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurationManager {
    public static final int $stable = 8;
    public String appSessionId;
    private BootstrapData bootstrapData;
    private Exception bootstrapError;
    private StytchClientCommon client;
    private long configurationStartTime;
    public DeviceInfo deviceInfo;
    public DFPProvider dfpProvider;
    private z68 isInitialized;
    private boolean isRefreshingBootstrap;
    private StytchClientOptions options;
    public String publicToken;
    private Exception sessionHydrationError;
    public StytchSMSRetriever smsRetriever;
    private WeakReference<Context> applicationContext = new WeakReference<>(null);
    private StytchDispatchers dispatchers = new StytchDispatchers(null, null, 3, null);
    private xh3 externalScope = qkf.a(f6f.b());
    private PKCEPairManager pkcePairManager = new PKCEPairManagerImpl(StorageHelper.INSTANCE, EncryptionManager.INSTANCE);

    /* JADX INFO: renamed from: com.stytch.sdk.common.ConfigurationManager$configure$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class AnonymousClass2 extends ob5 implements ma5 {
        public AnonymousClass2(Object obj) {
            super(0, 0, StytchClientCommon.class, obj, "getSessionToken", "getSessionToken()Ljava/lang/String;");
        }

        @Override // defpackage.ma5
        public final String invoke() {
            return ((StytchClientCommon) this.receiver).getSessionToken();
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.ConfigurationManager$configure$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.ConfigurationManager$configure$3", f = "ConfigurationManager.kt", l = {101, 104}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ StytchClientCommon $client;
        final /* synthetic */ dm6 $storageHelperInitializationJob;
        int label;
        final /* synthetic */ ConfigurationManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(dm6 dm6Var, ConfigurationManager configurationManager, StytchClientCommon stytchClientCommon, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$storageHelperInitializationJob = dm6Var;
            this.this$0 = configurationManager;
            this.$client = stytchClientCommon;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$storageHelperInitializationJob, this.this$0, this.$client, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        
            if (defpackage.xse.i(r8, r7) == r4) goto L15;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.common.ConfigurationManager.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.ConfigurationManager$refreshBootstrapAndApi$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.ConfigurationManager$refreshBootstrapAndApi$1", f = "ConfigurationManager.kt", l = {150}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ boolean $reportTiming;
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$reportTiming = z;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return ConfigurationManager.this.new AnonymousClass1(this.$reportTiming, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            ConfigurationManager configurationManager;
            long j;
            boolean z;
            Context context;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                long time = new Date().getTime();
                Context context2 = ConfigurationManager.this.getApplicationContext$sdk_release().get();
                if (context2 != null) {
                    ConfigurationManager configurationManager2 = ConfigurationManager.this;
                    boolean z2 = this.$reportTiming;
                    this.L$0 = configurationManager2;
                    this.L$1 = context2;
                    this.J$0 = time;
                    this.Z$0 = z2;
                    this.label = 1;
                    Object objRefreshBootstrapData = configurationManager2.refreshBootstrapData(this);
                    zh3 zh3Var = zh3.a;
                    if (objRefreshBootstrapData == zh3Var) {
                        return zh3Var;
                    }
                    configurationManager = configurationManager2;
                    j = time;
                    z = z2;
                    context = context2;
                }
                return iic.a;
            }
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.Z$0;
            j = this.J$0;
            context = (Context) this.L$1;
            configurationManager = (ConfigurationManager) this.L$0;
            mwc.g(obj);
            DFPProvider dfpProvider$sdk_release = configurationManager.getDfpProvider$sdk_release();
            context.getClass();
            CaptchaProviderImpl captchaProviderImpl = new CaptchaProviderImpl((Application) context, configurationManager.getExternalScope$sdk_release(), configurationManager.getBootstrapData$sdk_release().getCaptchaSettings().getSiteKey());
            boolean dfpProtectedAuthEnabled = configurationManager.getBootstrapData$sdk_release().getDfpProtectedAuthEnabled();
            DFPProtectedAuthMode dfpProtectedAuthMode = configurationManager.getBootstrapData$sdk_release().getDfpProtectedAuthMode();
            if (dfpProtectedAuthMode == null) {
                dfpProtectedAuthMode = DFPProtectedAuthMode.OBSERVATION;
            }
            DFPConfiguration dFPConfiguration = new DFPConfiguration(dfpProvider$sdk_release, captchaProviderImpl, dfpProtectedAuthEnabled, dfpProtectedAuthMode);
            StytchClientCommon stytchClientCommon = configurationManager.client;
            if (stytchClientCommon == null) {
                rg6.l("client");
                throw null;
            }
            stytchClientCommon.getCommonApi().configureDFP(dFPConfiguration);
            if (z) {
                configurationManager.emitAnalyticsEvent(new ConfigurationAnalyticsEvent(ConfigurationStep.BOOTSTRAPPING, new Date().getTime() - j));
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.ConfigurationManager$refreshBootstrapData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.ConfigurationManager", f = "ConfigurationManager.kt", l = {182}, m = "refreshBootstrapData")
    public static final class C01371 extends kf3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01371(jf3<? super C01371> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigurationManager.this.refreshBootstrapData(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConfigurationManager() {
        boolean z = false;
        this.options = new StytchClientOptions(null, null, 0, z, 15, null);
        Object[] objArr = 0 == true ? 1 : 0;
        this.bootstrapData = new BootstrapData(z, null, objArr, null, false, false, false, false, null, false, false, null, null, null, null, 32767, null);
        this.isInitialized = anf.a(InitializationStatus.Loading.INSTANCE);
    }

    public static /* synthetic */ void configure$default(ConfigurationManager configurationManager, StytchClientCommon stytchClientCommon, Context context, String str, StytchClientOptions stytchClientOptions, dm6 dm6Var, int i, Object obj) {
        if ((i & 8) != 0) {
            stytchClientOptions = new StytchClientOptions(null, null, 0, false, 15, null);
        }
        configurationManager.configure(stytchClientCommon, context, str, stytchClientOptions, dm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$0(ConfigurationManager configurationManager, StytchClientCommon stytchClientCommon, String str, Integer num) {
        configurationManager.getSmsRetriever$sdk_release().finish();
        stytchClientCommon.smsAutofillCallback(str, num);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$1(ConfigurationManager configurationManager, StytchClientCommon stytchClientCommon) {
        refreshBootstrapAndApi$default(configurationManager, false, 1, null);
        stytchClientCommon.rehydrateSession();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic configure$lambda$2(ConfigurationManager configurationManager, StytchClientCommon stytchClientCommon) {
        refreshBootstrapAndApi$default(configurationManager, false, 1, null);
        stytchClientCommon.rehydrateSession();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dm6 refreshBootstrapAndApi(boolean z) {
        return wye.e(this.externalScope, this.dispatchers.getIo(), null, new AnonymousClass1(z, null), 2);
    }

    public static /* synthetic */ dm6 refreshBootstrapAndApi$default(ConfigurationManager configurationManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return configurationManager.refreshBootstrapAndApi(z);
    }

    public final void configure(final StytchClientCommon stytchClientCommon, Context context, String str, StytchClientOptions stytchClientOptions, dm6 dm6Var) {
        WebviewActivityProvider webviewActivityProvider;
        stytchClientCommon.getClass();
        context.getClass();
        str.getClass();
        stytchClientOptions.getClass();
        dm6Var.getClass();
        try {
            this.configurationStartTime = new Date().getTime();
            this.client = stytchClientCommon;
            setPublicToken$sdk_release(str);
            this.options = stytchClientOptions;
            this.applicationContext = new WeakReference<>(context.getApplicationContext());
            setDeviceInfo$sdk_release(ContextExtKt.getDeviceInfo(context));
            setAppSessionId$sdk_release("app-session-id-" + UUID.randomUUID());
            if (stytchClientOptions.getDfpType() == DFPType.Webview) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                webviewActivityProvider = new WebviewActivityProvider((Application) applicationContext);
            } else {
                webviewActivityProvider = null;
            }
            xh3 xh3Var = this.externalScope;
            Context applicationContext2 = context.getApplicationContext();
            applicationContext2.getClass();
            setDfpProvider$sdk_release(new DFPProviderImpl(xh3Var, applicationContext2, str, stytchClientOptions.getEndpointOptions().getDfppaDomain(), stytchClientOptions.getDfpType(), webviewActivityProvider));
            setSmsRetriever$sdk_release(new StytchSMSRetrieverImpl(context, new yl1(26, this, stytchClientCommon)));
            DFPProvider dfpProvider$sdk_release = getDfpProvider$sdk_release();
            Context applicationContext3 = context.getApplicationContext();
            applicationContext3.getClass();
            CaptchaProviderImpl captchaProviderImpl = new CaptchaProviderImpl((Application) applicationContext3, this.externalScope, this.bootstrapData.getCaptchaSettings().getSiteKey());
            boolean dfpProtectedAuthEnabled = this.bootstrapData.getDfpProtectedAuthEnabled();
            DFPProtectedAuthMode dfpProtectedAuthMode = this.bootstrapData.getDfpProtectedAuthMode();
            if (dfpProtectedAuthMode == null) {
                dfpProtectedAuthMode = DFPProtectedAuthMode.OBSERVATION;
            }
            stytchClientCommon.getCommonApi().configure(str, getDeviceInfo$sdk_release(), stytchClientOptions.getEndpointOptions(), new AnonymousClass2(stytchClientCommon), new DFPConfiguration(dfpProvider$sdk_release, captchaProviderImpl, dfpProtectedAuthEnabled, dfpProtectedAuthMode));
            wye.e(this.externalScope, this.dispatchers.getIo(), null, new AnonymousClass3(dm6Var, this, stytchClientCommon, null), 2);
            NetworkChangeListener networkChangeListener = NetworkChangeListener.INSTANCE;
            Context applicationContext4 = context.getApplicationContext();
            applicationContext4.getClass();
            final int i = 0;
            networkChangeListener.configure(applicationContext4, new ma5(this) { // from class: v63
                public final /* synthetic */ ConfigurationManager b;

                {
                    this.b = this;
                }

                @Override // defpackage.ma5
                public final Object invoke() {
                    int i2 = i;
                    StytchClientCommon stytchClientCommon2 = stytchClientCommon;
                    ConfigurationManager configurationManager = this.b;
                    switch (i2) {
                        case 0:
                            return ConfigurationManager.configure$lambda$1(configurationManager, stytchClientCommon2);
                        default:
                            return ConfigurationManager.configure$lambda$2(configurationManager, stytchClientCommon2);
                    }
                }
            });
            final int i2 = 1;
            AppLifecycleListener.INSTANCE.configure(new ma5(this) { // from class: v63
                public final /* synthetic */ ConfigurationManager b;

                {
                    this.b = this;
                }

                @Override // defpackage.ma5
                public final Object invoke() {
                    int i3 = i2;
                    StytchClientCommon stytchClientCommon2 = stytchClientCommon;
                    ConfigurationManager configurationManager = this.b;
                    switch (i3) {
                        case 0:
                            return ConfigurationManager.configure$lambda$1(configurationManager, stytchClientCommon2);
                        default:
                            return ConfigurationManager.configure$lambda$2(configurationManager, stytchClientCommon2);
                    }
                }
            });
        } catch (Exception e) {
            this.isInitialized.setValue(new InitializationStatus.Failure(kv2.m(e)));
        }
    }

    public final void emitAnalyticsEvent(ConfigurationAnalyticsEvent configurationAnalyticsEvent) {
        configurationAnalyticsEvent.getClass();
    }

    public final String getAppSessionId$sdk_release() {
        String str = this.appSessionId;
        if (str != null) {
            return str;
        }
        rg6.l("appSessionId");
        throw null;
    }

    public final WeakReference<Context> getApplicationContext$sdk_release() {
        return this.applicationContext;
    }

    public final BootstrapData getBootstrapData$sdk_release() {
        return this.bootstrapData;
    }

    public final DeviceInfo getDeviceInfo$sdk_release() {
        DeviceInfo deviceInfo = this.deviceInfo;
        if (deviceInfo != null) {
            return deviceInfo;
        }
        rg6.l("deviceInfo");
        throw null;
    }

    public final DFPProvider getDfpProvider$sdk_release() {
        DFPProvider dFPProvider = this.dfpProvider;
        if (dFPProvider != null) {
            return dFPProvider;
        }
        rg6.l("dfpProvider");
        throw null;
    }

    public final StytchDispatchers getDispatchers$sdk_release() {
        return this.dispatchers;
    }

    public final xh3 getExternalScope$sdk_release() {
        return this.externalScope;
    }

    public final StytchClientOptions getOptions$sdk_release() {
        return this.options;
    }

    public final PKCEPairManager getPkcePairManager$sdk_release() {
        return this.pkcePairManager;
    }

    public final String getPublicToken$sdk_release() {
        String str = this.publicToken;
        if (str != null) {
            return str;
        }
        rg6.l("publicToken");
        throw null;
    }

    public final Exception getSessionHydrationError$sdk_release() {
        return this.sessionHydrationError;
    }

    public final StytchSMSRetriever getSmsRetriever$sdk_release() {
        StytchSMSRetriever stytchSMSRetriever = this.smsRetriever;
        if (stytchSMSRetriever != null) {
            return stytchSMSRetriever;
        }
        rg6.l("smsRetriever");
        throw null;
    }

    public final boolean isAlreadyConfiguredFor(String str, StytchClientOptions stytchClientOptions) {
        str.getClass();
        stytchClientOptions.getClass();
        return this.publicToken != null && rg6.d(getPublicToken$sdk_release(), str) && rg6.d(this.options, stytchClientOptions);
    }

    public final z68 isInitialized$sdk_release() {
        return this.isInitialized;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshBootstrapData(jf3<? super iic> jf3Var) {
        C01371 c01371;
        ConfigurationManager configurationManager;
        BootstrapData bootstrapData;
        if (jf3Var instanceof C01371) {
            c01371 = (C01371) jf3Var;
            int i = c01371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01371.label = i - Integer.MIN_VALUE;
            } else {
                c01371 = new C01371(jf3Var);
            }
        } else {
            c01371 = new C01371(jf3Var);
        }
        Object bootstrapData2 = c01371.result;
        int i2 = c01371.label;
        iic iicVar = iic.a;
        if (i2 == 0) {
            mwc.g(bootstrapData2);
            if (this.isRefreshingBootstrap) {
                return iicVar;
            }
            this.isRefreshingBootstrap = true;
            StytchClientCommon stytchClientCommon = this.client;
            if (stytchClientCommon == null) {
                rg6.l("client");
                throw null;
            }
            CommonApi commonApi = stytchClientCommon.getCommonApi();
            c01371.L$0 = this;
            c01371.L$1 = this;
            c01371.label = 1;
            bootstrapData2 = commonApi.getBootstrapData(c01371);
            zh3 zh3Var = zh3.a;
            if (bootstrapData2 == zh3Var) {
                return zh3Var;
            }
            configurationManager = this;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (ConfigurationManager) c01371.L$1;
            configurationManager = (ConfigurationManager) c01371.L$0;
            mwc.g(bootstrapData2);
        }
        StytchResult stytchResult = (StytchResult) bootstrapData2;
        if (stytchResult instanceof StytchResult.Success) {
            bootstrapData = (BootstrapData) ((StytchResult.Success) stytchResult).getValue();
        } else {
            if (!(stytchResult instanceof StytchResult.Error)) {
                x21.d();
                return null;
            }
            configurationManager.bootstrapError = ((StytchResult.Error) stytchResult).getException();
            bootstrapData = configurationManager.bootstrapData;
        }
        this.bootstrapData = bootstrapData;
        StytchClientCommon stytchClientCommon2 = configurationManager.client;
        if (stytchClientCommon2 == null) {
            rg6.l("client");
            throw null;
        }
        Vertical expectedVertical = stytchClientCommon2.getExpectedVertical();
        Vertical vertical = Vertical.CONSUMER;
        if (expectedVertical == vertical && configurationManager.bootstrapData.getVertical() == Vertical.B2B) {
            StytchLog.INSTANCE.e("This application is using a Stytch client for Consumer projects, but the public token is for a Stytch B2B project. Use a B2B Stytch client instead, or verify that the public token is correct.");
        } else {
            StytchClientCommon stytchClientCommon3 = configurationManager.client;
            if (stytchClientCommon3 == null) {
                rg6.l("client");
                throw null;
            }
            if (stytchClientCommon3.getExpectedVertical() == Vertical.B2B && configurationManager.bootstrapData.getVertical() == vertical) {
                StytchLog.INSTANCE.e("This application is using a Stytch client for B2B projects, but the public token is for a Stytch Consumer project. Use a Consumer Stytch client instead, or verify that the public token is correct.");
            }
        }
        configurationManager.isRefreshingBootstrap = false;
        return iicVar;
    }

    public final void setAppSessionId$sdk_release(String str) {
        str.getClass();
        this.appSessionId = str;
    }

    public final void setApplicationContext$sdk_release(WeakReference<Context> weakReference) {
        weakReference.getClass();
        this.applicationContext = weakReference;
    }

    public final void setBootstrapData$sdk_release(BootstrapData bootstrapData) {
        bootstrapData.getClass();
        this.bootstrapData = bootstrapData;
    }

    public final void setDeviceInfo$sdk_release(DeviceInfo deviceInfo) {
        deviceInfo.getClass();
        this.deviceInfo = deviceInfo;
    }

    public final void setDfpProvider$sdk_release(DFPProvider dFPProvider) {
        dFPProvider.getClass();
        this.dfpProvider = dFPProvider;
    }

    public final void setDispatchers$sdk_release(StytchDispatchers stytchDispatchers) {
        stytchDispatchers.getClass();
        this.dispatchers = stytchDispatchers;
    }

    public final void setExternalScope$sdk_release(xh3 xh3Var) {
        xh3Var.getClass();
        this.externalScope = xh3Var;
    }

    public final void setInitialized$sdk_release(z68 z68Var) {
        z68Var.getClass();
        this.isInitialized = z68Var;
    }

    public final void setOptions$sdk_release(StytchClientOptions stytchClientOptions) {
        stytchClientOptions.getClass();
        this.options = stytchClientOptions;
    }

    public final void setPkcePairManager$sdk_release(PKCEPairManager pKCEPairManager) {
        pKCEPairManager.getClass();
        this.pkcePairManager = pKCEPairManager;
    }

    public final void setPublicToken$sdk_release(String str) {
        str.getClass();
        this.publicToken = str;
    }

    public final void setSessionHydrationError$sdk_release(Exception exc) {
        this.sessionHydrationError = exc;
    }

    public final void setSmsRetriever$sdk_release(StytchSMSRetriever stytchSMSRetriever) {
        stytchSMSRetriever.getClass();
        this.smsRetriever = stytchSMSRetriever;
    }
}
