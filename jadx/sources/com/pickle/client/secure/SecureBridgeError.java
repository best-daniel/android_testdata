package com.pickle.client.secure;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SecureBridgeError extends Exception {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public final String b;

    public SecureBridgeError(String str, String str2) {
        super(str2);
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.b;
    }
}
