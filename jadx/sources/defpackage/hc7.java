package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hc7 extends e {
    public static final int ANSWER_FIELD_NUMBER = 2;
    public static final int CONNECTION_QUALITY_FIELD_NUMBER = 12;
    public static final int DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER = 29;
    private static final hc7 DEFAULT_INSTANCE;
    public static final int JOIN_FIELD_NUMBER = 1;
    public static final int LEAVE_FIELD_NUMBER = 8;
    public static final int MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER = 25;
    public static final int MUTE_FIELD_NUMBER = 9;
    public static final int OFFER_FIELD_NUMBER = 3;
    private static volatile rs8 PARSER = null;
    public static final int PONG_FIELD_NUMBER = 18;
    public static final int PONG_RESP_FIELD_NUMBER = 20;
    public static final int PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER = 27;
    public static final int RECONNECT_FIELD_NUMBER = 19;
    public static final int REFRESH_TOKEN_FIELD_NUMBER = 16;
    public static final int REQUEST_RESPONSE_FIELD_NUMBER = 22;
    public static final int ROOM_MOVED_FIELD_NUMBER = 24;
    public static final int ROOM_UPDATE_FIELD_NUMBER = 11;
    public static final int SPEAKERS_CHANGED_FIELD_NUMBER = 10;
    public static final int STREAM_STATE_UPDATE_FIELD_NUMBER = 13;
    public static final int SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER = 26;
    public static final int SUBSCRIBED_QUALITY_UPDATE_FIELD_NUMBER = 14;
    public static final int SUBSCRIPTION_PERMISSION_UPDATE_FIELD_NUMBER = 15;
    public static final int SUBSCRIPTION_RESPONSE_FIELD_NUMBER = 21;
    public static final int TRACK_PUBLISHED_FIELD_NUMBER = 6;
    public static final int TRACK_SUBSCRIBED_FIELD_NUMBER = 23;
    public static final int TRACK_UNPUBLISHED_FIELD_NUMBER = 17;
    public static final int TRICKLE_FIELD_NUMBER = 4;
    public static final int UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER = 28;
    public static final int UPDATE_FIELD_NUMBER = 5;
    private int messageCase_ = 0;
    private Object message_;

    static {
        hc7 hc7Var = new hc7();
        DEFAULT_INSTANCE = hc7Var;
        e.o(hc7.class, hc7Var);
    }

    public static gc7 P() {
        return (gc7) DEFAULT_INSTANCE.e();
    }

    public final String A() {
        return this.messageCase_ == 16 ? (String) this.message_ : "";
    }

    public final zb7 B() {
        return this.messageCase_ == 11 ? (zb7) this.message_ : zb7.r();
    }

    public final mc7 C() {
        return this.messageCase_ == 10 ? (mc7) this.message_ : mc7.r();
    }

    public final pc7 D() {
        return this.messageCase_ == 13 ? (pc7) this.message_ : pc7.r();
    }

    public final tc7 E() {
        return this.messageCase_ == 14 ? (tc7) this.message_ : tc7.r();
    }

    public final vc7 F() {
        return this.messageCase_ == 15 ? (vc7) this.message_ : vc7.s();
    }

    public final wc7 G() {
        return this.messageCase_ == 21 ? (wc7) this.message_ : wc7.r();
    }

    public final bd7 H() {
        return this.messageCase_ == 6 ? (bd7) this.message_ : bd7.s();
    }

    public final cd7 I() {
        return this.messageCase_ == 23 ? (cd7) this.message_ : cd7.r();
    }

    public final dd7 J() {
        return this.messageCase_ == 17 ? (dd7) this.message_ : dd7.r();
    }

    public final fd7 K() {
        return this.messageCase_ == 4 ? (fd7) this.message_ : fd7.s();
    }

    public final nb7 L() {
        return this.messageCase_ == 5 ? (nb7) this.message_ : nb7.r();
    }

    public final boolean M() {
        return this.messageCase_ == 1;
    }

    public final boolean N() {
        return this.messageCase_ == 8;
    }

    public final boolean O() {
        return this.messageCase_ == 19;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u001c\u0001\u0000\u0001\u001d\u001c\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010Ȼ\u0000\u0011<\u0000\u00125\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0017<\u0000\u0018<\u0000\u0019<\u0000\u001a<\u0000\u001b<\u0000\u001c<\u0000\u001d<\u0000", new Object[]{"message_", "messageCase_", gb7.class, cc7.class, cc7.class, fd7.class, nb7.class, bd7.class, jb7.class, mb7.class, mc7.class, zb7.class, xa7.class, pc7.class, tc7.class, vc7.class, dd7.class, ub7.class, rb7.class, wc7.class, xb7.class, cd7.class, yb7.class, kb7.class, qc7.class, tb7.class, hd7.class, eb7.class});
            case 3:
                return new hc7();
            case 4:
                return new gc7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (hc7.class) {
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

    public final cc7 r() {
        return this.messageCase_ == 2 ? (cc7) this.message_ : cc7.s();
    }

    public final xa7 s() {
        return this.messageCase_ == 12 ? (xa7) this.message_ : xa7.r();
    }

    public final gb7 t() {
        return this.messageCase_ == 1 ? (gb7) this.message_ : gb7.s();
    }

    public final jb7 u() {
        return this.messageCase_ == 8 ? (jb7) this.message_ : jb7.t();
    }

    public final int v() {
        switch (this.messageCase_) {
            case 0:
                return 29;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
            default:
                return 0;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                return 10;
            case 12:
                return 11;
            case 13:
                return 12;
            case 14:
                return 13;
            case 15:
                return 14;
            case 16:
                return 15;
            case 17:
                return 16;
            case 18:
                return 17;
            case 19:
                return 18;
            case 20:
                return 19;
            case 21:
                return 20;
            case REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return 21;
            case TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return 22;
            case ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return 23;
            case MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return 24;
            case SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return 25;
            case PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return 26;
            case UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return 27;
            case DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                return 28;
        }
    }

    public final mb7 w() {
        return this.messageCase_ == 9 ? (mb7) this.message_ : mb7.r();
    }

    public final cc7 x() {
        return this.messageCase_ == 3 ? (cc7) this.message_ : cc7.s();
    }

    public final rb7 y() {
        return this.messageCase_ == 20 ? (rb7) this.message_ : rb7.r();
    }

    public final ub7 z() {
        return this.messageCase_ == 19 ? (ub7) this.message_ : ub7.s();
    }
}
