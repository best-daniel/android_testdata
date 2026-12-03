package com.stytch.sdk.ui.b2c.screens;

import androidx.fragment.app.g;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.biometrics.Biometrics;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenKt$MainScreenComposable$loginWithBiometrics$1", f = "MainScreen.kt", l = {131}, m = "invokeSuspend")
public final class MainScreenKt$MainScreenComposable$loginWithBiometrics$1 extends utb implements bb5 {
    final /* synthetic */ g $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainScreenKt$MainScreenComposable$loginWithBiometrics$1(g gVar, jf3<? super MainScreenKt$MainScreenComposable$loginWithBiometrics$1> jf3Var) {
        super(2, jf3Var);
        this.$context = gVar;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new MainScreenKt$MainScreenComposable$loginWithBiometrics$1(this.$context, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((MainScreenKt$MainScreenComposable$loginWithBiometrics$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            Biometrics biometrics = StytchClient.getBiometrics();
            Biometrics.AuthenticateParameters authenticateParameters = new Biometrics.AuthenticateParameters(this.$context, 0, null, 6, null);
            this.label = 1;
            Object objAuthenticate = biometrics.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            if (objAuthenticate == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }
}
