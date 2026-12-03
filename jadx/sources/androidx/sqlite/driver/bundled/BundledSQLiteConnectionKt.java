package androidx.sqlite.driver.bundled;

import dalvik.annotation.optimization.FastNative;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class BundledSQLiteConnectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClose(long j);

    @FastNative
    private static final native boolean nativeInTransaction(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeLoadExtension(long j, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long nativePrepare(long j, String str);
}
