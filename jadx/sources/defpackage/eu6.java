package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eu6 extends f {
    private static final eu6 DEFAULT_INSTANCE;
    public static final int DEK_TEMPLATE_FIELD_NUMBER = 2;
    public static final int KEK_URI_FIELD_NUMBER = 1;
    private static volatile qs8 PARSER;
    private qr6 dekTemplate_;
    private String kekUri_ = "";

    static {
        eu6 eu6Var = new eu6();
        DEFAULT_INSTANCE = eu6Var;
        f.u(eu6.class, eu6Var);
    }

    public static eu6 B(c51 c51Var, jv4 jv4Var) {
        return (eu6) f.s(DEFAULT_INSTANCE, c51Var, jv4Var);
    }

    public static eu6 x() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        return this.dekTemplate_ != null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f
    public final Object j(int i) {
        qs8 hd5Var;
        switch (hh3.B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"kekUri_", "dekTemplate_"});
            case 3:
                return new eu6();
            case 4:
                return new do1(DEFAULT_INSTANCE, 4);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (eu6.class) {
                    try {
                        hd5Var = PARSER;
                        if (hd5Var == null) {
                            hd5Var = new hd5();
                            PARSER = hd5Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return hd5Var;
            default:
                s16.e();
                return null;
        }
    }

    public final qr6 y() {
        qr6 qr6Var = this.dekTemplate_;
        return qr6Var == null ? qr6.x() : qr6Var;
    }

    public final String z() {
        return this.kekUri_;
    }
}
