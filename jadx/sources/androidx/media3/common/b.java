package androidx.media3.common;

import android.text.TextUtils;
import defpackage.b31;
import defpackage.b66;
import defpackage.ca4;
import defpackage.ch0;
import defpackage.crf;
import defpackage.e75;
import defpackage.g51;
import defpackage.hh3;
import defpackage.kv6;
import defpackage.l5f;
import defpackage.mmc;
import defpackage.nf;
import defpackage.oq3;
import defpackage.px3;
import defpackage.q8f;
import defpackage.tv2;
import defpackage.zx7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final int A;
    public final float B;
    public final int C;
    public final boolean D;
    public final float E;
    public final byte[] F;
    public final int G;
    public final tv2 H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public int U;
    public final String a;
    public final String b;
    public final b66 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final zx7 m;
    public final String n;
    public final String o;
    public final String p;
    public final int q;
    public final int r;
    public final List s;
    public final DrmInitData t;
    public final long u;
    public final boolean v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    static {
        new b(new e75());
        mmc.C(0);
        mmc.C(1);
        mmc.C(2);
        mmc.C(3);
        hh3.t(4, 5, 6, 7, 8);
        hh3.t(9, 10, 11, 12, 13);
        hh3.t(14, 15, 16, 17, 18);
        hh3.t(19, 20, 21, 22, 23);
        hh3.t(24, 25, 26, 27, 28);
        hh3.t(29, 30, 31, 32, 33);
        hh3.t(34, 35, 36, 37, 38);
        mmc.C(39);
        mmc.C(40);
        mmc.C(41);
    }

    public b(e75 e75Var) {
        boolean z;
        String str;
        this.a = e75Var.a;
        String strJ = mmc.J(e75Var.d);
        this.d = strJ;
        if (e75Var.c.isEmpty() && e75Var.b != null) {
            this.c = b66.u(new kv6(strJ, e75Var.b));
            this.b = e75Var.b;
        } else if (e75Var.c.isEmpty() || e75Var.b != null) {
            if (!e75Var.c.isEmpty() || e75Var.b != null) {
                int i = 0;
                while (true) {
                    if (i >= e75Var.c.size()) {
                        z = false;
                        break;
                    } else {
                        if (((kv6) e75Var.c.get(i)).b.equals(e75Var.b)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = true;
                break;
            }
            crf.q(z);
            this.c = e75Var.c;
            this.b = e75Var.b;
        } else {
            b66 b66Var = e75Var.c;
            this.c = b66Var;
            int size = b66Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((kv6) b66Var.get(0)).b;
                    break;
                }
                Object obj = b66Var.get(i2);
                i2++;
                kv6 kv6Var = (kv6) obj;
                if (TextUtils.equals(kv6Var.a, strJ)) {
                    str = kv6Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = e75Var.e;
        crf.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", e75Var.h == 0 || (e75Var.f & 32768) != 0);
        this.f = e75Var.f;
        this.g = e75Var.g;
        this.h = e75Var.h;
        int i3 = e75Var.i;
        this.i = i3;
        int i4 = e75Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = e75Var.k;
        this.m = e75Var.l;
        this.n = e75Var.m;
        this.o = e75Var.n;
        this.p = e75Var.o;
        this.q = e75Var.p;
        this.r = e75Var.q;
        List list = e75Var.r;
        this.s = list == null ? Collections.EMPTY_LIST : list;
        DrmInitData drmInitData = e75Var.s;
        this.t = drmInitData;
        this.u = e75Var.t;
        this.v = e75Var.u;
        this.w = e75Var.v;
        this.x = e75Var.w;
        this.y = e75Var.x;
        this.z = e75Var.y;
        this.A = e75Var.z;
        this.B = e75Var.A;
        int i5 = e75Var.B;
        this.C = i5 == -1 ? 0 : i5;
        this.D = e75Var.C;
        float f = e75Var.D;
        this.E = f == -1.0f ? 1.0f : f;
        this.F = e75Var.E;
        this.G = e75Var.F;
        this.H = e75Var.G;
        this.I = e75Var.H;
        int i6 = e75Var.I;
        this.J = i6;
        int i7 = e75Var.J;
        this.K = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                oq3.j(l5f.c("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.L = e75Var.K;
        this.M = e75Var.L;
        int i8 = e75Var.M;
        this.N = i8 == -1 ? 0 : i8;
        int i9 = e75Var.N;
        this.O = i9 != -1 ? i9 : 0;
        this.P = e75Var.O;
        this.Q = e75Var.P;
        this.R = e75Var.Q;
        this.S = e75Var.R;
        int i10 = e75Var.S;
        if (i10 != 0 || drmInitData == null) {
            this.T = i10;
        } else {
            this.T = 1;
        }
    }

    public static String d(b bVar) {
        float f;
        int i;
        String str;
        String strJ;
        String str2;
        if (bVar == null) {
            return "null";
        }
        int i2 = bVar.e;
        b66 b66Var = bVar.c;
        String str3 = bVar.d;
        int i3 = bVar.L;
        int i4 = bVar.K;
        int i5 = bVar.J;
        int i6 = bVar.I;
        int i7 = bVar.C;
        float f2 = bVar.B;
        int i8 = bVar.y;
        tv2 tv2Var = bVar.H;
        float f3 = bVar.E;
        int i9 = bVar.A;
        int i10 = bVar.z;
        int i11 = bVar.x;
        int i12 = bVar.w;
        DrmInitData drmInitData = bVar.t;
        String str4 = bVar.l;
        float f4 = bVar.g;
        int i13 = bVar.k;
        String str5 = bVar.n;
        String str6 = bVar.o;
        int i14 = bVar.f;
        nf nfVar = new nf(String.valueOf(','));
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(bVar.a);
        sb.append(", mimeType=");
        sb.append(bVar.p);
        if (str6 != null) {
            sb.append(", container=");
            sb.append(str6);
        }
        if (str5 != null) {
            sb.append(", primaryGroupId=");
            sb.append(str5);
        }
        if (i13 != -1) {
            sb.append(", bitrate=");
            sb.append(i13);
        }
        float f5 = -1.0f;
        if (f4 != -1.0f) {
            sb.append(", selectionPriority=");
            sb.append(f4);
        }
        if (str4 != null) {
            sb.append(", codecs=");
            sb.append(str4);
        }
        if (drmInitData != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < drmInitData.d) {
                UUID uuid = drmInitData.a[i15].b;
                if (uuid.equals(g51.b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(g51.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(g51.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(g51.d)) {
                    linkedHashSet.add("widevine");
                } else {
                    if (uuid.equals(g51.a)) {
                        linkedHashSet.add("universal");
                    } else {
                        linkedHashSet.add("unknown (" + uuid + ")");
                    }
                    i15++;
                    f5 = f5;
                }
                i15++;
                f5 = f5;
            }
            f = f5;
            sb.append(", drm=[");
            nfVar.e(sb, linkedHashSet.iterator());
            sb.append(']');
        } else {
            f = -1.0f;
        }
        if (i12 != -1 && i11 != -1) {
            px3.u(sb, ", res=", i12, "x", i11);
        }
        if (i10 != -1 && i9 != -1) {
            px3.u(sb, ", decRes=", i10, "x", i9);
        }
        double d = f3;
        int i16 = ca4.a;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sb.append(", par=");
            Object[] objArr = {Float.valueOf(f3)};
            String str7 = mmc.a;
            sb.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (tv2Var != null) {
            int i17 = tv2Var.f;
            int i18 = tv2Var.e;
            if ((i18 != -1 && i17 != -1) || tv2Var.f()) {
                sb.append(", color=");
                if (tv2Var.f()) {
                    String strC = tv2.c(tv2Var.a);
                    String strB = tv2.b(tv2Var.b);
                    String strE = tv2.e(tv2Var.c);
                    Locale locale = Locale.US;
                    strJ = px3.j(strC, "/", strB, "/", strE);
                } else {
                    strJ = "NA/NA/NA";
                }
                if (i18 == -1 || i17 == -1) {
                    str2 = "NA/NA";
                } else {
                    str2 = i18 + "/" + i17;
                }
                sb.append(strJ + "/" + str2);
            }
        }
        if (i8 != -1) {
            sb.append(", pixelFormat=");
            sb.append(i8);
        }
        if (f2 != f) {
            sb.append(", fps=");
            sb.append(f2);
        }
        if (i7 != 0) {
            sb.append(", rotation=");
            sb.append(i7);
        }
        if (bVar.D) {
            sb.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            sb.append(", maxSubLayers=");
            sb.append(i6);
        }
        if (i5 != -1) {
            sb.append(", channels=");
            sb.append(i5);
        }
        if (i4 != -1) {
            sb.append(", channel_mask=");
            sb.append(i4);
        }
        if (i3 != -1) {
            sb.append(", sample_rate=");
            sb.append(i3);
        }
        if (str3 != null) {
            sb.append(", language=");
            sb.append(str3);
        }
        if (!b66Var.isEmpty()) {
            sb.append(", labels=[");
            nfVar.e(sb, q8f.z(b66Var, new b31(6)).iterator());
            sb.append("]");
        }
        if (i2 != 0) {
            sb.append(", selectionFlags=[");
            String str8 = mmc.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            nfVar.e(sb, arrayList.iterator());
            sb.append("]");
        }
        if (i14 != 0) {
            sb.append(", roleFlags=[");
            String str9 = mmc.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i14;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            nfVar.e(sb, arrayList2.iterator());
            sb.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            int i19 = bVar.h;
            String str10 = mmc.a;
            if (i19 == 0) {
                str = "undefined";
            } else if (i19 == 1) {
                str = "original";
            } else if (i19 == 2) {
                str = "depth-linear";
            } else if (i19 == 3) {
                str = "depth-inverse";
            } else {
                if (i19 != 4) {
                    oq3.j("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final e75 a() {
        e75 e75Var = new e75();
        e75Var.a = this.a;
        e75Var.b = this.b;
        e75Var.c = this.c;
        e75Var.d = this.d;
        e75Var.e = this.e;
        e75Var.f = this.f;
        e75Var.g = this.g;
        e75Var.i = this.i;
        e75Var.j = this.j;
        e75Var.k = this.l;
        e75Var.l = this.m;
        e75Var.m = this.n;
        e75Var.n = this.o;
        e75Var.o = this.p;
        e75Var.p = this.q;
        e75Var.q = this.r;
        e75Var.r = this.s;
        e75Var.s = this.t;
        e75Var.t = this.u;
        e75Var.u = this.v;
        e75Var.v = this.w;
        e75Var.w = this.x;
        e75Var.x = this.y;
        e75Var.y = this.z;
        e75Var.z = this.A;
        e75Var.A = this.B;
        e75Var.B = this.C;
        e75Var.C = this.D;
        e75Var.D = this.E;
        e75Var.E = this.F;
        e75Var.F = this.G;
        e75Var.G = this.H;
        e75Var.H = this.I;
        e75Var.I = this.J;
        e75Var.J = this.K;
        e75Var.K = this.L;
        e75Var.L = this.M;
        e75Var.M = this.N;
        e75Var.N = this.O;
        e75Var.O = this.P;
        e75Var.P = this.Q;
        e75Var.Q = this.R;
        e75Var.R = this.S;
        e75Var.S = this.T;
        return e75Var;
    }

    public final int b() {
        int i;
        int i2 = this.w;
        if (i2 == -1 || (i = this.x) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(b bVar) {
        List list = this.s;
        if (list.size() != bVar.s.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) bVar.s.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        int i2 = this.U;
        return (i2 == 0 || (i = bVar.U) == 0 || i2 == i) && this.e == bVar.e && this.f == bVar.f && this.h == bVar.h && this.i == bVar.i && this.j == bVar.j && this.q == bVar.q && this.u == bVar.u && this.w == bVar.w && this.x == bVar.x && this.y == bVar.y && this.z == bVar.z && this.A == bVar.A && this.C == bVar.C && this.D == bVar.D && this.G == bVar.G && this.I == bVar.I && this.J == bVar.J && this.K == bVar.K && this.L == bVar.L && this.M == bVar.M && this.N == bVar.N && this.O == bVar.O && this.P == bVar.P && this.R == bVar.R && this.S == bVar.S && this.T == bVar.T && Float.compare(this.B, bVar.B) == 0 && Float.compare(this.g, bVar.g) == 0 && Float.compare(this.E, bVar.E) == 0 && Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b) && this.c.equals(bVar.c) && Objects.equals(this.l, bVar.l) && Objects.equals(this.n, bVar.n) && Objects.equals(this.o, bVar.o) && Objects.equals(this.p, bVar.p) && Objects.equals(this.d, bVar.d) && Arrays.equals(this.F, bVar.F) && Objects.equals(this.m, bVar.m) && Objects.equals(this.H, bVar.H) && Objects.equals(this.t, bVar.t) && c(bVar);
    }

    public final int hashCode() {
        int i = this.U;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int iFloatToIntBits = (((((((Float.floatToIntBits(this.g) + ((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31)) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        String str4 = this.l;
        int iHashCode3 = (iFloatToIntBits + (str4 == null ? 0 : str4.hashCode())) * 31;
        zx7 zx7Var = this.m;
        int iHashCode4 = (iHashCode3 + (zx7Var == null ? 0 : zx7Var.hashCode())) * 961;
        String str5 = this.n;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iFloatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.E) + ((((((Float.floatToIntBits(this.B) + ((((((((((((((((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.q) * 31) + ((int) this.u)) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31)) * 31) + this.G) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.R) * 31) + this.S) * 31) + this.T;
        this.U = iFloatToIntBits2;
        return iFloatToIntBits2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.o);
        sb.append(", ");
        sb.append(this.p);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.w);
        sb.append(", ");
        sb.append(this.x);
        sb.append(", ");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.H);
        sb.append("], [");
        sb.append(this.J);
        sb.append(", ");
        sb.append(this.K);
        sb.append(", ");
        return ch0.h(this.L, "])", sb);
    }
}
