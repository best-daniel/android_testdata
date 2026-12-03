package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e57 extends AbstractMap implements Serializable {
    public static final p55 Y = new p55(28);
    public b57 X;
    public b57 g;
    public int d = 0;
    public int e = 0;
    public final Comparator a = Y;
    public final d57 c = new d57();
    public d57[] b = new d57[16];
    public int f = 12;

    public final d57 a(Object obj, boolean z) {
        int iCompareTo;
        d57 d57Var;
        d57 d57Var2;
        d57 d57Var3;
        d57 d57Var4;
        d57 d57Var5;
        d57 d57Var6;
        d57[] d57VarArr = this.b;
        int iHashCode = obj.hashCode();
        int i = iHashCode ^ ((iHashCode >>> 20) ^ (iHashCode >>> 12));
        int i2 = ((i >>> 7) ^ i) ^ (i >>> 4);
        boolean z2 = true;
        int length = i2 & (d57VarArr.length - 1);
        d57 d57Var7 = d57VarArr[length];
        p55 p55Var = Y;
        d57 d57Var8 = null;
        Comparator comparator = this.a;
        if (d57Var7 != null) {
            Comparable comparable = comparator == p55Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = d57Var7.f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return d57Var7;
                }
                d57 d57Var9 = iCompareTo < 0 ? d57Var7.b : d57Var7.c;
                if (d57Var9 == null) {
                    break;
                }
                d57Var7 = d57Var9;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        d57 d57Var10 = this.c;
        if (d57Var7 != null) {
            d57 d57Var11 = d57Var7;
            d57Var = new d57(d57Var11, obj, i2, d57Var10, d57Var10.e);
            if (iCompareTo < 0) {
                d57Var11.b = d57Var;
            } else {
                d57Var11.c = d57Var;
            }
            b(d57Var11, true);
        } else {
            if (comparator == p55Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            d57Var = new d57(d57Var7, obj, i2, d57Var10, d57Var10.e);
            d57VarArr[length] = d57Var;
        }
        int i3 = this.d;
        this.d = i3 + 1;
        if (i3 > this.f) {
            d57[] d57VarArr2 = this.b;
            int length2 = d57VarArr2.length;
            int i4 = length2 * 2;
            d57[] d57VarArr3 = new d57[i4];
            int i5 = 3;
            c62 c62Var = new c62(i5);
            c62 c62Var2 = new c62(i5);
            int i6 = 0;
            while (i6 < length2) {
                d57 d57Var12 = d57VarArr2[i6];
                if (d57Var12 == null) {
                    z2 = z2;
                    d57Var3 = d57Var8;
                } else {
                    d57 d57Var13 = d57Var8;
                    for (d57 d57Var14 = d57Var12; d57Var14 != null; d57Var14 = d57Var14.b) {
                        d57Var14.a = d57Var13;
                        d57Var13 = d57Var14;
                    }
                    int i7 = 0;
                    int i8 = 0;
                    while (true) {
                        if (d57Var13 != null) {
                            d57 d57Var15 = d57Var13.a;
                            d57Var13.a = d57Var8;
                            d57 d57Var16 = d57Var13.c;
                            while (true) {
                                d57 d57Var17 = d57Var16;
                                d57Var2 = d57Var15;
                                d57Var15 = d57Var17;
                                if (d57Var15 == null) {
                                    break;
                                }
                                d57Var15.a = d57Var2;
                                d57Var16 = d57Var15.b;
                            }
                        } else {
                            d57 d57Var18 = d57Var13;
                            d57Var13 = d57Var8;
                            d57Var2 = d57Var18;
                        }
                        if (d57Var13 == null) {
                            break;
                        }
                        if ((d57Var13.g & length2) == 0) {
                            i7++;
                        } else {
                            i8++;
                        }
                        d57Var13 = d57Var2;
                        z2 = z2;
                        d57Var8 = null;
                    }
                    c62Var.b = ((Integer.highestOneBit(i7) * 2) - 1) - i7;
                    c62Var.d = 0;
                    c62Var.c = 0;
                    d57 d57Var19 = null;
                    c62Var.e = null;
                    c62Var2.b = ((Integer.highestOneBit(i8) * 2) - 1) - i8;
                    c62Var2.d = 0;
                    c62Var2.c = 0;
                    c62Var2.e = null;
                    d57 d57Var20 = null;
                    while (d57Var12 != null) {
                        d57Var12.a = d57Var20;
                        d57 d57Var21 = d57Var12;
                        d57Var12 = d57Var12.b;
                        d57Var20 = d57Var21;
                    }
                    while (true) {
                        if (d57Var20 != null) {
                            d57 d57Var22 = d57Var20.a;
                            d57Var20.a = d57Var19;
                            d57 d57Var23 = d57Var20.c;
                            while (true) {
                                d57Var6 = d57Var22;
                                d57Var22 = d57Var23;
                                if (d57Var22 == null) {
                                    break;
                                }
                                d57Var22.a = d57Var6;
                                d57Var23 = d57Var22.b;
                            }
                            d57 d57Var24 = d57Var20;
                            d57Var20 = d57Var6;
                            d57Var19 = d57Var24;
                        }
                        if (d57Var19 == null) {
                            break;
                        }
                        if ((d57Var19.g & length2) == 0) {
                            c62Var.a(d57Var19);
                        } else {
                            c62Var2.a(d57Var19);
                        }
                        d57Var19 = null;
                    }
                    if (i7 > 0) {
                        d57Var4 = (d57) c62Var.e;
                        if (d57Var4.a != null) {
                            g8a.p();
                            return null;
                        }
                        d57Var3 = null;
                    } else {
                        d57Var3 = null;
                        d57Var4 = null;
                    }
                    d57VarArr3[i6] = d57Var4;
                    int i9 = i6 + length2;
                    if (i8 > 0) {
                        d57Var5 = (d57) c62Var2.e;
                        if (d57Var5.a != null) {
                            g8a.p();
                            return d57Var3;
                        }
                    } else {
                        d57Var5 = d57Var3;
                    }
                    d57VarArr3[i9] = d57Var5;
                }
                i6++;
                z2 = z2;
                d57Var8 = d57Var3;
            }
            this.b = d57VarArr3;
            this.f = (i4 / 4) + (i4 / 2);
        }
        this.e++;
        return d57Var;
    }

    public final void b(d57 d57Var, boolean z) {
        while (d57Var != null) {
            d57 d57Var2 = d57Var.b;
            d57 d57Var3 = d57Var.c;
            int i = d57Var2 != null ? d57Var2.Y : 0;
            int i2 = d57Var3 != null ? d57Var3.Y : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                d57 d57Var4 = d57Var3.b;
                d57 d57Var5 = d57Var3.c;
                int i4 = (d57Var4 != null ? d57Var4.Y : 0) - (d57Var5 != null ? d57Var5.Y : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    f(d57Var3);
                }
                e(d57Var);
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                d57 d57Var6 = d57Var2.b;
                d57 d57Var7 = d57Var2.c;
                int i5 = (d57Var6 != null ? d57Var6.Y : 0) - (d57Var7 != null ? d57Var7.Y : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    e(d57Var2);
                }
                f(d57Var);
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                d57Var.Y = i + 1;
                if (z) {
                    return;
                }
            } else {
                d57Var.Y = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            d57Var = d57Var.a;
        }
    }

    public final void c(d57 d57Var, boolean z) {
        d57 d57Var2;
        d57 d57Var3;
        int i;
        if (z) {
            d57 d57Var4 = d57Var.e;
            d57Var4.d = d57Var.d;
            d57Var.d.e = d57Var4;
            d57Var.e = null;
            d57Var.d = null;
        }
        d57 d57Var5 = d57Var.b;
        d57 d57Var6 = d57Var.c;
        d57 d57Var7 = d57Var.a;
        int i2 = 0;
        if (d57Var5 == null || d57Var6 == null) {
            if (d57Var5 != null) {
                d(d57Var, d57Var5);
                d57Var.b = null;
            } else if (d57Var6 != null) {
                d(d57Var, d57Var6);
                d57Var.c = null;
            } else {
                d(d57Var, null);
            }
            b(d57Var7, false);
            this.d--;
            this.e++;
            return;
        }
        if (d57Var5.Y > d57Var6.Y) {
            d57 d57Var8 = d57Var5.c;
            while (true) {
                d57 d57Var9 = d57Var8;
                d57Var3 = d57Var5;
                d57Var5 = d57Var9;
                if (d57Var5 == null) {
                    break;
                } else {
                    d57Var8 = d57Var5.c;
                }
            }
        } else {
            d57 d57Var10 = d57Var6.b;
            while (true) {
                d57Var2 = d57Var6;
                d57Var6 = d57Var10;
                if (d57Var6 == null) {
                    break;
                } else {
                    d57Var10 = d57Var6.b;
                }
            }
            d57Var3 = d57Var2;
        }
        c(d57Var3, false);
        d57 d57Var11 = d57Var.b;
        if (d57Var11 != null) {
            i = d57Var11.Y;
            d57Var3.b = d57Var11;
            d57Var11.a = d57Var3;
            d57Var.b = null;
        } else {
            i = 0;
        }
        d57 d57Var12 = d57Var.c;
        if (d57Var12 != null) {
            i2 = d57Var12.Y;
            d57Var3.c = d57Var12;
            d57Var12.a = d57Var3;
            d57Var.c = null;
        }
        d57Var3.Y = Math.max(i, i2) + 1;
        d(d57Var, d57Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.b, (Object) null);
        this.d = 0;
        this.e++;
        d57 d57Var = this.c;
        d57 d57Var2 = d57Var.d;
        while (d57Var2 != d57Var) {
            d57 d57Var3 = d57Var2.d;
            d57Var2.e = null;
            d57Var2.d = null;
            d57Var2 = d57Var3;
        }
        d57Var.e = d57Var;
        d57Var.d = d57Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        d57 d57VarA = null;
        if (obj != null) {
            try {
                d57VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return d57VarA != null;
    }

    public final void d(d57 d57Var, d57 d57Var2) {
        d57 d57Var3 = d57Var.a;
        d57Var.a = null;
        if (d57Var2 != null) {
            d57Var2.a = d57Var3;
        }
        if (d57Var3 == null) {
            int i = d57Var.g;
            d57[] d57VarArr = this.b;
            d57VarArr[i & (d57VarArr.length - 1)] = d57Var2;
        } else if (d57Var3.b == d57Var) {
            d57Var3.b = d57Var2;
        } else {
            d57Var3.c = d57Var2;
        }
    }

    public final void e(d57 d57Var) {
        d57 d57Var2 = d57Var.b;
        d57 d57Var3 = d57Var.c;
        d57 d57Var4 = d57Var3.b;
        d57 d57Var5 = d57Var3.c;
        d57Var.c = d57Var4;
        if (d57Var4 != null) {
            d57Var4.a = d57Var;
        }
        d(d57Var, d57Var3);
        d57Var3.b = d57Var;
        d57Var.a = d57Var3;
        int iMax = Math.max(d57Var2 != null ? d57Var2.Y : 0, d57Var4 != null ? d57Var4.Y : 0) + 1;
        d57Var.Y = iMax;
        d57Var3.Y = Math.max(iMax, d57Var5 != null ? d57Var5.Y : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        b57 b57Var = this.g;
        if (b57Var != null) {
            return b57Var;
        }
        b57 b57Var2 = new b57(this, 0);
        this.g = b57Var2;
        return b57Var2;
    }

    public final void f(d57 d57Var) {
        d57 d57Var2 = d57Var.b;
        d57 d57Var3 = d57Var.c;
        d57 d57Var4 = d57Var2.b;
        d57 d57Var5 = d57Var2.c;
        d57Var.b = d57Var5;
        if (d57Var5 != null) {
            d57Var5.a = d57Var;
        }
        d(d57Var, d57Var2);
        d57Var2.c = d57Var;
        d57Var.a = d57Var2;
        int iMax = Math.max(d57Var3 != null ? d57Var3.Y : 0, d57Var5 != null ? d57Var5.Y : 0) + 1;
        d57Var.Y = iMax;
        d57Var2.Y = Math.max(iMax, d57Var4 != null ? d57Var4.Y : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        d57 d57VarA;
        if (obj != null) {
            try {
                d57VarA = a(obj, false);
            } catch (ClassCastException unused) {
                d57VarA = null;
            }
        } else {
            d57VarA = null;
        }
        if (d57VarA != null) {
            return d57VarA.X;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        b57 b57Var = this.X;
        if (b57Var != null) {
            return b57Var;
        }
        b57 b57Var2 = new b57(this, 1);
        this.X = b57Var2;
        return b57Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            s16.u("key == null");
            return null;
        }
        d57 d57VarA = a(obj, true);
        Object obj3 = d57VarA.X;
        d57VarA.X = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        d57 d57VarA;
        if (obj != null) {
            try {
                d57VarA = a(obj, false);
            } catch (ClassCastException unused) {
                d57VarA = null;
            }
        } else {
            d57VarA = null;
        }
        if (d57VarA != null) {
            c(d57VarA, true);
        }
        if (d57VarA != null) {
            return d57VarA.X;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d;
    }
}
