package defpackage;

import android.content.Context;
import androidx.media3.common.ParserException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fy0 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ff  */
    public static k8 a(String str, vz9 vz9Var) {
        k8 k8Var;
        Object ev9Var;
        u7 s7Var;
        String strD = ((v8) vz9Var.b).d.d(ch0.i("account.state.", str));
        if (strD != null) {
            i8 i8Var = j8.Companion;
            i8Var.getClass();
            try {
                jp6.Companion.getClass();
                ev9Var = (j8) ep6.b.b(strD, i8Var.serializer());
            } catch (Throwable th) {
                ev9Var = new ev9(th);
            }
            if (ev9Var instanceof ev9) {
                ev9Var = null;
            }
            j8 j8Var = (j8) ev9Var;
            if (j8Var != null) {
                String str2 = j8Var.d;
                str2.getClass();
                if (str2.equals("session")) {
                    s7Var = t7.a;
                } else if (zob.t(str2, "flow:", false)) {
                    String strS = sob.S(str2, "flow:");
                    if (strS.length() == 0) {
                        s7Var = null;
                    } else {
                        s7Var = new s7(strS);
                    }
                } else {
                    s7Var = null;
                }
                if (s7Var == null || j8Var.a.length() == 0) {
                    k8Var = null;
                } else {
                    String str3 = j8Var.a;
                    Long l = j8Var.b;
                    int i = j8Var.c;
                    jj8 jj8Var = j8Var.e;
                    String str4 = jj8Var.a;
                    boolean z = jj8Var.b;
                    String str5 = jj8Var.c;
                    String str6 = jj8Var.d;
                    boolean z2 = jj8Var.e;
                    boolean z3 = jj8Var.f;
                    String str7 = jj8Var.g;
                    String str8 = jj8Var.h;
                    String str9 = jj8Var.i;
                    boolean z4 = jj8Var.j;
                    String str10 = jj8Var.k;
                    String str11 = jj8Var.l;
                    boolean z5 = jj8Var.m;
                    boolean z6 = jj8Var.n;
                    boolean z7 = jj8Var.o;
                    boolean z8 = jj8Var.p;
                    boolean z9 = jj8Var.q;
                    boolean z10 = jj8Var.r;
                    boolean z11 = jj8Var.s;
                    String str12 = jj8Var.t;
                    List list = jj8Var.u;
                    ArrayList arrayList = new ArrayList(kv2.d(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((y88) it.next()).a);
                    }
                    k8Var = new k8(str3, l, i, s7Var, new gj8(str4, z, str5, str6, z2, z3, str7, str8, str9, z4, str10, str11, z5, z6, z7, z8, z9, z10, z11, str12, arrayList, 131072), j8Var.f, j8Var.g);
                }
            } else {
                k8Var = null;
            }
        } else {
            k8Var = null;
        }
        if (k8Var == null || !rg6.d(k8Var.a, str)) {
            return null;
        }
        return k8Var;
    }

    public static Object b(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(fy0.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static final Object c(u25 u25Var, jf3 jf3Var) {
        Object objCollect = u25Var.collect(nf8.a, jf3Var);
        return objCollect == zh3.a ? objCollect : iic.a;
    }

    public static final Object d(u25 u25Var, bb5 bb5Var, jf3 jf3Var) {
        int i = o35.a;
        Object objC = c(s21.c(o35.b(u25Var, new n35(bb5Var, (jf3) null, 0)), 0), jf3Var);
        return objC == zh3.a ? objC : iic.a;
    }

    public static final Object e(x25 x25Var, u25 u25Var, kf3 kf3Var) throws Throwable {
        if (x25Var instanceof i7c) {
            throw ((i7c) x25Var).a;
        }
        Object objCollect = u25Var.collect(x25Var, kf3Var);
        return objCollect == zh3.a ? objCollect : iic.a;
    }

    public static void f(int i, os8 os8Var) {
        os8Var.J(7);
        byte[] bArr = os8Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static final String g(String str) {
        String str2;
        List listY = sob.Y(str, new String[]{"/"}, 6);
        if (str.length() <= 1) {
            listY = null;
        }
        if (listY == null || (str2 = (String) listY.get(1)) == null) {
            return null;
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static r4 h(rn1 rn1Var) {
        int i;
        int i2;
        int iG = rn1Var.g(16);
        int iG2 = rn1Var.g(16);
        if (iG2 == 65535) {
            iG2 = rn1Var.g(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iG2 + i;
        if (iG == 44097) {
            i3 += 2;
        }
        if (rn1Var.g(2) == 3) {
            do {
                rn1Var.g(2);
            } while (rn1Var.f());
        }
        int iG3 = rn1Var.g(10);
        if (rn1Var.f() && rn1Var.g(3) > 0) {
            rn1Var.o(2);
        }
        int i4 = rn1Var.f() ? 48000 : 44100;
        int iG4 = rn1Var.g(4);
        int[] iArr = a;
        if (i4 == 44100 && iG4 == 13) {
            i2 = iArr[iG4];
        } else if (i4 != 48000 || iG4 >= 14) {
            i2 = 0;
        } else {
            int i5 = iArr[iG4];
            int i6 = iG3 % 5;
            if (i6 == 1) {
                if (iG4 != 3 || iG4 == 8) {
                    i2 = i5 + 1;
                } else {
                    i2 = i5;
                }
            } else if (i6 != 2) {
                if (i6 == 3) {
                    if (iG4 != 3) {
                    }
                    i2 = i5 + 1;
                } else if (i6 == 4 && (iG4 == 3 || iG4 == 8 || iG4 == 11)) {
                    i2 = i5 + 1;
                } else {
                    i2 = i5;
                }
            } else if (iG4 == 8 || iG4 == 11) {
                i2 = i5 + 1;
            } else {
                i2 = i5;
            }
        }
        return new r4(i4, i3, i2);
    }

    public static void i(rn1 rn1Var, q4 q4Var) throws ParserException {
        int iG = rn1Var.g(5);
        rn1Var.o(2);
        if (rn1Var.f()) {
            rn1Var.o(5);
        }
        if (iG >= 7 && iG <= 10) {
            rn1Var.n();
        }
        if (rn1Var.f()) {
            int iG2 = rn1Var.g(3);
            if (q4Var.b == -1 && iG >= 0 && iG <= 15 && (iG2 == 0 || iG2 == 1)) {
                q4Var.b = iG;
            }
            if (rn1Var.f()) {
                k(rn1Var);
            }
        }
    }

    public static void j(rn1 rn1Var, q4 q4Var) throws ParserException {
        rn1Var.o(2);
        boolean zF = rn1Var.f();
        int iG = rn1Var.g(8);
        for (int i = 0; i < iG; i++) {
            rn1Var.o(2);
            if (rn1Var.f()) {
                rn1Var.o(5);
            }
            if (zF) {
                rn1Var.o(24);
            } else {
                if (rn1Var.f()) {
                    if (!rn1Var.f()) {
                        rn1Var.o(4);
                    }
                    q4Var.c = rn1Var.g(6) + 1;
                }
                rn1Var.o(4);
            }
        }
        if (rn1Var.f()) {
            rn1Var.o(3);
            if (rn1Var.f()) {
                k(rn1Var);
            }
        }
    }

    public static void k(rn1 rn1Var) throws ParserException {
        int iG = rn1Var.g(6);
        if (iG < 2 || iG > 42) {
            throw ParserException.b(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iG)));
        }
        rn1Var.o(iG * 8);
    }

    public static final qnd l(Context context, int i) {
        pnd pndVarU = qnd.u();
        boolean zW = crf.w(context, i, crf.a);
        pndVarU.i();
        ((qnd) pndVarU.b).v(zW);
        boolean zW2 = crf.w(context, i, crf.b);
        pndVarU.i();
        ((qnd) pndVarU.b).w(zW2);
        boolean z = true;
        if (!crf.w(context, i, crf.d) && !crf.w(context, i, crf.c)) {
            z = false;
        }
        pndVarU.i();
        ((qnd) pndVarU.b).x(z);
        boolean zW3 = crf.w(context, i, crf.e);
        pndVarU.i();
        ((qnd) pndVarU.b).y(zW3);
        boolean zW4 = crf.w(context, i, crf.f);
        pndVarU.i();
        ((qnd) pndVarU.b).z(zW4);
        return (qnd) pndVarU.d();
    }
}
