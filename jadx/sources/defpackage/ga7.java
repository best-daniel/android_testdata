package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga7 extends e {
    public static final int ACTIVE_FIELD_NUMBER = 3;
    private static final ga7 DEFAULT_INSTANCE;
    public static final int LEVEL_FIELD_NUMBER = 2;
    private static volatile rs8 PARSER = null;
    public static final int SID_FIELD_NUMBER = 1;
    private boolean active_;
    private float level_;
    private String sid_ = "";

    static {
        ga7 ga7Var = new ga7();
        DEFAULT_INSTANCE = ga7Var;
        e.o(ga7.class, ga7Var);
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0001\u0003\u0007", new Object[]{"sid_", "level_", "active_"});
            case 3:
                return new ga7();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (ga7.class) {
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

    public final boolean r() {
        return this.active_;
    }

    public final float s() {
        return this.level_;
    }

    public final String t() {
        return this.sid_;
    }
}
