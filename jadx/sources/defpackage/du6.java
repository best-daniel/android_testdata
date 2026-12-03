package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class du6 extends f {
    private static final du6 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile qs8 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private eu6 params_;
    private int version_;

    static {
        du6 du6Var = new du6();
        DEFAULT_INSTANCE = du6Var;
        f.u(du6.class, du6Var);
    }

    public static du6 A(c51 c51Var, jv4 jv4Var) {
        return (du6) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static cu6 z() {
        return (cu6) DEFAULT_INSTANCE.i();
    }

    public final void B(eu6 eu6Var) {
        eu6Var.getClass();
        this.params_ = eu6Var;
    }

    public final void C() {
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 3:
                return new du6();
            case 4:
                return new cu6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (du6.class) {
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

    public final eu6 x() {
        eu6 eu6Var = this.params_;
        return eu6Var == null ? eu6.x() : eu6Var;
    }

    public final int y() {
        return this.version_;
    }
}
