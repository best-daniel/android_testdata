package defpackage;

import com.stytch.sdk.common.ConstantsKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class imd implements qyd {
    public final /* synthetic */ int a;
    public static final imd b = new imd(0);
    public static final imd c = new imd(1);
    public static final imd d = new imd(2);
    public static final imd e = new imd(3);
    public static final imd f = new imd(4);
    public static final imd g = new imd(5);
    public static final imd h = new imd(6);
    public static final imd i = new imd(7);
    public static final imd j = new imd(8);
    public static final imd k = new imd(9);
    public static final imd l = new imd(10);
    public static final imd m = new imd(11);
    public static final imd n = new imd(12);
    public static final imd o = new imd(13);
    public static final imd p = new imd(14);
    public static final imd q = new imd(15);
    public static final imd r = new imd(16);
    public static final imd s = new imd(17);
    public static final imd t = new imd(18);
    public static final imd u = new imd(19);
    public static final imd v = new imd(20);
    public static final imd w = new imd(21);
    public static final imd x = new imd(22);
    public static final imd y = new imd(23);
    public static final imd z = new imd(24);
    public static final imd A = new imd(25);
    public static final imd B = new imd(26);
    public static final imd C = new imd(27);
    public static final imd D = new imd(28);
    public static final imd E = new imd(29);

    public /* synthetic */ imd(int i2) {
        this.a = i2;
    }

    @Override // defpackage.qyd
    public final boolean zza(int i2) {
        switch (this.a) {
            case 0:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        return true;
                    default:
                        return false;
                }
            case 1:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 2:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 3:
                switch (i2) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        return true;
                    default:
                        return false;
                }
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 5:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 6:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 7:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            case 8:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 9:
                return i2 == -1 || i2 == 0 || i2 == 100 || i2 == 110;
            case 10:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 4;
            case 11:
                return i2 == 0 || i2 == 1;
            case 12:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 13:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 14:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                        return true;
                    default:
                        return false;
                }
            case 15:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 16:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 17:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 18:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 19:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 20:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 21:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return i2 == 1 || i2 == 2;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 99) {
                    return true;
                }
                switch (i2) {
                    case 21:
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    case 30:
                    case 31:
                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        return true;
                    default:
                        return false;
                }
            default:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
        }
    }
}
