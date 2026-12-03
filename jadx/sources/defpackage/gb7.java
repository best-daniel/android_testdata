package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gb7 extends e {
    public static final int ALTERNATIVE_URL_FIELD_NUMBER = 7;
    public static final int CLIENT_CONFIGURATION_FIELD_NUMBER = 8;
    private static final gb7 DEFAULT_INSTANCE;
    public static final int ENABLED_PUBLISH_CODECS_FIELD_NUMBER = 14;
    public static final int FAST_PUBLISH_FIELD_NUMBER = 15;
    public static final int ICE_SERVERS_FIELD_NUMBER = 5;
    public static final int OTHER_PARTICIPANTS_FIELD_NUMBER = 3;
    private static volatile rs8 PARSER = null;
    public static final int PARTICIPANT_FIELD_NUMBER = 2;
    public static final int PING_INTERVAL_FIELD_NUMBER = 11;
    public static final int PING_TIMEOUT_FIELD_NUMBER = 10;
    public static final int ROOM_FIELD_NUMBER = 1;
    public static final int SERVER_INFO_FIELD_NUMBER = 12;
    public static final int SERVER_REGION_FIELD_NUMBER = 9;
    public static final int SERVER_VERSION_FIELD_NUMBER = 4;
    public static final int SIF_TRAILER_FIELD_NUMBER = 13;
    public static final int SUBSCRIBER_PRIMARY_FIELD_NUMBER = 6;
    private String alternativeUrl_;
    private e87 clientConfiguration_;
    private sb6 enabledPublishCodecs_;
    private boolean fastPublish_;
    private sb6 iceServers_;
    private sb6 otherParticipants_;
    private q97 participant_;
    private int pingInterval_;
    private int pingTimeout_;
    private u97 room_;
    private da7 serverInfo_;
    private String serverRegion_;
    private String serverVersion_;
    private d51 sifTrailer_;
    private boolean subscriberPrimary_;

    static {
        gb7 gb7Var = new gb7();
        DEFAULT_INSTANCE = gb7Var;
        e.o(gb7.class, gb7Var);
    }

    public gb7() {
        qe9 qe9Var = qe9.d;
        this.otherParticipants_ = qe9Var;
        this.serverVersion_ = "";
        this.iceServers_ = qe9Var;
        this.alternativeUrl_ = "";
        this.serverRegion_ = "";
        this.sifTrailer_ = d51.b;
        this.enabledPublishCodecs_ = qe9Var;
    }

    public static gb7 s() {
        return DEFAULT_INSTANCE;
    }

    public final u97 A() {
        u97 u97Var = this.room_;
        return u97Var == null ? u97.s() : u97Var;
    }

    public final da7 B() {
        da7 da7Var = this.serverInfo_;
        return da7Var == null ? da7.r() : da7Var;
    }

    public final String C() {
        return this.serverVersion_;
    }

    public final d51 D() {
        return this.sifTrailer_;
    }

    public final boolean E() {
        return this.subscriberPrimary_;
    }

    public final boolean F() {
        return this.clientConfiguration_ != null;
    }

    public final boolean G() {
        return this.participant_ != null;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u000f\u0000\u0000\u0001\u000f\u000f\u0000\u0003\u0000\u0001\t\u0002\t\u0003\u001b\u0004Ȉ\u0005\u001b\u0006\u0007\u0007Ȉ\b\t\tȈ\n\u0004\u000b\u0004\f\t\r\n\u000e\u001b\u000f\u0007", new Object[]{"room_", "participant_", "otherParticipants_", q97.class, "serverVersion_", "iceServers_", fb7.class, "subscriberPrimary_", "alternativeUrl_", "clientConfiguration_", "serverRegion_", "pingTimeout_", "pingInterval_", "serverInfo_", "sifTrailer_", "enabledPublishCodecs_", j87.class, "fastPublish_"});
            case 3:
                return new gb7();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (gb7.class) {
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

    public final e87 r() {
        e87 e87Var = this.clientConfiguration_;
        return e87Var == null ? e87.r() : e87Var;
    }

    public final sb6 t() {
        return this.enabledPublishCodecs_;
    }

    public final boolean u() {
        return this.fastPublish_;
    }

    public final sb6 v() {
        return this.iceServers_;
    }

    public final sb6 w() {
        return this.otherParticipants_;
    }

    public final q97 x() {
        q97 q97Var = this.participant_;
        return q97Var == null ? q97.t() : q97Var;
    }

    public final int y() {
        return this.pingInterval_;
    }

    public final int z() {
        return this.pingTimeout_;
    }
}
