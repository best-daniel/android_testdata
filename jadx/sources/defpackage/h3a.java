package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h3a extends f {
    private static final h3a DEFAULT_INSTANCE;
    public static final int E_FIELD_NUMBER = 4;
    public static final int N_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile qs8 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private c51 e_;
    private c51 n_;
    private d3a params_;
    private int version_;

    static {
        h3a h3aVar = new h3a();
        DEFAULT_INSTANCE = h3aVar;
        f.u(h3a.class, h3aVar);
    }

    public h3a() {
        z41 z41Var = c51.b;
        this.n_ = z41Var;
        this.e_ = z41Var;
    }

    public static g3a C() {
        return (g3a) DEFAULT_INSTANCE.i();
    }

    public static h3a D(c51 c51Var, jv4 jv4Var) {
        return (h3a) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static h3a x() {
        return DEFAULT_INSTANCE;
    }

    public final d3a A() {
        d3a d3aVar = this.params_;
        return d3aVar == null ? d3a.x() : d3aVar;
    }

    public final int B() {
        return this.version_;
    }

    public final void E(z41 z41Var) {
        this.e_ = z41Var;
    }

    public final void F(z41 z41Var) {
        this.n_ = z41Var;
    }

    public final void G(d3a d3aVar) {
        this.params_ = d3aVar;
    }

    public final void H() {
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"version_", "params_", "n_", "e_"});
            case 3:
                return new h3a();
            case 4:
                return new g3a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (h3a.class) {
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

    public final c51 y() {
        return this.e_;
    }

    public final c51 z() {
        return this.n_;
    }
}
