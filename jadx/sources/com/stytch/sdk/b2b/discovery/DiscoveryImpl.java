package com.stytch.sdk.b2b.discovery;

import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganizationsResponseData;
import com.stytch.sdk.b2b.network.models.EmailInvites;
import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
import com.stytch.sdk.b2b.network.models.IntermediateSessionExchangeResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationCreateResponseData;
import com.stytch.sdk.b2b.network.models.SsoJitProvisioning;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import defpackage.zh3;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DiscoveryImpl implements Discovery {
    public static final int $stable = 8;
    private final StytchB2BApi.Discovery api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$createOrganization$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$createOrganization$2", f = "DiscoveryImpl.kt", l = {77}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Discovery.CreateOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Discovery.CreateOrganizationParameters createOrganizationParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createOrganizationParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationCreateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objCreateOrganization;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Discovery discovery = DiscoveryImpl.this.api;
                String intermediateSessionToken = DiscoveryImpl.this.sessionStorage.getIntermediateSessionToken();
                String organizationName = this.$parameters.getOrganizationName();
                String organizationSlug = this.$parameters.getOrganizationSlug();
                String organizationLogoUrl = this.$parameters.getOrganizationLogoUrl();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                SsoJitProvisioning ssoJitProvisioning = this.$parameters.getSsoJitProvisioning();
                List<String> emailAllowedDomains = this.$parameters.getEmailAllowedDomains();
                EmailInvites emailInvites = this.$parameters.getEmailInvites();
                EmailJitProvisioning emailJitProvisioning = this.$parameters.getEmailJitProvisioning();
                AuthMethods authMethods = this.$parameters.getAuthMethods();
                List<AllowedAuthMethods> allowedAuthMethods = this.$parameters.getAllowedAuthMethods();
                this.label = 1;
                objCreateOrganization = discovery.createOrganization(intermediateSessionToken, sessionDurationMinutes, organizationName, organizationSlug, organizationLogoUrl, ssoJitProvisioning, emailAllowedDomains, emailJitProvisioning, emailInvites, authMethods, allowedAuthMethods, this);
                zh3 zh3Var = zh3.a;
                if (objCreateOrganization == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                objCreateOrganization = obj;
            }
            DiscoveryImpl discoveryImpl = DiscoveryImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) objCreateOrganization, discoveryImpl.dispatchers, discoveryImpl.sessionStorage);
            return objCreateOrganization;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$createOrganization$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$createOrganization$3", f = "DiscoveryImpl.kt", l = {99}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Discovery.CreateOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Discovery.CreateOrganizationParameters createOrganizationParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createOrganizationParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                DiscoveryImpl discoveryImpl = DiscoveryImpl.this;
                Discovery.CreateOrganizationParameters createOrganizationParameters = this.$parameters;
                this.label = 1;
                obj = discoveryImpl.createOrganization(createOrganizationParameters, this);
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
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$createOrganizationCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$createOrganizationCompletable$1", f = "DiscoveryImpl.kt", l = {109}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Discovery.CreateOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Discovery.CreateOrganizationParameters createOrganizationParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createOrganizationParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OrganizationCreateResponseData>> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            DiscoveryImpl discoveryImpl = DiscoveryImpl.this;
            Discovery.CreateOrganizationParameters createOrganizationParameters = this.$parameters;
            this.label = 1;
            Object objCreateOrganization = discoveryImpl.createOrganization(createOrganizationParameters, this);
            zh3 zh3Var = zh3.a;
            return objCreateOrganization == zh3Var ? zh3Var : objCreateOrganization;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$exchangeIntermediateSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$exchangeIntermediateSession$2", f = "DiscoveryImpl.kt", l = {45}, m = "invokeSuspend")
    public static final class C00372 extends utb implements bb5 {
        final /* synthetic */ Discovery.SessionExchangeParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00372(Discovery.SessionExchangeParameters sessionExchangeParameters, jf3<? super C00372> jf3Var) {
            super(2, jf3Var);
            this.$parameters = sessionExchangeParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new C00372(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<IntermediateSessionExchangeResponseData>> jf3Var) {
            return ((C00372) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Discovery discovery = DiscoveryImpl.this.api;
                String intermediateSessionToken = DiscoveryImpl.this.sessionStorage.getIntermediateSessionToken();
                String organizationId = this.$parameters.getOrganizationId();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                obj = discovery.exchangeSession(intermediateSessionToken, organizationId, sessionDurationMinutes, this);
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
            DiscoveryImpl discoveryImpl = DiscoveryImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, discoveryImpl.dispatchers, discoveryImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$exchangeIntermediateSession$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$exchangeIntermediateSession$3", f = "DiscoveryImpl.kt", l = {59}, m = "invokeSuspend")
    public static final class C00383 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Discovery.SessionExchangeParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00383(Discovery.SessionExchangeParameters sessionExchangeParameters, Function1 function1, jf3<? super C00383> jf3Var) {
            super(2, jf3Var);
            this.$parameters = sessionExchangeParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new C00383(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00383) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                DiscoveryImpl discoveryImpl = DiscoveryImpl.this;
                Discovery.SessionExchangeParameters sessionExchangeParameters = this.$parameters;
                this.label = 1;
                obj = discoveryImpl.exchangeIntermediateSession(sessionExchangeParameters, this);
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
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$exchangeIntermediateSessionCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$exchangeIntermediateSessionCompletable$1", f = "DiscoveryImpl.kt", l = {69}, m = "invokeSuspend")
    public static final class C00391 extends utb implements bb5 {
        final /* synthetic */ Discovery.SessionExchangeParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00391(Discovery.SessionExchangeParameters sessionExchangeParameters, jf3<? super C00391> jf3Var) {
            super(2, jf3Var);
            this.$parameters = sessionExchangeParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new C00391(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<IntermediateSessionExchangeResponseData>> jf3Var) {
            return ((C00391) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            DiscoveryImpl discoveryImpl = DiscoveryImpl.this;
            Discovery.SessionExchangeParameters sessionExchangeParameters = this.$parameters;
            this.label = 1;
            Object objExchangeIntermediateSession = discoveryImpl.exchangeIntermediateSession(sessionExchangeParameters, this);
            zh3 zh3Var = zh3.a;
            return objExchangeIntermediateSession == zh3Var ? zh3Var : objExchangeIntermediateSession;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$listOrganizations$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$listOrganizations$2", f = "DiscoveryImpl.kt", l = {hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class C00402 extends utb implements bb5 {
        int label;

        public C00402(jf3<? super C00402> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new C00402(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<DiscoveredOrganizationsResponseData>> jf3Var) {
            return ((C00402) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            StytchB2BApi.Discovery discovery = DiscoveryImpl.this.api;
            String intermediateSessionToken = DiscoveryImpl.this.sessionStorage.getIntermediateSessionToken();
            this.label = 1;
            Object objDiscoverOrganizations = discovery.discoverOrganizations(intermediateSessionToken, this);
            zh3 zh3Var = zh3.a;
            return objDiscoverOrganizations == zh3Var ? zh3Var : objDiscoverOrganizations;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$listOrganizations$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$listOrganizations$3", f = "DiscoveryImpl.kt", l = {30}, m = "invokeSuspend")
    public static final class C00413 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ DiscoveryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00413(Function1 function1, DiscoveryImpl discoveryImpl, jf3<? super C00413> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = discoveryImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00413(this.$callback, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00413) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                DiscoveryImpl discoveryImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object objListOrganizations = discoveryImpl.listOrganizations(this);
                zh3 zh3Var = zh3.a;
                if (objListOrganizations == zh3Var) {
                    return zh3Var;
                }
                obj = objListOrganizations;
                function1 = function2;
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = (Function1) this.L$0;
                mwc.g(obj);
            }
            function1.invoke(obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.discovery.DiscoveryImpl$listOrganizationsCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.discovery.DiscoveryImpl$listOrganizationsCompletable$1", f = "DiscoveryImpl.kt", l = {37}, m = "invokeSuspend")
    public static final class C00421 extends utb implements bb5 {
        int label;

        public C00421(jf3<? super C00421> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DiscoveryImpl.this.new C00421(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<DiscoveredOrganizationsResponseData>> jf3Var) {
            return ((C00421) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            DiscoveryImpl discoveryImpl = DiscoveryImpl.this;
            this.label = 1;
            Object objListOrganizations = discoveryImpl.listOrganizations(this);
            zh3 zh3Var = zh3.a;
            return objListOrganizations == zh3Var ? zh3Var : objListOrganizations;
        }
    }

    public DiscoveryImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.Discovery discovery) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        discovery.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = discovery;
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public void createOrganization(Discovery.CreateOrganizationParameters createOrganizationParameters, Function1 function1) {
        createOrganizationParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(createOrganizationParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public CompletableFuture<StytchResult<OrganizationCreateResponseData>> createOrganizationCompletable(Discovery.CreateOrganizationParameters createOrganizationParameters) {
        createOrganizationParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(createOrganizationParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public void exchangeIntermediateSession(Discovery.SessionExchangeParameters sessionExchangeParameters, Function1 function1) {
        sessionExchangeParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00383(sessionExchangeParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public CompletableFuture<StytchResult<IntermediateSessionExchangeResponseData>> exchangeIntermediateSessionCompletable(Discovery.SessionExchangeParameters sessionExchangeParameters) {
        sessionExchangeParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00391(sessionExchangeParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public void listOrganizations(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00413(function1, this, null), 2);
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public CompletableFuture<StytchResult<DiscoveredOrganizationsResponseData>> listOrganizationsCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C00421(null), 3));
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public Object listOrganizations(jf3<? super StytchResult<DiscoveredOrganizationsResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00402(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public Object createOrganization(Discovery.CreateOrganizationParameters createOrganizationParameters, jf3<? super StytchResult<OrganizationCreateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(createOrganizationParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.discovery.Discovery
    public Object exchangeIntermediateSession(Discovery.SessionExchangeParameters sessionExchangeParameters, jf3<? super StytchResult<IntermediateSessionExchangeResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00372(sessionExchangeParameters, null), jf3Var);
    }
}
