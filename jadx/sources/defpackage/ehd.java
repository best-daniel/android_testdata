package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ehd extends nbd {
    public final transient Object[] X;
    public final transient int Y;
    public final transient int Z;

    public ehd(Object[] objArr, int i, int i2) {
        super(1);
        this.X = objArr;
        this.Y = i;
        this.Z = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        e50.d(i, this.Z);
        Object obj = this.X[i + i + this.Y];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Z;
    }
}
