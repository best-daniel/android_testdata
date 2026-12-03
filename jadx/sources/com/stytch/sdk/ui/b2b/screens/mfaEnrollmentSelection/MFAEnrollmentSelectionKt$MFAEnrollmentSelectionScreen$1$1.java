package com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection;

import com.stytch.sdk.b2b.network.models.MfaMethod;
import defpackage.iic;
import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class MFAEnrollmentSelectionKt$MFAEnrollmentSelectionScreen$1$1 extends ob5 implements Function1 {
    public MFAEnrollmentSelectionKt$MFAEnrollmentSelectionScreen$1$1(Object obj) {
        super(1, 0, MFAEnrollmentSelectionScreenViewModel.class, obj, "selectMfaMethod", "selectMfaMethod(Lcom/stytch/sdk/b2b/network/models/MfaMethod;)V");
    }

    public final void invoke(MfaMethod mfaMethod) {
        mfaMethod.getClass();
        ((MFAEnrollmentSelectionScreenViewModel) this.receiver).selectMfaMethod(mfaMethod);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MfaMethod) obj);
        return iic.a;
    }
}
