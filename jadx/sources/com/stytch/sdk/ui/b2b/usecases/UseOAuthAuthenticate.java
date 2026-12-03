package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.OAuthAuthenticateResponseData;
import com.stytch.sdk.b2b.oauth.OAuth;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.data.SetDeeplinkTokenPair;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import defpackage.bb5;
import defpackage.ev9;
import defpackage.fv3;
import defpackage.gv9;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.q84;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseOAuthAuthenticate {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final xh3 scope;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseOAuthAuthenticate$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseOAuthAuthenticate$invoke$1", f = "UseOAuthAuthenticate.kt", l = {hc7.ROOM_MOVED_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $token;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseOAuthAuthenticate$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseOAuthAuthenticate$invoke$1$1", f = "UseOAuthAuthenticate.kt", l = {hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER}, m = "invokeSuspend")
        public static final class C00151 extends utb implements Function1 {
            final /* synthetic */ String $token;
            int label;
            final /* synthetic */ UseOAuthAuthenticate this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00151(String str, UseOAuthAuthenticate useOAuthAuthenticate, jf3<? super C00151> jf3Var) {
                super(1, jf3Var);
                this.$token = str;
                this.this$0 = useOAuthAuthenticate;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00151(this.$token, this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<OAuthAuthenticateResponseData>> jf3Var) {
                return ((C00151) create(jf3Var)).invokeSuspend(iic.a);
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
                OAuth oauth = StytchB2BClient.getOauth();
                OAuth.AuthenticateParameters authenticateParameters = new OAuth.AuthenticateParameters(this.$token, null, this.this$0.productConfig.getSessionOptions().getSessionDurationMinutes(), 2, null);
                this.label = 1;
                Object objAuthenticate = oauth.authenticate(authenticateParameters, (jf3<? super StytchResult<OAuthAuthenticateResponseData>>) this);
                zh3 zh3Var = zh3.a;
                return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$token = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UseOAuthAuthenticate.this.new AnonymousClass1(this.$token, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                bb5 bb5Var = UseOAuthAuthenticate.this.request;
                C00151 c00151 = new C00151(this.$token, UseOAuthAuthenticate.this, null);
                this.label = 1;
                obj = bb5Var.invoke(c00151, this);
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
            Object obj2 = ((gv9) obj).a;
            UseOAuthAuthenticate useOAuthAuthenticate = UseOAuthAuthenticate.this;
            if (!(obj2 instanceof ev9)) {
                useOAuthAuthenticate.dispatch.invoke(new SetDeeplinkTokenPair(null));
            }
            UseOAuthAuthenticate useOAuthAuthenticate2 = UseOAuthAuthenticate.this;
            if (gv9.a(obj2) != null) {
                useOAuthAuthenticate2.dispatch.invoke(new SetDeeplinkTokenPair(null));
                useOAuthAuthenticate2.dispatch.invoke(new SetB2BError(B2BErrorType.Default));
            }
            return iic.a;
        }
    }

    public UseOAuthAuthenticate(xh3 xh3Var, StytchB2BProductConfig stytchB2BProductConfig, Function1 function1, bb5 bb5Var) {
        xh3Var.getClass();
        stytchB2BProductConfig.getClass();
        function1.getClass();
        bb5Var.getClass();
        this.scope = xh3Var;
        this.productConfig = stytchB2BProductConfig;
        this.dispatch = function1;
        this.request = bb5Var;
    }

    public final void invoke(String str) {
        str.getClass();
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(str, null), 2);
    }
}
