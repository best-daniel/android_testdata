package com.stytch.sdk.consumer.network;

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
@kq3(c = "com.stytch.sdk.consumer.network.StytchApi$Passwords$resetByExisting$2", f = "StytchApi.kt", l = {482}, m = "invokeSuspend")
public final class StytchApi$Passwords$resetByExisting$2 extends utb implements Function1 {
    final /* synthetic */ String $email;
    final /* synthetic */ String $existingPassword;
    final /* synthetic */ String $newPassword;
    final /* synthetic */ int $sessionDurationMinutes;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchApi$Passwords$resetByExisting$2(String str, String str2, String str3, int i, jf3<? super StytchApi$Passwords$resetByExisting$2> jf3Var) {
        super(1, jf3Var);
        this.$email = str;
        this.$existingPassword = str2;
        this.$newPassword = str3;
        this.$sessionDurationMinutes = i;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchApi$Passwords$resetByExisting$2(this.$email, this.$existingPassword, this.$newPassword, this.$sessionDurationMinutes, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super ConsumerResponses.Passwords.PasswordsExistingPasswordResetResponse> jf3Var) {
        return ((StytchApi$Passwords$resetByExisting$2) create(jf3Var)).invokeSuspend(iic.a);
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
        ConsumerRequests.Passwords.PasswordResetByExistingPasswordRequest passwordResetByExistingPasswordRequest = new ConsumerRequests.Passwords.PasswordResetByExistingPasswordRequest(this.$email, this.$existingPassword, this.$newPassword, this.$sessionDurationMinutes);
        this.label = 1;
        Object objResetByExistingPassword = apiService$sdk_release.resetByExistingPassword(passwordResetByExistingPasswordRequest, this);
        zh3 zh3Var = zh3.a;
        return objResetByExistingPassword == zh3Var ? zh3Var : objResetByExistingPassword;
    }
}
