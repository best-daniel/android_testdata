package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class do5 extends f {
    private static final do5 DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile qs8 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private go5 params_;
    private int version_;

    static {
        do5 do5Var = new do5();
        DEFAULT_INSTANCE = do5Var;
        f.u(do5.class, do5Var);
    }

    public static co5 A() {
        return (co5) DEFAULT_INSTANCE.i();
    }

    public static do5 B(c51 c51Var, jv4 jv4Var) {
        return (do5) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static do5 x() {
        return DEFAULT_INSTANCE;
    }

    public final void C(int i) {
        this.keySize_ = i;
    }

    public final void D(go5 go5Var) {
        this.params_ = go5Var;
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"params_", "keySize_", "version_"});
            case 3:
                return new do5();
            case 4:
                return new co5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (do5.class) {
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

    public final int y() {
        return this.keySize_;
    }

    public final go5 z() {
        go5 go5Var = this.params_;
        return go5Var == null ? go5.x() : go5Var;
    }
}
