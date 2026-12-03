package com.google.protobuf;

import defpackage.a51;
import defpackage.aba;
import defpackage.b17;
import defpackage.cu2;
import defpackage.d51;
import defpackage.ha6;
import defpackage.kv4;
import defpackage.l25;
import defpackage.lk7;
import defpackage.me9;
import defpackage.oq3;
import defpackage.u1d;
import defpackage.v94;
import defpackage.vb6;
import defpackage.zw0;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final b a;
    public int b;
    public int c;
    public int d = 0;

    public c(b bVar) {
        Charset charset = vb6.a;
        this.a = bVar;
        bVar.c = this;
    }

    public static void B(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.d();
        }
    }

    public static void C(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.d();
        }
    }

    public final boolean A() {
        int i;
        b bVar = this.a;
        if (bVar.l() || (i = this.b) == this.c) {
            return false;
        }
        return bVar.O(i);
    }

    public final int a() throws InvalidProtocolBufferException {
        int iL = this.d;
        if (iL != 0) {
            this.b = iL;
            this.d = 0;
        } else {
            iL = this.a.L();
            this.b = iL;
        }
        if (iL == 0 || iL == this.c) {
            return Integer.MAX_VALUE;
        }
        return iL >>> 3;
    }

    public final void b(a aVar, aba abaVar, kv4 kv4Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        z(3);
        c(aVar, abaVar, kv4Var);
    }

    public final void c(Object obj, aba abaVar, kv4 kv4Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            abaVar.e(obj, this, kv4Var);
            if (this.b != this.c) {
                throw InvalidProtocolBufferException.d();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void d(Object obj, aba abaVar, kv4 kv4Var) throws InvalidProtocolBufferException {
        b bVar = this.a;
        int iS = bVar.S();
        if (bVar.b >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iT = bVar.t(iS);
        bVar.b++;
        abaVar.e(obj, this, kv4Var);
        if (bVar.Y != 0) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        bVar.b--;
        bVar.Z = iT;
        bVar.V();
    }

    public final void e(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof zw0;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(bVar.u()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Boolean.valueOf(bVar.u()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        zw0 zw0Var = (zw0) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                zw0Var.c(bVar.u());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            zw0Var.c(bVar.u());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    public final a51 f() throws InvalidProtocolBufferException {
        byte[] bArrCopyOfRange;
        z(2);
        b bVar = this.a;
        byte[] bArr = bVar.d;
        int iS = bVar.S();
        if (iS > 0) {
            int i = bVar.e;
            int i2 = bVar.g;
            if (iS <= i - i2) {
                a51 a51VarF = d51.f(bArr, i2, iS);
                bVar.g += iS;
                return a51VarF;
            }
        }
        if (iS == 0) {
            return d51.b;
        }
        if (iS > 0) {
            int i3 = bVar.e;
            int i4 = bVar.g;
            if (iS <= i3 - i4) {
                int i5 = iS + i4;
                bVar.g = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iS <= 0) {
                    throw InvalidProtocolBufferException.e();
                }
                if (iS == 0) {
                    throw InvalidProtocolBufferException.c();
                }
                bArrCopyOfRange = vb6.b;
            }
        } else {
            if (iS <= 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (iS == 0) {
                throw InvalidProtocolBufferException.c();
            }
            bArrCopyOfRange = vb6.b;
        }
        a51 a51Var = d51.b;
        return new a51(bArrCopyOfRange);
    }

    public final void g(List list) throws InvalidProtocolBufferException {
        int iL;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(f());
            b bVar = this.a;
            if (bVar.l()) {
                return;
            } else {
                iL = bVar.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void h(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof v94;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(Double.longBitsToDouble(bVar.R())));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iS = bVar.S();
            C(iS);
            int iK = bVar.k() + iS;
            do {
                list.add(Double.valueOf(Double.longBitsToDouble(bVar.R())));
            } while (bVar.k() < iK);
            return;
        }
        v94 v94Var = (v94) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                v94Var.c(Double.longBitsToDouble(bVar.R()));
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iS2 = bVar.S();
        C(iS2);
        int iK2 = bVar.k() + iS2;
        do {
            v94Var.c(Double.longBitsToDouble(bVar.R()));
        } while (bVar.k() < iK2);
    }

    public final void i(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ha6;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.S()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(bVar.S()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        ha6 ha6Var = (ha6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ha6Var.c(bVar.S());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            ha6Var.c(bVar.S());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final Object j(u1d u1dVar, Class cls, kv4 kv4Var) throws InvalidProtocolBufferException {
        int iOrdinal = u1dVar.ordinal();
        b bVar = this.a;
        switch (iOrdinal) {
            case 0:
                z(1);
                return Double.valueOf(Double.longBitsToDouble(bVar.R()));
            case 1:
                z(5);
                return Float.valueOf(Float.intBitsToFloat(bVar.Q()));
            case 2:
                z(0);
                return Long.valueOf(bVar.T());
            case 3:
                z(0);
                return Long.valueOf(bVar.T());
            case 4:
                z(0);
                return Integer.valueOf(bVar.S());
            case 5:
                z(1);
                return Long.valueOf(bVar.R());
            case 6:
                z(5);
                return Integer.valueOf(bVar.Q());
            case 7:
                z(0);
                return Boolean.valueOf(bVar.u());
            case 8:
                return v();
            case 9:
            default:
                oq3.n("unsupported field type.");
                return null;
            case 10:
                z(2);
                aba abaVarA = me9.c.a(cls);
                e eVarD = abaVarA.d();
                d(eVarD, abaVarA, kv4Var);
                abaVarA.b(eVarD);
                return eVarD;
            case 11:
                return f();
            case 12:
                z(0);
                return Integer.valueOf(bVar.S());
            case 13:
                z(0);
                return Integer.valueOf(bVar.S());
            case 14:
                z(5);
                return Integer.valueOf(bVar.Q());
            case 15:
                z(1);
                return Long.valueOf(bVar.R());
            case 16:
                z(0);
                return Integer.valueOf(cu2.h(bVar.S()));
            case 17:
                z(0);
                return Long.valueOf(cu2.j(bVar.T()));
        }
    }

    public final void k(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ha6;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = bVar.S();
                B(iS);
                int iK = bVar.k() + iS;
                do {
                    list.add(Integer.valueOf(bVar.Q()));
                } while (bVar.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Integer.valueOf(bVar.Q()));
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        ha6 ha6Var = (ha6) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = bVar.S();
            B(iS2);
            int iK2 = bVar.k() + iS2;
            do {
                ha6Var.c(bVar.Q());
            } while (bVar.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ha6Var.c(bVar.Q());
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void l(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof lk7;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(bVar.R()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iS = bVar.S();
            C(iS);
            int iK = bVar.k() + iS;
            do {
                list.add(Long.valueOf(bVar.R()));
            } while (bVar.k() < iK);
            return;
        }
        lk7 lk7Var = (lk7) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                lk7Var.c(bVar.R());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iS2 = bVar.S();
        C(iS2);
        int iK2 = bVar.k() + iS2;
        do {
            lk7Var.c(bVar.R());
        } while (bVar.k() < iK2);
    }

    public final void m(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof l25;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = bVar.S();
                B(iS);
                int iK = bVar.k() + iS;
                do {
                    list.add(Float.valueOf(Float.intBitsToFloat(bVar.Q())));
                } while (bVar.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Float.valueOf(Float.intBitsToFloat(bVar.Q())));
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        l25 l25Var = (l25) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = bVar.S();
            B(iS2);
            int iK2 = bVar.k() + iS2;
            do {
                l25Var.c(Float.intBitsToFloat(bVar.Q()));
            } while (bVar.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            l25Var.c(Float.intBitsToFloat(bVar.Q()));
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void n(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ha6;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.S()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(bVar.S()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        ha6 ha6Var = (ha6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ha6Var.c(bVar.S());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            ha6Var.c(bVar.S());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void o(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof lk7;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(bVar.T()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Long.valueOf(bVar.T()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        lk7 lk7Var = (lk7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                lk7Var.c(bVar.T());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            lk7Var.c(bVar.T());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void p(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ha6;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iS = bVar.S();
                B(iS);
                int iK = bVar.k() + iS;
                do {
                    list.add(Integer.valueOf(bVar.Q()));
                } while (bVar.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Integer.valueOf(bVar.Q()));
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        ha6 ha6Var = (ha6) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iS2 = bVar.S();
            B(iS2);
            int iK2 = bVar.k() + iS2;
            do {
                ha6Var.c(bVar.Q());
            } while (bVar.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ha6Var.c(bVar.Q());
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void q(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof lk7;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(bVar.R()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iS = bVar.S();
            C(iS);
            int iK = bVar.k() + iS;
            do {
                list.add(Long.valueOf(bVar.R()));
            } while (bVar.k() < iK);
            return;
        }
        lk7 lk7Var = (lk7) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                lk7Var.c(bVar.R());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iS2 = bVar.S();
        C(iS2);
        int iK2 = bVar.k() + iS2;
        do {
            lk7Var.c(bVar.R());
        } while (bVar.k() < iK2);
    }

    public final void r(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ha6;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(cu2.h(bVar.S())));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(cu2.h(bVar.S())));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        ha6 ha6Var = (ha6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ha6Var.c(cu2.h(bVar.S()));
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            ha6Var.c(cu2.h(bVar.S()));
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void s(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof lk7;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(cu2.j(bVar.T())));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Long.valueOf(cu2.j(bVar.T())));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        lk7 lk7Var = (lk7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                lk7Var.c(cu2.j(bVar.T()));
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            lk7Var.c(cu2.j(bVar.T()));
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final String t() throws InvalidProtocolBufferException {
        z(2);
        b bVar = this.a;
        int iS = bVar.S();
        if (iS > 0) {
            int i = bVar.e;
            int i2 = bVar.g;
            if (iS <= i - i2) {
                String str = new String(bVar.d, i2, iS, vb6.a);
                bVar.g += iS;
                return str;
            }
        }
        if (iS == 0) {
            return "";
        }
        if (iS < 0) {
            throw InvalidProtocolBufferException.c();
        }
        throw InvalidProtocolBufferException.e();
    }

    public final void u(List list, boolean z) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        boolean z2 = list instanceof b17;
        b bVar = this.a;
        if (!z2 || z) {
            do {
                list.add(z ? v() : t());
                if (bVar.l()) {
                    return;
                } else {
                    iL = bVar.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        b17 b17Var = (b17) list;
        do {
            b17Var.m(f());
            if (bVar.l()) {
                return;
            } else {
                iL2 = bVar.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final String v() throws InvalidProtocolBufferException {
        z(2);
        b bVar = this.a;
        int iS = bVar.S();
        if (iS > 0) {
            int i = bVar.e;
            int i2 = bVar.g;
            if (iS <= i - i2) {
                String strC = o.a.c(bVar.d, i2, iS);
                bVar.g += iS;
                return strC;
            }
        }
        if (iS == 0) {
            return "";
        }
        if (iS <= 0) {
            throw InvalidProtocolBufferException.c();
        }
        throw InvalidProtocolBufferException.e();
    }

    public final void w(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ha6;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bVar.S()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Integer.valueOf(bVar.S()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        ha6 ha6Var = (ha6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ha6Var.c(bVar.S());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            ha6Var.c(bVar.S());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void x(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof lk7;
        int i = this.b;
        b bVar = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(bVar.T()));
                    if (bVar.l()) {
                        return;
                    } else {
                        iL = bVar.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.b();
            }
            int iK = bVar.k() + bVar.S();
            do {
                list.add(Long.valueOf(bVar.T()));
            } while (bVar.k() < iK);
            y(iK);
            return;
        }
        lk7 lk7Var = (lk7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                lk7Var.c(bVar.T());
                if (bVar.l()) {
                    return;
                } else {
                    iL2 = bVar.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK2 = bVar.k() + bVar.S();
        do {
            lk7Var.c(bVar.T());
        } while (bVar.k() < iK2);
        y(iK2);
    }

    public final void y(int i) throws InvalidProtocolBufferException {
        if (this.a.k() != i) {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void z(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.b();
        }
    }
}
