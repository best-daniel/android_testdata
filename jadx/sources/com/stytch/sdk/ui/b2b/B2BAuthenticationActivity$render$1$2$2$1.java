package com.stytch.sdk.ui.b2b;

import defpackage.etc;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class B2BAuthenticationActivity$render$1$2$2$1 extends ob5 implements Function1 {
    public B2BAuthenticationActivity$render$1$2$2$1(Object obj) {
        super(1, 0, B2BAuthenticationViewModel.class, obj, "createViewModel", "createViewModel$sdk_release(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;");
    }

    @Override // kotlin.jvm.functions.Function1
    public final etc invoke(Class<etc> cls) {
        cls.getClass();
        return ((B2BAuthenticationViewModel) this.receiver).createViewModel$sdk_release(cls);
    }
}
