package com.stytch.sdk.consumer.network;

import com.stytch.sdk.common.network.models.CommonResponses;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.network.models.ConsumerRequests;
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
@kq3(c = "com.stytch.sdk.consumer.network.StytchApi$MagicLinks$Email$sendSecondary$2", f = "StytchApi.kt", l = {201}, m = "invokeSuspend")
public final class StytchApi$MagicLinks$Email$sendSecondary$2 extends utb implements Function1 {
    final /* synthetic */ String $codeChallenge;
    final /* synthetic */ String $email;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ Integer $loginExpirationMinutes;
    final /* synthetic */ String $loginMagicLinkUrl;
    final /* synthetic */ String $loginTemplateId;
    final /* synthetic */ Integer $signupExpirationMinutes;
    final /* synthetic */ String $signupMagicLinkUrl;
    final /* synthetic */ String $signupTemplateId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchApi$MagicLinks$Email$sendSecondary$2(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, Locale locale, jf3<? super StytchApi$MagicLinks$Email$sendSecondary$2> jf3Var) {
        super(1, jf3Var);
        this.$email = str;
        this.$loginMagicLinkUrl = str2;
        this.$signupMagicLinkUrl = str3;
        this.$loginExpirationMinutes = num;
        this.$signupExpirationMinutes = num2;
        this.$loginTemplateId = str4;
        this.$signupTemplateId = str5;
        this.$codeChallenge = str6;
        this.$locale = locale;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchApi$MagicLinks$Email$sendSecondary$2(this.$email, this.$loginMagicLinkUrl, this.$signupMagicLinkUrl, this.$loginExpirationMinutes, this.$signupExpirationMinutes, this.$loginTemplateId, this.$signupTemplateId, this.$codeChallenge, this.$locale, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super CommonResponses.SendResponse> jf3Var) {
        return ((StytchApi$MagicLinks$Email$sendSecondary$2) create(jf3Var)).invokeSuspend(iic.a);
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
        StytchApiService apiService$sdk_release = StytchApi.INSTANCE.getApiService$sdk_release();
        ConsumerRequests.MagicLinks.SendRequest sendRequest = new ConsumerRequests.MagicLinks.SendRequest(this.$email, this.$loginMagicLinkUrl, this.$signupMagicLinkUrl, this.$loginExpirationMinutes, this.$signupExpirationMinutes, this.$loginTemplateId, this.$signupTemplateId, this.$codeChallenge, this.$locale);
        this.label = 1;
        Object objSendEmailMagicLinkSecondary = apiService$sdk_release.sendEmailMagicLinkSecondary(sendRequest, this);
        zh3 zh3Var = zh3.a;
        return objSendEmailMagicLinkSecondary == zh3Var ? zh3Var : objSendEmailMagicLinkSecondary;
    }
}
