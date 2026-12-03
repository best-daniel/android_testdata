package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eo1 extends f {
    private static final eo1 DEFAULT_INSTANCE;
    private static volatile qs8 PARSER;

    static {
        eo1 eo1Var = new eo1();
        DEFAULT_INSTANCE = eo1Var;
        f.u(eo1.class, eo1Var);
    }

    public static eo1 x() {
        return DEFAULT_INSTANCE;
    }

    public static eo1 y(c51 c51Var, jv4 jv4Var) {
        return (eo1) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 3:
                return new eo1();
            case 4:
                return new do1(DEFAULT_INSTANCE, 0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (eo1.class) {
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
}
