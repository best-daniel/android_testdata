package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d3a extends f {
    private static final d3a DEFAULT_INSTANCE;
    public static final int MGF1_HASH_FIELD_NUMBER = 2;
    private static volatile qs8 PARSER = null;
    public static final int SALT_LENGTH_FIELD_NUMBER = 3;
    public static final int SIG_HASH_FIELD_NUMBER = 1;
    private int mgf1Hash_;
    private int saltLength_;
    private int sigHash_;

    static {
        d3a d3aVar = new d3a();
        DEFAULT_INSTANCE = d3aVar;
        f.u(d3a.class, d3aVar);
    }

    public static c3a B() {
        return (c3a) DEFAULT_INSTANCE.i();
    }

    public static d3a x() {
        return DEFAULT_INSTANCE;
    }

    public final zl5 A() {
        zl5 zl5VarA = zl5.a(this.sigHash_);
        return zl5VarA == null ? zl5.UNRECOGNIZED : zl5VarA;
    }

    public final void C(zl5 zl5Var) {
        this.mgf1Hash_ = zl5Var.b();
    }

    public final void D(int i) {
        this.saltLength_ = i;
    }

    public final void E(zl5 zl5Var) {
        this.sigHash_ = zl5Var.b();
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
                return new pl9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0004", new Object[]{"sigHash_", "mgf1Hash_", "saltLength_"});
            case 3:
                return new d3a();
            case 4:
                return new c3a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qs8 qs8Var = PARSER;
                if (qs8Var != null) {
                    return qs8Var;
                }
                synchronized (d3a.class) {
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

    public final zl5 y() {
        zl5 zl5VarA = zl5.a(this.mgf1Hash_);
        return zl5VarA == null ? zl5.UNRECOGNIZED : zl5VarA;
    }

    public final int z() {
        return this.saltLength_;
    }
}
