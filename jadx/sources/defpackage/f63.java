package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f63 extends mv6 implements ma5 {
    public static final f63 A1;
    public static final f63 B1;
    public static final f63 C1;
    public static final f63 D1;
    public static final f63 E1;
    public static final f63 F1;
    public static final f63 G1;
    public static final f63 H1;
    public static final f63 I1;
    public static final f63 J1;
    public static final f63 K1;
    public static final f63 L1;
    public static final f63 M1;
    public static final f63 N1;
    public static final f63 O1;
    public static final f63 P1;
    public static final f63 Q1;
    public static final f63 R1;
    public static final f63 S1;
    public static final f63 X;
    public static final f63 Y;
    public static final f63 Z;
    public static final f63 b;
    public static final f63 c;
    public static final f63 d;
    public static final f63 e;
    public static final f63 f;
    public static final f63 g;
    public static final f63 y1;
    public static final f63 z1;
    public final /* synthetic */ int a;

    static {
        int i = 0;
        b = new f63(i, 0);
        c = new f63(i, 1);
        d = new f63(i, 2);
        e = new f63(i, 3);
        f = new f63(i, 4);
        g = new f63(i, 5);
        X = new f63(i, 6);
        Y = new f63(i, 7);
        Z = new f63(i, 8);
        y1 = new f63(i, 9);
        z1 = new f63(i, 10);
        A1 = new f63(i, 11);
        B1 = new f63(i, 12);
        C1 = new f63(i, 13);
        D1 = new f63(i, 14);
        E1 = new f63(i, 15);
        F1 = new f63(i, 16);
        G1 = new f63(i, 17);
        H1 = new f63(i, 18);
        I1 = new f63(i, 19);
        J1 = new f63(i, 20);
        K1 = new f63(i, 21);
        L1 = new f63(i, 22);
        M1 = new f63(i, 23);
        N1 = new f63(i, 24);
        O1 = new f63(i, 25);
        P1 = new f63(i, 26);
        Q1 = new f63(i, 27);
        R1 = new f63(i, 28);
        S1 = new f63(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f63(int i, int i2) {
        super(i);
        this.a = i2;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                h63.b("LocalAutofillManager");
                throw null;
            case 2:
                h63.b("LocalAutofillTree");
                throw null;
            case 3:
                h63.b("LocalClipboard");
                throw null;
            case 4:
                h63.b("LocalClipboardManager");
                throw null;
            case 5:
                return Boolean.TRUE;
            case 6:
                h63.b("LocalDensity");
                throw null;
            case 7:
                h63.b("LocalFocusManager");
                throw null;
            case 8:
                h63.b("LocalFontFamilyResolver");
                throw null;
            case 9:
                h63.b("LocalFontLoader");
                throw null;
            case 10:
                h63.b("LocalGraphicsContext");
                throw null;
            case 11:
                h63.b("LocalHapticFeedback");
                throw null;
            case 12:
                h63.b("LocalInputManager");
                throw null;
            case 13:
                h63.b("LocalLayoutDirection");
                throw null;
            case 14:
                return null;
            case 15:
                h63.b("LocalProvidableLocaleList");
                throw null;
            case 16:
                return Boolean.FALSE;
            case 17:
            case 18:
                return null;
            case 19:
                h63.b("LocalTextToolbar");
                throw null;
            case 20:
                h63.b("LocalUriHandler");
                throw null;
            case 21:
                h63.b("LocalViewConfiguration");
                throw null;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                h63.b("LocalWindowInfo");
                throw null;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return Boolean.TRUE;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return Boolean.FALSE;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return Boolean.FALSE;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new gb6();
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                try {
                    Class.forName("com.kakao.sdk.partner.model.KakaoPhase");
                    return "partner";
                } catch (ClassNotFoundException unused) {
                    return "open";
                }
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new lw6(3);
            default:
                return null;
        }
    }
}
