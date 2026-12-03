package defpackage;

import com.stytch.sdk.common.ConstantsKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class are {
    public static final are b = new are(0);
    public static final are c = new are(1);
    public static final are d = new are(2);
    public static final are e = new are(3);
    public static final are f = new are(4);
    public static final are g = new are(5);
    public static final are h = new are(6);
    public static final are i = new are(7);
    public static final are j = new are(8);
    public final /* synthetic */ int a;

    public /* synthetic */ are(int i2) {
        this.a = i2;
    }

    public final boolean a(int i2) {
        h8f h8fVar;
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
                        return true;
                    default:
                        return false;
                }
            case 1:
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
                        break;
                    default:
                        switch (i2) {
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
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                                break;
                            default:
                                return false;
                        }
                        break;
                }
                return true;
            case 2:
                return dwd.b(i2) != 0;
            case 3:
                if (i2 == 0) {
                    h8fVar = h8f.BROADCAST_ACTION_UNSPECIFIED;
                } else if (i2 == 1) {
                    h8fVar = h8f.PURCHASES_UPDATED_ACTION;
                } else if (i2 == 2) {
                    h8fVar = h8f.LOCAL_PURCHASES_UPDATED_ACTION;
                } else if (i2 == 3) {
                    h8fVar = h8f.ALTERNATIVE_BILLING_ACTION;
                } else if (i2 != 4) {
                    h8fVar = i2 != 5 ? null : h8f.PLAY_BILLING_ACTIVITY_CREATED_ACTION;
                } else {
                    h8fVar = h8f.IN_APP_BILLING_RESULT_UPDATE_ACTION;
                }
                return h8fVar != null;
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 5:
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
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case 6:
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
            case 7:
                return i2 == 0 || i2 == 1;
            default:
                return i2 == 0 || i2 == 1;
        }
    }
}
