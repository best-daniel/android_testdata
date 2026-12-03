package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c87 extends e {
    private static final c87 DEFAULT_INSTANCE;
    public static final int DELETED_FIELD_NUMBER = 5;
    public static final int EDIT_TIMESTAMP_FIELD_NUMBER = 3;
    public static final int GENERATED_FIELD_NUMBER = 6;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int MESSAGE_FIELD_NUMBER = 4;
    private static volatile rs8 PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 2;
    private int bitField0_;
    private boolean deleted_;
    private long editTimestamp_;
    private boolean generated_;
    private String id_ = "";
    private String message_ = "";
    private long timestamp_;

    static {
        c87 c87Var = new c87();
        DEFAULT_INSTANCE = c87Var;
        e.o(c87.class, c87Var);
    }

    public static c87 r() {
        return DEFAULT_INSTANCE;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003ဂ\u0000\u0004Ȉ\u0005\u0007\u0006\u0007", new Object[]{"bitField0_", "id_", "timestamp_", "editTimestamp_", "message_", "deleted_", "generated_"});
            case 3:
                return new c87();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (c87.class) {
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
