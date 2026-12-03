package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b97 extends e {
    private static final b97 DEFAULT_INSTANCE;
    public static final int ENCRYPTION_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 3;
    private static volatile rs8 PARSER = null;
    public static final int PUB_HANDLE_FIELD_NUMBER = 1;
    public static final int SID_FIELD_NUMBER = 2;
    private int encryption_;
    private int pubHandle_;
    private String sid_ = "";
    private String name_ = "";

    static {
        b97 b97Var = new b97();
        DEFAULT_INSTANCE = b97Var;
        e.o(b97.class, b97Var);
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\f", new Object[]{"pubHandle_", "sid_", "name_", "encryption_"});
            case 3:
                return new b97();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (b97.class) {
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
