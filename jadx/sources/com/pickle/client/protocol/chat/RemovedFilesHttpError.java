package com.pickle.client.protocol.chat;

import defpackage.oe9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class RemovedFilesHttpError extends Exception {
    public final int a;
    public final double b;

    public RemovedFilesHttpError(int i, double d) {
        super(oe9.j(i, "http "));
        this.a = i;
        this.b = d;
    }
}
