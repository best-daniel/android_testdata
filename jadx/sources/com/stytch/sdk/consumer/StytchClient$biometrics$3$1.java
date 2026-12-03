package com.stytch.sdk.consumer;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.consumer.network.models.DeleteAuthenticationFactorData;
import com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor;
import com.stytch.sdk.consumer.userManagement.UserManagement;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.StytchClient$biometrics$3$1", f = "StytchClient.kt", l = {337}, m = "invokeSuspend")
public final class StytchClient$biometrics$3$1 extends utb implements bb5 {
    /* synthetic */ Object L$0;
    int label;

    public StytchClient$biometrics$3$1(jf3<? super StytchClient$biometrics$3$1> jf3Var) {
        super(2, jf3Var);
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        StytchClient$biometrics$3$1 stytchClient$biometrics$3$1 = new StytchClient$biometrics$3$1(jf3Var);
        stytchClient$biometrics$3$1.L$0 = obj;
        return stytchClient$biometrics$3$1;
    }

    @Override // defpackage.bb5
    public final Object invoke(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
        return ((StytchClient$biometrics$3$1) create(str, jf3Var)).invokeSuspend(iic.a);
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
        String str = (String) this.L$0;
        UserManagement user = StytchClient.getUser();
        UserAuthenticationFactor.BiometricRegistration biometricRegistration = new UserAuthenticationFactor.BiometricRegistration(str);
        this.label = 1;
        Object objDeleteFactor = user.deleteFactor(biometricRegistration, this);
        zh3 zh3Var = zh3.a;
        return objDeleteFactor == zh3Var ? zh3Var : objDeleteFactor;
    }
}
