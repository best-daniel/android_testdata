package com.google.crypto.tink.shaded.protobuf;

import defpackage.a17;
import defpackage.ax0;
import defpackage.c51;
import defpackage.cu2;
import defpackage.ia6;
import defpackage.jv4;
import defpackage.m25;
import defpackage.mk7;
import defpackage.ub6;
import defpackage.w94;
import defpackage.zaa;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final cu2 a;
    public int b;
    public int c;
    public int d = 0;

    public d(cu2 cu2Var) {
        ub6.a(cu2Var, "input");
        this.a = cu2Var;
        cu2Var.c = this;
    }

    public static void w(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.f();
        }
    }

    public static void x(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.f();
        }
    }

    public final int a() {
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

    public final void b(Object obj, zaa zaaVar, jv4 jv4Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            zaaVar.e(obj, this, jv4Var);
            if (this.b != this.c) {
                throw InvalidProtocolBufferException.f();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void c(Object obj, zaa zaaVar, jv4 jv4Var) throws InvalidProtocolBufferException {
        cu2 cu2Var = this.a;
        int iM = cu2Var.M();
        if (cu2Var.b >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iT = cu2Var.t(iM);
        cu2Var.b++;
        zaaVar.e(obj, this, jv4Var);
        cu2Var.b(0);
        cu2Var.b--;
        cu2Var.r(iT);
    }

    public final void d(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ax0;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(cu2Var.u()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Boolean.valueOf(cu2Var.u()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        ax0 ax0Var = (ax0) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ax0Var.c(cu2Var.u());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            ax0Var.c(cu2Var.u());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final c51 e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        v(2);
        return this.a.v();
    }

    public final void f(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iL;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            list.add(e());
            cu2 cu2Var = this.a;
            if (cu2Var.l()) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void g(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof w94;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(cu2Var.x()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iM = cu2Var.M();
            x(iM);
            int iK = cu2Var.k() + iM;
            do {
                list.add(Double.valueOf(cu2Var.x()));
            } while (cu2Var.k() < iK);
            return;
        }
        w94 w94Var = (w94) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                w94Var.c(cu2Var.x());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iM2 = cu2Var.M();
        x(iM2);
        int iK2 = cu2Var.k() + iM2;
        do {
            w94Var.c(cu2Var.x());
        } while (cu2Var.k() < iK2);
    }

    public final void h(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ia6;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(cu2Var.y()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Integer.valueOf(cu2Var.y()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        ia6 ia6Var = (ia6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ia6Var.c(cu2Var.y());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            ia6Var.c(cu2Var.y());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final void i(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ia6;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iM = cu2Var.M();
                w(iM);
                int iK = cu2Var.k() + iM;
                do {
                    list.add(Integer.valueOf(cu2Var.z()));
                } while (cu2Var.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Integer.valueOf(cu2Var.z()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        ia6 ia6Var = (ia6) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iM2 = cu2Var.M();
            w(iM2);
            int iK2 = cu2Var.k() + iM2;
            do {
                ia6Var.c(cu2Var.z());
            } while (cu2Var.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            ia6Var.c(cu2Var.z());
            if (cu2Var.l()) {
                return;
            } else {
                iL2 = cu2Var.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void j(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof mk7;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(cu2Var.B()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iM = cu2Var.M();
            x(iM);
            int iK = cu2Var.k() + iM;
            do {
                list.add(Long.valueOf(cu2Var.B()));
            } while (cu2Var.k() < iK);
            return;
        }
        mk7 mk7Var = (mk7) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                mk7Var.c(cu2Var.B());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iM2 = cu2Var.M();
        x(iM2);
        int iK2 = cu2Var.k() + iM2;
        do {
            mk7Var.c(cu2Var.B());
        } while (cu2Var.k() < iK2);
    }

    public final void k(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof m25;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iM = cu2Var.M();
                w(iM);
                int iK = cu2Var.k() + iM;
                do {
                    list.add(Float.valueOf(cu2Var.C()));
                } while (cu2Var.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Float.valueOf(cu2Var.C()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        m25 m25Var = (m25) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iM2 = cu2Var.M();
            w(iM2);
            int iK2 = cu2Var.k() + iM2;
            do {
                m25Var.c(cu2Var.C());
            } while (cu2Var.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            m25Var.c(cu2Var.C());
            if (cu2Var.l()) {
                return;
            } else {
                iL2 = cu2Var.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void l(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ia6;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(cu2Var.D()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Integer.valueOf(cu2Var.D()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        ia6 ia6Var = (ia6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ia6Var.c(cu2Var.D());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            ia6Var.c(cu2Var.D());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final void m(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof mk7;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(cu2Var.E()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Long.valueOf(cu2Var.E()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        mk7 mk7Var = (mk7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                mk7Var.c(cu2Var.E());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            mk7Var.c(cu2Var.E());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final void n(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ia6;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iM = cu2Var.M();
                w(iM);
                int iK = cu2Var.k() + iM;
                do {
                    list.add(Integer.valueOf(cu2Var.F()));
                } while (cu2Var.k() < iK);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Integer.valueOf(cu2Var.F()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        ia6 ia6Var = (ia6) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iM2 = cu2Var.M();
            w(iM2);
            int iK2 = cu2Var.k() + iM2;
            do {
                ia6Var.c(cu2Var.F());
            } while (cu2Var.k() < iK2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            ia6Var.c(cu2Var.F());
            if (cu2Var.l()) {
                return;
            } else {
                iL2 = cu2Var.L();
            }
        } while (iL2 == this.b);
        this.d = iL2;
    }

    public final void o(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof mk7;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(cu2Var.G()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iM = cu2Var.M();
            x(iM);
            int iK = cu2Var.k() + iM;
            do {
                list.add(Long.valueOf(cu2Var.G()));
            } while (cu2Var.k() < iK);
            return;
        }
        mk7 mk7Var = (mk7) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                mk7Var.c(cu2Var.G());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iM2 = cu2Var.M();
        x(iM2);
        int iK2 = cu2Var.k() + iM2;
        do {
            mk7Var.c(cu2Var.G());
        } while (cu2Var.k() < iK2);
    }

    public final void p(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ia6;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(cu2Var.H()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Integer.valueOf(cu2Var.H()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        ia6 ia6Var = (ia6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ia6Var.c(cu2Var.H());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            ia6Var.c(cu2Var.H());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final void q(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof mk7;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(cu2Var.I()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Long.valueOf(cu2Var.I()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        mk7 mk7Var = (mk7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                mk7Var.c(cu2Var.I());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            mk7Var.c(cu2Var.I());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final void r(List list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String strJ;
        int iL;
        int iL2;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        boolean z2 = list instanceof a17;
        cu2 cu2Var = this.a;
        if (z2 && !z) {
            a17 a17Var = (a17) list;
            do {
                a17Var.k(e());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        do {
            if (z) {
                v(2);
                strJ = cu2Var.K();
            } else {
                v(2);
                strJ = cu2Var.J();
            }
            list.add(strJ);
            if (cu2Var.l()) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void s(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof ia6;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(cu2Var.M()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Integer.valueOf(cu2Var.M()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        ia6 ia6Var = (ia6) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ia6Var.c(cu2Var.M());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            ia6Var.c(cu2Var.M());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final void t(List list) throws InvalidProtocolBufferException {
        int iL;
        int iL2;
        boolean z = list instanceof mk7;
        int i = this.b;
        cu2 cu2Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(cu2Var.N()));
                    if (cu2Var.l()) {
                        return;
                    } else {
                        iL = cu2Var.L();
                    }
                } while (iL == this.b);
                this.d = iL;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iK = cu2Var.k() + cu2Var.M();
            do {
                list.add(Long.valueOf(cu2Var.N()));
            } while (cu2Var.k() < iK);
            u(iK);
            return;
        }
        mk7 mk7Var = (mk7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                mk7Var.c(cu2Var.N());
                if (cu2Var.l()) {
                    return;
                } else {
                    iL2 = cu2Var.L();
                }
            } while (iL2 == this.b);
            this.d = iL2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iK2 = cu2Var.k() + cu2Var.M();
        do {
            mk7Var.c(cu2Var.N());
        } while (cu2Var.k() < iK2);
        u(iK2);
    }

    public final void u(int i) throws InvalidProtocolBufferException {
        if (this.a.k() != i) {
            throw InvalidProtocolBufferException.g();
        }
    }

    public final void v(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.c();
        }
    }
}
