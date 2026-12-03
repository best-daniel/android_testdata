package androidx.sqlite.driver.bundled;

import dalvik.annotation.optimization.FastNative;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class BundledSQLiteStatementKt {
    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindBlob(long j, int i, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindDouble(long j, int i, double d);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindLong(long j, int i, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindNull(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeBindText(long j, int i, String str);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClearBindings(long j);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native void nativeClose(long j);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native byte[] nativeGetBlob(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native int nativeGetColumnCount(long j);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native String nativeGetColumnName(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native int nativeGetColumnType(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native double nativeGetDouble(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native long nativeGetLong(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @FastNative
    public static final native String nativeGetText(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeReset(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean nativeStep(long j);
}
