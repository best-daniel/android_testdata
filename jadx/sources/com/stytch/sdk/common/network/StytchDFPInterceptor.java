package com.stytch.sdk.common.network;

import com.stytch.sdk.common.dfp.CaptchaProvider;
import com.stytch.sdk.common.dfp.DFPConfiguration;
import com.stytch.sdk.common.dfp.DFPProvider;
import com.stytch.sdk.common.extensions.RequestExtKt;
import com.stytch.sdk.common.extensions.ResponseExtKt;
import com.stytch.sdk.common.network.models.DFPProtectedAuthMode;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jq7;
import defpackage.kq3;
import defpackage.lr8;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.x21;
import defpackage.xh3;
import defpackage.xye;
import defpackage.ym4;
import defpackage.zh3;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchDFPInterceptor implements DFPInterceptor {
    public static final int $stable = 8;
    private DFPConfiguration dfpConfiguration;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DFPProtectedAuthMode.values().length];
            try {
                iArr[DFPProtectedAuthMode.DECISIONING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DFPProtectedAuthMode.OBSERVATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.network.StytchDFPInterceptor$handleDFPDecisioningMode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.network.StytchDFPInterceptor$handleDFPDecisioningMode$1", f = "StytchDFPInterceptor.kt", l = {71}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return StytchDFPInterceptor.this.new AnonymousClass1(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super String> jf3Var) {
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
            DFPProvider dfpProvider = StytchDFPInterceptor.this.getDfpConfiguration$sdk_release().getDfpProvider();
            this.label = 1;
            Object telemetryId = dfpProvider.getTelemetryId(this);
            zh3 zh3Var = zh3.a;
            return telemetryId == zh3Var ? zh3Var : telemetryId;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.network.StytchDFPInterceptor$handleDFPDecisioningMode$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.network.StytchDFPInterceptor$handleDFPDecisioningMode$2", f = "StytchDFPInterceptor.kt", l = {72}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        int label;

        public AnonymousClass2(jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return StytchDFPInterceptor.this.new AnonymousClass2(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super String> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            CaptchaProvider captchaProvider = StytchDFPInterceptor.this.getDfpConfiguration$sdk_release().getCaptchaProvider();
            this.label = 1;
            Object objExecuteRecaptcha = captchaProvider.executeRecaptcha(this);
            zh3 zh3Var = zh3.a;
            return objExecuteRecaptcha == zh3Var ? zh3Var : objExecuteRecaptcha;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.network.StytchDFPInterceptor$handleDFPObservationMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.network.StytchDFPInterceptor$handleDFPObservationMode$1", f = "StytchDFPInterceptor.kt", l = {90}, m = "invokeSuspend")
    public static final class C01401 extends utb implements bb5 {
        int label;

        public C01401(jf3<? super C01401> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return StytchDFPInterceptor.this.new C01401(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super String> jf3Var) {
            return ((C01401) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            CaptchaProvider captchaProvider = StytchDFPInterceptor.this.getDfpConfiguration$sdk_release().getCaptchaProvider();
            this.label = 1;
            Object objExecuteRecaptcha = captchaProvider.executeRecaptcha(this);
            zh3 zh3Var = zh3.a;
            return objExecuteRecaptcha == zh3Var ? zh3Var : objExecuteRecaptcha;
        }
    }

    public StytchDFPInterceptor(DFPConfiguration dFPConfiguration) {
        dFPConfiguration.getClass();
        this.dfpConfiguration = dFPConfiguration;
    }

    public final DFPConfiguration getDfpConfiguration$sdk_release() {
        return this.dfpConfiguration;
    }

    @Override // com.stytch.sdk.common.network.DFPInterceptor
    public Response handleDFPDecisioningMode(Interceptor.Chain chain) {
        chain.getClass();
        Request requestA = chain.a();
        StytchDFPInterceptor$handleDFPDecisioningMode$response$1 stytchDFPInterceptor$handleDFPDecisioningMode$response$1 = new StytchDFPInterceptor$handleDFPDecisioningMode$response$1(this, null);
        ym4 ym4Var = ym4.a;
        Map mapSingletonMap = Collections.singletonMap(StytchDFPInterceptorKt.DFP_TELEMETRY_ID_KEY, xye.g(ym4Var, stytchDFPInterceptor$handleDFPDecisioningMode$response$1));
        mapSingletonMap.getClass();
        Response responseB = chain.b(RequestExtKt.toNewRequestWithParams(requestA, mapSingletonMap));
        if (!ResponseExtKt.requiresCaptcha(responseB)) {
            return responseB;
        }
        responseB.close();
        return chain.b(RequestExtKt.toNewRequestWithParams(requestA, jq7.g(new lr8(StytchDFPInterceptorKt.DFP_TELEMETRY_ID_KEY, xye.g(ym4Var, new AnonymousClass1(null))), new lr8(StytchDFPInterceptorKt.CAPTCHA_TOKEN_KEY, xye.g(ym4Var, new AnonymousClass2(null))))));
    }

    @Override // com.stytch.sdk.common.network.DFPInterceptor
    public Response handleDFPObservationMode(Interceptor.Chain chain) {
        chain.getClass();
        Request requestA = chain.a();
        StytchDFPInterceptor$handleDFPObservationMode$newParams$1 stytchDFPInterceptor$handleDFPObservationMode$newParams$1 = new StytchDFPInterceptor$handleDFPObservationMode$newParams$1(this, null);
        ym4 ym4Var = ym4.a;
        LinkedHashMap linkedHashMapI = jq7.i(new lr8(StytchDFPInterceptorKt.DFP_TELEMETRY_ID_KEY, xye.g(ym4Var, stytchDFPInterceptor$handleDFPObservationMode$newParams$1)));
        if (this.dfpConfiguration.getCaptchaProvider().getCaptchaIsConfigured()) {
            linkedHashMapI.put(StytchDFPInterceptorKt.CAPTCHA_TOKEN_KEY, xye.g(ym4Var, new C01401(null)));
        }
        return chain.b(RequestExtKt.toNewRequestWithParams(requestA, linkedHashMapI));
    }

    @Override // com.stytch.sdk.common.network.DFPInterceptor
    public Response handleDisabledDFPStatus(Interceptor.Chain chain) throws JSONException {
        chain.getClass();
        Request requestA = chain.a();
        if (this.dfpConfiguration.getCaptchaProvider().getCaptchaIsConfigured()) {
            Map mapSingletonMap = Collections.singletonMap(StytchDFPInterceptorKt.CAPTCHA_TOKEN_KEY, xye.g(ym4.a, new StytchDFPInterceptor$handleDisabledDFPStatus$newRequest$1(this, null)));
            mapSingletonMap.getClass();
            requestA = RequestExtKt.toNewRequestWithParams(requestA, mapSingletonMap);
        }
        return chain.b(requestA);
    }

    @Override // com.stytch.sdk.common.network.DFPInterceptor, okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request requestA = chain.a();
        if (!RequestExtKt.isDFPPAEnabled(requestA)) {
            return chain.b(requestA);
        }
        if (!this.dfpConfiguration.getDfpProtectedAuthEnabled()) {
            return handleDisabledDFPStatus(chain);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.dfpConfiguration.getDfpProtectedAuthMode().ordinal()];
        if (i == 1) {
            return handleDFPDecisioningMode(chain);
        }
        if (i == 2) {
            return handleDFPObservationMode(chain);
        }
        x21.d();
        return null;
    }

    public final void setDfpConfiguration$sdk_release(DFPConfiguration dFPConfiguration) {
        dFPConfiguration.getClass();
        this.dfpConfiguration = dFPConfiguration;
    }
}
