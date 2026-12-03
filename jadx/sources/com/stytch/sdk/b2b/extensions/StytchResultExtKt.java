package com.stytch.sdk.b2b.extensions;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BSessionData;
import com.stytch.sdk.b2b.network.models.IB2BAuthData;
import com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA;
import com.stytch.sdk.b2b.network.models.SessionsAuthenticateResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.CommonAuthenticationData;
import com.stytch.sdk.common.sessions.SessionAutoUpdater;
import defpackage.b9a;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.oh3;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchResultExtKt {

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.extensions.StytchResultExtKt$launchSessionUpdater$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.extensions.StytchResultExtKt$launchSessionUpdater$1", f = "StytchResultExt.kt", l = {68}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements Function1 {
        final /* synthetic */ StytchDispatchers $dispatchers;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.b2b.extensions.StytchResultExtKt$launchSessionUpdater$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.b2b.extensions.StytchResultExtKt$launchSessionUpdater$1$1", f = "StytchResultExt.kt", l = {69}, m = "invokeSuspend")
        public static final class C00001 extends utb implements bb5 {
            int label;

            public C00001(jf3<? super C00001> jf3Var) {
                super(2, jf3Var);
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
                return new C00001(jf3Var);
            }

            @Override // defpackage.bb5
            public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionsAuthenticateResponseData>> jf3Var) {
                return ((C00001) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
                StytchB2BApi.Sessions sessions = StytchB2BApi.Sessions.INSTANCE;
                StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
                Integer num = stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEnableAutomaticSessionExtension() ? new Integer(stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration()) : null;
                this.label = 1;
                Object objAuthenticate = sessions.authenticate(num, this);
                zh3 zh3Var = zh3.a;
                return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StytchDispatchers stytchDispatchers, jf3<? super AnonymousClass1> jf3Var) {
            super(1, jf3Var);
            this.$dispatchers = stytchDispatchers;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(jf3<?> jf3Var) {
            return new AnonymousClass1(this.$dispatchers, jf3Var);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(jf3<? super StytchResult<? extends CommonAuthenticationData>> jf3Var) {
            return ((AnonymousClass1) create(jf3Var)).invokeSuspend(iic.a);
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
            oh3 io2 = this.$dispatchers.getIo();
            C00001 c00001 = new C00001(null);
            this.label = 1;
            Object objG = wye.g(io2, c00001, this);
            zh3 zh3Var = zh3.a;
            return objG == zh3Var ? zh3Var : objG;
        }
    }

    public static final <T extends CommonAuthenticationData> void launchSessionUpdater(StytchResult<? extends T> stytchResult, StytchDispatchers stytchDispatchers, final B2BSessionStorage b2BSessionStorage) {
        stytchResult.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        if (stytchResult instanceof StytchResult.Success) {
            StytchResult.Success success = (StytchResult.Success) stytchResult;
            if (success.getValue() instanceof IB2BAuthData) {
                saveSession((IB2BAuthData) success.getValue(), b2BSessionStorage);
            } else if (success.getValue() instanceof IB2BAuthDataWithMFA) {
                saveSession((IB2BAuthDataWithMFA) success.getValue(), b2BSessionStorage);
            }
            SessionAutoUpdater sessionAutoUpdater = SessionAutoUpdater.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(stytchDispatchers, null);
            b9a b9aVar = new b9a(b2BSessionStorage, 23);
            final int i = 0;
            ma5 ma5Var = new ma5() { // from class: eqb
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i2 = i;
                    B2BSessionStorage b2BSessionStorage2 = b2BSessionStorage;
                    switch (i2) {
                        case 0:
                            return StytchResultExtKt.launchSessionUpdater$lambda$3(b2BSessionStorage2);
                        default:
                            return StytchResultExtKt.launchSessionUpdater$lambda$4(b2BSessionStorage2);
                    }
                }
            };
            final int i2 = 1;
            sessionAutoUpdater.startSessionUpdateJob(stytchDispatchers, anonymousClass1, b9aVar, ma5Var, new ma5() { // from class: eqb
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i3 = i2;
                    B2BSessionStorage b2BSessionStorage2 = b2BSessionStorage;
                    switch (i3) {
                        case 0:
                            return StytchResultExtKt.launchSessionUpdater$lambda$3(b2BSessionStorage2);
                        default:
                            return StytchResultExtKt.launchSessionUpdater$lambda$4(b2BSessionStorage2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic launchSessionUpdater$lambda$2(B2BSessionStorage b2BSessionStorage, CommonAuthenticationData commonAuthenticationData) {
        commonAuthenticationData.getClass();
        if (commonAuthenticationData instanceof IB2BAuthData) {
            saveSession((IB2BAuthData) commonAuthenticationData, b2BSessionStorage);
        } else if (commonAuthenticationData instanceof IB2BAuthDataWithMFA) {
            saveSession((IB2BAuthDataWithMFA) commonAuthenticationData, b2BSessionStorage);
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic launchSessionUpdater$lambda$3(B2BSessionStorage b2BSessionStorage) {
        b2BSessionStorage.revoke();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String launchSessionUpdater$lambda$4(B2BSessionStorage b2BSessionStorage) {
        B2BSessionData memberSession = b2BSessionStorage.getMemberSession();
        if (memberSession != null) {
            return memberSession.getMemberSessionId();
        }
        return null;
    }

    private static final <T extends IB2BAuthDataWithMFA> void saveSession(T t, B2BSessionStorage b2BSessionStorage) {
        try {
            b2BSessionStorage.updateSession(t.getMemberSession() != null ? t.getSessionToken() : null, t.getMemberSession() != null ? t.getSessionJwt() : null, t.getMemberSession(), t.getIntermediateSessionToken());
            b2BSessionStorage.setMember$sdk_release(t.getMember());
        } catch (Exception unused) {
        }
    }

    private static final <T extends IB2BAuthData> void saveSession(T t, B2BSessionStorage b2BSessionStorage) {
        try {
            b2BSessionStorage.updateSession(t.getSessionToken(), t.getSessionJwt(), t.getMemberSession(), null);
            b2BSessionStorage.setMember$sdk_release(t.getMember());
        } catch (Exception unused) {
        }
    }
}
