package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ba7 extends e {
    public static final int COMPRESSED_PAYLOAD_FIELD_NUMBER = 4;
    private static final ba7 DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 3;
    private static volatile rs8 PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 2;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private Object value_;
    private int valueCase_ = 0;
    private String requestId_ = "";

    static {
        ba7 ba7Var = new ba7();
        DEFAULT_INSTANCE = ba7Var;
        e.o(ba7.class, ba7Var);
    }

    public static ba7 r() {
        return DEFAULT_INSTANCE;
    }

    public static aa7 x() {
        return (aa7) DEFAULT_INSTANCE.e();
    }

    public final void A(String str) {
        str.getClass();
        this.requestId_ = str;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȼ\u0000\u0003<\u0000\u0004=\u0000", new Object[]{"value_", "valueCase_", "requestId_", y97.class});
            case 3:
                return new ba7();
            case 4:
                return new aa7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (ba7.class) {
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

    public final y97 s() {
        return this.valueCase_ == 3 ? (y97) this.value_ : y97.t();
    }

    public final String t() {
        return this.valueCase_ == 2 ? (String) this.value_ : "";
    }

    public final String u() {
        return this.requestId_;
    }

    public final boolean v() {
        return this.valueCase_ == 3;
    }

    public final boolean w() {
        return this.valueCase_ == 2;
    }

    public final void y(y97 y97Var) {
        this.value_ = y97Var;
        this.valueCase_ = 3;
    }

    public final void z(String str) {
        this.valueCase_ = 2;
        this.value_ = str;
    }
}
