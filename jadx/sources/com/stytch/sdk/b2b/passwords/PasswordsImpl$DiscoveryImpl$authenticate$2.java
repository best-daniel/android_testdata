package com.stytch.sdk.b2b.passwords;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BPasswordDiscoveryAuthenticateResponseData;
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

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$DiscoveryImpl$authenticate$2", f = "PasswordsImpl.kt", l = {323}, m = "invokeSuspend")
public final class PasswordsImpl$DiscoveryImpl$authenticate$2 extends utb implements bb5 {
    final /* synthetic */ Passwords.Discovery.AuthenticateParameters $parameters;
    int label;
    final /* synthetic */ PasswordsImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordsImpl$DiscoveryImpl$authenticate$2(PasswordsImpl passwordsImpl, Passwords.Discovery.AuthenticateParameters authenticateParameters, jf3<? super PasswordsImpl$DiscoveryImpl$authenticate$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = passwordsImpl;
        this.$parameters = authenticateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new PasswordsImpl$DiscoveryImpl$authenticate$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BPasswordDiscoveryAuthenticateResponseData>> jf3Var) {
        return ((PasswordsImpl$DiscoveryImpl$authenticate$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApi.Passwords.Discovery discovery = this.this$0.discoveryApi;
        String emailAddress = this.$parameters.getEmailAddress();
        String password = this.$parameters.getPassword();
        this.label = 1;
        Object objAuthenticate = discovery.authenticate(emailAddress, password, this);
        zh3 zh3Var = zh3.a;
        return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
    }
}
