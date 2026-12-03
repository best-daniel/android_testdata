package com.kakao.sdk.auth;

import com.kakao.sdk.common.util.BaseResultReceiver;
import defpackage.bb5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class SingleResultReceiver<T> extends BaseResultReceiver<T, bb5> {
    public static final /* synthetic */ int b = 0;

    @Override // com.kakao.sdk.common.util.BaseResultReceiver
    public final void b(Throwable th) {
        th.getClass();
        bb5 bb5Var = (bb5) this.a;
        if (bb5Var != null) {
            bb5Var.invoke(null, th);
        }
    }

    @Override // com.kakao.sdk.common.util.BaseResultReceiver
    public final void c(Object obj) {
        bb5 bb5Var = (bb5) this.a;
        if (bb5Var != null) {
            bb5Var.invoke(obj, null);
        }
    }
}
