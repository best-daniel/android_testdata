package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gke extends a9e {
    public static final Object[] B1;
    public static final gke C1;
    public final transient int A1;
    public final transient Object[] Y;
    public final transient int Z;
    public final transient Object[] y1;
    public final transient int z1;

    static {
        Object[] objArr = new Object[0];
        B1 = objArr;
        C1 = new gke(0, 0, 0, objArr, objArr);
    }

    public gke(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(4);
        this.Y = objArr;
        this.Z = i;
        this.y1 = objArr2;
        this.z1 = i2;
        this.A1 = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.y1;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i = iRotateLeft & this.z1;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i + 1;
        }
    }

    @Override // defpackage.a9e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.Z;
    }

    @Override // defpackage.a6d
    public final int i(Object[] objArr) {
        Object[] objArr2 = this.Y;
        int i = this.A1;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return u().listIterator(0);
    }

    @Override // defpackage.a6d
    public final int j() {
        return this.A1;
    }

    @Override // defpackage.a6d
    public final int n() {
        return 0;
    }

    @Override // defpackage.a6d
    public final oic p() {
        return u().listIterator(0);
    }

    @Override // defpackage.a6d
    public final Object[] q() {
        return this.Y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A1;
    }

    @Override // defpackage.a9e
    public final n6e v() {
        return n6e.u(this.A1, this.Y);
    }
}
