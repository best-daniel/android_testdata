package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e6d extends d6d {
    public static final e6d Y = new e6d(new Object[0]);
    public final transient Object[] X;

    public e6d(Object[] objArr) {
        super(0);
        this.X = objArr;
    }

    @Override // defpackage.d6d, defpackage.a6d
    public final int a(Object[] objArr) {
        System.arraycopy(this.X, 0, objArr, 0, 0);
        return 0;
    }

    @Override // defpackage.a6d
    public final int c() {
        return 0;
    }

    @Override // defpackage.a6d
    public final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ymf.a(i, 0);
        Object obj = this.X[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.a6d
    public final Object[] h() {
        return this.X;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
