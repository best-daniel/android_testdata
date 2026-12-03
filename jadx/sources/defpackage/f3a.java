package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f3a extends f {
    public static final int CRT_FIELD_NUMBER = 8;
    private static final f3a DEFAULT_INSTANCE;
    public static final int DP_FIELD_NUMBER = 6;
    public static final int DQ_FIELD_NUMBER = 7;
    public static final int D_FIELD_NUMBER = 3;
    private static volatile qs8 PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
    public static final int P_FIELD_NUMBER = 4;
    public static final int Q_FIELD_NUMBER = 5;
    public static final int VERSION_FIELD_NUMBER = 1;
    private c51 crt_;
    private c51 d_;
    private c51 dp_;
    private c51 dq_;
    private c51 p_;
    private h3a publicKey_;
    private c51 q_;
    private int version_;

    static {
        f3a f3aVar = new f3a();
        DEFAULT_INSTANCE = f3aVar;
        f.u(f3a.class, f3aVar);
    }

    public f3a() {
        z41 z41Var = c51.b;
        this.d_ = z41Var;
        this.p_ = z41Var;
        this.q_ = z41Var;
        this.dp_ = z41Var;
        this.dq_ = z41Var;
        this.crt_ = z41Var;
    }

    public static e3a F() {
        return (e3a) DEFAULT_INSTANCE.i();
    }

    public static f3a G(c51 c51Var, jv4 jv4Var) {
        return (f3a) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public final c51 A() {
        return this.dq_;
    }

    public final c51 B() {
        return this.p_;
    }

    public final h3a C() {
        h3a h3aVar = this.publicKey_;
        return h3aVar == null ? h3a.x() : h3aVar;
    }

    public final c51 D() {
        return this.q_;
    }

    public final int E() {
        return this.version_;
    }

    public final void H(z41 z41Var) {
        this.crt_ = z41Var;
    }

    public final void I(z41 z41Var) {
        this.d_ = z41Var;
    }

    public final void J(z41 z41Var) {
        this.dp_ = z41Var;
    }

    public final void K(z41 z41Var) {
        this.dq_ = z41Var;
    }

    public final void L(z41 z41Var) {
        this.p_ = z41Var;
    }

    public final void M(h3a h3aVar) {
        this.publicKey_ = h3aVar;
    }

    public final void N(z41 z41Var) {
        this.q_ = z41Var;
    }

    public final void O() {
        this.version_ = 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f
    public final Object j(int i) {
        qs8 hd5Var;
        switch (hh3.B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new pl9(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"version_", "publicKey_", "d_", "p_", "q_", "dp_", "dq_", "crt_"});
            case 3:
                return new f3a();
            case 4:
                return new e3a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (f3a.class) {
                    try {
                        hd5Var = PARSER;
                        if (hd5Var == null) {
                            hd5Var = new hd5();
                            PARSER = hd5Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return hd5Var;
            default:
                s16.e();
                return null;
        }
    }

    public final c51 x() {
        return this.crt_;
    }

    public final c51 y() {
        return this.d_;
    }

    public final c51 z() {
        return this.dp_;
    }
}
