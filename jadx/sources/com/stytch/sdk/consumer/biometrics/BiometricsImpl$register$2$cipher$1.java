package com.stytch.sdk.consumer.biometrics;

import androidx.fragment.app.g;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$register$2$cipher$1", f = "BiometricsImpl.kt", l = {170}, m = "invokeSuspend")
public final class BiometricsImpl$register$2$cipher$1 extends utb implements bb5 {
    final /* synthetic */ int $allowedAuthenticators;
    final /* synthetic */ Biometrics.RegisterParameters $parameters;
    int label;
    final /* synthetic */ BiometricsImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricsImpl$register$2$cipher$1(BiometricsImpl biometricsImpl, Biometrics.RegisterParameters registerParameters, int i, jf3<? super BiometricsImpl$register$2$cipher$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = biometricsImpl;
        this.$parameters = registerParameters;
        this.$allowedAuthenticators = i;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new BiometricsImpl$register$2$cipher$1(this.this$0, this.$parameters, this.$allowedAuthenticators, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super Cipher> jf3Var) {
        return ((BiometricsImpl$register$2$cipher$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        BiometricsProvider biometricsProvider = this.this$0.biometricsProvider;
        g context = this.$parameters.getContext();
        Biometrics.PromptData promptData = this.$parameters.getPromptData();
        int i2 = this.$allowedAuthenticators;
        this.label = 1;
        Object objShowBiometricPromptForRegistration = biometricsProvider.showBiometricPromptForRegistration(context, promptData, i2, this);
        zh3 zh3Var = zh3.a;
        return objShowBiometricPromptForRegistration == zh3Var ? zh3Var : objShowBiometricPromptForRegistration;
    }
}
