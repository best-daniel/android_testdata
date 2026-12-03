package com.stytch.sdk.ui.b2b.screens.emailConfirmation;

import defpackage.iic;
import defpackage.ma5;
import defpackage.ob5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class EmailConfirmationScreenKt$EmailConfirmationScreen$2$1 extends ob5 implements ma5 {
    public EmailConfirmationScreenKt$EmailConfirmationScreen$2$1(Object obj) {
        super(0, 0, EmailConfirmationScreenViewModel.class, obj, "onBottomTextClicked", "onBottomTextClicked()V");
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m52invoke() {
        ((EmailConfirmationScreenViewModel) this.receiver).onBottomTextClicked();
    }

    @Override // defpackage.ma5
    public /* bridge */ /* synthetic */ Object invoke() {
        m52invoke();
        return iic.a;
    }
}
