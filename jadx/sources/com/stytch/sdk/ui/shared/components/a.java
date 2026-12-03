package com.stytch.sdk.ui.shared.components;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        switch (this.a) {
            case 0:
                return ComposableSingletons$EmailEntryKt$lambda1$1.invoke$lambda$4$lambda$1$lambda$0(str);
            default:
                return ComposableSingletons$OTPEntryKt$lambda1$1.invoke$lambda$2$lambda$1$lambda$0(str);
        }
    }
}
