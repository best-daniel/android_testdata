package com.pickle.client.mirror;

import defpackage.ub2;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ChatMirrorStoreError extends Exception {
    public final ub2 a;

    public ChatMirrorStoreError(ub2 ub2Var) {
        super(ub2Var.name());
        this.a = ub2Var;
    }
}
