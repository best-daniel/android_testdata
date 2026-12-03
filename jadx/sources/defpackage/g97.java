package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g97 extends e {
    private static final g97 DEFAULT_INSTANCE;
    public static final int ENCRYPTED_VALUE_FIELD_NUMBER = 4;
    public static final int ENCRYPTION_TYPE_FIELD_NUMBER = 1;
    public static final int IV_FIELD_NUMBER = 2;
    public static final int KEY_INDEX_FIELD_NUMBER = 3;
    private static volatile rs8 PARSER;
    private d51 encryptedValue_;
    private int encryptionType_;
    private d51 iv_;
    private int keyIndex_;

    static {
        g97 g97Var = new g97();
        DEFAULT_INSTANCE = g97Var;
        e.o(g97.class, g97Var);
    }

    public g97() {
        a51 a51Var = d51.b;
        this.iv_ = a51Var;
        this.encryptedValue_ = a51Var;
    }

    public static g97 r() {
        return DEFAULT_INSTANCE;
    }

    public static f97 w() {
        return (f97) DEFAULT_INSTANCE.e();
    }

    public final void A(int i) {
        this.keyIndex_ = i;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002\n\u0003\u000b\u0004\n", new Object[]{"encryptionType_", "iv_", "keyIndex_", "encryptedValue_"});
            case 3:
                return new g97();
            case 4:
                return new f97(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (g97.class) {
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

    public final d51 s() {
        return this.encryptedValue_;
    }

    public final j97 t() {
        j97 j97Var;
        int i = this.encryptionType_;
        if (i == 0) {
            j97Var = j97.NONE;
        } else if (i != 1) {
            j97Var = i != 2 ? null : j97.CUSTOM;
        } else {
            j97Var = j97.GCM;
        }
        return j97Var == null ? j97.UNRECOGNIZED : j97Var;
    }

    public final d51 u() {
        return this.iv_;
    }

    public final int v() {
        return this.keyIndex_;
    }

    public final void x(a51 a51Var) {
        this.encryptedValue_ = a51Var;
    }

    public final void y() {
        this.encryptionType_ = j97.GCM.a();
    }

    public final void z(a51 a51Var) {
        this.iv_ = a51Var;
    }
}
