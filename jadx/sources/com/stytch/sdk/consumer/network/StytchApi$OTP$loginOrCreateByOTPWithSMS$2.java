package com.stytch.sdk.consumer.network;

import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.network.models.ConsumerRequests;
import com.stytch.sdk.consumer.network.models.ConsumerResponses;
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
@kq3(c = "com.stytch.sdk.consumer.network.StytchApi$OTP$loginOrCreateByOTPWithSMS$2", f = "StytchApi.kt", l = {226}, m = "invokeSuspend")
public final class StytchApi$OTP$loginOrCreateByOTPWithSMS$2 extends utb implements Function1 {
    final /* synthetic */ boolean $enableAutofill;
    final /* synthetic */ int $expirationMinutes;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ String $phoneNumber;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchApi$OTP$loginOrCreateByOTPWithSMS$2(String str, int i, boolean z, Locale locale, jf3<? super StytchApi$OTP$loginOrCreateByOTPWithSMS$2> jf3Var) {
        super(1, jf3Var);
        this.$phoneNumber = str;
        this.$expirationMinutes = i;
        this.$enableAutofill = z;
        this.$locale = locale;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchApi$OTP$loginOrCreateByOTPWithSMS$2(this.$phoneNumber, this.$expirationMinutes, this.$enableAutofill, this.$locale, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super ConsumerResponses.LoginOrCreateOTPResponse> jf3Var) {
        return ((StytchApi$OTP$loginOrCreateByOTPWithSMS$2) create(jf3Var)).invokeSuspend(iic.a);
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
        ConsumerRequests.OTP.SMS sms = new ConsumerRequests.OTP.SMS(this.$phoneNumber, new Integer(this.$expirationMinutes), this.$enableAutofill, this.$locale);
        this.label = 1;
        Object objLoginOrCreateUserByOTPWithSMS = apiService$sdk_release.loginOrCreateUserByOTPWithSMS(sms, this);
        zh3 zh3Var = zh3.a;
        return objLoginOrCreateUserByOTPWithSMS == zh3Var ? zh3Var : objLoginOrCreateUserByOTPWithSMS;
    }
}
