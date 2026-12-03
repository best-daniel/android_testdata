package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ao8 implements js7 {
    public final Function1 a;
    public final y2c b;
    public final v2c c;
    public final eq8 d;
    public final float e;

    public ao8(Function1 function1, y2c y2cVar, v2c v2cVar, eq8 eq8Var, float f) {
        this.a = function1;
        this.b = y2cVar;
        this.c = v2cVar;
        this.d = eq8Var;
        this.e = f;
    }

    public static final int j(int i, ao8 ao8Var, int i2, int i3, p09 p09Var, p09 p09Var2) {
        return Math.max(Math.round(((i2 - p09Var2.b) / 2.0f) * 1.0f) + i, (p09Var != null ? p09Var.b : 0) / 2);
    }

    @Override // defpackage.js7
    public final int a(ig6 ig6Var, List list, int i) {
        return h(ig6Var, list, i, new uj3(19));
    }

    public final int b(p24 p24Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        int[] iArr = {i7, i3, i4, dcf.d(i6, f, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i5 = Math.max(i5, iArr[i9]);
        }
        eq8 eq8Var = this.d;
        float fK0 = p24Var.k0(eq8Var.d());
        return dd3.f(Math.max(i, Math.max(i2, qr7.o(dcf.c(fK0, Math.max(fK0, i6 / 2.0f), f) + i5 + p24Var.k0(eq8Var.a())))) + i8, j);
    }

    public final int c(p24 p24Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, dcf.d(i6, f, 0))) + i + i2;
        eq8 eq8Var = this.d;
        vv6 vv6Var = vv6.a;
        return dd3.g(Math.max(iMax, qr7.o((i6 + p24Var.k0(eq8Var.c(vv6Var) + eq8Var.b(vv6Var))) * f)), j);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v17 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.js7
    public final defpackage.ks7 d(defpackage.ls7 r44, java.util.List r45, long r46) {
        /*
            Method dump skipped, instruction units count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao8.d(ls7, java.util.List, long):ks7");
    }

    public final int e(ig6 ig6Var, List list, int i, bb5 bb5Var) {
        Object obj;
        int i2;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        ao8 ao8Var = this;
        float fInvoke = ao8Var.c.invoke();
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (rg6.d(a4f.h((fs7) obj), "Leading")) {
                break;
            }
            i3++;
        }
        fs7 fs7Var = (fs7) obj;
        if (fs7Var != null) {
            i2 = a4f.i(i, fs7Var.u(Integer.MAX_VALUE));
            iIntValue = ((Number) bb5Var.invoke(fs7Var, Integer.valueOf(i))).intValue();
        } else {
            i2 = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (rg6.d(a4f.h((fs7) obj2), "Trailing")) {
                break;
            }
            i4++;
        }
        fs7 fs7Var2 = (fs7) obj2;
        if (fs7Var2 != null) {
            i2 = a4f.i(i2, fs7Var2.u(Integer.MAX_VALUE));
            iIntValue2 = ((Number) bb5Var.invoke(fs7Var2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i5);
            if (rg6.d(a4f.h((fs7) obj3), "Label")) {
                break;
            }
            i5++;
        }
        Object obj8 = (fs7) obj3;
        int iIntValue5 = obj8 != null ? ((Number) bb5Var.invoke(obj8, Integer.valueOf(dcf.d(i2, fInvoke, i)))).intValue() : 0;
        int size4 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i6);
            if (rg6.d(a4f.h((fs7) obj4), "Prefix")) {
                break;
            }
            i6++;
        }
        fs7 fs7Var3 = (fs7) obj4;
        if (fs7Var3 != null) {
            iIntValue3 = ((Number) bb5Var.invoke(fs7Var3, Integer.valueOf(i2))).intValue();
            i2 = a4f.i(i2, fs7Var3.u(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i7);
            if (rg6.d(a4f.h((fs7) obj5), "Suffix")) {
                break;
            }
            i7++;
        }
        fs7 fs7Var4 = (fs7) obj5;
        if (fs7Var4 != null) {
            iIntValue4 = ((Number) bb5Var.invoke(fs7Var4, Integer.valueOf(i2))).intValue();
            i2 = a4f.i(i2, fs7Var4.u(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj9 = list.get(i8);
            if (rg6.d(a4f.h((fs7) obj9), "TextField")) {
                int iIntValue6 = ((Number) bb5Var.invoke(obj9, Integer.valueOf(i2))).intValue();
                int size7 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i9);
                    if (rg6.d(a4f.h((fs7) obj6), "Hint")) {
                        break;
                    }
                    i9++;
                }
                Object obj10 = (fs7) obj6;
                int iIntValue7 = obj10 != null ? ((Number) bb5Var.invoke(obj10, Integer.valueOf(i2))).intValue() : 0;
                int size8 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i10);
                    if (rg6.d(a4f.h((fs7) obj7), "Supporting")) {
                        break;
                    }
                    i10++;
                }
                Object obj11 = (fs7) obj7;
                return ao8Var.b(ig6Var, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) bb5Var.invoke(obj11, Integer.valueOf(i))).intValue() : 0, dd3.b(0, 0, 0, 0, 15), fInvoke);
            }
            i8++;
            iIntValue4 = iIntValue4;
            ao8Var = this;
            iIntValue3 = iIntValue3;
        }
        l67.b("Collection contains no element matching the predicate.");
        rr3.d();
        return 0;
    }

    @Override // defpackage.js7
    public final int f(ig6 ig6Var, List list, int i) {
        return h(ig6Var, list, i, new uj3(21));
    }

    @Override // defpackage.js7
    public final int g(ig6 ig6Var, List list, int i) {
        return e(ig6Var, list, i, new uj3(20));
    }

    public final int h(ig6 ig6Var, List list, int i, bb5 bb5Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (rg6.d(a4f.h((fs7) obj7), "TextField")) {
                int iIntValue = ((Number) bb5Var.invoke(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (rg6.d(a4f.h((fs7) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                fs7 fs7Var = (fs7) obj2;
                int iIntValue2 = fs7Var != null ? ((Number) bb5Var.invoke(fs7Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (rg6.d(a4f.h((fs7) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                fs7 fs7Var2 = (fs7) obj3;
                int iIntValue3 = fs7Var2 != null ? ((Number) bb5Var.invoke(fs7Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (rg6.d(a4f.h((fs7) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                fs7 fs7Var3 = (fs7) obj4;
                int iIntValue4 = fs7Var3 != null ? ((Number) bb5Var.invoke(fs7Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (rg6.d(a4f.h((fs7) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                fs7 fs7Var4 = (fs7) obj5;
                int iIntValue5 = fs7Var4 != null ? ((Number) bb5Var.invoke(fs7Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (rg6.d(a4f.h((fs7) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                fs7 fs7Var5 = (fs7) obj6;
                int iIntValue6 = fs7Var5 != null ? ((Number) bb5Var.invoke(fs7Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (rg6.d(a4f.h((fs7) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                fs7 fs7Var6 = (fs7) obj;
                return c(ig6Var, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, fs7Var6 != null ? ((Number) bb5Var.invoke(fs7Var6, Integer.valueOf(i))).intValue() : 0, dd3.b(0, 0, 0, 0, 15), this.c.invoke());
            }
        }
        l67.b("Collection contains no element matching the predicate.");
        rr3.d();
        return 0;
    }

    @Override // defpackage.js7
    public final int i(ig6 ig6Var, List list, int i) {
        return e(ig6Var, list, i, new uj3(18));
    }
}
