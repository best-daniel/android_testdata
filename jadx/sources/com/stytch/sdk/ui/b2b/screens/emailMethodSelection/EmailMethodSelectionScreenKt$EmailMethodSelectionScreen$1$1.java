package com.stytch.sdk.ui.b2b.screens.emailMethodSelection;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class EmailMethodSelectionScreenKt$EmailMethodSelectionScreen$1$1 extends ob5 implements Function1 {
    public EmailMethodSelectionScreenKt$EmailMethodSelectionScreen$1$1(Object obj) {
        super(1, 0, EmailMethodSelectionScreenViewModel.class, obj, "selectMethod", "selectMethod(Lcom/stytch/sdk/b2b/network/models/AllowedAuthMethods;)V");
    }

    public final void invoke(AllowedAuthMethods allowedAuthMethods) {
        allowedAuthMethods.getClass();
        ((EmailMethodSelectionScreenViewModel) this.receiver).selectMethod(allowedAuthMethods);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AllowedAuthMethods) obj);
        return iic.a;
    }
}
