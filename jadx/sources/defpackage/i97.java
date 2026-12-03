package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.e;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i97 extends e {
    public static final int CHAT_MESSAGE_FIELD_NUMBER = 3;
    private static final i97 DEFAULT_INSTANCE;
    private static volatile rs8 PARSER = null;
    public static final int RPC_ACK_FIELD_NUMBER = 5;
    public static final int RPC_REQUEST_FIELD_NUMBER = 4;
    public static final int RPC_RESPONSE_FIELD_NUMBER = 6;
    public static final int STREAM_CHUNK_FIELD_NUMBER = 8;
    public static final int STREAM_HEADER_FIELD_NUMBER = 7;
    public static final int STREAM_TRAILER_FIELD_NUMBER = 9;
    public static final int USER_FIELD_NUMBER = 1;
    private int valueCase_ = 0;
    private Object value_;

    static {
        i97 i97Var = new i97();
        DEFAULT_INSTANCE = i97Var;
        e.o(i97.class, i97Var);
    }

    public static h97 A() {
        return (h97) DEFAULT_INSTANCE.e();
    }

    public static i97 B(byte[] bArr) throws InvalidProtocolBufferException {
        i97 i97Var = DEFAULT_INSTANCE;
        int length = bArr.length;
        kv4 kv4VarA = kv4.a();
        e eVarN = i97Var.n();
        try {
            me9 me9Var = me9.c;
            me9Var.getClass();
            aba abaVarA = me9Var.a(eVarN.getClass());
            abaVarA.f(eVarN, bArr, 0, length, new e40(kv4VarA));
            abaVarA.b(eVarN);
            e.d(eVarN);
            return (i97) eVarN;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void C(c87 c87Var) {
        c87Var.getClass();
        this.value_ = c87Var;
        this.valueCase_ = 3;
    }

    public final void D(w97 w97Var) {
        w97Var.getClass();
        this.value_ = w97Var;
        this.valueCase_ = 5;
    }

    public final void E(z97 z97Var) {
        z97Var.getClass();
        this.value_ = z97Var;
        this.valueCase_ = 4;
    }

    public final void F(ba7 ba7Var) {
        ba7Var.getClass();
        this.value_ = ba7Var;
        this.valueCase_ = 6;
    }

    public final void G(r87 r87Var) {
        r87Var.getClass();
        this.value_ = r87Var;
        this.valueCase_ = 8;
    }

    public final void H(u87 u87Var) {
        u87Var.getClass();
        this.value_ = u87Var;
        this.valueCase_ = 7;
    }

    public final void I(a97 a97Var) {
        a97Var.getClass();
        this.value_ = a97Var;
        this.valueCase_ = 9;
    }

    public final void J(pa7 pa7Var) {
        pa7Var.getClass();
        this.value_ = pa7Var;
        this.valueCase_ = 1;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\b\u0001\u0000\u0001\t\b\u0000\u0000\u0000\u0001<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000", new Object[]{"value_", "valueCase_", pa7.class, c87.class, z97.class, w97.class, ba7.class, u87.class, r87.class, a97.class});
            case 3:
                return new i97();
            case 4:
                return new h97(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (i97.class) {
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

    public final c87 r() {
        return this.valueCase_ == 3 ? (c87) this.value_ : c87.r();
    }

    public final w97 s() {
        return this.valueCase_ == 5 ? (w97) this.value_ : w97.r();
    }

    public final z97 t() {
        return this.valueCase_ == 4 ? (z97) this.value_ : z97.r();
    }

    public final ba7 u() {
        return this.valueCase_ == 6 ? (ba7) this.value_ : ba7.r();
    }

    public final r87 v() {
        return this.valueCase_ == 8 ? (r87) this.value_ : r87.s();
    }

    public final u87 w() {
        return this.valueCase_ == 7 ? (u87) this.value_ : u87.u();
    }

    public final a97 x() {
        return this.valueCase_ == 9 ? (a97) this.value_ : a97.r();
    }

    public final pa7 y() {
        return this.valueCase_ == 1 ? (pa7) this.value_ : pa7.r();
    }

    public final int z() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
            default:
                return 0;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
        }
    }
}
