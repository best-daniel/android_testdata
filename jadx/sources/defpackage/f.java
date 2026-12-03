package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final e51 a;
    public static final e51 b;
    public static final e51 c;
    public static final e51 d;
    public static final e51 e;

    static {
        e51 e51Var = e51.d;
        a = tsf.r("/");
        b = tsf.r("\\");
        c = tsf.r("/\\");
        d = tsf.r(".");
        e = tsf.r("..");
    }

    public static final du8 a(du8 du8Var, du8 du8Var2, boolean z) {
        du8Var2.getClass();
        if (c(du8Var2) != -1 || du8Var2.f() != null) {
            return du8Var2;
        }
        e51 e51VarB = b(du8Var);
        if (e51VarB == null && (e51VarB = b(du8Var2)) == null) {
            e51VarB = f(du8.b);
        }
        z11 z11Var = new z11();
        z11Var.x0(du8Var.a);
        if (z11Var.b > 0) {
            z11Var.x0(e51VarB);
        }
        z11Var.x0(du8Var2.a);
        return d(z11Var, z);
    }

    public static final e51 b(du8 du8Var) {
        e51 e51Var = du8Var.a;
        e51 e51Var2 = a;
        if (e51.g(e51Var, e51Var2) != -1) {
            return e51Var2;
        }
        e51 e51Var3 = du8Var.a;
        e51 e51Var4 = b;
        if (e51.g(e51Var3, e51Var4) != -1) {
            return e51Var4;
        }
        return null;
    }

    public static final int c(du8 du8Var) {
        e51 e51Var = du8Var.a;
        if (e51Var.d() != 0) {
            if (e51Var.i(0) != 47) {
                if (e51Var.i(0) == 92) {
                    if (e51Var.d() > 2 && e51Var.i(1) == 92) {
                        e51 e51Var2 = b;
                        e51Var2.getClass();
                        int iF = e51Var.f(e51Var2.h(), 2);
                        return iF == -1 ? e51Var.d() : iF;
                    }
                } else if (e51Var.d() > 2 && e51Var.i(1) == 58 && e51Var.i(2) == 92) {
                    char cI = (char) e51Var.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110 A[EDGE_INSN: B:98:0x0110->B:81:0x0110 BREAK  A[LOOP:1: B:53:0x00ab->B:112:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00fe A[SYNTHETIC] */
    public static final du8 d(z11 z11Var, boolean z) throws EOFException {
        e51 e51Var;
        long j;
        char cU;
        boolean z2;
        ArrayList arrayList;
        boolean zQ;
        e51 e51Var2;
        int size;
        int i;
        long jW;
        e51 e51VarJ;
        e51 e51Var3;
        z11 z11Var2 = new z11();
        e51 e51VarE = null;
        int i2 = 0;
        while (true) {
            if (!z11Var.n(0L, a)) {
                e51Var = b;
                if (!z11Var.n(0L, e51Var)) {
                    break;
                }
            }
            byte b2 = z11Var.readByte();
            if (e51VarE == null) {
                e51VarE = e(b2);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && rg6.d(e51VarE, e51Var);
        e51 e51Var4 = c;
        if (z3) {
            e51VarE.getClass();
            z11Var2.x0(e51VarE);
            z11Var2.x0(e51VarE);
        } else {
            if (i2 <= 0) {
                long jW2 = z11Var.w(e51Var4);
                if (e51VarE == null) {
                    e51VarE = jW2 == -1 ? f(du8.b) : e(z11Var.u(jW2));
                }
                if (rg6.d(e51VarE, e51Var) && z11Var.b >= 2) {
                    j = -1;
                    if (z11Var.u(1L) == 58 && (('a' <= (cU = (char) z11Var.u(0L)) && cU < '{') || ('A' <= cU && cU < '['))) {
                        if (jW2 == 2) {
                            z11Var2.i0(z11Var, 3L);
                        } else {
                            z11Var2.i0(z11Var, 2L);
                        }
                    }
                }
                if (z11Var2.b > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zQ = z11Var.q();
                    e51Var2 = d;
                    if (!zQ) {
                        break;
                    }
                    jW = z11Var.w(e51Var4);
                    if (jW == j) {
                        e51VarJ = z11Var.j(z11Var.b);
                    } else {
                        e51VarJ = z11Var.j(jW);
                        z11Var.readByte();
                    }
                    e51Var3 = e;
                    if (rg6.d(e51VarJ, e51Var3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || rg6.d(jv2.W(arrayList), e51Var3)))) {
                                arrayList.add(e51VarJ);
                            } else if (!z3 || arrayList.size() != 1) {
                                ov2.G(arrayList);
                            }
                        }
                    } else if (rg6.d(e51VarJ, e51Var2) && !rg6.d(e51VarJ, e51.d)) {
                        arrayList.add(e51VarJ);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        z11Var2.x0(e51VarE);
                    }
                    z11Var2.x0((e51) arrayList.get(i));
                }
                if (z11Var2.b == 0) {
                    z11Var2.x0(e51Var2);
                }
                return new du8(z11Var2.j(z11Var2.b));
            }
            e51VarE.getClass();
            z11Var2.x0(e51VarE);
        }
        j = -1;
        if (z11Var2.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zQ = z11Var.q();
            e51Var2 = d;
            if (!zQ) {
                break;
                break;
            }
            jW = z11Var.w(e51Var4);
            if (jW == j) {
                e51VarJ = z11Var.j(z11Var.b);
            } else {
                e51VarJ = z11Var.j(jW);
                z11Var.readByte();
            }
            e51Var3 = e;
            if (rg6.d(e51VarJ, e51Var3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(e51VarJ);
            } else if (rg6.d(e51VarJ, e51Var2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                z11Var2.x0(e51VarE);
            }
            z11Var2.x0((e51) arrayList.get(i));
        }
        if (z11Var2.b == 0) {
            z11Var2.x0(e51Var2);
        }
        return new du8(z11Var2.j(z11Var2.b));
    }

    public static final e51 e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        oq3.n(oe9.j(b2, "not a directory separator: "));
        return null;
    }

    public static final e51 f(String str) {
        if (rg6.d(str, "/")) {
            return a;
        }
        if (rg6.d(str, "\\")) {
            return b;
        }
        oq3.n(ch0.i("not a directory separator: ", str));
        return null;
    }
}
