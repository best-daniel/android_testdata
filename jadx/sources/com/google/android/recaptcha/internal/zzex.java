package com.google.android.recaptcha.internal;

import defpackage.ob5;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzex extends ob5 implements Function1 {
    public zzex(Object obj) {
        super(1, 0, zzfa.class, obj, "isRetriable", "isRetriable(Ljava/lang/Exception;)Z");
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(zzfa.zzo((Exception) obj));
    }
}
