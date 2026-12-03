package com.stytch.sdk.b2b.passwords;

import com.stytch.sdk.b2b.B2BAuthMethod;
import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BPasswordDiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BPasswordDiscoveryResetByEmailResponseData;
import com.stytch.sdk.b2b.network.models.EmailResetResponseData;
import com.stytch.sdk.b2b.network.models.PasswordResetByExistingPasswordResponseData;
import com.stytch.sdk.b2b.network.models.PasswordsAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.SessionResetResponseData;
import com.stytch.sdk.b2b.network.models.StrengthCheckResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchFailedToCreateCodeChallengeError;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.ksb;
import defpackage.mwc;
import defpackage.oh3;
import defpackage.oo9;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordsImpl implements Passwords {
    public static final int $stable = 8;
    private final StytchB2BApi.Passwords api;
    private final Passwords.Discovery discovery;
    private final StytchB2BApi.Passwords.Discovery discoveryApi;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final PKCEPairManager pkcePairManager;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$authenticate$2", f = "PasswordsImpl.kt", l = {41}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Passwords.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Passwords.AuthParameters authParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Passwords passwords = PasswordsImpl.this.api;
                String organizationId = this.$parameters.getOrganizationId();
                String emailAddress = this.$parameters.getEmailAddress();
                String password = this.$parameters.getPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                String intermediateSessionToken = PasswordsImpl.this.sessionStorage.getIntermediateSessionToken();
                Locale locale = this.$parameters.getLocale();
                this.label = 1;
                anonymousClass2 = this;
                obj = passwords.authenticate(organizationId, emailAddress, password, locale, sessionDurationMinutes, intermediateSessionToken, anonymousClass2);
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
                anonymousClass2 = this;
            }
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            passwordsImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(B2BAuthMethod.PASSWORDS);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$authenticate$3", f = "PasswordsImpl.kt", l = {59}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Passwords.AuthParameters authParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.AuthParameters authParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.authenticate(authParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$authenticateCompletable$1", f = "PasswordsImpl.kt", l = {69}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Passwords.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Passwords.AuthParameters authParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsAuthenticateResponseData>> jf3Var) {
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.AuthParameters authParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = passwordsImpl.authenticate(authParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmail$2", f = "PasswordsImpl.kt", l = {121}, m = "invokeSuspend")
    public static final class C00622 extends utb implements bb5 {
        final /* synthetic */ String $codeVerifier;
        final /* synthetic */ Passwords.ResetByEmailParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00622(Passwords.ResetByEmailParameters resetByEmailParameters, String str, jf3<? super C00622> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailParameters;
            this.$codeVerifier = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00622(this.$parameters, this.$codeVerifier, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<EmailResetResponseData>> jf3Var) {
            return ((C00622) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            C00622 c00622;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Passwords passwords = PasswordsImpl.this.api;
                String token = this.$parameters.getToken();
                String password = this.$parameters.getPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                String str = this.$codeVerifier;
                String intermediateSessionToken = PasswordsImpl.this.sessionStorage.getIntermediateSessionToken();
                Locale locale = this.$parameters.getLocale();
                this.label = 1;
                c00622 = this;
                obj = passwords.resetByEmail(token, password, sessionDurationMinutes, str, intermediateSessionToken, locale, c00622);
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
                c00622 = this;
            }
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            passwordsImpl.pkcePairManager.clearPKCECodePair();
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmail$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmail$3", f = "PasswordsImpl.kt", l = {140}, m = "invokeSuspend")
    public static final class C00633 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetByEmailParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00633(Passwords.ResetByEmailParameters resetByEmailParameters, Function1 function1, jf3<? super C00633> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00633(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00633) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.ResetByEmailParameters resetByEmailParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.resetByEmail(resetByEmailParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailCompletable$1", f = "PasswordsImpl.kt", l = {150}, m = "invokeSuspend")
    public static final class C00641 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByEmailParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00641(Passwords.ResetByEmailParameters resetByEmailParameters, jf3<? super C00641> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00641(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<EmailResetResponseData>> jf3Var) {
            return ((C00641) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetByEmailParameters resetByEmailParameters = this.$parameters;
            this.label = 1;
            Object objResetByEmail = passwordsImpl.resetByEmail(resetByEmailParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetByEmail == zh3Var ? zh3Var : objResetByEmail;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl", f = "PasswordsImpl.kt", l = {74}, m = "resetByEmailStart")
    public static final class C00651 extends kf3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00651(jf3<? super C00651> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasswordsImpl.this.resetByEmailStart((Passwords.ResetByEmailStartParameters) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailStart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailStart$2", f = "PasswordsImpl.kt", l = {83}, m = "invokeSuspend")
    public static final class C00662 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByEmailStartParameters $parameters;
        final /* synthetic */ oo9 $result;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00662(oo9 oo9Var, Passwords.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super C00662> jf3Var) {
            super(2, jf3Var);
            this.$result = oo9Var;
            this.$parameters = resetByEmailStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00662(this.$result, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00662) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            oo9 oo9Var;
            Object objResetByEmailStart;
            int i = this.label;
            iic iicVar = iic.a;
            if (i == 0) {
                mwc.g(obj);
                try {
                    String codeChallenge = PasswordsImpl.this.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
                    oo9Var = this.$result;
                    StytchB2BApi.Passwords passwords = PasswordsImpl.this.api;
                    String organizationId = this.$parameters.getOrganizationId();
                    String emailAddress = this.$parameters.getEmailAddress();
                    String loginRedirectUrl = this.$parameters.getLoginRedirectUrl();
                    String resetPasswordRedirectUrl = this.$parameters.getResetPasswordRedirectUrl();
                    Integer resetPasswordExpirationMinutes = this.$parameters.getResetPasswordExpirationMinutes();
                    String resetPasswordTemplateId = this.$parameters.getResetPasswordTemplateId();
                    Locale locale = this.$parameters.getLocale();
                    String verifyEmailTemplateId = this.$parameters.getVerifyEmailTemplateId();
                    this.L$0 = oo9Var;
                    this.label = 1;
                    objResetByEmailStart = passwords.resetByEmailStart(organizationId, emailAddress, loginRedirectUrl, resetPasswordRedirectUrl, resetPasswordExpirationMinutes, resetPasswordTemplateId, codeChallenge, locale, verifyEmailTemplateId, this);
                    zh3 zh3Var = zh3.a;
                    if (objResetByEmailStart == zh3Var) {
                        return zh3Var;
                    }
                } catch (Exception e) {
                    this.$result.a = new StytchResult.Error(new StytchFailedToCreateCodeChallengeError(e));
                    return iicVar;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9 oo9Var2 = (oo9) this.L$0;
                mwc.g(obj);
                oo9Var = oo9Var2;
                objResetByEmailStart = obj;
            }
            oo9Var.a = objResetByEmailStart;
            return iicVar;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailStart$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailStart$3", f = "PasswordsImpl.kt", l = {103}, m = "invokeSuspend")
    public static final class C00673 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetByEmailStartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00673(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1, jf3<? super C00673> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailStartParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00673(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00673) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.ResetByEmailStartParameters resetByEmailStartParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.resetByEmailStart(resetByEmailStartParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailStartCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByEmailStartCompletable$1", f = "PasswordsImpl.kt", l = {113}, m = "invokeSuspend")
    public static final class C00681 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByEmailStartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00681(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super C00681> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00681(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
            return ((C00681) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetByEmailStartParameters resetByEmailStartParameters = this.$parameters;
            this.label = 1;
            Object objResetByEmailStart = passwordsImpl.resetByEmailStart(resetByEmailStartParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetByEmailStart == zh3Var ? zh3Var : objResetByEmailStart;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByExisting$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByExisting$2", f = "PasswordsImpl.kt", l = {158}, m = "invokeSuspend")
    public static final class C00692 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByExistingPasswordParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00692(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super C00692> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByExistingPasswordParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00692(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordResetByExistingPasswordResponseData>> jf3Var) {
            return ((C00692) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            C00692 c00692;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Passwords passwords = PasswordsImpl.this.api;
                String organizationId = this.$parameters.getOrganizationId();
                String emailAddress = this.$parameters.getEmailAddress();
                String existingPassword = this.$parameters.getExistingPassword();
                String newPassword = this.$parameters.getNewPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                Locale locale = this.$parameters.getLocale();
                this.label = 1;
                c00692 = this;
                obj = passwords.resetByExisting(organizationId, emailAddress, existingPassword, newPassword, sessionDurationMinutes, locale, c00692);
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
                c00692 = this;
            }
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByExisting$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByExisting$3", f = "PasswordsImpl.kt", l = {175}, m = "invokeSuspend")
    public static final class C00703 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetByExistingPasswordParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00703(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, Function1 function1, jf3<? super C00703> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByExistingPasswordParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00703(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00703) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.resetByExisting(resetByExistingPasswordParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByExistingCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetByExistingCompletable$1", f = "PasswordsImpl.kt", l = {185}, m = "invokeSuspend")
    public static final class C00711 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByExistingPasswordParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00711(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super C00711> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByExistingPasswordParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00711(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordResetByExistingPasswordResponseData>> jf3Var) {
            return ((C00711) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters = this.$parameters;
            this.label = 1;
            Object objResetByExisting = passwordsImpl.resetByExisting(resetByExistingPasswordParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetByExisting == zh3Var ? zh3Var : objResetByExisting;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetBySession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetBySession$2", f = "PasswordsImpl.kt", l = {191}, m = "invokeSuspend")
    public static final class C00722 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetBySessionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00722(Passwords.ResetBySessionParameters resetBySessionParameters, jf3<? super C00722> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetBySessionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00722(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionResetResponseData>> jf3Var) {
            return ((C00722) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Passwords passwords = PasswordsImpl.this.api;
                String organizationId = this.$parameters.getOrganizationId();
                String password = this.$parameters.getPassword();
                Locale locale = this.$parameters.getLocale();
                this.label = 1;
                obj = passwords.resetBySession(organizationId, password, locale, this);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetBySession$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetBySession$3", f = "PasswordsImpl.kt", l = {205}, m = "invokeSuspend")
    public static final class C00733 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetBySessionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00733(Passwords.ResetBySessionParameters resetBySessionParameters, Function1 function1, jf3<? super C00733> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetBySessionParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00733(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00733) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.ResetBySessionParameters resetBySessionParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.resetBySession(resetBySessionParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$resetBySessionCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$resetBySessionCompletable$1", f = "PasswordsImpl.kt", l = {215}, m = "invokeSuspend")
    public static final class C00741 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetBySessionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00741(Passwords.ResetBySessionParameters resetBySessionParameters, jf3<? super C00741> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetBySessionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00741(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionResetResponseData>> jf3Var) {
            return ((C00741) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetBySessionParameters resetBySessionParameters = this.$parameters;
            this.label = 1;
            Object objResetBySession = passwordsImpl.resetBySession(resetBySessionParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetBySession == zh3Var ? zh3Var : objResetBySession;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$strengthCheck$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$strengthCheck$2", f = "PasswordsImpl.kt", l = {220}, m = "invokeSuspend")
    public static final class C00752 extends utb implements bb5 {
        final /* synthetic */ Passwords.StrengthCheckParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00752(Passwords.StrengthCheckParameters strengthCheckParameters, jf3<? super C00752> jf3Var) {
            super(2, jf3Var);
            this.$parameters = strengthCheckParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00752(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<StrengthCheckResponseData>> jf3Var) {
            return ((C00752) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.Passwords passwords = PasswordsImpl.this.api;
            String email = this.$parameters.getEmail();
            String password = this.$parameters.getPassword();
            this.label = 1;
            Object objStrengthCheck = passwords.strengthCheck(email, password, this);
            zh3 zh3Var = zh3.a;
            return objStrengthCheck == zh3Var ? zh3Var : objStrengthCheck;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$strengthCheck$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$strengthCheck$3", f = "PasswordsImpl.kt", l = {231}, m = "invokeSuspend")
    public static final class C00763 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.StrengthCheckParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00763(Passwords.StrengthCheckParameters strengthCheckParameters, Function1 function1, jf3<? super C00763> jf3Var) {
            super(2, jf3Var);
            this.$parameters = strengthCheckParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00763(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00763) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.StrengthCheckParameters strengthCheckParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.strengthCheck(strengthCheckParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.passwords.PasswordsImpl$strengthCheckCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$strengthCheckCompletable$1", f = "PasswordsImpl.kt", l = {241}, m = "invokeSuspend")
    public static final class C00771 extends utb implements bb5 {
        final /* synthetic */ Passwords.StrengthCheckParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00771(Passwords.StrengthCheckParameters strengthCheckParameters, jf3<? super C00771> jf3Var) {
            super(2, jf3Var);
            this.$parameters = strengthCheckParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C00771(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<StrengthCheckResponseData>> jf3Var) {
            return ((C00771) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.StrengthCheckParameters strengthCheckParameters = this.$parameters;
            this.label = 1;
            Object objStrengthCheck = passwordsImpl.strengthCheck(strengthCheckParameters, this);
            zh3 zh3Var = zh3.a;
            return objStrengthCheck == zh3Var ? zh3Var : objStrengthCheck;
        }
    }

    public PasswordsImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.Passwords passwords, StytchB2BApi.Passwords.Discovery discovery, PKCEPairManager pKCEPairManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        passwords.getClass();
        discovery.getClass();
        pKCEPairManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = passwords;
        this.discoveryApi = discovery;
        this.pkcePairManager = pKCEPairManager;
        this.discovery = new DiscoveryImpl();
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public void authenticate(Passwords.AuthParameters authParameters, Function1 function1) {
        authParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(authParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public CompletableFuture<StytchResult<PasswordsAuthenticateResponseData>> authenticateCompletable(Passwords.AuthParameters authParameters) {
        authParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public Passwords.Discovery getDiscovery() {
        return this.discovery;
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public Object resetByEmail(Passwords.ResetByEmailParameters resetByEmailParameters, jf3<? super StytchResult<EmailResetResponseData>> jf3Var) {
        String codeVerifier;
        PKCECodePair pKCECodePair = this.pkcePairManager.getPKCECodePair();
        return (pKCECodePair == null || (codeVerifier = pKCECodePair.getCodeVerifier()) == null) ? new StytchResult.Error(new StytchMissingPKCEError(null)) : wye.g(this.dispatchers.getIo(), new C00622(resetByEmailParameters, codeVerifier, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public CompletableFuture<StytchResult<EmailResetResponseData>> resetByEmailCompletable(Passwords.ResetByEmailParameters resetByEmailParameters) {
        resetByEmailParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00641(resetByEmailParameters, null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public Object resetByEmailStart(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super StytchResult<BasicData>> jf3Var) {
        C00651 c00651;
        oo9 oo9Var;
        if (jf3Var instanceof C00651) {
            c00651 = (C00651) jf3Var;
            int i = c00651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00651.label = i - Integer.MIN_VALUE;
            } else {
                c00651 = new C00651(jf3Var);
            }
        } else {
            c00651 = new C00651(jf3Var);
        }
        Object obj = c00651.result;
        int i2 = c00651.label;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(obj);
            oh3 io2 = this.dispatchers.getIo();
            C00662 c00662 = new C00662(oo9VarL, resetByEmailStartParameters, null);
            c00651.L$0 = oo9VarL;
            c00651.label = 1;
            Object objG = wye.g(io2, c00662, c00651);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
            oo9Var = oo9VarL;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9Var = (oo9) c00651.L$0;
            mwc.g(obj);
        }
        return oo9Var.a;
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public CompletableFuture<StytchResult<BasicData>> resetByEmailStartCompletable(Passwords.ResetByEmailStartParameters resetByEmailStartParameters) {
        resetByEmailStartParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00681(resetByEmailStartParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public void resetByExisting(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, Function1 function1) {
        resetByExistingPasswordParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00703(resetByExistingPasswordParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public CompletableFuture<StytchResult<PasswordResetByExistingPasswordResponseData>> resetByExistingCompletable(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters) {
        resetByExistingPasswordParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00711(resetByExistingPasswordParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public void resetBySession(Passwords.ResetBySessionParameters resetBySessionParameters, Function1 function1) {
        resetBySessionParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00733(resetBySessionParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public CompletableFuture<StytchResult<SessionResetResponseData>> resetBySessionCompletable(Passwords.ResetBySessionParameters resetBySessionParameters) {
        resetBySessionParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00741(resetBySessionParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public void strengthCheck(Passwords.StrengthCheckParameters strengthCheckParameters, Function1 function1) {
        strengthCheckParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00763(strengthCheckParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public CompletableFuture<StytchResult<StrengthCheckResponseData>> strengthCheckCompletable(Passwords.StrengthCheckParameters strengthCheckParameters) {
        strengthCheckParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00771(strengthCheckParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public Object authenticate(Passwords.AuthParameters authParameters, jf3<? super StytchResult<PasswordsAuthenticateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public Object resetByExisting(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super StytchResult<PasswordResetByExistingPasswordResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00692(resetByExistingPasswordParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public Object resetBySession(Passwords.ResetBySessionParameters resetBySessionParameters, jf3<? super StytchResult<SessionResetResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00722(resetBySessionParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public Object strengthCheck(Passwords.StrengthCheckParameters strengthCheckParameters, jf3<? super StytchResult<StrengthCheckResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00752(strengthCheckParameters, null), jf3Var);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class DiscoveryImpl implements Passwords.Discovery {
        public DiscoveryImpl() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public Object authenticate(Passwords.Discovery.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<B2BPasswordDiscoveryAuthenticateResponseData>> jf3Var) {
            PasswordsImpl$DiscoveryImpl$authenticate$1 passwordsImpl$DiscoveryImpl$authenticate$1;
            if (jf3Var instanceof PasswordsImpl$DiscoveryImpl$authenticate$1) {
                passwordsImpl$DiscoveryImpl$authenticate$1 = (PasswordsImpl$DiscoveryImpl$authenticate$1) jf3Var;
                int i = passwordsImpl$DiscoveryImpl$authenticate$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    passwordsImpl$DiscoveryImpl$authenticate$1.label = i - Integer.MIN_VALUE;
                } else {
                    passwordsImpl$DiscoveryImpl$authenticate$1 = new PasswordsImpl$DiscoveryImpl$authenticate$1(this, jf3Var);
                }
            } else {
                passwordsImpl$DiscoveryImpl$authenticate$1 = new PasswordsImpl$DiscoveryImpl$authenticate$1(this, jf3Var);
            }
            Object objG = passwordsImpl$DiscoveryImpl$authenticate$1.result;
            int i2 = passwordsImpl$DiscoveryImpl$authenticate$1.label;
            if (i2 == 0) {
                mwc.g(objG);
                oh3 io2 = PasswordsImpl.this.dispatchers.getIo();
                PasswordsImpl$DiscoveryImpl$authenticate$2 passwordsImpl$DiscoveryImpl$authenticate$2 = new PasswordsImpl$DiscoveryImpl$authenticate$2(PasswordsImpl.this, authenticateParameters, null);
                passwordsImpl$DiscoveryImpl$authenticate$1.L$0 = this;
                passwordsImpl$DiscoveryImpl$authenticate$1.label = 1;
                objG = wye.g(io2, passwordsImpl$DiscoveryImpl$authenticate$2, passwordsImpl$DiscoveryImpl$authenticate$1);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = (DiscoveryImpl) passwordsImpl$DiscoveryImpl$authenticate$1.L$0;
                mwc.g(objG);
            }
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            StytchResult stytchResult = (StytchResult) objG;
            if (stytchResult instanceof StytchResult.Success) {
                passwordsImpl.sessionStorage.setIntermediateSessionToken$sdk_release(((B2BPasswordDiscoveryAuthenticateResponseData) ((StytchResult.Success) stytchResult).getValue()).getIntermediateSessionToken());
            }
            return objG;
        }

        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public CompletableFuture<StytchResult<B2BPasswordDiscoveryAuthenticateResponseData>> authenticateCompletable(Passwords.Discovery.AuthenticateParameters authenticateParameters) {
            authenticateParameters.getClass();
            return x09.a(wye.a(PasswordsImpl.this.externalScope, null, null, new PasswordsImpl$DiscoveryImpl$authenticateCompletable$1(this, authenticateParameters, null), 3));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public Object resetByEmail(Passwords.Discovery.ResetByEmailParameters resetByEmailParameters, jf3<? super StytchResult<B2BPasswordDiscoveryResetByEmailResponseData>> jf3Var) {
            PasswordsImpl$DiscoveryImpl$resetByEmail$1 passwordsImpl$DiscoveryImpl$resetByEmail$1;
            if (jf3Var instanceof PasswordsImpl$DiscoveryImpl$resetByEmail$1) {
                passwordsImpl$DiscoveryImpl$resetByEmail$1 = (PasswordsImpl$DiscoveryImpl$resetByEmail$1) jf3Var;
                int i = passwordsImpl$DiscoveryImpl$resetByEmail$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    passwordsImpl$DiscoveryImpl$resetByEmail$1.label = i - Integer.MIN_VALUE;
                } else {
                    passwordsImpl$DiscoveryImpl$resetByEmail$1 = new PasswordsImpl$DiscoveryImpl$resetByEmail$1(this, jf3Var);
                }
            } else {
                passwordsImpl$DiscoveryImpl$resetByEmail$1 = new PasswordsImpl$DiscoveryImpl$resetByEmail$1(this, jf3Var);
            }
            Object objG = passwordsImpl$DiscoveryImpl$resetByEmail$1.result;
            int i2 = passwordsImpl$DiscoveryImpl$resetByEmail$1.label;
            if (i2 == 0) {
                mwc.g(objG);
                oh3 io2 = PasswordsImpl.this.dispatchers.getIo();
                PasswordsImpl$DiscoveryImpl$resetByEmail$2 passwordsImpl$DiscoveryImpl$resetByEmail$2 = new PasswordsImpl$DiscoveryImpl$resetByEmail$2(PasswordsImpl.this, resetByEmailParameters, null);
                passwordsImpl$DiscoveryImpl$resetByEmail$1.L$0 = this;
                passwordsImpl$DiscoveryImpl$resetByEmail$1.label = 1;
                objG = wye.g(io2, passwordsImpl$DiscoveryImpl$resetByEmail$2, passwordsImpl$DiscoveryImpl$resetByEmail$1);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = (DiscoveryImpl) passwordsImpl$DiscoveryImpl$resetByEmail$1.L$0;
                mwc.g(objG);
            }
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            StytchResult stytchResult = (StytchResult) objG;
            passwordsImpl.pkcePairManager.clearPKCECodePair();
            if (stytchResult instanceof StytchResult.Success) {
                passwordsImpl.sessionStorage.setIntermediateSessionToken$sdk_release(((B2BPasswordDiscoveryResetByEmailResponseData) ((StytchResult.Success) stytchResult).getValue()).getIntermediateSessionToken());
            }
            return objG;
        }

        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public CompletableFuture<StytchResult<B2BPasswordDiscoveryResetByEmailResponseData>> resetByEmailCompletable(Passwords.Discovery.ResetByEmailParameters resetByEmailParameters) {
            resetByEmailParameters.getClass();
            return x09.a(wye.a(PasswordsImpl.this.externalScope, null, null, new PasswordsImpl$DiscoveryImpl$resetByEmailCompletable$1(this, resetByEmailParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public void resetByEmailStart(Passwords.Discovery.ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1) {
            resetByEmailStartParameters.getClass();
            function1.getClass();
            wye.e(PasswordsImpl.this.externalScope, PasswordsImpl.this.dispatchers.getUi(), null, new PasswordsImpl$DiscoveryImpl$resetByEmailStart$3(function1, this, resetByEmailStartParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public CompletableFuture<StytchResult<BasicData>> resetByEmailStartCompletable(Passwords.Discovery.ResetByEmailStartParameters resetByEmailStartParameters) {
            resetByEmailStartParameters.getClass();
            return x09.a(wye.a(PasswordsImpl.this.externalScope, null, null, new PasswordsImpl$DiscoveryImpl$resetByEmailStartCompletable$1(this, resetByEmailStartParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public Object resetByEmailStart(Passwords.Discovery.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super StytchResult<BasicData>> jf3Var) {
            return wye.g(PasswordsImpl.this.dispatchers.getIo(), new PasswordsImpl$DiscoveryImpl$resetByEmailStart$2(PasswordsImpl.this, resetByEmailStartParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public void authenticate(Passwords.Discovery.AuthenticateParameters authenticateParameters, Function1 function1) {
            authenticateParameters.getClass();
            function1.getClass();
            wye.e(PasswordsImpl.this.externalScope, PasswordsImpl.this.dispatchers.getUi(), null, new PasswordsImpl$DiscoveryImpl$authenticate$4(function1, this, authenticateParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.passwords.Passwords.Discovery
        public void resetByEmail(Passwords.Discovery.ResetByEmailParameters resetByEmailParameters, Function1 function1) {
            resetByEmailParameters.getClass();
            function1.getClass();
            wye.e(PasswordsImpl.this.externalScope, PasswordsImpl.this.dispatchers.getUi(), null, new PasswordsImpl$DiscoveryImpl$resetByEmail$4(function1, this, resetByEmailParameters, null), 2);
        }
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public void resetByEmail(Passwords.ResetByEmailParameters resetByEmailParameters, Function1 function1) {
        resetByEmailParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00633(resetByEmailParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.passwords.Passwords
    public void resetByEmailStart(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1) {
        resetByEmailStartParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00673(resetByEmailStartParameters, function1, null), 2);
    }
}
