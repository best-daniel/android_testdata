package com.stytch.sdk.ui.b2c.screens;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class ReturningUserScreen$Content$3$1 extends ob5 implements Function1 {
    public ReturningUserScreen$Content$3$1(Object obj) {
        super(1, 0, ReturningUserScreenViewModel.class, obj, "onEmailAddressChanged", "onEmailAddressChanged(Ljava/lang/String;)V");
    }

    public final void invoke(String str) {
        str.getClass();
        ((ReturningUserScreenViewModel) this.receiver).onEmailAddressChanged(str);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return iic.a;
    }
}
