package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.magicLinks.B2BMagicLinks;
import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.data.SetDeeplinkTokenPair;
import com.stytch.sdk.ui.b2b.data.SetDiscoveredOrganizations;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.UpdateEmailState;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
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
public final class UseMagicLinksDiscoveryAuthenticate {
    public static final int $stable = 8;
    private final Function1 dispatch;
    private final bb5 request;
    private final xh3 scope;
    private final zkb state;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoveryAuthenticate$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoveryAuthenticate$invoke$1", f = "UseMagicLinksDiscoveryAuthenticate.kt", l = {hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $token;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoveryAuthenticate$invoke$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoveryAuthenticate$invoke$1$1", f = "UseMagicLinksDiscoveryAuthenticate.kt", l = {30}, m = "invokeSuspend")
        public static final class C00111 extends utb implements Function1 {
            final /* synthetic */ String $token;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00111(String str, jf3<? super C00111> jf3Var) {
                super(1, jf3Var);
                this.$token = str;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(jf3<?> jf3Var) {
                return new C00111(this.$token, jf3Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
                return ((C00111) create(jf3Var)).invokeSuspend(iic.a);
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
                B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters = new B2BMagicLinks.DiscoveryAuthenticateParameters(this.$token);
                this.label = 1;
                Object objDiscoveryAuthenticate = magicLinks.discoveryAuthenticate(discoveryAuthenticateParameters, (jf3<? super StytchResult<DiscoveryAuthenticateResponseData>>) this);
                zh3 zh3Var = zh3.a;
                return objDiscoveryAuthenticate == zh3Var ? zh3Var : objDiscoveryAuthenticate;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$token = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UseMagicLinksDiscoveryAuthenticate.this.new AnonymousClass1(this.$token, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objInvoke;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                bb5 bb5Var = UseMagicLinksDiscoveryAuthenticate.this.request;
                C00111 c00111 = new C00111(this.$token, null);
                this.label = 1;
                objInvoke = bb5Var.invoke(c00111, this);
                zh3 zh3Var = zh3.a;
                if (objInvoke == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                objInvoke = obj;
            }
            Object obj2 = ((gv9) objInvoke).a;
            UseMagicLinksDiscoveryAuthenticate useMagicLinksDiscoveryAuthenticate = UseMagicLinksDiscoveryAuthenticate.this;
            if (!(obj2 instanceof ev9)) {
                DiscoveryAuthenticateResponseData discoveryAuthenticateResponseData = (DiscoveryAuthenticateResponseData) obj2;
                useMagicLinksDiscoveryAuthenticate.dispatch.invoke(new SetDeeplinkTokenPair(null));
                useMagicLinksDiscoveryAuthenticate.dispatch.invoke(new UpdateEmailState(EmailState.copy$default(((B2BUIState) useMagicLinksDiscoveryAuthenticate.state.getValue()).getEmailState(), discoveryAuthenticateResponseData.getEmailAddress(), null, Boolean.valueOf(StringExtensionsKt.isValidEmailAddress(discoveryAuthenticateResponseData.getEmailAddress())), null, null, false, false, 122, null)));
                useMagicLinksDiscoveryAuthenticate.dispatch.invoke(new SetDiscoveredOrganizations(discoveryAuthenticateResponseData.getDiscoveredOrganizations()));
                useMagicLinksDiscoveryAuthenticate.dispatch.invoke(new SetNextRoute(Routes.Discovery.INSTANCE));
            }
            UseMagicLinksDiscoveryAuthenticate useMagicLinksDiscoveryAuthenticate2 = UseMagicLinksDiscoveryAuthenticate.this;
            if (gv9.a(obj2) != null) {
                useMagicLinksDiscoveryAuthenticate2.dispatch.invoke(new SetDeeplinkTokenPair(null));
                useMagicLinksDiscoveryAuthenticate2.dispatch.invoke(new SetB2BError(B2BErrorType.Default));
            }
            return iic.a;
        }
    }

    public UseMagicLinksDiscoveryAuthenticate(xh3 xh3Var, zkb zkbVar, Function1 function1, bb5 bb5Var) {
        xh3Var.getClass();
        zkbVar.getClass();
        function1.getClass();
        bb5Var.getClass();
        this.scope = xh3Var;
        this.state = zkbVar;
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
