package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bd7 extends e {
    public static final int CID_FIELD_NUMBER = 1;
    private static final bd7 DEFAULT_INSTANCE;
    private static volatile rs8 PARSER = null;
    public static final int TRACK_FIELD_NUMBER = 2;
    private String cid_ = "";
    private ka7 track_;

    static {
        bd7 bd7Var = new bd7();
        DEFAULT_INSTANCE = bd7Var;
        e.o(bd7.class, bd7Var);
    }

    public static bd7 s() {
        return DEFAULT_INSTANCE;
    }

    public static ad7 u() {
        return (ad7) DEFAULT_INSTANCE.e();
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"cid_", "track_"});
            case 3:
                return new bd7();
            case 4:
                return new ad7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (bd7.class) {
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

    public final String r() {
        return this.cid_;
    }

    public final ka7 t() {
        ka7 ka7Var = this.track_;
        return ka7Var == null ? ka7.s() : ka7Var;
    }

    public final void v(String str) {
        str.getClass();
        this.cid_ = str;
    }

    public final void w(ka7 ka7Var) {
        ka7Var.getClass();
        this.track_ = ka7Var;
    }
}
