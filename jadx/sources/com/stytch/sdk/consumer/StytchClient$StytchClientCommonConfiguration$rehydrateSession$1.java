package com.stytch.sdk.consumer;

import com.stytch.sdk.common.ConfigurationAnalyticsEvent;
import com.stytch.sdk.common.ConfigurationStep;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.consumer.sessions.Sessions;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.StytchClient$StytchClientCommonConfiguration$rehydrateSession$1", f = "StytchClient.kt", l = {599}, m = "invokeSuspend")
public final class StytchClient$StytchClientCommonConfiguration$rehydrateSession$1 extends utb implements bb5 {
    long J$0;
    int label;

    public StytchClient$StytchClientCommonConfiguration$rehydrateSession$1(jf3<? super StytchClient$StytchClientCommonConfiguration$rehydrateSession$1> jf3Var) {
        super(2, jf3Var);
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new StytchClient$StytchClientCommonConfiguration$rehydrateSession$1(jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((StytchClient$StytchClientCommonConfiguration$rehydrateSession$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        long time;
        StytchClient stytchClient;
        long j;
        StytchClient stytchClient2;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            time = new Date().getTime();
            stytchClient = StytchClient.INSTANCE;
            if (stytchClient.getSessionStorage$sdk_release().getSession() != null) {
                Sessions sessions = StytchClient.getSessions();
                Sessions.AuthParams authParams = new Sessions.AuthParams(stytchClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEnableAutomaticSessionExtension() ? new Integer(oe9.g(stytchClient)) : null);
                this.J$0 = time;
                this.label = 1;
                obj = sessions.authenticate(authParams, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
                j = time;
            } else {
                stytchClient.getConfigurationManager$sdk_release().emitAnalyticsEvent(new ConfigurationAnalyticsEvent(ConfigurationStep.SESSION_HYDRATION, new Date().getTime() - time));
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
            stytchClient2 = StytchClient.INSTANCE;
            stytchClient2.getConfigurationManager$sdk_release().setSessionHydrationError$sdk_release(((StytchResult.Error) stytchResult).getException());
        } else {
            stytchClient2 = StytchClient.INSTANCE;
            stytchClient2.getConfigurationManager$sdk_release().setSessionHydrationError$sdk_release(null);
        }
        stytchClient2.getConfigurationManager$sdk_release().emitAnalyticsEvent(new ConfigurationAnalyticsEvent(ConfigurationStep.SESSION_HYDRATION, new Date().getTime() - j));
        if (stytchResult == null) {
            stytchClient = stytchClient2;
            time = j;
            stytchClient.getConfigurationManager$sdk_release().emitAnalyticsEvent(new ConfigurationAnalyticsEvent(ConfigurationStep.SESSION_HYDRATION, new Date().getTime() - time));
        }
        return iic.a;
    }
}
