package com.stytch.sdk.ui.b2b.screens.main;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class MainScreenKt$MainScreen$1$1 extends ob5 implements Function1 {
    public MainScreenKt$MainScreen$1$1(Object obj) {
        super(1, 0, MainScreenViewModel.class, obj, "handle", "handle(Lcom/stytch/sdk/ui/b2b/screens/main/MainScreenAction;)V");
    }

    public final void invoke(MainScreenAction mainScreenAction) {
        mainScreenAction.getClass();
        ((MainScreenViewModel) this.receiver).handle(mainScreenAction);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MainScreenAction) obj);
        return iic.a;
    }
}
