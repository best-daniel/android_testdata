package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i66 extends u56 implements Set {
    public static final /* synthetic */ int c = 0;
    public transient b66 b;

    public static int n(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            crf.c("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static i66 o(int i, Object... objArr) {
        if (i == 0) {
            return bq9.Z;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new x7b(obj);
        }
        int iN = n(i);
        Object[] objArr2 = new Object[iN];
        int i2 = iN - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                s16.u(oe9.j(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iJ = old.j(iHashCode);
            while (true) {
                int i6 = iJ & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iJ++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new x7b(obj4);
        }
        if (n(i4) < iN / 2) {
            return o(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new bq9(i3, i2, i4, objArr, objArr2);
    }

    public static i66 p(Collection collection) {
        if ((collection instanceof i66) && !(collection instanceof SortedSet)) {
            i66 i66Var = (i66) collection;
            if (!i66Var.j()) {
                return i66Var;
            }
        }
        Object[] array = collection.toArray();
        return o(array.length, array);
    }

    public static i66 s(Object obj, Object obj2) {
        return o(2, obj, obj2);
    }

    public static i66 t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        crf.c("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return o(length, objArr2);
    }

    public static void u(String str) {
        new x7b(str);
    }

    @Override // defpackage.u56
    public b66 a() {
        b66 b66Var = this.b;
        if (b66Var != null) {
            return b66Var;
        }
        b66 b66VarQ = q();
        this.b = b66VarQ;
        return b66VarQ;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof i66) && r() && ((i66) obj).r() && hashCode() != obj.hashCode()) {
            return false;
        }
        return pxe.d(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return pxe.g(this);
    }

    public b66 q() {
        Object[] array = toArray(u56.a);
        f45 f45Var = b66.b;
        return b66.n(array.length, array);
    }

    public boolean r() {
        return this instanceof bq9;
    }
}
