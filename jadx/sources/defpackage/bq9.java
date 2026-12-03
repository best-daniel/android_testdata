package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bq9 extends i66 {
    public static final Object[] Y;
    public static final bq9 Z;
    public final transient int X;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int g;

    static {
        Object[] objArr = new Object[0];
        Y = objArr;
        Z = new bq9(0, 0, 0, objArr, objArr);
    }

    public bq9(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.d = objArr;
        this.e = i;
        this.f = objArr2;
        this.g = i2;
        this.X = i3;
    }

    @Override // defpackage.u56
    public final int c(int i, Object[] objArr) {
        Object[] objArr2 = this.d;
        int i2 = this.X;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.u56, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f;
            if (objArr.length != 0) {
                int iK = old.k(obj);
                while (true) {
                    int i = iK & this.g;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iK = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.u56
    public final Object[] f() {
        return this.d;
    }

    @Override // defpackage.u56
    public final int h() {
        return this.X;
    }

    @Override // defpackage.i66, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // defpackage.u56
    public final int i() {
        return 0;
    }

    @Override // defpackage.u56
    public final boolean j() {
        return false;
    }

    @Override // defpackage.u56
    /* JADX INFO: renamed from: l */
    public final oic iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.i66
    public final b66 q() {
        return b66.n(this.X, this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.X;
    }
}
