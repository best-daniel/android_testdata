package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cc7 extends e {
    private static final cc7 DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 3;
    public static final int MID_TO_TRACK_ID_FIELD_NUMBER = 4;
    private static volatile rs8 PARSER = null;
    public static final int SDP_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int id_;
    private gp7 midToTrackId_ = gp7.b;
    private String type_ = "";
    private String sdp_ = "";

    static {
        cc7 cc7Var = new cc7();
        DEFAULT_INSTANCE = cc7Var;
        e.o(cc7.class, cc7Var);
    }

    public static cc7 s() {
        return DEFAULT_INSTANCE;
    }

    public static ac7 w() {
        return (ac7) DEFAULT_INSTANCE.e();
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u00042", new Object[]{"type_", "sdp_", "id_", "midToTrackId_", bc7.a});
            case 3:
                return new cc7();
            case 4:
                return new ac7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (cc7.class) {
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

    public final void r() {
        this.id_ = 0;
    }

    public final int t() {
        return this.id_;
    }

    public final String u() {
        return this.sdp_;
    }

    public final String v() {
        return this.type_;
    }

    public final void x(int i) {
        this.id_ = i;
    }

    public final void y(String str) {
        str.getClass();
        this.sdp_ = str;
    }

    public final void z(String str) {
        str.getClass();
        this.type_ = str;
    }
}
