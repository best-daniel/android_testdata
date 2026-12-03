package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bb7 extends e {
    private static final bb7 DEFAULT_INSTANCE;
    public static final int LAST_SEQ_FIELD_NUMBER = 2;
    private static volatile rs8 PARSER = null;
    public static final int PUBLISHER_SID_FIELD_NUMBER = 1;
    private int lastSeq_;
    private String publisherSid_ = "";

    static {
        bb7 bb7Var = new bb7();
        DEFAULT_INSTANCE = bb7Var;
        e.o(bb7.class, bb7Var);
    }

    public static ab7 r() {
        return (ab7) DEFAULT_INSTANCE.e();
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u000b", new Object[]{"publisherSid_", "lastSeq_"});
            case 3:
                return new bb7();
            case 4:
                return new ab7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (bb7.class) {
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

    public final void s(int i) {
        this.lastSeq_ = i;
    }

    public final void t(String str) {
        str.getClass();
        this.publisherSid_ = str;
    }
}
