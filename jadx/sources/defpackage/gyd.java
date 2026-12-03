package defpackage;

import com.google.android.libraries.places.internal.a;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gyd {
    public static final gyd d = new gyd(0);
    public final rzd a = new rzd();
    public boolean b;
    public boolean c;

    public gyd(int i) {
        a();
        a();
    }

    public static void e(aq0 aq0Var, b0e b0eVar, int i, Object obj) {
        if (b0eVar == b0e.d) {
            aq0Var.e0(i, 3);
            ((nyd) ((oxd) obj)).l(aq0Var);
            aq0Var.e0(i, 4);
            return;
        }
        aq0Var.e0(i, b0eVar.b);
        c0e c0eVar = c0e.a;
        switch (b0eVar.ordinal()) {
            case 0:
                aq0Var.x0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                aq0Var.v0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                aq0Var.w0(((Long) obj).longValue());
                break;
            case 3:
                aq0Var.w0(((Long) obj).longValue());
                break;
            case 4:
                aq0Var.t0(((Integer) obj).intValue());
                break;
            case 5:
                aq0Var.x0(((Long) obj).longValue());
                break;
            case 6:
                aq0Var.v0(((Integer) obj).intValue());
                break;
            case 7:
                aq0Var.s0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof wxd)) {
                    aq0Var.y0((String) obj);
                } else {
                    aq0Var.n0((wxd) obj);
                }
                break;
            case 9:
                ((nyd) ((oxd) obj)).l(aq0Var);
                break;
            case 10:
                aq0Var.r0((oxd) obj);
                break;
            case 11:
                if (!(obj instanceof wxd)) {
                    byte[] bArr = (byte[]) obj;
                    aq0Var.o0(bArr, bArr.length);
                } else {
                    aq0Var.n0((wxd) obj);
                }
                break;
            case 12:
                aq0Var.u0(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof pyd)) {
                    aq0Var.t0(((Integer) obj).intValue());
                } else {
                    aq0Var.t0(((pyd) obj).zza());
                }
                break;
            case 14:
                aq0Var.v0(((Integer) obj).intValue());
                break;
            case 15:
                aq0Var.x0(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                aq0Var.u0((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                aq0Var.w0((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static int f(b0e b0eVar, int i, Object obj) {
        int iNumberOfLeadingZeros;
        int iC;
        int iB;
        int iB2;
        int iB3 = ih1.b(i << 3, 9, 352) >>> 6;
        if (b0eVar == b0e.d) {
            iB3 += iB3;
        }
        c0e c0eVar = c0e.a;
        int iB4 = 4;
        switch (b0eVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iB4 = 8;
                return iB3 + iB4;
            case 1:
                ((Float) obj).getClass();
                return iB3 + iB4;
            case 2:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iB4 = (640 - (iNumberOfLeadingZeros * 9)) >>> 6;
                return iB3 + iB4;
            case 3:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iB4 = (640 - (iNumberOfLeadingZeros * 9)) >>> 6;
                return iB3 + iB4;
            case 4:
                iC = ih1.c(9, ((Integer) obj).intValue(), 640);
                iB4 = iC >>> 6;
                return iB3 + iB4;
            case 5:
                ((Long) obj).getClass();
                iB4 = 8;
                return iB3 + iB4;
            case 6:
                ((Integer) obj).getClass();
                return iB3 + iB4;
            case 7:
                ((Boolean) obj).getClass();
                iB4 = 1;
                return iB3 + iB4;
            case 8:
                if (obj instanceof wxd) {
                    iB = ((wxd) obj).c();
                    iB2 = ih1.b(iB, 9, 352);
                } else {
                    iB = a.b((String) obj);
                    iB2 = ih1.b(iB, 9, 352);
                }
                iB4 = (iB2 >>> 6) + iB;
                return iB3 + iB4;
            case 9:
                iB4 = ((nyd) ((oxd) obj)).b(null);
                return iB3 + iB4;
            case 10:
                if (obj instanceof yyd) {
                    yyd yydVar = (yyd) obj;
                    iB = yydVar.c != null ? yydVar.c.c.length : ((nyd) yydVar.d).b(null);
                    iB2 = ih1.b(iB, 9, 352);
                } else {
                    iB = ((nyd) ((oxd) obj)).b(null);
                    iB2 = ih1.b(iB, 9, 352);
                }
                iB4 = (iB2 >>> 6) + iB;
                return iB3 + iB4;
            case 11:
                if (obj instanceof wxd) {
                    iB = ((wxd) obj).c();
                    iB2 = ih1.b(iB, 9, 352);
                } else {
                    iB = ((byte[]) obj).length;
                    iB2 = ih1.b(iB, 9, 352);
                }
                iB4 = (iB2 >>> 6) + iB;
                return iB3 + iB4;
            case 12:
                iB4 = (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
                return iB3 + iB4;
            case 13:
                iC = obj instanceof pyd ? ih1.c(9, ((pyd) obj).zza(), 640) : ih1.c(9, ((Integer) obj).intValue(), 640);
                iB4 = iC >>> 6;
                return iB3 + iB4;
            case 14:
                ((Integer) obj).getClass();
                return iB3 + iB4;
            case 15:
                ((Long) obj).getClass();
                iB4 = 8;
                return iB3 + iB4;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iC = ih1.b((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352);
                iB4 = iC >>> 6;
                return iB3 + iB4;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iC = ih1.c(9, (jLongValue >> 63) ^ (jLongValue + jLongValue), 640);
                iB4 = iC >>> 6;
                return iB3 + iB4;
            default:
                ms4.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        rzd rzdVar = this.a;
        rzdVar.getClass();
        int i = rzdVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = rzdVar.a(i2).a;
            if (obj instanceof nyd) {
                nyd nydVar = (nyd) obj;
                izd.b.a(nydVar.getClass()).a(nydVar);
                nydVar.n();
            }
        }
        if (!rzdVar.c) {
            if (rzdVar.a != null && rzdVar.b > 0) {
                ((pzd) rzdVar.a[0]).getClass();
                throw null;
            }
            rzdVar.c = true;
        }
        this.b = true;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final gyd clone() {
        gyd gydVar = new gyd();
        rzd rzdVar = this.a;
        rzdVar.getClass();
        if (rzdVar.b <= 0) {
            gydVar.c = this.c;
            return gydVar;
        }
        rzdVar.a(0).getClass();
        throw null;
    }

    public final Iterator c() {
        rzd rzdVar = this.a;
        if (rzdVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.c ? new qic(2, ((l40) rzdVar.entrySet()).iterator()) : ((l40) rzdVar.entrySet()).iterator();
    }

    public final boolean d() {
        rzd rzdVar = this.a;
        rzdVar.getClass();
        if (rzdVar.b <= 0) {
            return true;
        }
        rzdVar.a(0).getClass();
        throw null;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof gyd) {
                rzd rzdVar = ((gyd) obj).a;
                rzd rzdVar2 = this.a;
                rzdVar2.getClass();
                int i = rzdVar2.b;
                rzdVar.getClass();
                if (i == rzdVar.b && rzdVar2.keySet().equals(rzdVar.keySet())) {
                    Iterator it = ((l40) rzdVar2.entrySet()).iterator();
                    do {
                        qzd qzdVar = (qzd) it;
                        if (qzdVar.hasNext()) {
                            Map.Entry entry = (Map.Entry) qzdVar.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = rzdVar.get(key);
                            if (value == obj2) {
                                zEquals = true;
                            } else if (value == null || obj2 == null) {
                                zEquals = false;
                            } else if (value instanceof yyd) {
                                zEquals = value.equals(obj2);
                            } else {
                                zEquals = obj2 instanceof yyd ? obj2.equals(value) : value.equals(obj2);
                            }
                        }
                    } while (zEquals);
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public gyd() {
    }
}
