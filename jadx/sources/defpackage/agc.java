package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class agc {
    public static final nf4 a = new nf4(1, new mxb(13));

    public static final i6c a(zfc zfcVar, Composer composer) {
        yfc yfcVar = (yfc) ((qc5) composer).k(a);
        switch (zfcVar.ordinal()) {
            case 0:
                return yfcVar.j;
            case 1:
                return yfcVar.k;
            case 2:
                return yfcVar.l;
            case 3:
                return yfcVar.a;
            case 4:
                return yfcVar.b;
            case 5:
                return yfcVar.c;
            case 6:
                return yfcVar.d;
            case 7:
                return yfcVar.e;
            case 8:
                return yfcVar.f;
            case 9:
                return yfcVar.m;
            case 10:
                return yfcVar.n;
            case 11:
                return yfcVar.o;
            case 12:
                return yfcVar.g;
            case 13:
                return yfcVar.h;
            case 14:
                return yfcVar.i;
            case 15:
                return yfcVar.y;
            case 16:
                return yfcVar.z;
            case 17:
                return yfcVar.A;
            case 18:
                return yfcVar.p;
            case 19:
                return yfcVar.q;
            case 20:
                return yfcVar.r;
            case 21:
                return yfcVar.s;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return yfcVar.t;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return yfcVar.u;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return yfcVar.B;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return yfcVar.C;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return yfcVar.D;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return yfcVar.v;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return yfcVar.w;
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                return yfcVar.x;
            default:
                x21.d();
                return null;
        }
    }
}
