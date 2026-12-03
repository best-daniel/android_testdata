package com.stytch.sdk.consumer.extensions;

import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.CommonAuthenticationData;
import com.stytch.sdk.common.sessions.SessionAutoUpdater;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.AuthData;
import com.stytch.sdk.consumer.network.models.IAuthData;
import com.stytch.sdk.consumer.network.models.SessionData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.b9a;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.oe9;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.extensions.StytchResultExtKt$launchSessionUpdater$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.extensions.StytchResultExtKt$launchSessionUpdater$1", f = "StytchResultExt.kt", l = {42}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements Function1 {
        final /* synthetic */ StytchDispatchers $dispatchers;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.consumer.extensions.StytchResultExtKt$launchSessionUpdater$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.consumer.extensions.StytchResultExtKt$launchSessionUpdater$1$1", f = "StytchResultExt.kt", l = {43}, m = "invokeSuspend")
        public static final class C00041 extends utb implements bb5 {
            int label;

            public C00041(jf3<? super C00041> jf3Var) {
                super(2, jf3Var);
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
                return new C00041(jf3Var);
            }

            @Override // defpackage.bb5
            public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<AuthData>> jf3Var) {
                return ((C00041) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
                StytchApi.Sessions sessions = StytchApi.Sessions.INSTANCE;
                StytchClient stytchClient = StytchClient.INSTANCE;
                Integer num = stytchClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEnableAutomaticSessionExtension() ? new Integer(oe9.g(stytchClient)) : null;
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
            C00041 c00041 = new C00041(null);
            this.label = 1;
            Object objG = wye.g(io2, c00041, this);
            zh3 zh3Var = zh3.a;
            return objG == zh3Var ? zh3Var : objG;
        }
    }

    public static final <T extends IAuthData> void launchSessionUpdater(StytchResult<? extends T> stytchResult, StytchDispatchers stytchDispatchers, final ConsumerSessionStorage consumerSessionStorage) {
        stytchResult.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        if (stytchResult instanceof StytchResult.Success) {
            saveSession((IAuthData) ((StytchResult.Success) stytchResult).getValue(), consumerSessionStorage);
            SessionAutoUpdater sessionAutoUpdater = SessionAutoUpdater.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(stytchDispatchers, null);
            b9a b9aVar = new b9a(consumerSessionStorage, 22);
            final int i = 0;
            ma5 ma5Var = new ma5() { // from class: dqb
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i2 = i;
                    ConsumerSessionStorage consumerSessionStorage2 = consumerSessionStorage;
                    switch (i2) {
                        case 0:
                            return StytchResultExtKt.launchSessionUpdater$lambda$2(consumerSessionStorage2);
                        default:
                            return StytchResultExtKt.launchSessionUpdater$lambda$3(consumerSessionStorage2);
                    }
                }
            };
            final int i2 = 1;
            sessionAutoUpdater.startSessionUpdateJob(stytchDispatchers, anonymousClass1, b9aVar, ma5Var, new ma5() { // from class: dqb
                @Override // defpackage.ma5
                public final Object invoke() {
                    int i3 = i2;
                    ConsumerSessionStorage consumerSessionStorage2 = consumerSessionStorage;
                    switch (i3) {
                        case 0:
                            return StytchResultExtKt.launchSessionUpdater$lambda$2(consumerSessionStorage2);
                        default:
                            return StytchResultExtKt.launchSessionUpdater$lambda$3(consumerSessionStorage2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic launchSessionUpdater$lambda$1(ConsumerSessionStorage consumerSessionStorage, CommonAuthenticationData commonAuthenticationData) {
        commonAuthenticationData.getClass();
        if (commonAuthenticationData instanceof IAuthData) {
            saveSession((IAuthData) commonAuthenticationData, consumerSessionStorage);
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic launchSessionUpdater$lambda$2(ConsumerSessionStorage consumerSessionStorage) {
        consumerSessionStorage.revoke();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String launchSessionUpdater$lambda$3(ConsumerSessionStorage consumerSessionStorage) {
        SessionData session = consumerSessionStorage.getSession();
        if (session != null) {
            return session.getSessionId();
        }
        return null;
    }

    private static final <T extends IAuthData> void saveSession(T t, ConsumerSessionStorage consumerSessionStorage) {
        try {
            consumerSessionStorage.updateSession(t.getSessionToken(), t.getSessionJwt(), t.getSession());
            consumerSessionStorage.setUser$sdk_release(t.getUser());
        } catch (Exception unused) {
        }
    }
}
