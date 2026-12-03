package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class da7 extends e {
    public static final int AGENT_PROTOCOL_FIELD_NUMBER = 7;
    public static final int DEBUG_INFO_FIELD_NUMBER = 6;
    private static final da7 DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 1;
    public static final int NODE_ID_FIELD_NUMBER = 5;
    private static volatile rs8 PARSER = null;
    public static final int PROTOCOL_FIELD_NUMBER = 3;
    public static final int REGION_FIELD_NUMBER = 4;
    public static final int VERSION_FIELD_NUMBER = 2;
    private int agentProtocol_;
    private int edition_;
    private int protocol_;
    private String version_ = "";
    private String region_ = "";
    private String nodeId_ = "";
    private String debugInfo_ = "";

    static {
        da7 da7Var = new da7();
        DEFAULT_INSTANCE = da7Var;
        e.o(da7.class, da7Var);
    }

    public static da7 r() {
        return DEFAULT_INSTANCE;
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\u0004\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\u0004", new Object[]{"edition_", "version_", "protocol_", "region_", "nodeId_", "debugInfo_", "agentProtocol_"});
            case 3:
                return new da7();
            case 4:
                return new r77(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (da7.class) {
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

    public final ca7 s() {
        ca7 ca7Var;
        int i = this.edition_;
        if (i != 0) {
            ca7Var = i != 1 ? null : ca7.Cloud;
        } else {
            ca7Var = ca7.Standard;
        }
        return ca7Var == null ? ca7.UNRECOGNIZED : ca7Var;
    }
}
