package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class go7 implements Map, Serializable, bq6 {
    public static final go7 B1;
    public boolean A1;
    public int X;
    public int Y;
    public ho7 Z;
    public Object[] a;
    public Object[] b;
    public int[] c;
    public int[] d;
    public int e;
    public int f;
    public int g;
    public io7 y1;
    public ho7 z1;

    static {
        go7 go7Var = new go7(0);
        go7Var.A1 = true;
        B1 = go7Var;
    }

    public go7(int i) {
        if (i < 0) {
            oq3.n("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.a = objArr;
        this.b = null;
        this.c = iArr;
        this.d = new int[iHighestOneBit];
        this.e = 2;
        this.f = 0;
        this.g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.e * 2;
            int length = this.d.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.d;
                int i4 = iArr[i];
                if (i4 == 0) {
                    int i5 = this.f;
                    Object[] objArr = this.a;
                    if (i5 >= objArr.length) {
                        f(1);
                        break;
                    }
                    int i6 = i5 + 1;
                    this.f = i6;
                    objArr[i5] = obj;
                    this.c[i5] = i;
                    iArr[i] = i6;
                    this.Y++;
                    this.X++;
                    if (i3 > this.e) {
                        this.e = i3;
                    }
                    return i5;
                }
                if (rg6.d(this.a[i4 - 1], obj)) {
                    return -i4;
                }
                i3++;
                if (i3 > i2) {
                    k(this.d.length * 2);
                    break;
                }
                i = i == 0 ? this.d.length - 1 : i - 1;
            }
        }
    }

    public final go7 b() {
        c();
        this.A1 = true;
        if (this.Y > 0) {
            return this;
        }
        go7 go7Var = B1;
        go7Var.getClass();
        return go7Var;
    }

    public final void c() {
        if (this.A1) {
            s16.e();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.f - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.c;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.d[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        v7f.d(this.a, 0, this.f);
        Object[] objArr = this.b;
        if (objArr != null) {
            v7f.d(objArr, 0, this.f);
        }
        this.Y = 0;
        this.f = 0;
        this.X++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.c;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.a;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.d[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        v7f.d(this.a, i3, i);
        if (objArr != null) {
            v7f.d(objArr, i3, this.f);
        }
        this.f = i3;
    }

    public final boolean e(Collection collection) {
        boolean zD;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iG = g(entry.getKey());
                    if (iG < 0) {
                        zD = false;
                    } else {
                        Object[] objArr = this.b;
                        objArr.getClass();
                        zD = rg6.d(objArr[iG], entry.getValue());
                    }
                    if (!zD) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ho7 ho7Var = this.z1;
        if (ho7Var != null) {
            return ho7Var;
        }
        ho7 ho7Var2 = new ho7(this, 0);
        this.z1 = ho7Var2;
        return ho7Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.Y == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.a;
        int length = objArr.length;
        int i2 = this.f;
        int i3 = length - i2;
        int i4 = i2 - this.Y;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.a = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.b;
            this.b = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.c = Arrays.copyOf(this.c, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.d.length) {
                k(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.e;
        while (true) {
            int i3 = this.d[i];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (rg6.d(this.a[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.d.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i = this.f;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.c[i] >= 0) {
                Object[] objArr = this.b;
                objArr.getClass();
                if (rg6.d(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        do7 do7Var = new do7(this, 0);
        int i = 0;
        while (do7Var.hasNext()) {
            int i2 = do7Var.a;
            go7 go7Var = (go7) do7Var.d;
            if (i2 >= go7Var.f) {
                g8a.t();
                return 0;
            }
            do7Var.a = i2 + 1;
            do7Var.b = i2;
            Object obj = go7Var.a[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = go7Var.b;
            objArr.getClass();
            Object obj2 = objArr[do7Var.b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            do7Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.g;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.Y == 0;
    }

    public final void k(int i) {
        int[] iArr;
        this.X++;
        int i2 = 0;
        if (this.f > this.Y) {
            d(false);
        }
        this.d = new int[i];
        this.g = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.f) {
            int i3 = i2 + 1;
            int i4 = i(this.a[i2]);
            int i5 = this.e;
            while (true) {
                iArr = this.d;
                if (iArr[i4] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    oq3.j("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                i4 = i4 == 0 ? iArr.length - 1 : i4 - 1;
            }
            iArr[i4] = i3;
            this.c[i2] = i4;
            i2 = i3;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        ho7 ho7Var = this.Z;
        if (ho7Var != null) {
            return ho7Var;
        }
        ho7 ho7Var2 = new ho7(this, 1);
        this.Z = ho7Var2;
        return ho7Var2;
    }

    public final void l(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Object[] objArr = this.a;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.b;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.c[i];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.d.length - 1 : length - 1;
                int[] iArr2 = this.d;
                i2 = iArr2[length];
                i6++;
                if (i6 > this.e) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = i(this.a[i3]) - length;
                    iArr = this.d;
                }
            } while ((i4 & (iArr.length - 1)) < i6);
            iArr[i5] = i2;
            this.c[i3] = i5;
        }
        this.c[i] = -1;
        this.Y--;
        this.X++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.b;
        if (objArr == null) {
            int length = this.a.length;
            if (length < 0) {
                oq3.n("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.b = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.b;
            if (objArr == null) {
                int length = this.a.length;
                if (length < 0) {
                    oq3.n("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.b = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!rg6.d(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        Object obj2 = objArr[iG];
        l(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.Y;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.Y * 3) + 2);
        sb.append("{");
        int i = 0;
        do7 do7Var = new do7(this, 0);
        while (do7Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = do7Var.a;
            go7 go7Var = (go7) do7Var.d;
            if (i2 >= go7Var.f) {
                g8a.t();
                return null;
            }
            do7Var.a = i2 + 1;
            do7Var.b = i2;
            Object obj = go7Var.a[i2];
            if (obj == go7Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = go7Var.b;
            objArr.getClass();
            Object obj2 = objArr[do7Var.b];
            if (obj2 == go7Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            do7Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        io7 io7Var = this.y1;
        if (io7Var != null) {
            return io7Var;
        }
        io7 io7Var2 = new io7(this, 0);
        this.y1 = io7Var2;
        return io7Var2;
    }

    public go7() {
        this(8);
    }
}
