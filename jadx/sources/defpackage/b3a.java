package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b3a extends f {
    private static final b3a DEFAULT_INSTANCE;
    public static final int MODULUS_SIZE_IN_BITS_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile qs8 PARSER = null;
    public static final int PUBLIC_EXPONENT_FIELD_NUMBER = 3;
    private int modulusSizeInBits_;
    private d3a params_;
    private c51 publicExponent_ = c51.b;

    static {
        b3a b3aVar = new b3a();
        DEFAULT_INSTANCE = b3aVar;
        f.u(b3a.class, b3aVar);
    }

    public static a3a A() {
        return (a3a) DEFAULT_INSTANCE.i();
    }

    public static b3a B(c51 c51Var, jv4 jv4Var) {
        return (b3a) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public final void C(int i) {
        this.modulusSizeInBits_ = i;
    }

    public final void D(d3a d3aVar) {
        this.params_ = d3aVar;
    }

    public final void E(z41 z41Var) {
        this.publicExponent_ = z41Var;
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\n", new Object[]{"params_", "modulusSizeInBits_", "publicExponent_"});
            case 3:
                return new b3a();
            case 4:
                return new a3a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (b3a.class) {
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

    public final int x() {
        return this.modulusSizeInBits_;
    }

    public final d3a y() {
        d3a d3aVar = this.params_;
        return d3aVar == null ? d3a.x() : d3aVar;
    }

    public final c51 z() {
        return this.publicExponent_;
    }
}
