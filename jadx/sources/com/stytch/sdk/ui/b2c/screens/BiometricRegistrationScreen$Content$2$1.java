package com.stytch.sdk.ui.b2c.screens;

import androidx.fragment.app.g;
import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class BiometricRegistrationScreen$Content$2$1 extends ob5 implements Function1 {
    public BiometricRegistrationScreen$Content$2$1(Object obj) {
        super(1, 0, BiometricRegistrationScreenViewModel.class, obj, "registerBiometrics", "registerBiometrics(Landroidx/fragment/app/FragmentActivity;)V");
    }

    public final void invoke(g gVar) {
        gVar.getClass();
        ((BiometricRegistrationScreenViewModel) this.receiver).registerBiometrics(gVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((g) obj);
        return iic.a;
    }
}
