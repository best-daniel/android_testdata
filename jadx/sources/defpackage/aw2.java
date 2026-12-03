package defpackage;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.common.ConstantsKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aw2 {
    public static final nf4 a = new nf4(1, new vo2(6));
    public static final nf4 b = new nf4(1, new vo2(26));

    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    public static final long a(long j, Composer composer) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(89374938);
        yv2 yv2Var = (yv2) qc5Var.k(a);
        long j2 = yv2Var.a;
        long j3 = yv2Var.U;
        long j4 = yv2Var.Q;
        long j5 = yv2Var.M;
        long j6 = yv2Var.q;
        int i = qv2.k;
        if (ngc.a(j, j2)) {
            j3 = yv2Var.b;
        } else if (ngc.a(j, yv2Var.f)) {
            j3 = yv2Var.g;
        } else if (ngc.a(j, yv2Var.j)) {
            j3 = yv2Var.k;
        } else if (ngc.a(j, yv2Var.n)) {
            j3 = yv2Var.o;
        } else if (ngc.a(j, yv2Var.w)) {
            j3 = yv2Var.x;
        } else if (ngc.a(j, yv2Var.c)) {
            j3 = yv2Var.d;
        } else if (ngc.a(j, yv2Var.h)) {
            j3 = yv2Var.i;
        } else if (ngc.a(j, yv2Var.l)) {
            j3 = yv2Var.m;
        } else if (ngc.a(j, yv2Var.y)) {
            j3 = yv2Var.z;
        } else if (ngc.a(j, yv2Var.u)) {
            j3 = yv2Var.v;
        } else if (ngc.a(j, yv2Var.p)) {
            j3 = j6;
        } else if (ngc.a(j, yv2Var.r)) {
            j3 = yv2Var.s;
        } else if (ngc.a(j, yv2Var.D) || ngc.a(j, yv2Var.F) || ngc.a(j, yv2Var.G) || ngc.a(j, yv2Var.H) || ngc.a(j, yv2Var.I) || ngc.a(j, yv2Var.J) || ngc.a(j, yv2Var.E)) {
            j3 = j6;
        } else if (ngc.a(j, yv2Var.K) || ngc.a(j, yv2Var.L)) {
            j3 = j5;
        } else if (ngc.a(j, yv2Var.O) || ngc.a(j, yv2Var.P)) {
            j3 = j4;
        } else if (!ngc.a(j, yv2Var.S) && !ngc.a(j, yv2Var.T)) {
            j3 = qv2.j;
        }
        if (j3 == 16) {
            j3 = ((qv2) qc5Var.k(be3.a)).a;
        }
        qc5Var.q(false);
        return j3;
    }

    public static final long b(yv2 yv2Var, zv2 zv2Var) {
        switch (zv2Var.ordinal()) {
            case 0:
                return yv2Var.n;
            case 1:
                return yv2Var.w;
            case 2:
                return yv2Var.y;
            case 3:
                return yv2Var.v;
            case 4:
                return yv2Var.e;
            case 5:
                return yv2Var.u;
            case 6:
                return yv2Var.o;
            case 7:
                return yv2Var.x;
            case 8:
                return yv2Var.z;
            case 9:
                return yv2Var.b;
            case 10:
                return yv2Var.d;
            case 11:
                return yv2Var.M;
            case 12:
                return yv2Var.N;
            case 13:
                return yv2Var.g;
            case 14:
                return yv2Var.i;
            case 15:
                return yv2Var.Q;
            case 16:
                return yv2Var.R;
            case 17:
                return yv2Var.q;
            case 18:
                return yv2Var.s;
            case 19:
                return yv2Var.k;
            case 20:
                return yv2Var.m;
            case 21:
                return yv2Var.U;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return yv2Var.V;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return yv2Var.A;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return yv2Var.B;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return yv2Var.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return yv2Var.c;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return yv2Var.K;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return yv2Var.L;
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                return yv2Var.C;
            case 30:
                return yv2Var.f;
            case 31:
                return yv2Var.h;
            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                return yv2Var.O;
            case 33:
                return yv2Var.P;
            case 34:
                return yv2Var.p;
            case 35:
                return yv2Var.D;
            case 36:
                return yv2Var.F;
            case 37:
                return yv2Var.G;
            case 38:
                return yv2Var.H;
            case 39:
                return yv2Var.I;
            case 40:
                return yv2Var.J;
            case 41:
                return yv2Var.E;
            case 42:
                return yv2Var.t;
            case 43:
                return yv2Var.r;
            case 44:
                return yv2Var.j;
            case 45:
                return yv2Var.l;
            case 46:
                return yv2Var.S;
            case 47:
                return yv2Var.T;
            default:
                x21.d();
                return 0L;
        }
    }

    public static final long c(zv2 zv2Var, Composer composer) {
        return b((yv2) ((qc5) composer).k(a), zv2Var);
    }

    public static yv2 d() {
        long j = uv2.z;
        return new yv2(j, uv2.j, uv2.A, uv2.k, uv2.e, uv2.E, uv2.n, uv2.F, uv2.o, uv2.R, uv2.t, uv2.S, uv2.u, uv2.a, uv2.g, uv2.I, uv2.r, uv2.Q, uv2.s, j, uv2.f, uv2.d, uv2.b, uv2.h, uv2.c, uv2.i, uv2.x, uv2.y, uv2.D, uv2.J, uv2.P, uv2.K, uv2.L, uv2.M, uv2.N, uv2.O, uv2.B, uv2.C, uv2.l, uv2.m, uv2.G, uv2.H, uv2.p, uv2.q, uv2.T, uv2.U, uv2.v, uv2.w);
    }
}
