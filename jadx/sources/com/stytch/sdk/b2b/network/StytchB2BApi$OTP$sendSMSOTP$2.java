package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.common.network.models.CommonResponses;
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
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$OTP$sendSMSOTP$2", f = "StytchB2BApi.kt", l = {952}, m = "invokeSuspend")
public final class StytchB2BApi$OTP$sendSMSOTP$2 extends utb implements Function1 {
    final /* synthetic */ boolean $enableAutofill;
    final /* synthetic */ String $intermediateSessionToken;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ String $memberId;
    final /* synthetic */ String $mfaPhoneNumber;
    final /* synthetic */ String $organizationId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$OTP$sendSMSOTP$2(String str, String str2, String str3, Locale locale, String str4, boolean z, jf3<? super StytchB2BApi$OTP$sendSMSOTP$2> jf3Var) {
        super(1, jf3Var);
        this.$organizationId = str;
        this.$memberId = str2;
        this.$mfaPhoneNumber = str3;
        this.$locale = locale;
        this.$intermediateSessionToken = str4;
        this.$enableAutofill = z;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$OTP$sendSMSOTP$2(this.$organizationId, this.$memberId, this.$mfaPhoneNumber, this.$locale, this.$intermediateSessionToken, this.$enableAutofill, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super CommonResponses.BasicResponse> jf3Var) {
        return ((StytchB2BApi$OTP$sendSMSOTP$2) create(jf3Var)).invokeSuspend(iic.a);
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
        B2BRequests.OTP.SMS.SendRequest sendRequest = new B2BRequests.OTP.SMS.SendRequest(this.$organizationId, this.$memberId, this.$mfaPhoneNumber, this.$locale, this.$intermediateSessionToken, this.$enableAutofill);
        this.label = 1;
        Object objSendSMSOTP = apiService$sdk_release.sendSMSOTP(sendRequest, this);
        zh3 zh3Var = zh3.a;
        return objSendSMSOTP == zh3Var ? zh3Var : objSendSMSOTP;
    }
}
