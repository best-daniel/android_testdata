package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fc7 extends e {
    public static final int ADD_TRACK_FIELD_NUMBER = 4;
    public static final int ANSWER_FIELD_NUMBER = 2;
    private static final fc7 DEFAULT_INSTANCE;
    public static final int LEAVE_FIELD_NUMBER = 8;
    public static final int MUTE_FIELD_NUMBER = 5;
    public static final int OFFER_FIELD_NUMBER = 1;
    private static volatile rs8 PARSER = null;
    public static final int PING_FIELD_NUMBER = 14;
    public static final int PING_REQ_FIELD_NUMBER = 16;
    public static final int PUBLISH_DATA_TRACK_REQUEST_FIELD_NUMBER = 19;
    public static final int SIMULATE_FIELD_NUMBER = 13;
    public static final int SUBSCRIPTION_FIELD_NUMBER = 6;
    public static final int SUBSCRIPTION_PERMISSION_FIELD_NUMBER = 11;
    public static final int SYNC_STATE_FIELD_NUMBER = 12;
    public static final int TRACK_SETTING_FIELD_NUMBER = 7;
    public static final int TRICKLE_FIELD_NUMBER = 3;
    public static final int UNPUBLISH_DATA_TRACK_REQUEST_FIELD_NUMBER = 20;
    public static final int UPDATE_AUDIO_TRACK_FIELD_NUMBER = 17;
    public static final int UPDATE_DATA_SUBSCRIPTION_FIELD_NUMBER = 21;
    public static final int UPDATE_LAYERS_FIELD_NUMBER = 10;
    public static final int UPDATE_METADATA_FIELD_NUMBER = 15;
    public static final int UPDATE_VIDEO_TRACK_FIELD_NUMBER = 18;
    private int messageCase_ = 0;
    private Object message_;

    static {
        fc7 fc7Var = new fc7();
        DEFAULT_INSTANCE = fc7Var;
        e.o(fc7.class, fc7Var);
    }

    public static dc7 s() {
        return (dc7) DEFAULT_INSTANCE.e();
    }

    public final void A(qd7 qd7Var) {
        this.message_ = qd7Var;
        this.messageCase_ = 6;
    }

    public final void B(yc7 yc7Var) {
        this.message_ = yc7Var;
        this.messageCase_ = 12;
    }

    public final void C(sd7 sd7Var) {
        this.message_ = sd7Var;
        this.messageCase_ = 7;
    }

    public final void D(fd7 fd7Var) {
        this.message_ = fd7Var;
        this.messageCase_ = 3;
    }

    public final void E(ld7 ld7Var) {
        this.message_ = ld7Var;
        this.messageCase_ = 17;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0014\u0001\u0000\u0001\u0015\u0014\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e5\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000", new Object[]{"message_", "messageCase_", cc7.class, cc7.class, fd7.class, va7.class, mb7.class, qd7.class, sd7.class, jb7.class, td7.class, uc7.class, yc7.class, jc7.class, od7.class, pb7.class, ld7.class, md7.class, sb7.class, gd7.class, jd7.class});
            case 3:
                return new fc7();
            case 4:
                return new dc7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (fc7.class) {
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

    public final ec7 r() {
        switch (this.messageCase_) {
            case 0:
                return ec7.I1;
            case 1:
                return ec7.a;
            case 2:
                return ec7.b;
            case 3:
                return ec7.c;
            case 4:
                return ec7.d;
            case 5:
                return ec7.e;
            case 6:
                return ec7.f;
            case 7:
                return ec7.g;
            case 8:
                return ec7.X;
            case 9:
            default:
                return null;
            case 10:
                return ec7.Y;
            case 11:
                return ec7.Z;
            case 12:
                return ec7.y1;
            case 13:
                return ec7.z1;
            case 14:
                return ec7.A1;
            case 15:
                return ec7.B1;
            case 16:
                return ec7.C1;
            case 17:
                return ec7.D1;
            case 18:
                return ec7.E1;
            case 19:
                return ec7.F1;
            case 20:
                return ec7.G1;
            case 21:
                return ec7.H1;
        }
    }

    public final void t(va7 va7Var) {
        this.message_ = va7Var;
        this.messageCase_ = 4;
    }

    public final void u(cc7 cc7Var) {
        this.message_ = cc7Var;
        this.messageCase_ = 2;
    }

    public final void v(jb7 jb7Var) {
        this.message_ = jb7Var;
        this.messageCase_ = 8;
    }

    public final void w(mb7 mb7Var) {
        this.message_ = mb7Var;
        this.messageCase_ = 5;
    }

    public final void x(cc7 cc7Var) {
        this.message_ = cc7Var;
        this.messageCase_ = 1;
    }

    public final void y(long j) {
        this.messageCase_ = 14;
        this.message_ = Long.valueOf(j);
    }

    public final void z(pb7 pb7Var) {
        this.message_ = pb7Var;
        this.messageCase_ = 16;
    }
}
