package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ao5 extends f {
    private static final ao5 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile qs8 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private c51 keyValue_ = c51.b;
    private go5 params_;
    private int version_;

    static {
        ao5 ao5Var = new ao5();
        DEFAULT_INSTANCE = ao5Var;
        f.u(ao5.class, ao5Var);
    }

    public static zn5 B() {
        return (zn5) DEFAULT_INSTANCE.i();
    }

    public static ao5 C(c51 c51Var, jv4 jv4Var) {
        return (ao5) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static ao5 x() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.version_;
    }

    public final void D(z41 z41Var) {
        this.keyValue_ = z41Var;
    }

    public final void E(go5 go5Var) {
        go5Var.getClass();
        this.params_ = go5Var;
    }

    public final void F() {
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 3:
                return new ao5();
            case 4:
                return new zn5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (ao5.class) {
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
        return this.keyValue_;
    }

    public final go5 z() {
        go5 go5Var = this.params_;
        return go5Var == null ? go5.x() : go5Var;
    }
}
