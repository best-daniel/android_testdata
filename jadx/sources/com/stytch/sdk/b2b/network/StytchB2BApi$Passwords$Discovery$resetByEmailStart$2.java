package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import com.stytch.sdk.common.network.models.Locale;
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
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$Passwords$Discovery$resetByEmailStart$2", f = "StytchB2BApi.kt", l = {630}, m = "invokeSuspend")
public final class StytchB2BApi$Passwords$Discovery$resetByEmailStart$2 extends utb implements Function1 {
    final /* synthetic */ String $codeChallenge;
    final /* synthetic */ String $discoveryRedirectUrl;
    final /* synthetic */ String $emailAddress;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ Integer $resetPasswordExpirationMinutes;
    final /* synthetic */ String $resetPasswordRedirectUrl;
    final /* synthetic */ String $resetPasswordTemplateId;
    final /* synthetic */ String $verifyEmailTemplateId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$Passwords$Discovery$resetByEmailStart$2(String str, String str2, String str3, Integer num, String str4, String str5, Locale locale, String str6, jf3<? super StytchB2BApi$Passwords$Discovery$resetByEmailStart$2> jf3Var) {
        super(1, jf3Var);
        this.$emailAddress = str;
        this.$discoveryRedirectUrl = str2;
        this.$resetPasswordRedirectUrl = str3;
        this.$resetPasswordExpirationMinutes = num;
        this.$resetPasswordTemplateId = str4;
        this.$codeChallenge = str5;
        this.$locale = locale;
        this.$verifyEmailTemplateId = str6;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$Passwords$Discovery$resetByEmailStart$2(this.$emailAddress, this.$discoveryRedirectUrl, this.$resetPasswordRedirectUrl, this.$resetPasswordExpirationMinutes, this.$resetPasswordTemplateId, this.$codeChallenge, this.$locale, this.$verifyEmailTemplateId, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.Passwords.Discovery.ResetByEmailStartResponse> jf3Var) {
        return ((StytchB2BApi$Passwords$Discovery$resetByEmailStart$2) create(jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApiService apiService$sdk_release = StytchB2BApi.INSTANCE.getApiService$sdk_release();
        B2BRequests.Passwords.Discovery.ResetByEmailStartRequest resetByEmailStartRequest = new B2BRequests.Passwords.Discovery.ResetByEmailStartRequest(this.$emailAddress, this.$discoveryRedirectUrl, this.$resetPasswordRedirectUrl, this.$resetPasswordExpirationMinutes, this.$resetPasswordTemplateId, this.$codeChallenge, this.$locale, this.$verifyEmailTemplateId);
        this.label = 1;
        Object objPasswordDiscoveryResetByEmailStart = apiService$sdk_release.passwordDiscoveryResetByEmailStart(resetByEmailStartRequest, this);
        zh3 zh3Var = zh3.a;
        return objPasswordDiscoveryResetByEmailStart == zh3Var ? zh3Var : objPasswordDiscoveryResetByEmailStart;
    }
}
