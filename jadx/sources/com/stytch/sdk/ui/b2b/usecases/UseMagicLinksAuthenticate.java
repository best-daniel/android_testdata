package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.magicLinks.B2BMagicLinks;
import com.stytch.sdk.b2b.network.models.B2BEMLAuthenticateData;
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
public final class UseMagicLinksAuthenticate {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final xh3 scope;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseMagicLinksAuthenticate$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseMagicLinksAuthenticate$invoke$1", f = "UseMagicLinksAuthenticate.kt", l = {hc7.ROOM_MOVED_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $token;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseMagicLinksAuthenticate$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseMagicLinksAuthenticate$invoke$1$1", f = "UseMagicLinksAuthenticate.kt", l = {hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER}, m = "invokeSuspend")
        public static final class C00101 extends utb implements Function1 {
            final /* synthetic */ String $token;
            int label;
            final /* synthetic */ UseMagicLinksAuthenticate this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00101(String str, UseMagicLinksAuthenticate useMagicLinksAuthenticate, jf3<? super C00101> jf3Var) {
                super(1, jf3Var);
                this.$token = str;
                this.this$0 = useMagicLinksAuthenticate;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00101(this.$token, this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<B2BEMLAuthenticateData>> jf3Var) {
                return ((C00101) create(jf3Var)).invokeSuspend(iic.a);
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
                B2BMagicLinks magicLinks = StytchB2BClient.getMagicLinks();
                B2BMagicLinks.AuthParameters authParameters = new B2BMagicLinks.AuthParameters(this.$token, this.this$0.productConfig.getSessionOptions().getSessionDurationMinutes());
                this.label = 1;
                Object objAuthenticate = magicLinks.authenticate(authParameters, (jf3<? super StytchResult<B2BEMLAuthenticateData>>) this);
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
            return UseMagicLinksAuthenticate.this.new AnonymousClass1(this.$token, jf3Var);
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
                bb5 bb5Var = UseMagicLinksAuthenticate.this.request;
                C00101 c00101 = new C00101(this.$token, UseMagicLinksAuthenticate.this, null);
                this.label = 1;
                obj = bb5Var.invoke(c00101, this);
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
            UseMagicLinksAuthenticate useMagicLinksAuthenticate = UseMagicLinksAuthenticate.this;
            if (!(obj2 instanceof ev9)) {
                useMagicLinksAuthenticate.dispatch.invoke(new SetDeeplinkTokenPair(null));
            }
            UseMagicLinksAuthenticate useMagicLinksAuthenticate2 = UseMagicLinksAuthenticate.this;
            if (gv9.a(obj2) != null) {
                useMagicLinksAuthenticate2.dispatch.invoke(new SetDeeplinkTokenPair(null));
                useMagicLinksAuthenticate2.dispatch.invoke(new SetB2BError(B2BErrorType.EmailMagicLink));
            }
            return iic.a;
        }
    }

    public UseMagicLinksAuthenticate(xh3 xh3Var, StytchB2BProductConfig stytchB2BProductConfig, Function1 function1, bb5 bb5Var) {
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
