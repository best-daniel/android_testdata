package com.pickle.client.protocol.support;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TransportError extends Exception {
    public final String a;
    public final String b;
    public final Integer c;

    public TransportError(String str, String str2, Integer num) {
        super(str2 == null ? str : str2);
        this.a = str;
        this.b = str2;
        this.c = num;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.b;
    }

    public /* synthetic */ TransportError(String str, String str2, Integer num, int i) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num);
    }
}
