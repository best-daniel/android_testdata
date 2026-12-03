package com.kakao.sdk.auth;

import com.kakao.sdk.common.util.BaseResultReceiver;
import defpackage.iic;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class UnitResultReceiver extends BaseResultReceiver<iic, Function1> {
    @Override // com.kakao.sdk.common.util.BaseResultReceiver
    public final void b(Throwable th) {
        th.getClass();
        Function1 function1 = (Function1) this.a;
        if (function1 != null) {
            function1.invoke(th);
        }
    }

    @Override // com.kakao.sdk.common.util.BaseResultReceiver
    public final void c(Object obj) {
        Function1 function1 = (Function1) this.a;
        if (function1 != null) {
            function1.invoke(null);
        }
    }
}
