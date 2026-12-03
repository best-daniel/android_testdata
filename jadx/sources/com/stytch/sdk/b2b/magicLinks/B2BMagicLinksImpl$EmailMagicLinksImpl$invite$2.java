package com.stytch.sdk.b2b.magicLinks;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.MemberResponseData;
import com.stytch.sdk.common.StytchResult;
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
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$EmailMagicLinksImpl$invite$2", f = "B2BMagicLinksImpl.kt", l = {198}, m = "invokeSuspend")
public final class B2BMagicLinksImpl$EmailMagicLinksImpl$invite$2 extends utb implements bb5 {
    final /* synthetic */ B2BMagicLinks.EmailMagicLinks.InviteParameters $parameters;
    int label;
    final /* synthetic */ B2BMagicLinksImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BMagicLinksImpl$EmailMagicLinksImpl$invite$2(B2BMagicLinksImpl b2BMagicLinksImpl, B2BMagicLinks.EmailMagicLinks.InviteParameters inviteParameters, jf3<? super B2BMagicLinksImpl$EmailMagicLinksImpl$invite$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = b2BMagicLinksImpl;
        this.$parameters = inviteParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new B2BMagicLinksImpl$EmailMagicLinksImpl$invite$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberResponseData>> jf3Var) {
        return ((B2BMagicLinksImpl$EmailMagicLinksImpl$invite$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApi.MagicLinks.Email email = this.this$0.emailApi;
        String emailAddress = this.$parameters.getEmailAddress();
        String inviteRedirectUrl = this.$parameters.getInviteRedirectUrl();
        String inviteTemplateId = this.$parameters.getInviteTemplateId();
        String name = this.$parameters.getName();
        Map<String, Object> untrustedMetadata = this.$parameters.getUntrustedMetadata();
        Locale locale = this.$parameters.getLocale();
        List<String> roles = this.$parameters.getRoles();
        this.label = 1;
        Object objInvite = email.invite(emailAddress, inviteRedirectUrl, inviteTemplateId, name, untrustedMetadata, locale, roles, this);
        zh3 zh3Var = zh3.a;
        return objInvite == zh3Var ? zh3Var : objInvite;
    }
}
