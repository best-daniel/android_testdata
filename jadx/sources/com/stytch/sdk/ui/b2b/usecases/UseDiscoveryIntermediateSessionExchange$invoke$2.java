package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.discovery.Discovery;
import com.stytch.sdk.b2b.network.models.IntermediateSessionExchangeResponseData;
import com.stytch.sdk.common.StytchResult;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseDiscoveryIntermediateSessionExchange$invoke$2", f = "UseDiscoveryIntermediateSessionExchange.kt", l = {15}, m = "invokeSuspend")
public final class UseDiscoveryIntermediateSessionExchange$invoke$2 extends utb implements Function1 {
    final /* synthetic */ String $organizationId;
    int label;
    final /* synthetic */ UseDiscoveryIntermediateSessionExchange this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseDiscoveryIntermediateSessionExchange$invoke$2(String str, UseDiscoveryIntermediateSessionExchange useDiscoveryIntermediateSessionExchange, jf3<? super UseDiscoveryIntermediateSessionExchange$invoke$2> jf3Var) {
        super(1, jf3Var);
        this.$organizationId = str;
        this.this$0 = useDiscoveryIntermediateSessionExchange;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new UseDiscoveryIntermediateSessionExchange$invoke$2(this.$organizationId, this.this$0, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super StytchResult<IntermediateSessionExchangeResponseData>> jf3Var) {
        return ((UseDiscoveryIntermediateSessionExchange$invoke$2) create(jf3Var)).invokeSuspend(iic.a);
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
        Discovery discovery = StytchB2BClient.getDiscovery();
        Discovery.SessionExchangeParameters sessionExchangeParameters = new Discovery.SessionExchangeParameters(this.$organizationId, this.this$0.productConfig.getSessionOptions().getSessionDurationMinutes());
        this.label = 1;
        Object objExchangeIntermediateSession = discovery.exchangeIntermediateSession(sessionExchangeParameters, (jf3<? super StytchResult<IntermediateSessionExchangeResponseData>>) this);
        zh3 zh3Var = zh3.a;
        return objExchangeIntermediateSession == zh3Var ? zh3Var : objExchangeIntermediateSession;
    }
}
