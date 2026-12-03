package com.pickle.client.interpreter.binding;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ServerDocumentRejection extends Exception {
    public final String a;
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerDocumentRejection(String str, int i) {
        super(str + " (" + i + ")");
        str.getClass();
        this.a = str;
        this.b = i;
    }
}
