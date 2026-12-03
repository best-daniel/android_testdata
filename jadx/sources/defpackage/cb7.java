package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cb7 extends e {
    private static final cb7 DEFAULT_INSTANCE;
    private static volatile rs8 PARSER = null;
    public static final int PUBLISHER_IDENTITY_FIELD_NUMBER = 1;
    public static final int PUBLISHER_SID_FIELD_NUMBER = 2;
    public static final int TRACK_SID_FIELD_NUMBER = 3;
    private String publisherIdentity_ = "";
    private String publisherSid_ = "";
    private String trackSid_ = "";

    static {
        cb7 cb7Var = new cb7();
        DEFAULT_INSTANCE = cb7Var;
        e.o(cb7.class, cb7Var);
    }

    public static cb7 r() {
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"publisherIdentity_", "publisherSid_", "trackSid_"});
            case 3:
                return new cb7();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (cb7.class) {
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
