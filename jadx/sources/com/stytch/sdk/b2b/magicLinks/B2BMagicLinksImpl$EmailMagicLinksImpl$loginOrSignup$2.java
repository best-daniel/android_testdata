package com.stytch.sdk.b2b.magicLinks;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchFailedToCreateCodeChallengeError;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oo9;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2", f = "B2BMagicLinksImpl.kt", l = {118}, m = "invokeSuspend")
public final class B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2 extends utb implements bb5 {
    final /* synthetic */ B2BMagicLinks.EmailMagicLinks.Parameters $parameters;
    final /* synthetic */ oo9 $result;
    Object L$0;
    int label;
    final /* synthetic */ B2BMagicLinksImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2(B2BMagicLinksImpl b2BMagicLinksImpl, oo9 oo9Var, B2BMagicLinks.EmailMagicLinks.Parameters parameters, jf3<? super B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = b2BMagicLinksImpl;
        this.$result = oo9Var;
        this.$parameters = parameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2(this.this$0, this.$result, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        oo9 oo9Var;
        int i = this.label;
        iic iicVar = iic.a;
        if (i == 0) {
            mwc.g(obj);
            try {
                String codeChallenge = this.this$0.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
                oo9 oo9Var2 = this.$result;
                StytchB2BApi.MagicLinks.Email email = this.this$0.emailApi;
                String email2 = this.$parameters.getEmail();
                String organizationId = this.$parameters.getOrganizationId();
                String loginRedirectUrl = this.$parameters.getLoginRedirectUrl();
                String signupRedirectUrl = this.$parameters.getSignupRedirectUrl();
                String loginTemplateId = this.$parameters.getLoginTemplateId();
                String signupTemplateId = this.$parameters.getSignupTemplateId();
                Locale locale = this.$parameters.getLocale();
                this.L$0 = oo9Var2;
                this.label = 1;
                Object objLoginOrSignupByEmail = email.loginOrSignupByEmail(email2, organizationId, loginRedirectUrl, signupRedirectUrl, codeChallenge, loginTemplateId, signupTemplateId, locale, this);
                zh3 zh3Var = zh3.a;
                if (objLoginOrSignupByEmail == zh3Var) {
                    return zh3Var;
                }
                obj = objLoginOrSignupByEmail;
                oo9Var = oo9Var2;
            } catch (Exception e) {
                this.$result.a = new StytchResult.Error(new StytchFailedToCreateCodeChallengeError(e));
                return iicVar;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9Var = (oo9) this.L$0;
            mwc.g(obj);
        }
        oo9Var.a = obj;
        return iicVar;
    }
}
