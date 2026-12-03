package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i87 extends e {
    public static final int ADDRESS_FIELD_NUMBER = 9;
    public static final int BROWSER_FIELD_NUMBER = 7;
    public static final int BROWSER_VERSION_FIELD_NUMBER = 8;
    public static final int CAPABILITIES_FIELD_NUMBER = 13;
    public static final int CLIENT_PROTOCOL_FIELD_NUMBER = 12;
    private static final i87 DEFAULT_INSTANCE;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 6;
    public static final int NETWORK_FIELD_NUMBER = 10;
    public static final int OS_FIELD_NUMBER = 4;
    public static final int OS_VERSION_FIELD_NUMBER = 5;
    public static final int OTHER_SDKS_FIELD_NUMBER = 11;
    private static volatile rs8 PARSER = null;
    public static final int PROTOCOL_FIELD_NUMBER = 3;
    public static final int SDK_FIELD_NUMBER = 1;
    public static final int VERSION_FIELD_NUMBER = 2;
    private static final pb6 capabilities_converter_ = new sm6(1);
    private int capabilitiesMemoizedSerializedSize;
    private int clientProtocol_;
    private int protocol_;
    private int sdk_;
    private String version_ = "";
    private String os_ = "";
    private String osVersion_ = "";
    private String deviceModel_ = "";
    private String browser_ = "";
    private String browserVersion_ = "";
    private String address_ = "";
    private String network_ = "";
    private String otherSdks_ = "";
    private ob6 capabilities_ = ha6.d;

    static {
        i87 i87Var = new i87();
        DEFAULT_INSTANCE = i87Var;
        e.o(i87.class, i87Var);
    }

    public static f87 v() {
        return (f87) DEFAULT_INSTANCE.e();
    }

    public final void A() {
        this.sdk_ = h87.ANDROID.a();
    }

    public final void B() {
        this.version_ = "2.26.1";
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
                return new ql9(DEFAULT_INSTANCE, "\u0000\r\u0000\u0000\u0001\r\r\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003\u0004\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\f\u0004\r,", new Object[]{"sdk_", "version_", "protocol_", "os_", "osVersion_", "deviceModel_", "browser_", "browserVersion_", "address_", "network_", "otherSdks_", "clientProtocol_", "capabilities_"});
            case 3:
                return new i87();
            case 4:
                return new f87(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                rs8 rs8Var = PARSER;
                if (rs8Var != null) {
                    return rs8Var;
                }
                synchronized (i87.class) {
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
        return this.deviceModel_;
    }

    public final String s() {
        return this.os_;
    }

    public final String t() {
        return this.osVersion_;
    }

    public final String u() {
        return this.version_;
    }

    public final void w(int i) {
        this.clientProtocol_ = i;
    }

    public final void x(String str) {
        str.getClass();
        this.deviceModel_ = str;
    }

    public final void y() {
        this.os_ = "android";
    }

    public final void z(String str) {
        this.osVersion_ = str;
    }
}
