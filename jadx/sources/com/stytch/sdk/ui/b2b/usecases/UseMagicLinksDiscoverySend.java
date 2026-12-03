package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.magicLinks.B2BMagicLinks;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.navigation.Routes;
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
import defpackage.zkb;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseMagicLinksDiscoverySend {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final StytchB2BProductConfig productConfig;
    private final bb5 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoverySend$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoverySend$invoke$1", f = "UseMagicLinksDiscoverySend.kt", l = {hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoverySend$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoverySend$invoke$1$1", f = "UseMagicLinksDiscoverySend.kt", l = {hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER}, m = "invokeSuspend")
        public static final class C00121 extends utb implements Function1 {
            int label;
            final /* synthetic */ UseMagicLinksDiscoverySend this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00121(UseMagicLinksDiscoverySend useMagicLinksDiscoverySend, jf3<? super C00121> jf3Var) {
                super(1, jf3Var);
                this.this$0 = useMagicLinksDiscoverySend;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00121(this.this$0, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<BasicData>> jf3Var) {
                return ((C00121) create(jf3Var)).invokeSuspend(iic.a);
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
                B2BMagicLinks.EmailMagicLinks email = StytchB2BClient.getMagicLinks().getEmail();
                B2BMagicLinks.EmailMagicLinks.DiscoverySendParameters discoverySendParameters = new B2BMagicLinks.EmailMagicLinks.DiscoverySendParameters(((B2BUIState) this.this$0.state.getValue()).getEmailState().getEmailAddress(), UseGetRedirectUrlKt.getRedirectUrl(), this.this$0.productConfig.getEmailMagicLinksOptions().getLoginTemplateId(), this.this$0.productConfig.getLocale());
                this.label = 1;
                Object objDiscoverySend = email.discoverySend(discoverySendParameters, (jf3<? super StytchResult<BasicData>>) this);
                zh3 zh3Var = zh3.a;
                return objDiscoverySend == zh3Var ? zh3Var : objDiscoverySend;
            }
        }

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UseMagicLinksDiscoverySend.this.new AnonymousClass1(jf3Var);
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
                bb5 bb5Var = UseMagicLinksDiscoverySend.this.request;
                C00121 c00121 = new C00121(UseMagicLinksDiscoverySend.this, null);
                this.label = 1;
                obj = bb5Var.invoke(c00121, this);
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
            UseMagicLinksDiscoverySend useMagicLinksDiscoverySend = UseMagicLinksDiscoverySend.this;
            if (!(obj2 instanceof ev9)) {
                useMagicLinksDiscoverySend.dispatch.invoke(new SetNextRoute(Routes.EmailConfirmation.INSTANCE));
            }
            return iic.a;
        }
    }

    public UseMagicLinksDiscoverySend(xh3 xh3Var, StytchB2BProductConfig stytchB2BProductConfig, zkb zkbVar, Function1 function1, bb5 bb5Var) {
        xh3Var.getClass();
        stytchB2BProductConfig.getClass();
        zkbVar.getClass();
        function1.getClass();
        bb5Var.getClass();
        this.scope = xh3Var;
        this.productConfig = stytchB2BProductConfig;
        this.state = zkbVar;
        this.dispatch = function1;
        this.request = bb5Var;
    }

    public final void invoke() {
        xh3 xh3Var = this.scope;
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, ut3.c, null, new AnonymousClass1(null), 2);
    }
}
