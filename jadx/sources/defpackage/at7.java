package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.media3.common.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class at7 {
    public static final yrb m = i6f.f(new ag0(4));
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public int k;
    public float l;

    public at7(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.h = z6;
        this.i = vy7.k(str2);
        this.l = -3.4028235E38f;
        this.j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(mmc.e(i, widthAlignment) * widthAlignment, mmc.e(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    public static at7 i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean zIsFeatureSupported = codecCapabilities.isFeatureSupported("adaptive-playback");
        codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean zIsFeatureSupported2 = codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT >= 35 && codecCapabilities.isFeatureSupported("detached-surface")) {
            Integer num = (Integer) m.get();
            if (num != null && num.intValue() <= 202604) {
                String str4 = Build.MANUFACTURER;
                z4 = (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO") || str4.equals("Fairphone")) ? false : true;
            }
        }
        return new at7(str, str2, str3, codecCapabilities, z, z2, z3, zIsFeatureSupported, zIsFeatureSupported2, z4);
    }

    public final jr3 b(b bVar, b bVar2) {
        b bVar3;
        b bVar4;
        int i;
        String str = bVar.p;
        tv2 tv2Var = bVar.H;
        String str2 = bVar2.p;
        tv2 tv2Var2 = bVar2.H;
        int i2 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.i) {
            if (bVar.C != bVar2.C) {
                i2 |= 1024;
            }
            boolean z = (bVar.w == bVar2.w && bVar.x == bVar2.x) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!tv2.g(tv2Var) || !tv2.g(tv2Var2)) && !Objects.equals(tv2Var, tv2Var2)) {
                i2 |= 2048;
            }
            HashSet hashSet = yt7.a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !bVar.c(bVar2)) {
                i2 |= 2;
            }
            int i3 = bVar.z;
            if (i3 != -1 && (i = bVar.A) != -1 && i3 == bVar2.z && i == bVar2.A && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(bVar2.p, "video/dolby-vision")) {
                Pair pairC = bu2.c(bVar);
                Pair pairC2 = bu2.c(bVar2);
                if (pairC == null || pairC2 == null || !((Integer) pairC.first).equals(pairC2.first)) {
                    i2 |= 2;
                }
            }
            if (i2 == 0) {
                return new jr3(this.a, bVar, bVar2, bVar.c(bVar2) ? 3 : 2, 0);
            }
            bVar3 = bVar;
            bVar4 = bVar2;
        } else {
            bVar3 = bVar;
            bVar4 = bVar2;
            if (bVar3.J != bVar4.J) {
                i2 |= 4096;
            }
            if (bVar3.L != bVar4.L) {
                i2 |= 8192;
            }
            if (bVar3.M != bVar4.M) {
                i2 |= 16384;
            }
            String str3 = this.b;
            if (i2 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair pairC3 = bu2.c(bVar3);
                Pair pairC4 = bu2.c(bVar4);
                if (pairC3 != null && pairC4 != null) {
                    int iIntValue = ((Integer) pairC3.first).intValue();
                    int iIntValue2 = ((Integer) pairC4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new jr3(this.a, bVar3, bVar4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && pairC3.equals(pairC4)) {
                        return new jr3(this.a, bVar3, bVar4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new jr3(this.a, bVar3, bVar4, 3, 0);
            }
            if (!bVar3.c(bVar4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new jr3(this.a, bVar3, bVar4, 1, 0);
            }
        }
        return new jr3(this.a, bVar3, bVar4, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    public final boolean c(Context context, b bVar, boolean z) {
        byte b;
        boolean z2;
        au2 au2Var;
        String strA;
        au2 au2VarE = bu2.e(bVar);
        String str = bVar.p;
        String str2 = this.c;
        if (str == null || !str.equals("video/mv-hevc")) {
            b = -1;
            z2 = false;
        } else {
            String strL = vy7.l(str2);
            if (strL.equals("video/mv-hevc")) {
                return true;
            }
            if (strL.equals("video/hevc")) {
                HashMap map = gt7.a;
                List list = bVar.s;
                int i = 0;
                loop0: while (true) {
                    if (i >= list.size()) {
                        au2Var = null;
                        z2 = false;
                        strA = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i);
                    int length = bArr.length;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        x56 x56VarO = b66.o();
                        int i2 = 0;
                        z2 = false;
                        while (i2 < bArr.length) {
                            int iK = u9f.k(bArr, i2, bArr.length, zArr);
                            if (iK != bArr.length) {
                                x56VarO.b(Integer.valueOf(iK));
                            }
                            i2 = iK + 3;
                        }
                        up9 up9VarG = x56VarO.g();
                        for (int i3 = 0; i3 < up9VarG.d; i3++) {
                            if (((Integer) up9VarG.get(i3)).intValue() + 3 < length) {
                                ps8 ps8Var = new ps8(bArr, ((Integer) up9VarG.get(i3)).intValue() + 3, length);
                                r4 r4VarP = u9f.p(ps8Var);
                                if (r4VarP.a == 33 && r4VarP.b == 0) {
                                    ps8Var.l(4);
                                    int iG = ps8Var.g(3);
                                    ps8Var.k();
                                    au2Var = null;
                                    m88 m88VarQ = u9f.q(ps8Var, true, iG, null);
                                    strA = bu2.a(m88VarQ.a, m88VarQ.b, m88VarQ.c, m88VarQ.d, m88VarQ.e, m88VarQ.f);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i++;
                }
                if (strA == null) {
                    au2VarE = au2Var;
                    b = -1;
                } else {
                    String strTrim = strA.trim();
                    String str3 = mmc.a;
                    b = -1;
                    au2VarE = bu2.d(strA, strTrim.split("\\.", -1), bVar.H);
                }
            } else {
                b = -1;
                z2 = false;
            }
        }
        if (au2VarE == null) {
            return true;
        }
        boolean z3 = au2VarE.b;
        if (!z3) {
            return z2;
        }
        crf.q(z3);
        int i4 = au2VarE.a;
        crf.q(z3);
        ?? r2 = au2VarE.c;
        boolean zEquals = "video/dolby-vision".equals(str);
        String str4 = this.b;
        if (zEquals) {
            str4.getClass();
            ?? r8 = b;
            switch (str4.hashCode()) {
                case -1662735862:
                    r8 = b;
                    if (str4.equals("video/av01")) {
                        r8 = z2;
                    }
                    break;
                case -1662541442:
                    r8 = b;
                    if (str4.equals("video/hevc")) {
                        r8 = 1;
                    }
                    break;
                case 1331836730:
                    r8 = b;
                    if (str4.equals("video/avc")) {
                        r8 = 2;
                    }
                    break;
            }
            switch (r8) {
                case 0:
                case 1:
                    i4 = 2;
                    break;
                case 2:
                    i4 = 8;
                    break;
            }
            r2 = z2;
        }
        if (!this.i && !str4.equals("audio/ac4") && i4 != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = codecCapabilities.profileLevels;
        if (codecProfileLevelArr == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[z2];
        }
        if (str4.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            int i5 = (audioCapabilities != null ? audioCapabilities.getMaxInputChannelCount() : 2) > 18 ? 16 : 8;
            codecProfileLevelArr = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new MediaCodecInfo.CodecProfileLevel[]{gt7.b(1026, i5)} : new MediaCodecInfo.CodecProfileLevel[]{gt7.b(257, i5), gt7.b(513, i5), gt7.b(514, i5), gt7.b(1026, i5), gt7.b(1028, i5)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel.profile == i4 && (codecProfileLevel.level >= r2 || !z)) {
                HashSet hashSet = yt7.a;
                if (!"video/hevc".equals(str4) || 2 != i4) {
                    return true;
                }
                String str5 = Build.DEVICE;
                if (!"sailfish".equals(str5) && !"marlin".equals(str5)) {
                    return true;
                }
            }
        }
        h("codec.profileLevel, " + bVar.l + ", " + str2);
        return false;
    }

    public final boolean d(b bVar) {
        return (Objects.equals(bVar.p, "audio/flac") && bVar.M == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, b bVar) {
        int i;
        int i2;
        String str = bVar.p;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(gt7.c(bVar))) || !c(context, bVar, true) || !d(bVar)) {
            return false;
        }
        if (this.i) {
            int i3 = bVar.w;
            if (i3 > 0 && (i2 = bVar.x) > 0) {
                return g(i3, i2, bVar.B);
            }
        } else {
            int i4 = bVar.L;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (i4 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i4)) {
                    h("sampleRate.support, " + i4);
                    return false;
                }
            }
            int i5 = bVar.J;
            if (i5 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                    if ("audio/ac3".equals(str2)) {
                        i = 6;
                    } else {
                        i = "audio/eac3".equals(str2) ? 16 : 30;
                    }
                    StringBuilder sbM = ch0.m(maxInputChannelCount, "AssumedMaxChannelAdjustment: ", this.a, ", [", " to ");
                    sbM.append(i);
                    sbM.append("]");
                    q8f.B("MediaCodecInfo", sbM.toString());
                    maxInputChannelCount = i;
                }
                if (maxInputChannelCount < i5) {
                    h("channelCount.support, " + i5);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(b bVar) {
        boolean z;
        if (this.i) {
            return this.e;
        }
        au2 au2VarE = bu2.e(bVar);
        if (au2VarE == null || !(z = au2VarE.b)) {
            return false;
        }
        crf.q(z);
        return au2VarE.a == 42;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    public final boolean g(int i, int i2, double d) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        char c;
        boolean z;
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.d.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        Boolean bool = tcf.b;
        if ((bool != null && bool.booleanValue()) || (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) == null || supportedPerformancePoints.isEmpty()) {
            c = 0;
        } else {
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            int i3 = 0;
            while (true) {
                if (i3 >= supportedPerformancePoints.size()) {
                    c = 1;
                    break;
                }
                if (supportedPerformancePoints.get(i3).covers(performancePoint)) {
                    c = 2;
                    break;
                }
                i3++;
            }
            if (c == 1 && tcf.b == null) {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 37) {
                    z = false;
                } else {
                    int iC = qcf.c(true);
                    if (i4 < 35 ? qcf.c(false) != 2 || iC == 1 : iC == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                tcf.b = Boolean.valueOf(z);
                if (z) {
                    c = 0;
                }
            }
        }
        if (c != 2) {
            if (c == 1) {
                StringBuilder sbN = ch0.n("sizeAndRate.cover, ", i, "x", i2, "@");
                sbN.append(d);
                h(sbN.toString());
                return false;
            }
            if (!a(videoCapabilities, i, i2, d)) {
                if (i < i2) {
                    HashSet hashSet = yt7.a;
                    String str = this.a;
                    if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                        StringBuilder sbN2 = ch0.n("sizeAndRate.rotated, ", i, "x", i2, "@");
                        sbN2.append(d);
                        StringBuilder sbO = ch0.o("AssumedSupport [", sbN2.toString(), "] [", str, ", ");
                        sbO.append(this.b);
                        sbO.append("] [");
                        sbO.append(mmc.a);
                        sbO.append("]");
                        q8f.o("MediaCodecInfo", sbO.toString());
                        return true;
                    }
                }
                StringBuilder sbN3 = ch0.n("sizeAndRate.support, ", i, "x", i2, "@");
                sbN3.append(d);
                h(sbN3.toString());
                return false;
            }
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder sbR = hh3.r("NoSupport [", str, "] [");
        sbR.append(this.a);
        sbR.append(", ");
        sbR.append(this.b);
        sbR.append("] [");
        sbR.append(mmc.a);
        sbR.append("]");
        q8f.o("MediaCodecInfo", sbR.toString());
    }

    public final String toString() {
        return this.a;
    }
}
