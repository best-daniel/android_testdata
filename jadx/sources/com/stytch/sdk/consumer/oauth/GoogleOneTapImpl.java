package com.stytch.sdk.consumer.oauth;

import android.app.Activity;
import android.os.CancellationSignal;
import androidx.credentials.exceptions.ClearCredentialProviderConfigurationException;
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchLog;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchInternalError;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.INativeOAuthData;
import com.stytch.sdk.consumer.network.models.NativeOAuthData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.bb5;
import defpackage.g81;
import defpackage.i43;
import defpackage.iic;
import defpackage.jf3;
import defpackage.ji1;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.kxe;
import defpackage.mwc;
import defpackage.nh5;
import defpackage.oh3;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.ti3;
import defpackage.us2;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import defpackage.yi3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class GoogleOneTapImpl implements OAuth.GoogleOneTap {
    public static final int $stable = 8;
    private final StytchApi.OAuth api;
    private final GoogleCredentialManagerProvider credentialManagerProvider;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    public String nonce;
    private final PKCEPairManager pkcePairManager;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$signOut$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$signOut$1", f = "GoogleOneTapImpl.kt", l = {142}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$activity = activity;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass1(this.$activity, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            iic iicVar = iic.a;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            Activity activity = this.$activity;
            activity.getClass();
            us2 us2Var = new us2();
            this.label = 1;
            ji1 ji1Var = new ji1(1, kxe.j(this));
            ji1Var.u();
            CancellationSignal cancellationSignal = new CancellationSignal();
            ji1Var.w(new i43(cancellationSignal, 1));
            ti3 ti3Var = new ti3(ji1Var, 0);
            g81 g81Var = new g81(0);
            yi3 yi3VarE = nh5.e(new nh5(activity, 1));
            if (yi3VarE == null) {
                ti3Var.a(new ClearCredentialProviderConfigurationException("clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added", "androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION"));
            } else {
                yi3VarE.onClearCredential(us2Var, cancellationSignal, g81Var, ti3Var);
            }
            Object objS = ji1Var.s();
            zh3 zh3Var = zh3.a;
            if (objS != zh3Var) {
                objS = iicVar;
            }
            return objS == zh3Var ? zh3Var : iicVar;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.GoogleOneTapImpl", f = "GoogleOneTapImpl.kt", l = {87}, m = "start")
    public static final class C01511 extends kf3 {
        int label;
        /* synthetic */ Object result;

        public C01511(jf3<? super C01511> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleOneTapImpl.this.start((OAuth.GoogleOneTap.StartParameters) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$start$2", f = "GoogleOneTapImpl.kt", l = {90, 103}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ OAuth.GoogleOneTap.StartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OAuth.GoogleOneTap.StartParameters startParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = startParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return GoogleOneTapImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<NativeOAuthData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x00aa, code lost:
        
            if (r12 == r3) goto L19;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                int r0 = r11.label
                r1 = 2
                r2 = 1
                zh3 r3 = defpackage.zh3.a
                if (r0 == 0) goto L1e
                if (r0 == r2) goto L19
                if (r0 != r1) goto L12
                defpackage.mwc.g(r12)
                r9 = r11
                goto Lad
            L12:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r11)
                r11 = 0
                return r11
            L19:
                defpackage.mwc.g(r12)
                r9 = r11
                goto L61
            L1e:
                defpackage.mwc.g(r12)
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r12 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                com.stytch.sdk.common.pkcePairManager.PKCEPairManager r0 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getPkcePairManager$p(r12)
                com.stytch.sdk.common.PKCECodePair r0 = r0.generateAndReturnPKCECodePair()
                java.lang.String r0 = r0.getCodeChallenge()
                r12.setNonce$sdk_release(r0)
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r12 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                com.stytch.sdk.consumer.oauth.GoogleCredentialManagerProvider r4 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getCredentialManagerProvider$p(r12)
                com.stytch.sdk.consumer.oauth.OAuth$GoogleOneTap$StartParameters r12 = r11.$parameters
                android.app.Activity r5 = r12.getContext()
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r12 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                com.stytch.sdk.common.StytchDispatchers r6 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getDispatchers$p(r12)
                com.stytch.sdk.consumer.oauth.OAuth$GoogleOneTap$StartParameters r12 = r11.$parameters
                java.lang.String r7 = r12.getClientId()
                com.stytch.sdk.consumer.oauth.OAuth$GoogleOneTap$StartParameters r12 = r11.$parameters
                boolean r8 = r12.getAutoSelectEnabled()
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r12 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                java.lang.String r9 = r12.getNonce$sdk_release()
                r11.label = r2
                r10 = r11
                java.lang.Object r12 = r4.getSignInWithGoogleCredential(r5, r6, r7, r8, r9, r10)
                r9 = r10
                if (r12 != r3) goto L61
                goto Lac
            L61:
                ae5 r12 = (defpackage.ae5) r12
                a5 r11 = r12.a
                java.lang.Object r12 = r11.a
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String r0 = "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL"
                boolean r0 = r12.equals(r0)
                if (r0 != 0) goto L7c
                com.stytch.sdk.common.StytchResult$Error r11 = new com.stytch.sdk.common.StytchResult$Error
                com.stytch.sdk.common.errors.UnexpectedCredentialType r0 = new com.stytch.sdk.common.errors.UnexpectedCredentialType
                r0.<init>(r12)
                r11.<init>(r0)
                return r11
            L7c:
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r12 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                com.stytch.sdk.consumer.oauth.GoogleCredentialManagerProvider r12 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getCredentialManagerProvider$p(r12)
                java.lang.Object r11 = r11.b
                android.os.Bundle r11 = (android.os.Bundle) r11
                dh5 r11 = r12.createTokenCredential(r11)
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r12 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                com.stytch.sdk.consumer.network.StytchApi$OAuth r4 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getApi$p(r12)
                java.lang.String r5 = r11.c
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r11 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                java.lang.String r6 = r11.getNonce$sdk_release()
                com.stytch.sdk.consumer.oauth.OAuth$GoogleOneTap$StartParameters r11 = r9.$parameters
                int r7 = r11.getSessionDurationMinutes()
                com.stytch.sdk.consumer.oauth.OAuth$GoogleOneTap$StartParameters r11 = r9.$parameters
                java.lang.String r8 = r11.getOauthAttachToken()
                r9.label = r1
                java.lang.Object r12 = r4.authenticateWithGoogleIdToken(r5, r6, r7, r8, r9)
                if (r12 != r3) goto Lad
            Lac:
                return r3
            Lad:
                com.stytch.sdk.consumer.oauth.GoogleOneTapImpl r11 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.this
                r0 = r12
                com.stytch.sdk.common.StytchResult r0 = (com.stytch.sdk.common.StytchResult) r0
                com.stytch.sdk.consumer.sessions.ConsumerSessionStorage r1 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getSessionStorage$p(r11)
                com.stytch.sdk.consumer.ConsumerAuthMethod r2 = com.stytch.sdk.consumer.ConsumerAuthMethod.GOOGLE_ONE_TAP
                r1.setLastAuthMethodUsed$sdk_release(r2)
                com.stytch.sdk.common.StytchDispatchers r1 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getDispatchers$p(r11)
                com.stytch.sdk.consumer.sessions.ConsumerSessionStorage r11 = com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.access$getSessionStorage$p(r11)
                com.stytch.sdk.consumer.extensions.StytchResultExtKt.launchSessionUpdater(r0, r1, r11)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.oauth.GoogleOneTapImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$start$3", f = "GoogleOneTapImpl.kt", l = {126}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ OAuth.GoogleOneTap.StartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OAuth.GoogleOneTap.StartParameters startParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = startParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return GoogleOneTapImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                GoogleOneTapImpl googleOneTapImpl = GoogleOneTapImpl.this;
                OAuth.GoogleOneTap.StartParameters startParameters = this.$parameters;
                this.label = 1;
                obj = googleOneTapImpl.start(startParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$startCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.GoogleOneTapImpl$startCompletable$1", f = "GoogleOneTapImpl.kt", l = {136}, m = "invokeSuspend")
    public static final class C01521 extends utb implements bb5 {
        final /* synthetic */ OAuth.GoogleOneTap.StartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01521(OAuth.GoogleOneTap.StartParameters startParameters, jf3<? super C01521> jf3Var) {
            super(2, jf3Var);
            this.$parameters = startParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return GoogleOneTapImpl.this.new C01521(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<? extends INativeOAuthData>> jf3Var) {
            return ((C01521) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            GoogleOneTapImpl googleOneTapImpl = GoogleOneTapImpl.this;
            OAuth.GoogleOneTap.StartParameters startParameters = this.$parameters;
            this.label = 1;
            Object objStart = googleOneTapImpl.start(startParameters, this);
            zh3 zh3Var = zh3.a;
            return objStart == zh3Var ? zh3Var : objStart;
        }
    }

    public GoogleOneTapImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.OAuth oAuth, GoogleCredentialManagerProvider googleCredentialManagerProvider, PKCEPairManager pKCEPairManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        oAuth.getClass();
        googleCredentialManagerProvider.getClass();
        pKCEPairManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = oAuth;
        this.credentialManagerProvider = googleCredentialManagerProvider;
        this.pkcePairManager = pKCEPairManager;
    }

    public final String getNonce$sdk_release() {
        String str = this.nonce;
        if (str != null) {
            return str;
        }
        rg6.l("nonce");
        throw null;
    }

    public final void setNonce$sdk_release(String str) {
        str.getClass();
        this.nonce = str;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.GoogleOneTap
    public void signOut(Activity activity) {
        activity.getClass();
        wye.e(this.externalScope, this.dispatchers.getIo(), null, new AnonymousClass1(activity, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.oauth.OAuth.GoogleOneTap
    public Object start(OAuth.GoogleOneTap.StartParameters startParameters, jf3<? super StytchResult<? extends INativeOAuthData>> jf3Var) {
        C01511 c01511;
        if (jf3Var instanceof C01511) {
            c01511 = (C01511) jf3Var;
            int i = c01511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01511.label = i - Integer.MIN_VALUE;
            } else {
                c01511 = new C01511(jf3Var);
            }
        } else {
            c01511 = new C01511(jf3Var);
        }
        Object objG = c01511.result;
        int i2 = c01511.label;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                oh3 io2 = this.dispatchers.getIo();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(startParameters, null);
                c01511.label = 1;
                objG = wye.g(io2, anonymousClass2, c01511);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objG);
            }
            return (StytchResult) objG;
        } catch (GoogleIdTokenParsingException e) {
            StytchLog.INSTANCE.e("Received an invalid google id token response: " + e);
            return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
        } catch (Exception e2) {
            return new StytchResult.Error(new StytchInternalError(e2, null, 2, null));
        }
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.GoogleOneTap
    public CompletableFuture<StytchResult<INativeOAuthData>> startCompletable(OAuth.GoogleOneTap.StartParameters startParameters) {
        startParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01521(startParameters, null), 3));
    }

    public static /* synthetic */ void getNonce$sdk_release$annotations() {
    }

    public /* synthetic */ GoogleOneTapImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.OAuth oAuth, GoogleCredentialManagerProvider googleCredentialManagerProvider, PKCEPairManager pKCEPairManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xh3Var, stytchDispatchers, consumerSessionStorage, oAuth, (i & 16) != 0 ? new GoogleCredentialManagerProviderImpl() : googleCredentialManagerProvider, pKCEPairManager);
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.GoogleOneTap
    public void start(OAuth.GoogleOneTap.StartParameters startParameters, Function1 function1) {
        startParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(startParameters, function1, null), 2);
    }
}
