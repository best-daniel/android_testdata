package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bo1 extends f {
    private static final bo1 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    private static volatile qs8 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private c51 keyValue_ = c51.b;
    private int version_;

    static {
        bo1 bo1Var = new bo1();
        DEFAULT_INSTANCE = bo1Var;
        f.u(bo1.class, bo1Var);
    }

    public static bo1 A(c51 c51Var, jv4 jv4Var) {
        return (bo1) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static ao1 z() {
        return (ao1) DEFAULT_INSTANCE.i();
    }

    public final void B(z41 z41Var) {
        this.keyValue_ = z41Var;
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"version_", "keyValue_"});
            case 3:
                return new bo1();
            case 4:
                return new ao1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (bo1.class) {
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
        return this.keyValue_;
    }

    public final int y() {
        return this.version_;
    }
}
