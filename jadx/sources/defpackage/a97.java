package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a97 extends e {
    public static final int ATTRIBUTES_FIELD_NUMBER = 3;
    private static final a97 DEFAULT_INSTANCE;
    private static volatile rs8 PARSER = null;
    public static final int REASON_FIELD_NUMBER = 2;
    public static final int STREAM_ID_FIELD_NUMBER = 1;
    private gp7 attributes_ = gp7.b;
    private String streamId_ = "";
    private String reason_ = "";

    static {
        a97 a97Var = new a97();
        DEFAULT_INSTANCE = a97Var;
        e.o(a97.class, a97Var);
    }

    public static a97 r() {
        return DEFAULT_INSTANCE;
    }

    public static z87 u() {
        return (z87) DEFAULT_INSTANCE.e();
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u00032", new Object[]{"streamId_", "reason_", "attributes_", y87.a});
            case 3:
                return new a97();
            case 4:
                return new z87(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (a97.class) {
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

    public final String s() {
        return this.reason_;
    }

    public final String t() {
        return this.streamId_;
    }

    public final void v(String str) {
        str.getClass();
        this.reason_ = str;
    }

    public final void w(String str) {
        str.getClass();
        this.streamId_ = str;
    }
}
