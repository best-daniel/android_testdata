package com.stytch.sdk.ui.b2c.screens;

import androidx.fragment.app.g;
import defpackage.iic;
import defpackage.ma5;
import defpackage.ob5;
import defpackage.qg6;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class MainScreenKt$MainScreenComposable$1$2$2$1 extends ob5 implements ma5 {
    final /* synthetic */ g $context;
    final /* synthetic */ xh3 $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainScreenKt$MainScreenComposable$1$2$2$1(xh3 xh3Var, g gVar) {
        super(0, qg6.class, "loginWithBiometrics", "MainScreenComposable$loginWithBiometrics(Lkotlinx/coroutines/CoroutineScope;Landroidx/fragment/app/FragmentActivity;)V", 0);
        this.$scope = xh3Var;
        this.$context = gVar;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m96invoke() {
        MainScreenKt.MainScreenComposable$loginWithBiometrics(this.$scope, this.$context);
    }

    @Override // defpackage.ma5
    public /* bridge */ /* synthetic */ Object invoke() {
        m96invoke();
        return iic.a;
    }
}
