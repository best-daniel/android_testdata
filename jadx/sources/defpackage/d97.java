package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d97 extends e {
    public static final int CODECS_FIELD_NUMBER = 1;
    private static final d97 DEFAULT_INSTANCE;
    private static volatile rs8 PARSER = null;
    public static final int PUBLISH_FIELD_NUMBER = 2;
    private sb6 codecs_;
    private sb6 publish_;

    static {
        d97 d97Var = new d97();
        DEFAULT_INSTANCE = d97Var;
        e.o(d97.class, d97Var);
    }

    public d97() {
        qe9 qe9Var = qe9.d;
        this.codecs_ = qe9Var;
        this.publish_ = qe9Var;
    }

    @Override // com.google.protobuf.e
    public final Object f(int i) {
        rs8 id5Var;
        switch (hh3.B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"codecs_", j87.class, "publish_", j87.class});
            case 3:
                return new d97();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (d97.class) {
                    try {
                        id5Var = PARSER;
                        if (id5Var == null) {
                            id5Var = new id5();
                            PARSER = id5Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return id5Var;
            default:
                s16.e();
                return null;
        }
    }
}
