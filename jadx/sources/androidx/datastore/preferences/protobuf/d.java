package androidx.datastore.preferences.protobuf;

import defpackage.b51;
import defpackage.bba;
import defpackage.cu2;
import defpackage.lv4;
import defpackage.ne9;
import defpackage.oq3;
import defpackage.re9;
import defpackage.tb6;
import defpackage.v1d;
import defpackage.wb6;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final cu2 a;
    public int b;
    public int c;
    public int d = 0;

    public d(cu2 cu2Var) {
        Charset charset = wb6.a;
        this.a = cu2Var;
        cu2Var.c = this;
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

    public final void b(Object obj, bba bbaVar, lv4 lv4Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            bbaVar.e(obj, this, lv4Var);
            if (this.b != this.c) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void c(Object obj, bba bbaVar, lv4 lv4Var) throws InvalidProtocolBufferException {
        cu2 cu2Var = this.a;
        int iM = cu2Var.M();
        if (cu2Var.b >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iT = cu2Var.t(iM);
        cu2Var.b++;
        bbaVar.e(obj, this, lv4Var);
        cu2Var.b(0);
        cu2Var.b--;
        cu2Var.r(iT);
    }

    public final void d(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Boolean.valueOf(cu2Var.u()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Boolean.valueOf(cu2Var.u()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final b51 e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        w(2);
        return this.a.w();
    }

    public final void f(tb6 tb6Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iL;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((re9) tb6Var).add(e());
            cu2 cu2Var = this.a;
            if (cu2Var.l()) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void g(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 1) {
            do {
                ((re9) tb6Var).add(Double.valueOf(cu2Var.x()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iM = cu2Var.M();
        if ((iM & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int iK = cu2Var.k() + iM;
        do {
            ((re9) tb6Var).add(Double.valueOf(cu2Var.x()));
        } while (cu2Var.k() < iK);
    }

    public final void h(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Integer.valueOf(cu2Var.y()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Integer.valueOf(cu2Var.y()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final Object i(v1d v1dVar, Class cls, lv4 lv4Var) throws InvalidProtocolBufferException {
        int iOrdinal = v1dVar.ordinal();
        cu2 cu2Var = this.a;
        switch (iOrdinal) {
            case 0:
                w(1);
                return Double.valueOf(cu2Var.x());
            case 1:
                w(5);
                return Float.valueOf(cu2Var.C());
            case 2:
                w(0);
                return Long.valueOf(cu2Var.E());
            case 3:
                w(0);
                return Long.valueOf(cu2Var.N());
            case 4:
                w(0);
                return Integer.valueOf(cu2Var.D());
            case 5:
                w(1);
                return Long.valueOf(cu2Var.B());
            case 6:
                w(5);
                return Integer.valueOf(cu2Var.z());
            case 7:
                w(0);
                return Boolean.valueOf(cu2Var.u());
            case 8:
                w(2);
                return cu2Var.K();
            case 9:
            default:
                oq3.n("unsupported field type.");
                return null;
            case 10:
                w(2);
                bba bbaVarA = ne9.c.a(cls);
                f fVarD = bbaVarA.d();
                c(fVarD, bbaVarA, lv4Var);
                bbaVarA.b(fVarD);
                return fVarD;
            case 11:
                return e();
            case 12:
                w(0);
                return Integer.valueOf(cu2Var.M());
            case 13:
                w(0);
                return Integer.valueOf(cu2Var.y());
            case 14:
                w(5);
                return Integer.valueOf(cu2Var.F());
            case 15:
                w(1);
                return Long.valueOf(cu2Var.G());
            case 16:
                w(0);
                return Integer.valueOf(cu2Var.H());
            case 17:
                w(0);
                return Long.valueOf(cu2Var.I());
        }
    }

    public final void j(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 2) {
            int iM = cu2Var.M();
            if ((iM & 3) != 0) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            int iK = cu2Var.k() + iM;
            do {
                ((re9) tb6Var).add(Integer.valueOf(cu2Var.z()));
            } while (cu2Var.k() < iK);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((re9) tb6Var).add(Integer.valueOf(cu2Var.z()));
            if (cu2Var.l()) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void k(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 1) {
            do {
                ((re9) tb6Var).add(Long.valueOf(cu2Var.B()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iM = cu2Var.M();
        if ((iM & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int iK = cu2Var.k() + iM;
        do {
            ((re9) tb6Var).add(Long.valueOf(cu2Var.B()));
        } while (cu2Var.k() < iK);
    }

    public final void l(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 2) {
            int iM = cu2Var.M();
            if ((iM & 3) != 0) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            int iK = cu2Var.k() + iM;
            do {
                ((re9) tb6Var).add(Float.valueOf(cu2Var.C()));
            } while (cu2Var.k() < iK);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((re9) tb6Var).add(Float.valueOf(cu2Var.C()));
            if (cu2Var.l()) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void m(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Integer.valueOf(cu2Var.D()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Integer.valueOf(cu2Var.D()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final void n(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Long.valueOf(cu2Var.E()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Long.valueOf(cu2Var.E()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final void o(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 2) {
            int iM = cu2Var.M();
            if ((iM & 3) != 0) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            int iK = cu2Var.k() + iM;
            do {
                ((re9) tb6Var).add(Integer.valueOf(cu2Var.F()));
            } while (cu2Var.k() < iK);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            ((re9) tb6Var).add(Integer.valueOf(cu2Var.F()));
            if (cu2Var.l()) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void p(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 1) {
            do {
                ((re9) tb6Var).add(Long.valueOf(cu2Var.G()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iM = cu2Var.M();
        if ((iM & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int iK = cu2Var.k() + iM;
        do {
            ((re9) tb6Var).add(Long.valueOf(cu2Var.G()));
        } while (cu2Var.k() < iK);
    }

    public final void q(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Integer.valueOf(cu2Var.H()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Integer.valueOf(cu2Var.H()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final void r(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Long.valueOf(cu2Var.I()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Long.valueOf(cu2Var.I()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final void s(tb6 tb6Var, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String strJ;
        int iL;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            cu2 cu2Var = this.a;
            if (z) {
                w(2);
                strJ = cu2Var.K();
            } else {
                w(2);
                strJ = cu2Var.J();
            }
            ((re9) tb6Var).add(strJ);
            if (cu2Var.l()) {
                return;
            } else {
                iL = cu2Var.L();
            }
        } while (iL == this.b);
        this.d = iL;
    }

    public final void t(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Integer.valueOf(cu2Var.M()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Integer.valueOf(cu2Var.M()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final void u(tb6 tb6Var) throws InvalidProtocolBufferException {
        int iL;
        int i = this.b & 7;
        cu2 cu2Var = this.a;
        if (i == 0) {
            do {
                ((re9) tb6Var).add(Long.valueOf(cu2Var.N()));
                if (cu2Var.l()) {
                    return;
                } else {
                    iL = cu2Var.L();
                }
            } while (iL == this.b);
            this.d = iL;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iK = cu2Var.k() + cu2Var.M();
        do {
            ((re9) tb6Var).add(Long.valueOf(cu2Var.N()));
        } while (cu2Var.k() < iK);
        v(iK);
    }

    public final void v(int i) throws InvalidProtocolBufferException {
        if (this.a.k() != i) {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void w(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.b();
        }
    }

    public final boolean x() {
        int i;
        cu2 cu2Var = this.a;
        if (cu2Var.l() || (i = this.b) == this.c) {
            return false;
        }
        return cu2Var.O(i);
    }
}
