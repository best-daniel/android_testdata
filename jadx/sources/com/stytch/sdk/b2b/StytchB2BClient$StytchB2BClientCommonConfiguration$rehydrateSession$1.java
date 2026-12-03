package com.stytch.sdk.b2b;

import com.stytch.sdk.b2b.sessions.B2BSessions;
import com.stytch.sdk.common.ConfigurationAnalyticsEvent;
import com.stytch.sdk.common.ConfigurationStep;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.StytchB2BClient$StytchB2BClientCommonConfiguration$rehydrateSession$1", f = "StytchB2BClient.kt", l = {699}, m = "invokeSuspend")
public final class StytchB2BClient$StytchB2BClientCommonConfiguration$rehydrateSession$1 extends utb implements bb5 {
    long J$0;
    int label;

    public StytchB2BClient$StytchB2BClientCommonConfiguration$rehydrateSession$1(jf3<? super StytchB2BClient$StytchB2BClientCommonConfiguration$rehydrateSession$1> jf3Var) {
        super(2, jf3Var);
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new StytchB2BClient$StytchB2BClientCommonConfiguration$rehydrateSession$1(jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((StytchB2BClient$StytchB2BClientCommonConfiguration$rehydrateSession$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        long time;
        StytchB2BClient stytchB2BClient;
        long j;
        StytchB2BClient stytchB2BClient2;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            time = new Date().getTime();
            stytchB2BClient = StytchB2BClient.INSTANCE;
            if (stytchB2BClient.getSessionStorage$sdk_release().getMemberSession() != null) {
                B2BSessions sessions = StytchB2BClient.getSessions();
                B2BSessions.AuthParams authParams = new B2BSessions.AuthParams(stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEnableAutomaticSessionExtension() ? new Integer(stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration()) : null);
                this.J$0 = time;
                this.label = 1;
                obj = sessions.authenticate(authParams, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
                j = time;
            } else {
                stytchB2BClient.getConfigurationManager$sdk_release().emitAnalyticsEvent(new ConfigurationAnalyticsEvent(ConfigurationStep.SESSION_HYDRATION, new Date().getTime() - time));
            }
            return iic.a;
        }
        if (i != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = this.J$0;
        mwc.g(obj);
        StytchResult stytchResult = (StytchResult) obj;
        if (stytchResult instanceof StytchResult.Error) {
            stytchB2BClient2 = StytchB2BClient.INSTANCE;
            stytchB2BClient2.getConfigurationManager$sdk_release().setSessionHydrationError$sdk_release(((StytchResult.Error) stytchResult).getException());
        } else {
            stytchB2BClient2 = StytchB2BClient.INSTANCE;
            stytchB2BClient2.getConfigurationManager$sdk_release().setSessionHydrationError$sdk_release(null);
        }
        stytchB2BClient2.getConfigurationManager$sdk_release().emitAnalyticsEvent(new ConfigurationAnalyticsEvent(ConfigurationStep.SESSION_HYDRATION, new Date().getTime() - j));
        if (stytchResult == null) {
            stytchB2BClient = stytchB2BClient2;
            time = j;
            stytchB2BClient.getConfigurationManager$sdk_release().emitAnalyticsEvent(new ConfigurationAnalyticsEvent(ConfigurationStep.SESSION_HYDRATION, new Date().getTime() - time));
        }
        return iic.a;
    }
}
