package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ae extends f {
    private static final ae DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile qs8 PARSER;
    private int keySize_;
    private he params_;

    static {
        ae aeVar = new ae();
        DEFAULT_INSTANCE = aeVar;
        f.u(ae.class, aeVar);
    }

    public static ae A(c51 c51Var, jv4 jv4Var) {
        return (ae) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static zd z() {
        return (zd) DEFAULT_INSTANCE.i();
    }

    public final void B() {
        this.keySize_ = 32;
    }

    public final void C(he heVar) {
        this.params_ = heVar;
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"keySize_", "params_"});
            case 3:
                return new ae();
            case 4:
                return new zd(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (ae.class) {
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
        return this.keySize_;
    }

    public final he y() {
        he heVar = this.params_;
        return heVar == null ? he.x() : heVar;
    }
}
