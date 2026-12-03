package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i57 extends AbstractMap implements Serializable {
    public static final p55 Y = new p55(29);
    public g57 X;
    public final boolean b;
    public h57 c;
    public final h57 f;
    public g57 g;
    public int d = 0;
    public int e = 0;
    public final Comparator a = Y;

    public i57(boolean z) {
        this.b = z;
        this.f = new h57(z);
    }

    public final h57 a(Object obj, boolean z) {
        int iCompareTo;
        h57 h57Var;
        h57 h57Var2 = this.c;
        p55 p55Var = Y;
        Comparator comparator = this.a;
        if (h57Var2 != null) {
            Comparable comparable = comparator == p55Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = h57Var2.f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return h57Var2;
                }
                h57 h57Var3 = iCompareTo < 0 ? h57Var2.b : h57Var2.c;
                if (h57Var3 == null) {
                    break;
                }
                h57Var2 = h57Var3;
            }
        } else {
            iCompareTo = 0;
        }
        h57 h57Var4 = h57Var2;
        if (!z) {
            return null;
        }
        h57 h57Var5 = this.f;
        if (h57Var4 != null) {
            h57Var = new h57(this.b, h57Var4, obj, h57Var5, h57Var5.e);
            if (iCompareTo < 0) {
                h57Var4.b = h57Var;
            } else {
                h57Var4.c = h57Var;
            }
            b(h57Var4, true);
        } else {
            if (comparator == p55Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            h57Var = new h57(this.b, h57Var4, obj, h57Var5, h57Var5.e);
            this.c = h57Var;
        }
        this.d++;
        this.e++;
        return h57Var;
    }

    public final void b(h57 h57Var, boolean z) {
        while (h57Var != null) {
            h57 h57Var2 = h57Var.b;
            h57 h57Var3 = h57Var.c;
            int i = h57Var2 != null ? h57Var2.Y : 0;
            int i2 = h57Var3 != null ? h57Var3.Y : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                h57 h57Var4 = h57Var3.b;
                h57 h57Var5 = h57Var3.c;
                int i4 = (h57Var4 != null ? h57Var4.Y : 0) - (h57Var5 != null ? h57Var5.Y : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(h57Var);
                } else {
                    f(h57Var3);
                    e(h57Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                h57 h57Var6 = h57Var2.b;
                h57 h57Var7 = h57Var2.c;
                int i5 = (h57Var6 != null ? h57Var6.Y : 0) - (h57Var7 != null ? h57Var7.Y : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(h57Var);
                } else {
                    e(h57Var2);
                    f(h57Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                h57Var.Y = i + 1;
                if (z) {
                    return;
                }
            } else {
                h57Var.Y = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            h57Var = h57Var.a;
        }
    }

    public final void c(h57 h57Var, boolean z) {
        h57 h57Var2;
        h57 h57Var3;
        int i;
        if (z) {
            h57 h57Var4 = h57Var.e;
            h57Var4.d = h57Var.d;
            h57Var.d.e = h57Var4;
        }
        h57 h57Var5 = h57Var.b;
        h57 h57Var6 = h57Var.c;
        h57 h57Var7 = h57Var.a;
        int i2 = 0;
        if (h57Var5 == null || h57Var6 == null) {
            if (h57Var5 != null) {
                d(h57Var, h57Var5);
                h57Var.b = null;
            } else if (h57Var6 != null) {
                d(h57Var, h57Var6);
                h57Var.c = null;
            } else {
                d(h57Var, null);
            }
            b(h57Var7, false);
            this.d--;
            this.e++;
            return;
        }
        if (h57Var5.Y > h57Var6.Y) {
            h57 h57Var8 = h57Var5.c;
            while (true) {
                h57 h57Var9 = h57Var8;
                h57Var3 = h57Var5;
                h57Var5 = h57Var9;
                if (h57Var5 == null) {
                    break;
                } else {
                    h57Var8 = h57Var5.c;
                }
            }
        } else {
            h57 h57Var10 = h57Var6.b;
            while (true) {
                h57Var2 = h57Var6;
                h57Var6 = h57Var10;
                if (h57Var6 == null) {
                    break;
                } else {
                    h57Var10 = h57Var6.b;
                }
            }
            h57Var3 = h57Var2;
        }
        c(h57Var3, false);
        h57 h57Var11 = h57Var.b;
        if (h57Var11 != null) {
            i = h57Var11.Y;
            h57Var3.b = h57Var11;
            h57Var11.a = h57Var3;
            h57Var.b = null;
        } else {
            i = 0;
        }
        h57 h57Var12 = h57Var.c;
        if (h57Var12 != null) {
            i2 = h57Var12.Y;
            h57Var3.c = h57Var12;
            h57Var12.a = h57Var3;
            h57Var.c = null;
        }
        h57Var3.Y = Math.max(i, i2) + 1;
        d(h57Var, h57Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.c = null;
        this.d = 0;
        this.e++;
        h57 h57Var = this.f;
        h57Var.e = h57Var;
        h57Var.d = h57Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        h57 h57VarA = null;
        if (obj != null) {
            try {
                h57VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return h57VarA != null;
    }

    public final void d(h57 h57Var, h57 h57Var2) {
        h57 h57Var3 = h57Var.a;
        h57Var.a = null;
        if (h57Var2 != null) {
            h57Var2.a = h57Var3;
        }
        if (h57Var3 == null) {
            this.c = h57Var2;
        } else if (h57Var3.b == h57Var) {
            h57Var3.b = h57Var2;
        } else {
            h57Var3.c = h57Var2;
        }
    }

    public final void e(h57 h57Var) {
        h57 h57Var2 = h57Var.b;
        h57 h57Var3 = h57Var.c;
        h57 h57Var4 = h57Var3.b;
        h57 h57Var5 = h57Var3.c;
        h57Var.c = h57Var4;
        if (h57Var4 != null) {
            h57Var4.a = h57Var;
        }
        d(h57Var, h57Var3);
        h57Var3.b = h57Var;
        h57Var.a = h57Var3;
        int iMax = Math.max(h57Var2 != null ? h57Var2.Y : 0, h57Var4 != null ? h57Var4.Y : 0) + 1;
        h57Var.Y = iMax;
        h57Var3.Y = Math.max(iMax, h57Var5 != null ? h57Var5.Y : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        g57 g57Var = this.g;
        if (g57Var != null) {
            return g57Var;
        }
        g57 g57Var2 = new g57(this, 0);
        this.g = g57Var2;
        return g57Var2;
    }

    public final void f(h57 h57Var) {
        h57 h57Var2 = h57Var.b;
        h57 h57Var3 = h57Var.c;
        h57 h57Var4 = h57Var2.b;
        h57 h57Var5 = h57Var2.c;
        h57Var.b = h57Var5;
        if (h57Var5 != null) {
            h57Var5.a = h57Var;
        }
        d(h57Var, h57Var2);
        h57Var2.c = h57Var;
        h57Var.a = h57Var2;
        int iMax = Math.max(h57Var3 != null ? h57Var3.Y : 0, h57Var5 != null ? h57Var5.Y : 0) + 1;
        h57Var.Y = iMax;
        h57Var2.Y = Math.max(iMax, h57Var4 != null ? h57Var4.Y : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        h57 h57VarA;
        if (obj != null) {
            try {
                h57VarA = a(obj, false);
            } catch (ClassCastException unused) {
                h57VarA = null;
            }
        } else {
            h57VarA = null;
        }
        if (h57VarA != null) {
            return h57VarA.X;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        g57 g57Var = this.X;
        if (g57Var != null) {
            return g57Var;
        }
        g57 g57Var2 = new g57(this, 1);
        this.X = g57Var2;
        return g57Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            s16.u("key == null");
            return null;
        }
        if (obj2 == null && !this.b) {
            s16.u("value == null");
            return null;
        }
        h57 h57VarA = a(obj, true);
        Object obj3 = h57VarA.X;
        h57VarA.X = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        h57 h57VarA;
        if (obj != null) {
            try {
                h57VarA = a(obj, false);
            } catch (ClassCastException unused) {
                h57VarA = null;
            }
        } else {
            h57VarA = null;
        }
        if (h57VarA != null) {
            c(h57VarA, true);
        }
        if (h57VarA != null) {
            return h57VarA.X;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d;
    }
}
