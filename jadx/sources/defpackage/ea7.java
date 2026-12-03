package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea7 extends e {
    public static final int CID_FIELD_NUMBER = 3;
    private static final ea7 DEFAULT_INSTANCE;
    public static final int LAYERS_FIELD_NUMBER = 4;
    public static final int MID_FIELD_NUMBER = 2;
    public static final int MIME_TYPE_FIELD_NUMBER = 1;
    private static volatile rs8 PARSER = null;
    public static final int SDP_CID_FIELD_NUMBER = 6;
    public static final int VIDEO_LAYER_MODE_FIELD_NUMBER = 5;
    private int videoLayerMode_;
    private String mimeType_ = "";
    private String mid_ = "";
    private String cid_ = "";
    private sb6 layers_ = qe9.d;
    private String sdpCid_ = "";

    static {
        ea7 ea7Var = new ea7();
        DEFAULT_INSTANCE = ea7Var;
        e.o(ea7.class, ea7Var);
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u001b\u0005\f\u0006Ȉ", new Object[]{"mimeType_", "mid_", "cid_", "layers_", sa7.class, "videoLayerMode_", "sdpCid_"});
            case 3:
                return new ea7();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (ea7.class) {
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

    public final String r() {
        return this.mimeType_;
    }
}
