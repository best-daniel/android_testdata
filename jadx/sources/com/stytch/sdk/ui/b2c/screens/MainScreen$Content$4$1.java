package com.stytch.sdk.ui.b2c.screens;

import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import defpackage.iic;
import defpackage.lc;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class MainScreen$Content$4$1 extends lc implements Function1 {
    public MainScreen$Content$4$1(Object obj) {
        super(1, 0, MainScreenViewModel.class, obj, "onEmailAddressSubmit", "onEmailAddressSubmit(Lcom/stytch/sdk/ui/b2c/data/StytchProductConfig;Lkotlinx/coroutines/CoroutineScope;)V");
    }

    public final void invoke(StytchProductConfig stytchProductConfig) {
        stytchProductConfig.getClass();
        MainScreenViewModel.onEmailAddressSubmit$default((MainScreenViewModel) this.receiver, stytchProductConfig, null, 2, null);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((StytchProductConfig) obj);
        return iic.a;
    }
}
