package com.stytch.sdk.consumer.biometrics;

import android.os.Build;
import android.security.keystore.UserNotAuthenticatedException;
import androidx.fragment.app.g;
import com.stytch.sdk.common.EncryptionManager;
import com.stytch.sdk.common.StorageHelper;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.StytchResultKt;
import com.stytch.sdk.common.errors.BiometricsAlreadyEnrolledError;
import com.stytch.sdk.common.errors.StytchError;
import com.stytch.sdk.common.errors.StytchInternalError;
import com.stytch.sdk.common.errors.StytchKeystoreUnavailableError;
import com.stytch.sdk.common.extensions.ByteArrayExtKt;
import com.stytch.sdk.common.extensions.StringExtKt;
import com.stytch.sdk.common.network.models.BiometricsStartResponse;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.BiometricsAuthData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.lr8;
import defpackage.mwc;
import defpackage.oh3;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.x21;
import defpackage.xh3;
import defpackage.zh3;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BiometricsImpl implements Biometrics {
    public static final int $stable = 8;
    private final StytchApi.Biometrics api;
    private final BiometricsProvider biometricsProvider;
    private final bb5 deleteBiometricRegistration;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final ConsumerSessionStorage sessionStorage;
    private final StorageHelper storageHelper;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$areBiometricsAvailable$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$areBiometricsAvailable$3", f = "BiometricsImpl.kt", l = {91}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        int label;

        public AnonymousClass3(jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new AnonymousClass3(jf3Var);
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
                BiometricsImpl biometricsImpl = BiometricsImpl.this;
                this.label = 1;
                Object objRemoveRegistration = biometricsImpl.removeRegistration(this);
                zh3 zh3Var = zh3.a;
                if (objRemoveRegistration == zh3Var) {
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$authenticate$2", f = "BiometricsImpl.kt", l = {242, 254, 261}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Biometrics.AuthenticateParameters $parameters;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Biometrics.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00e1, code lost:
        
            if (r13 == r5) goto L33;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 289
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.biometrics.BiometricsImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$authenticate$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$authenticate$3", f = "BiometricsImpl.kt", l = {281}, m = "invokeSuspend")
    public static final class C01413 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Biometrics.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01413(Biometrics.AuthenticateParameters authenticateParameters, Function1 function1, jf3<? super C01413> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new C01413(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01413) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                BiometricsImpl biometricsImpl = BiometricsImpl.this;
                Biometrics.AuthenticateParameters authenticateParameters = this.$parameters;
                this.label = 1;
                obj = biometricsImpl.authenticate(authenticateParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$authenticateCompletable$1", f = "BiometricsImpl.kt", l = {291}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Biometrics.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Biometrics.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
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
            BiometricsImpl biometricsImpl = BiometricsImpl.this;
            Biometrics.AuthenticateParameters authenticateParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = biometricsImpl.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$register$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$register$2", f = "BiometricsImpl.kt", l = {169, 179, 186}, m = "invokeSuspend")
    public static final class C01422 extends utb implements bb5 {
        final /* synthetic */ Biometrics.RegisterParameters $parameters;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01422(Biometrics.RegisterParameters registerParameters, jf3<? super C01422> jf3Var) {
            super(2, jf3Var);
            this.$parameters = registerParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new C01422(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
            return ((C01422) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0102  */
        /* JADX WARN: Code duplicated, block: B:41:0x0112 A[Catch: Exception -> 0x0021, StytchError -> 0x0173, TryCatch #2 {StytchError -> 0x0173, Exception -> 0x0021, blocks: (B:8:0x001c, B:39:0x0107, B:41:0x0112, B:42:0x0149, B:15:0x0036, B:35:0x00d1, B:16:0x003b, B:31:0x0098, B:19:0x0042, B:21:0x004a, B:24:0x0053, B:25:0x0058, B:26:0x0059, B:28:0x0067, B:44:0x0160, B:45:0x0162), top: B:50:0x0008 }] */
        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) throws KeyStoreException {
            Cipher cipher;
            String str;
            String str2;
            BiometricsStartResponse biometricsStartResponse;
            Object objRegister;
            BiometricsStartResponse biometricsStartResponse2;
            String str3;
            Cipher cipher2;
            BiometricsImpl biometricsImpl;
            Biometrics.RegisterParameters registerParameters;
            StytchResult stytchResult;
            int i = this.label;
            zh3 zh3Var = zh3.a;
            try {
                if (i == 0) {
                    mwc.g(obj);
                    if (!BiometricsImpl.this.isUsingKeystore() && !this.$parameters.getAllowFallbackToCleartext()) {
                        throw new StytchKeystoreUnavailableError();
                    }
                    if (BiometricsImpl.this.isRegistrationAvailable(this.$parameters.getContext())) {
                        throw BiometricsAlreadyEnrolledError.INSTANCE;
                    }
                    BiometricsImpl.this.sessionStorage.ensureSessionIsValidOrThrow();
                    int allowedAuthenticators = BiometricsImpl.this.getAllowedAuthenticators(this.$parameters.getAllowDeviceCredentials());
                    oh3 ui = BiometricsImpl.this.dispatchers.getUi();
                    BiometricsImpl$register$2$cipher$1 biometricsImpl$register$2$cipher$1 = new BiometricsImpl$register$2$cipher$1(BiometricsImpl.this, this.$parameters, allowedAuthenticators, null);
                    this.label = 1;
                    obj = wye.g(ui, biometricsImpl$register$2$cipher$1, this);
                    if (obj == zh3Var) {
                    }
                    return zh3Var;
                }
                if (i == 1) {
                    mwc.g(obj);
                } else {
                    if (i == 2) {
                        str2 = (String) this.L$2;
                        str = (String) this.L$1;
                        cipher = (Cipher) this.L$0;
                        mwc.g(obj);
                        biometricsStartResponse = (BiometricsStartResponse) StytchResultKt.getValueOrThrow((StytchResult) obj);
                        String strSignEd25519Challenge = EncryptionManager.INSTANCE.signEd25519Challenge(biometricsStartResponse.getChallenge(), str);
                        StytchApi.Biometrics biometrics = BiometricsImpl.this.api;
                        String biometricRegistrationId = biometricsStartResponse.getBiometricRegistrationId();
                        int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                        this.L$0 = cipher;
                        this.L$1 = str2;
                        this.L$2 = biometricsStartResponse;
                        this.label = 3;
                        objRegister = biometrics.register(strSignEd25519Challenge, biometricRegistrationId, sessionDurationMinutes, this);
                        if (objRegister != zh3Var) {
                            String str4 = str2;
                            biometricsStartResponse2 = biometricsStartResponse;
                            obj = objRegister;
                            str3 = str4;
                            cipher2 = cipher;
                        }
                        return zh3Var;
                    }
                    if (i != 3) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    biometricsStartResponse2 = (BiometricsStartResponse) this.L$2;
                    str3 = (String) this.L$1;
                    cipher2 = (Cipher) this.L$0;
                    mwc.g(obj);
                }
                biometricsImpl = BiometricsImpl.this;
                registerParameters = this.$parameters;
                stytchResult = (StytchResult) obj;
                if (stytchResult instanceof StytchResult.Success) {
                    biometricsImpl.storageHelper.saveValue$sdk_release(BiometricsImplKt.LAST_USED_BIOMETRIC_REGISTRATION_ID, biometricsStartResponse2.getBiometricRegistrationId());
                    biometricsImpl.storageHelper.saveValue$sdk_release(BiometricsImplKt.PRIVATE_KEY_KEY, str3);
                    StorageHelper storageHelper = biometricsImpl.storageHelper;
                    byte[] iv = cipher2.getIV();
                    iv.getClass();
                    storageHelper.saveValue$sdk_release(BiometricsImplKt.CIPHER_IV_KEY, ByteArrayExtKt.toBase64EncodedString(iv));
                    biometricsImpl.storageHelper.saveBoolean$sdk_release(BiometricsImplKt.ALLOW_DEVICE_CREDENTIALS_KEY, registerParameters.getAllowDeviceCredentials());
                }
                biometricsImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.BIOMETRICS);
                StytchResultExtKt.launchSessionUpdater(stytchResult, biometricsImpl.dispatchers, biometricsImpl.sessionStorage);
                return (StytchResult) obj;
                Cipher cipher3 = (Cipher) obj;
                lr8 lr8VarGenerateEd25519KeyPair = EncryptionManager.INSTANCE.generateEd25519KeyPair();
                String str5 = (String) lr8VarGenerateEd25519KeyPair.a;
                String str6 = (String) lr8VarGenerateEd25519KeyPair.b;
                byte[] bArrDoFinal = cipher3.doFinal(StringExtKt.toBase64DecodedByteArray(str6));
                bArrDoFinal.getClass();
                String base64EncodedString = ByteArrayExtKt.toBase64EncodedString(bArrDoFinal);
                StytchApi.Biometrics biometrics2 = BiometricsImpl.this.api;
                this.L$0 = cipher3;
                this.L$1 = str6;
                this.L$2 = base64EncodedString;
                this.label = 2;
                Object objRegisterStart = biometrics2.registerStart(str5, this);
                if (objRegisterStart != zh3Var) {
                    cipher = cipher3;
                    obj = objRegisterStart;
                    str = str6;
                    str2 = base64EncodedString;
                    biometricsStartResponse = (BiometricsStartResponse) StytchResultKt.getValueOrThrow((StytchResult) obj);
                    String strSignEd25519Challenge2 = EncryptionManager.INSTANCE.signEd25519Challenge(biometricsStartResponse.getChallenge(), str);
                    StytchApi.Biometrics biometrics3 = BiometricsImpl.this.api;
                    String biometricRegistrationId2 = biometricsStartResponse.getBiometricRegistrationId();
                    int sessionDurationMinutes2 = this.$parameters.getSessionDurationMinutes();
                    this.L$0 = cipher;
                    this.L$1 = str2;
                    this.L$2 = biometricsStartResponse;
                    this.label = 3;
                    objRegister = biometrics3.register(strSignEd25519Challenge2, biometricRegistrationId2, sessionDurationMinutes2, this);
                    if (objRegister != zh3Var) {
                        String str7 = str2;
                        biometricsStartResponse2 = biometricsStartResponse;
                        obj = objRegister;
                        str3 = str7;
                        cipher2 = cipher;
                        biometricsImpl = BiometricsImpl.this;
                        registerParameters = this.$parameters;
                        stytchResult = (StytchResult) obj;
                        if (stytchResult instanceof StytchResult.Success) {
                            biometricsImpl.storageHelper.saveValue$sdk_release(BiometricsImplKt.LAST_USED_BIOMETRIC_REGISTRATION_ID, biometricsStartResponse2.getBiometricRegistrationId());
                            biometricsImpl.storageHelper.saveValue$sdk_release(BiometricsImplKt.PRIVATE_KEY_KEY, str3);
                            StorageHelper storageHelper2 = biometricsImpl.storageHelper;
                            byte[] iv2 = cipher2.getIV();
                            iv2.getClass();
                            storageHelper2.saveValue$sdk_release(BiometricsImplKt.CIPHER_IV_KEY, ByteArrayExtKt.toBase64EncodedString(iv2));
                            biometricsImpl.storageHelper.saveBoolean$sdk_release(BiometricsImplKt.ALLOW_DEVICE_CREDENTIALS_KEY, registerParameters.getAllowDeviceCredentials());
                        }
                        biometricsImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.BIOMETRICS);
                        StytchResultExtKt.launchSessionUpdater(stytchResult, biometricsImpl.dispatchers, biometricsImpl.sessionStorage);
                        return (StytchResult) obj;
                    }
                }
                return zh3Var;
            } catch (StytchError e) {
                return new StytchResult.Error(e);
            } catch (Exception e2) {
                BiometricsImpl.this.removeLocalRegistrationOnly();
                return new StytchResult.Error(new StytchInternalError(e2, null, 2, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$register$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$register$3", f = "BiometricsImpl.kt", l = {216}, m = "invokeSuspend")
    public static final class C01433 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Biometrics.RegisterParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01433(Biometrics.RegisterParameters registerParameters, Function1 function1, jf3<? super C01433> jf3Var) {
            super(2, jf3Var);
            this.$parameters = registerParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new C01433(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01433) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                BiometricsImpl biometricsImpl = BiometricsImpl.this;
                Biometrics.RegisterParameters registerParameters = this.$parameters;
                this.label = 1;
                obj = biometricsImpl.register(registerParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$registerCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$registerCompletable$1", f = "BiometricsImpl.kt", l = {226}, m = "invokeSuspend")
    public static final class C01441 extends utb implements bb5 {
        final /* synthetic */ Biometrics.RegisterParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01441(Biometrics.RegisterParameters registerParameters, jf3<? super C01441> jf3Var) {
            super(2, jf3Var);
            this.$parameters = registerParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new C01441(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
            return ((C01441) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            BiometricsImpl biometricsImpl = BiometricsImpl.this;
            Biometrics.RegisterParameters registerParameters = this.$parameters;
            this.label = 1;
            Object objRegister = biometricsImpl.register(registerParameters, this);
            zh3 zh3Var = zh3.a;
            return objRegister == zh3Var ? zh3Var : objRegister;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$removeRegistration$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$removeRegistration$2", f = "BiometricsImpl.kt", l = {130}, m = "invokeSuspend")
    public static final class C01452 extends utb implements bb5 {
        int label;

        public C01452(jf3<? super C01452> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new C01452(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super Boolean> jf3Var) {
            return ((C01452) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) throws KeyStoreException {
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                mwc.g(obj);
                String strLoadValue$sdk_release = BiometricsImpl.this.storageHelper.loadValue$sdk_release(BiometricsImplKt.LAST_USED_BIOMETRIC_REGISTRATION_ID);
                if (strLoadValue$sdk_release == null || strLoadValue$sdk_release.length() == 0) {
                    return Boolean.TRUE;
                }
                bb5 bb5Var = BiometricsImpl.this.deleteBiometricRegistration;
                this.label = 1;
                obj = bb5Var.invoke(strLoadValue$sdk_release, this);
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
            if (((StytchResult) obj) instanceof StytchResult.Success) {
                BiometricsImpl.this.removeLocalRegistrationOnly();
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$removeRegistration$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$removeRegistration$3", f = "BiometricsImpl.kt", l = {144}, m = "invokeSuspend")
    public static final class C01463 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01463(Function1 function1, jf3<? super C01463> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new C01463(this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01463) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                BiometricsImpl biometricsImpl = BiometricsImpl.this;
                this.label = 1;
                obj = biometricsImpl.removeRegistration(this);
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
            this.$callback.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.biometrics.BiometricsImpl$removeRegistrationCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$removeRegistrationCompletable$1", f = "BiometricsImpl.kt", l = {152}, m = "invokeSuspend")
    public static final class C01471 extends utb implements bb5 {
        int label;

        public C01471(jf3<? super C01471> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricsImpl.this.new C01471(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super Boolean> jf3Var) {
            return ((C01471) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            BiometricsImpl biometricsImpl = BiometricsImpl.this;
            this.label = 1;
            Object objRemoveRegistration = biometricsImpl.removeRegistration(this);
            zh3 zh3Var = zh3.a;
            return objRemoveRegistration == zh3Var ? zh3Var : objRemoveRegistration;
        }
    }

    public BiometricsImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StorageHelper storageHelper, StytchApi.Biometrics biometrics, BiometricsProvider biometricsProvider, bb5 bb5Var) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        storageHelper.getClass();
        biometrics.getClass();
        biometricsProvider.getClass();
        bb5Var.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.storageHelper = storageHelper;
        this.api = biometrics;
        this.biometricsProvider = biometricsProvider;
        this.deleteBiometricRegistration = bb5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getAllowedAuthenticators(boolean z) {
        return (!z || Build.VERSION.SDK_INT <= 29) ? 15 : 32783;
    }

    private final boolean registrationExists() {
        List<String> keys_required_for_registration = BiometricsImplKt.getKEYS_REQUIRED_FOR_REGISTRATION();
        if (keys_required_for_registration != null && keys_required_for_registration.isEmpty()) {
            return true;
        }
        Iterator<T> it = keys_required_for_registration.iterator();
        while (it.hasNext()) {
            if (!this.storageHelper.preferenceExists$sdk_release((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeLocalRegistrationOnly() throws KeyStoreException {
        this.storageHelper.deleteAllBiometricsKeys$sdk_release();
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public BiometricAvailability areBiometricsAvailable(g gVar, boolean z) {
        boolean z2;
        gVar.getClass();
        int allowedAuthenticators = getAllowedAuthenticators(z);
        try {
            this.biometricsProvider.ensureSecretKeyIsAvailable(allowedAuthenticators);
            z2 = false;
        } catch (UserNotAuthenticatedException unused) {
            return BiometricAvailability.UserAuthenticationRequired.INSTANCE;
        } catch (IllegalStateException | InvalidAlgorithmParameterException unused2) {
            z2 = true;
        } catch (InvalidKeyException unused3) {
            wye.e(this.externalScope, this.dispatchers.getIo(), null, new AnonymousClass3(null), 2);
            return BiometricAvailability.RegistrationRevoked.INSTANCE;
        }
        int iAreBiometricsAvailable = this.biometricsProvider.areBiometricsAvailable(gVar, allowedAuthenticators);
        if (iAreBiometricsAvailable != 0) {
            return BiometricAvailability.Unavailable.Companion.fromReason(iAreBiometricsAvailable);
        }
        if (z2) {
            return new BiometricAvailability.Unavailable(BiometricAvailability.Unavailable.Reason.BIOMETRIC_ERROR_NONE_ENROLLED);
        }
        boolean zRegistrationExists = registrationExists();
        if (zRegistrationExists) {
            return BiometricAvailability.AvailableRegistered.INSTANCE;
        }
        if (!zRegistrationExists) {
            return BiometricAvailability.AvailableNoRegistrations.INSTANCE;
        }
        x21.d();
        return null;
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public void authenticate(Biometrics.AuthenticateParameters authenticateParameters, Function1 function1) {
        authenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01413(authenticateParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public CompletableFuture<StytchResult<BiometricsAuthData>> authenticateCompletable(Biometrics.AuthenticateParameters authenticateParameters) {
        authenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public boolean isRegistrationAvailable(g gVar) {
        gVar.getClass();
        return registrationExists() && !rg6.d(Biometrics.DefaultImpls.areBiometricsAvailable$default(this, gVar, false, 2, null), BiometricAvailability.RegistrationRevoked.INSTANCE);
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public boolean isUsingKeystore() {
        return this.storageHelper.checkIfKeysetIsUsingKeystore$sdk_release();
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public void register(Biometrics.RegisterParameters registerParameters, Function1 function1) {
        registerParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01433(registerParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public CompletableFuture<StytchResult<BiometricsAuthData>> registerCompletable(Biometrics.RegisterParameters registerParameters) {
        registerParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01441(registerParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public void removeRegistration(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01463(function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public CompletableFuture<Boolean> removeRegistrationCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C01471(null), 3));
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public Object removeRegistration(jf3<? super Boolean> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01452(null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public Object authenticate(Biometrics.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authenticateParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.biometrics.Biometrics
    public Object register(Biometrics.RegisterParameters registerParameters, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01422(registerParameters, null), jf3Var);
    }
}
