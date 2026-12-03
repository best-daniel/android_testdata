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
@kq3(c = "com.stytch.sdk.consumer.network.StytchApi$Passwords$resetByEmailStart$2", f = "StytchApi.kt", l = {427}, m = "invokeSuspend")
public final class StytchApi$Passwords$resetByEmailStart$2 extends utb implements Function1 {
    final /* synthetic */ String $codeChallenge;
    final /* synthetic */ String $email;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ Integer $loginExpirationMinutes;
    final /* synthetic */ String $loginRedirectUrl;
    final /* synthetic */ Integer $resetPasswordExpirationMinutes;
    final /* synthetic */ String $resetPasswordRedirectUrl;
    final /* synthetic */ String $resetPasswordTemplateId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchApi$Passwords$resetByEmailStart$2(String str, String str2, String str3, Integer num, String str4, Integer num2, String str5, Locale locale, jf3<? super StytchApi$Passwords$resetByEmailStart$2> jf3Var) {
        super(1, jf3Var);
        this.$email = str;
        this.$codeChallenge = str2;
        this.$loginRedirectUrl = str3;
        this.$loginExpirationMinutes = num;
        this.$resetPasswordRedirectUrl = str4;
        this.$resetPasswordExpirationMinutes = num2;
        this.$resetPasswordTemplateId = str5;
        this.$locale = locale;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchApi$Passwords$resetByEmailStart$2(this.$email, this.$codeChallenge, this.$loginRedirectUrl, this.$loginExpirationMinutes, this.$resetPasswordRedirectUrl, this.$resetPasswordExpirationMinutes, this.$resetPasswordTemplateId, this.$locale, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super CommonResponses.BasicResponse> jf3Var) {
        return ((StytchApi$Passwords$resetByEmailStart$2) create(jf3Var)).invokeSuspend(iic.a);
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
        ConsumerRequests.Passwords.ResetByEmailStartRequest resetByEmailStartRequest = new ConsumerRequests.Passwords.ResetByEmailStartRequest(this.$email, this.$codeChallenge, this.$loginRedirectUrl, this.$loginExpirationMinutes, this.$resetPasswordRedirectUrl, this.$resetPasswordExpirationMinutes, this.$resetPasswordTemplateId, this.$locale);
        this.label = 1;
        Object objResetByEmailStart = apiService$sdk_release.resetByEmailStart(resetByEmailStartRequest, this);
        zh3 zh3Var = zh3.a;
        return objResetByEmailStart == zh3Var ? zh3Var : objResetByEmailStart;
    }
}
