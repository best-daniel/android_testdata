package com.stytch.sdk.b2b.passwords;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchFailedToCreateCodeChallengeError;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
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
@kq3(c = "com.stytch.sdk.b2b.passwords.PasswordsImpl$DiscoveryImpl$resetByEmailStart$2", f = "PasswordsImpl.kt", l = {257}, m = "invokeSuspend")
public final class PasswordsImpl$DiscoveryImpl$resetByEmailStart$2 extends utb implements bb5 {
    final /* synthetic */ Passwords.Discovery.ResetByEmailStartParameters $parameters;
    int label;
    final /* synthetic */ PasswordsImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordsImpl$DiscoveryImpl$resetByEmailStart$2(PasswordsImpl passwordsImpl, Passwords.Discovery.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super PasswordsImpl$DiscoveryImpl$resetByEmailStart$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = passwordsImpl;
        this.$parameters = resetByEmailStartParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new PasswordsImpl$DiscoveryImpl$resetByEmailStart$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
        return ((PasswordsImpl$DiscoveryImpl$resetByEmailStart$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        try {
            String codeChallenge = this.this$0.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
            StytchB2BApi.Passwords.Discovery discovery = this.this$0.discoveryApi;
            String emailAddress = this.$parameters.getEmailAddress();
            String discoveryRedirectUrl = this.$parameters.getDiscoveryRedirectUrl();
            String resetPasswordRedirectUrl = this.$parameters.getResetPasswordRedirectUrl();
            Integer resetPasswordExpirationMinutes = this.$parameters.getResetPasswordExpirationMinutes();
            String resetPasswordTemplateId = this.$parameters.getResetPasswordTemplateId();
            Locale locale = this.$parameters.getLocale();
            String verifyEmailTemplateId = this.$parameters.getVerifyEmailTemplateId();
            this.label = 1;
            Object objResetByEmailStart = discovery.resetByEmailStart(emailAddress, discoveryRedirectUrl, resetPasswordRedirectUrl, resetPasswordExpirationMinutes, resetPasswordTemplateId, codeChallenge, locale, verifyEmailTemplateId, this);
            zh3 zh3Var = zh3.a;
            return objResetByEmailStart == zh3Var ? zh3Var : objResetByEmailStart;
        } catch (Exception e) {
            return new StytchResult.Error(new StytchFailedToCreateCodeChallengeError(e));
        }
    }
}
