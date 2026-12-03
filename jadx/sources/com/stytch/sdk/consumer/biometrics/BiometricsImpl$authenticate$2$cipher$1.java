package com.stytch.sdk.consumer.biometrics;

import androidx.fragment.app.g;
import com.stytch.sdk.common.extensions.StringExtKt;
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
@kq3(c = "com.stytch.sdk.consumer.biometrics.BiometricsImpl$authenticate$2$cipher$1", f = "BiometricsImpl.kt", l = {243}, m = "invokeSuspend")
public final class BiometricsImpl$authenticate$2$cipher$1 extends utb implements bb5 {
    final /* synthetic */ int $allowedAuthenticators;
    final /* synthetic */ String $iv;
    final /* synthetic */ Biometrics.AuthenticateParameters $parameters;
    int label;
    final /* synthetic */ BiometricsImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricsImpl$authenticate$2$cipher$1(BiometricsImpl biometricsImpl, Biometrics.AuthenticateParameters authenticateParameters, String str, int i, jf3<? super BiometricsImpl$authenticate$2$cipher$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = biometricsImpl;
        this.$parameters = authenticateParameters;
        this.$iv = str;
        this.$allowedAuthenticators = i;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new BiometricsImpl$authenticate$2$cipher$1(this.this$0, this.$parameters, this.$iv, this.$allowedAuthenticators, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super Cipher> jf3Var) {
        return ((BiometricsImpl$authenticate$2$cipher$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        byte[] base64DecodedByteArray = StringExtKt.toBase64DecodedByteArray(this.$iv);
        int i2 = this.$allowedAuthenticators;
        this.label = 1;
        Object objShowBiometricPromptForAuthentication = biometricsProvider.showBiometricPromptForAuthentication(context, promptData, base64DecodedByteArray, i2, this);
        zh3 zh3Var = zh3.a;
        return objShowBiometricPromptForAuthentication == zh3Var ? zh3Var : objShowBiometricPromptForAuthentication;
    }
}
