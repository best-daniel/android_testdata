package com.stytch.sdk.ui.b2b.screens.totpEntry;

import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class TOTPEntryScreenKt$TOTPEntryScreen$1$1 extends ob5 implements Function1 {
    public TOTPEntryScreenKt$TOTPEntryScreen$1$1(Object obj) {
        super(1, 0, TOTPEntryScreenViewModel.class, obj, "handle", "handle(Lcom/stytch/sdk/ui/b2b/screens/totpEntry/TOTPEntryScreenAction;)V");
    }

    public final void invoke(TOTPEntryScreenAction tOTPEntryScreenAction) {
        tOTPEntryScreenAction.getClass();
        ((TOTPEntryScreenViewModel) this.receiver).handle(tOTPEntryScreenAction);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TOTPEntryScreenAction) obj);
        return iic.a;
    }
}
