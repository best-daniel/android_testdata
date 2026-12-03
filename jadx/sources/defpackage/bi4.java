package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bi4 extends f {
    private static final bi4 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile qs8 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    public static final int X_FIELD_NUMBER = 3;
    public static final int Y_FIELD_NUMBER = 4;
    private uh4 params_;
    private int version_;
    private c51 x_;
    private c51 y_;

    static {
        bi4 bi4Var = new bi4();
        DEFAULT_INSTANCE = bi4Var;
        f.u(bi4.class, bi4Var);
    }

    public bi4() {
        z41 z41Var = c51.b;
        this.x_ = z41Var;
        this.y_ = z41Var;
    }

    public static zh4 C() {
        return (zh4) DEFAULT_INSTANCE.i();
    }

    public static bi4 D(c51 c51Var, jv4 jv4Var) {
        return (bi4) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static bi4 x() {
        return DEFAULT_INSTANCE;
    }

    public final c51 A() {
        return this.x_;
    }

    public final c51 B() {
        return this.y_;
    }

    public final void E(uh4 uh4Var) {
        this.params_ = uh4Var;
    }

    public final void F() {
        this.version_ = 0;
    }

    public final void G(z41 z41Var) {
        this.x_ = z41Var;
    }

    public final void H(z41 z41Var) {
        this.y_ = z41Var;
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"version_", "params_", "x_", "y_"});
            case 3:
                return new bi4();
            case 4:
                return new zh4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (bi4.class) {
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

    public final uh4 y() {
        uh4 uh4Var = this.params_;
        return uh4Var == null ? uh4.y() : uh4Var;
    }

    public final int z() {
        return this.version_;
    }
}
