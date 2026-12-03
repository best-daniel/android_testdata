package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dw2 {
    public static final float[] a;
    public static final float[] b;
    public static final hcc c;
    public static final hcc d;
    public static final qw9 e;
    public static final qw9 f;
    public static final qw9 g;
    public static final qw9 h;
    public static final qw9 i;
    public static final qw9 j;
    public static final qw9 k;
    public static final qw9 l;
    public static final qw9 m;
    public static final qw9 n;
    public static final qw9 o;
    public static final qw9 p;
    public static final qw9 q;
    public static final qw9 r;
    public static final jv6 s;
    public static final jv6 t;
    public static final qw9 u;
    public static final qw9 v;
    public static final qw9 w;
    public static final fi8 x;
    public static final bw2[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        hcc hccVar = new hcc(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        hcc hccVar2 = new hcc(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        hcc hccVar3 = new hcc(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = hccVar3;
        hcc hccVar4 = new hcc(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = hccVar4;
        txc txcVar = y3f.d;
        qw9 qw9Var = new qw9("sRGB IEC61966-2.1", fArr, txcVar, hccVar, 0);
        e = qw9Var;
        qw9 qw9Var2 = new qw9("sRGB IEC61966-2.1 (Linear)", fArr, txcVar, 1.0d, 0.0f, 1.0f, 1);
        f = qw9Var2;
        qw9 qw9Var3 = new qw9("scRGB-nl IEC 61966-2-2:2003", fArr, txcVar, null, new x21(10), new x21(11), -0.799f, 2.399f, hccVar, 2);
        g = qw9Var3;
        qw9 qw9Var4 = new qw9("scRGB IEC 61966-2-2:2003", fArr, txcVar, 1.0d, -0.5f, 7.499f, 3);
        h = qw9Var4;
        qw9 qw9Var5 = new qw9("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, txcVar, new hcc(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = qw9Var5;
        qw9 qw9Var6 = new qw9("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, txcVar, new hcc(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = qw9Var6;
        qw9 qw9Var7 = new qw9("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new txc(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = qw9Var7;
        qw9 qw9Var8 = new qw9("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, txcVar, hccVar, 7);
        l = qw9Var8;
        double d2 = 0.2222222222222222d;
        double d3 = 0.081d;
        double d4 = 2.2222222222222223d;
        double d5 = 0.9099181073703367d;
        double d6 = 0.09008189262966333d;
        qw9 qw9Var9 = new qw9("NTSC (1953)", fArr2, y3f.a, new hcc(d4, d5, d6, d2, d3), 8);
        m = qw9Var9;
        qw9 qw9Var10 = new qw9("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, txcVar, new hcc(d4, d5, d6, d2, d3), 9);
        n = qw9Var10;
        qw9 qw9Var11 = new qw9("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, txcVar, 2.2d, 0.0f, 1.0f, 10);
        o = qw9Var11;
        qw9 qw9Var12 = new qw9("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, y3f.b, new hcc(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = qw9Var12;
        txc txcVar2 = y3f.c;
        qw9 qw9Var13 = new qw9("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, txcVar2, 1.0d, -65504.0f, 65504.0f, 12);
        q = qw9Var13;
        qw9 qw9Var14 = new qw9("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, txcVar2, 1.0d, -65504.0f, 65504.0f, 13);
        r = qw9Var14;
        jv6 jv6Var = new jv6(14, 1, 12884901889L, "Generic XYZ");
        s = jv6Var;
        jv6 jv6Var2 = new jv6(15, 0, 12884901890L, "Generic L*a*b*");
        t = jv6Var2;
        qw9 qw9Var15 = new qw9("None", fArr, txcVar, hccVar2, 16);
        u = qw9Var15;
        qw9 qw9Var16 = new qw9("Hybrid Log Gamma encoding", fArr3, txcVar, null, new x21(12), new x21(13), 0.0f, 1.0f, hccVar3, 17);
        v = qw9Var16;
        qw9 qw9Var17 = new qw9("Perceptual Quantizer encoding", fArr3, txcVar, null, new x21(14), new x21(15), 0.0f, 1.0f, hccVar4, 18);
        w = qw9Var17;
        fi8 fi8Var = new fi8("Oklab", 12884901890L, 19);
        x = fi8Var;
        y = new bw2[]{qw9Var, qw9Var2, qw9Var3, qw9Var4, qw9Var5, qw9Var6, qw9Var7, qw9Var8, qw9Var9, qw9Var10, qw9Var11, qw9Var12, qw9Var13, qw9Var14, jv6Var, jv6Var2, qw9Var15, qw9Var16, qw9Var17, fi8Var};
    }

    public static double a(hcc hccVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = hccVar.b;
        double d6 = hccVar.c;
        double d7 = hccVar.d;
        double d8 = hccVar.e;
        double d9 = hccVar.f;
        double d10 = d5 * d4;
        return (hccVar.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(hcc hccVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / hccVar.b;
        double d5 = 1.0d / hccVar.c;
        double d6 = 1.0d / hccVar.d;
        double d7 = hccVar.e;
        double d8 = hccVar.f;
        double d9 = (d2 * d3) / (hccVar.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(hcc hccVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = hccVar.b;
        double d6 = hccVar.d;
        double dPow = (Math.pow(d4, d6) * hccVar.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * hccVar.f) + hccVar.e), hccVar.g) * d3;
    }

    public static double d(hcc hccVar, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -hccVar.b;
        double d6 = hccVar.e;
        double d7 = 1.0d / hccVar.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-hccVar.f)) + hccVar.c), 1.0d / hccVar.d) * d3;
    }
}
