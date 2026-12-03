package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dab extends v3 {
    public static final dab b = new dab(new Object[0]);
    public final Object[] a;

    public dab(Object[] objArr) {
        this.a = objArr;
    }

    @Override // defpackage.z1
    public final int a() {
        return this.a.length;
    }

    @Override // defpackage.v3
    public final v3 c(int i, Object obj) {
        Object[] objArr = this.a;
        x7f.c(i, objArr.length);
        if (i == objArr.length) {
            return f(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            x40.p(0, i, 6, objArr, objArr2);
            x40.n(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new dab(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        x40.n(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new sx8(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.v3
    public final v3 f(Object obj) {
        Object[] objArr = this.a;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new dab(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new sx8(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.a;
        x7f.b(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.v3
    public final v3 h(Collection collection) {
        Object[] objArr = this.a;
        if (collection.size() + objArr.length > 32) {
            tx8 tx8VarI = i();
            tx8VarI.addAll(collection);
            return tx8VarI.f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new dab(objArrCopyOf);
    }

    @Override // defpackage.v3
    public final tx8 i() {
        return new tx8(this, null, this.a, 0);
    }

    @Override // defpackage.a3, java.util.List
    public final int indexOf(Object obj) {
        return x40.B(this.a, obj);
    }

    @Override // defpackage.v3
    public final v3 l(u3 u3Var) {
        Object[] objArr = this.a;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) u3Var.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? b : new dab(x40.r(objArrCopyOf, 0, length));
    }

    @Override // defpackage.a3, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.a;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.a3, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.a;
        x7f.c(i, objArr.length);
        return new c21(objArr, i, objArr.length);
    }

    @Override // defpackage.v3
    public final v3 n(int i) {
        Object[] objArr = this.a;
        x7f.b(i, objArr.length);
        if (objArr.length == 1) {
            return b;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        x40.n(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new dab(objArrCopyOf);
    }

    @Override // defpackage.v3
    public final v3 o(int i, Object obj) {
        Object[] objArr = this.a;
        x7f.b(i, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new dab(objArrCopyOf);
    }
}
