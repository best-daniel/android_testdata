package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class in4 {
    public static final /* synthetic */ in4[] X;
    public static final in4 a;
    public static final in4 b;
    public static final in4 c;
    public static final in4 d;
    public static final in4 e;
    public static final in4 f;
    public static final in4 g;

    static {
        in4 in4Var = new in4("ERROR_CORRECTION", 0);
        a = in4Var;
        in4 in4Var2 = new in4("CHARACTER_SET", 1);
        b = in4Var2;
        in4 in4Var3 = new in4("DATA_MATRIX_SHAPE", 2);
        in4 in4Var4 = new in4("DATA_MATRIX_COMPACT", 3);
        in4 in4Var5 = new in4("MIN_SIZE", 4);
        in4 in4Var6 = new in4("MAX_SIZE", 5);
        in4 in4Var7 = new in4("MARGIN", 6);
        c = in4Var7;
        in4 in4Var8 = new in4("PDF417_COMPACT", 7);
        in4 in4Var9 = new in4("PDF417_COMPACTION", 8);
        in4 in4Var10 = new in4("PDF417_DIMENSIONS", 9);
        in4 in4Var11 = new in4("PDF417_AUTO_ECI", 10);
        in4 in4Var12 = new in4("AZTEC_LAYERS", 11);
        in4 in4Var13 = new in4("QR_VERSION", 12);
        d = in4Var13;
        in4 in4Var14 = new in4("QR_MASK_PATTERN", 13);
        e = in4Var14;
        in4 in4Var15 = new in4("QR_COMPACT", 14);
        f = in4Var15;
        in4 in4Var16 = new in4("GS1_FORMAT", 15);
        g = in4Var16;
        X = new in4[]{in4Var, in4Var2, in4Var3, in4Var4, in4Var5, in4Var6, in4Var7, in4Var8, in4Var9, in4Var10, in4Var11, in4Var12, in4Var13, in4Var14, in4Var15, in4Var16, new in4("FORCE_CODE_SET", 16), new in4("FORCE_C40", 17), new in4("CODE128_COMPACT", 18)};
    }

    public static in4 valueOf(String str) {
        return (in4) Enum.valueOf(in4.class, str);
    }

    public static in4[] values() {
        return (in4[]) X.clone();
    }
}
