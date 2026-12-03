package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fb7 extends e {
    public static final int CREDENTIAL_FIELD_NUMBER = 3;
    private static final fb7 DEFAULT_INSTANCE;
    private static volatile rs8 PARSER = null;
    public static final int URLS_FIELD_NUMBER = 1;
    public static final int USERNAME_FIELD_NUMBER = 2;
    private sb6 urls_ = qe9.d;
    private String username_ = "";
    private String credential_ = "";

    static {
        fb7 fb7Var = new fb7();
        DEFAULT_INSTANCE = fb7Var;
        e.o(fb7.class, fb7Var);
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ț\u0002Ȉ\u0003Ȉ", new Object[]{"urls_", "username_", "credential_"});
            case 3:
                return new fb7();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (fb7.class) {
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
        return this.credential_;
    }

    public final sb6 s() {
        return this.urls_;
    }

    public final String t() {
        return this.username_;
    }
}
