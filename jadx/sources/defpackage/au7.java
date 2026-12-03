package defpackage;

import android.text.TextUtils;
import com.stytch.sdk.common.ConstantsKt;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class au7 {
    public static final au7 C;
    public final Integer A;
    public final b66 B;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final byte[] f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final Boolean k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final CharSequence s;
    public final CharSequence t;
    public final CharSequence u;
    public final CharSequence v;
    public final Integer w;
    public final Integer x;
    public final CharSequence y;
    public final CharSequence z;

    static {
        io3 io3Var = new io3();
        f45 f45Var = b66.b;
        io3Var.A = up9.e;
        C = new au7(io3Var);
        hh3.t(0, 1, 2, 3, 4);
        hh3.t(5, 6, 8, 9, 10);
        hh3.t(11, 12, 13, 14, 15);
        hh3.t(16, 17, 18, 19, 20);
        hh3.t(21, 22, 23, 24, 25);
        hh3.t(26, 27, 28, 29, 30);
        hh3.t(31, 32, 33, 34, 35);
        mmc.C(1000);
    }

    public au7(io3 io3Var) {
        Boolean boolValueOf = (Boolean) io3Var.k;
        Integer numValueOf = (Integer) io3Var.j;
        Integer numValueOf2 = (Integer) io3Var.z;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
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
                        case 31:
                        case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                            i = 3;
                            break;
                        case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                            i = 4;
                            break;
                        case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                            i = 5;
                            break;
                        case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                            i = 6;
                            break;
                    }
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.a = (CharSequence) io3Var.a;
        this.b = (CharSequence) io3Var.b;
        this.c = (CharSequence) io3Var.c;
        this.d = (CharSequence) io3Var.d;
        this.e = (CharSequence) io3Var.e;
        this.f = (byte[]) io3Var.f;
        this.g = (Integer) io3Var.g;
        this.h = (Integer) io3Var.h;
        this.i = (Integer) io3Var.i;
        this.j = numValueOf;
        this.k = boolValueOf;
        Integer num = (Integer) io3Var.l;
        this.l = num;
        this.m = num;
        this.n = (Integer) io3Var.m;
        this.o = (Integer) io3Var.n;
        this.p = (Integer) io3Var.o;
        this.q = (Integer) io3Var.p;
        this.r = (Integer) io3Var.q;
        this.s = (CharSequence) io3Var.r;
        this.t = (CharSequence) io3Var.s;
        this.u = (CharSequence) io3Var.t;
        this.v = (CharSequence) io3Var.u;
        this.w = (Integer) io3Var.v;
        this.x = (Integer) io3Var.w;
        this.y = (CharSequence) io3Var.x;
        this.z = (CharSequence) io3Var.y;
        this.A = numValueOf2;
        this.B = (b66) io3Var.A;
    }

    public final io3 a() {
        io3 io3Var = new io3();
        io3Var.a = this.a;
        io3Var.b = this.b;
        io3Var.c = this.c;
        io3Var.d = this.d;
        io3Var.e = this.e;
        io3Var.f = this.f;
        io3Var.g = this.g;
        io3Var.h = this.h;
        io3Var.i = this.i;
        io3Var.j = this.j;
        io3Var.k = this.k;
        io3Var.l = this.m;
        io3Var.m = this.n;
        io3Var.n = this.o;
        io3Var.o = this.p;
        io3Var.p = this.q;
        io3Var.q = this.r;
        io3Var.r = this.s;
        io3Var.s = this.t;
        io3Var.t = this.u;
        io3Var.v = this.w;
        io3Var.u = this.v;
        io3Var.w = this.x;
        io3Var.x = this.y;
        io3Var.y = this.z;
        io3Var.z = this.A;
        io3Var.A = this.B;
        return io3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || au7.class != obj.getClass()) {
            return false;
        }
        au7 au7Var = (au7) obj;
        return TextUtils.equals(this.a, au7Var.a) && TextUtils.equals(this.b, au7Var.b) && TextUtils.equals(this.c, au7Var.c) && TextUtils.equals(this.d, au7Var.d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.e, au7Var.e) && Arrays.equals(this.f, au7Var.f) && Objects.equals(this.g, au7Var.g) && Objects.equals(this.h, au7Var.h) && Objects.equals(this.i, au7Var.i) && Objects.equals(this.j, au7Var.j) && Objects.equals(this.k, au7Var.k) && Objects.equals(this.m, au7Var.m) && Objects.equals(this.n, au7Var.n) && Objects.equals(this.o, au7Var.o) && Objects.equals(this.p, au7Var.p) && Objects.equals(this.q, au7Var.q) && Objects.equals(this.r, au7Var.r) && TextUtils.equals(this.s, au7Var.s) && TextUtils.equals(this.t, au7Var.t) && TextUtils.equals(this.u, au7Var.u) && TextUtils.equals(this.v, au7Var.v) && Objects.equals(this.w, au7Var.w) && Objects.equals(this.x, au7Var.x) && TextUtils.equals(this.y, au7Var.y) && TextUtils.equals(null, null) && TextUtils.equals(this.z, au7Var.z) && Objects.equals(this.A, au7Var.A) && Objects.equals(this.B, au7Var.B);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, null, null, this.e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f)), this.g, null, this.h, this.i, this.j, this.k, null, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, null, this.z, this.A, true, this.B);
    }
}
