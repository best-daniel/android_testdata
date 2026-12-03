package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fd7 extends e {
    public static final int CANDIDATEINIT_FIELD_NUMBER = 1;
    private static final fd7 DEFAULT_INSTANCE;
    public static final int FINAL_FIELD_NUMBER = 3;
    private static volatile rs8 PARSER = null;
    public static final int TARGET_FIELD_NUMBER = 2;
    private String candidateInit_ = "";
    private boolean final_;
    private int target_;

    static {
        fd7 fd7Var = new fd7();
        DEFAULT_INSTANCE = fd7Var;
        e.o(fd7.class, fd7Var);
    }

    public static fd7 s() {
        return DEFAULT_INSTANCE;
    }

    public static ed7 u() {
        return (ed7) DEFAULT_INSTANCE.e();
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u0007", new Object[]{"candidateInit_", "target_", "final_"});
            case 3:
                return new fd7();
            case 4:
                return new ed7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (fd7.class) {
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
        return this.candidateInit_;
    }

    public final ic7 t() {
        ic7 ic7Var;
        int i = this.target_;
        if (i != 0) {
            ic7Var = i != 1 ? null : ic7.SUBSCRIBER;
        } else {
            ic7Var = ic7.PUBLISHER;
        }
        return ic7Var == null ? ic7.UNRECOGNIZED : ic7Var;
    }

    public final void v(String str) {
        this.candidateInit_ = str;
    }

    public final void w(ic7 ic7Var) {
        this.target_ = ic7Var.a();
    }
}
