package com.pickle.client.app.auth;

import com.kakao.sdk.auth.model.OAuthToken;
import defpackage.bb5;
import defpackage.iic;
import defpackage.ji1;
import defpackage.mwc;
import defpackage.of8;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements bb5 {
    public final /* synthetic */ ji1 a;

    public f(ji1 ji1Var) {
        this.a = ji1Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        OAuthToken oAuthToken = (OAuthToken) obj;
        Throwable th = (Throwable) obj2;
        ji1 ji1Var = this.a;
        if (ji1Var.t() instanceof of8) {
            if (oAuthToken != null) {
                ji1Var.resumeWith(oAuthToken.c());
            } else {
                if (th == null) {
                    th = IdentitySignInFailure.Failed.b;
                }
                ji1Var.resumeWith(mwc.e(th));
            }
        }
        return iic.a;
    }
}
