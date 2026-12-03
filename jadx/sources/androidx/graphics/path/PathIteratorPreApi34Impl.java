package androidx.graphics.path;

import android.graphics.Path;
import dalvik.annotation.optimization.FastNative;
import defpackage.hh3;
import defpackage.iu8;
import defpackage.ju8;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PathIteratorPreApi34Impl extends iu8 {
    public final long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathIteratorPreApi34Impl(Path path, int i) {
        super(path, i);
        if (i == 0) {
            throw null;
        }
        this.c = createInternalPathIterator(path, hh3.B(i), 2.0E-4f);
    }

    private final native long createInternalPathIterator(Path path, int i, float f);

    private final native void destroyInternalPathIterator(long j);

    @FastNative
    private final native boolean internalPathIteratorHasNext(long j);

    @FastNative
    private final native int internalPathIteratorNext(long j, float[] fArr, int i);

    @FastNative
    private final native int internalPathIteratorPeek(long j);

    @FastNative
    private final native int internalPathIteratorRawSize(long j);

    @FastNative
    private final native int internalPathIteratorSize(long j);

    @Override // defpackage.iu8
    public final boolean a() {
        return internalPathIteratorHasNext(this.c);
    }

    @Override // defpackage.iu8
    public final int b(float[] fArr) {
        return ju8.a[internalPathIteratorNext(this.c, fArr, 0)];
    }

    public final void finalize() {
        destroyInternalPathIterator(this.c);
    }
}
