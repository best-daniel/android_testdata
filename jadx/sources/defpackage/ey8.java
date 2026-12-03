package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ey8 {
    public static final /* synthetic */ ey8[] A1;
    public static final ey8 X;
    public static final ey8 Y;
    public static final ey8 Z;
    public static final ey8 a;
    public static final ey8 b;
    public static final ey8 c;
    public static final ey8 d;
    public static final ey8 e;
    public static final ey8 f;
    public static final ey8 g;
    public static final ey8 y1;
    public static final ey8 z1;

    static {
        ey8 ey8Var = new ey8("FIXED_LINE", 0);
        a = ey8Var;
        ey8 ey8Var2 = new ey8("MOBILE", 1);
        b = ey8Var2;
        ey8 ey8Var3 = new ey8("FIXED_LINE_OR_MOBILE", 2);
        c = ey8Var3;
        ey8 ey8Var4 = new ey8("TOLL_FREE", 3);
        d = ey8Var4;
        ey8 ey8Var5 = new ey8("PREMIUM_RATE", 4);
        e = ey8Var5;
        ey8 ey8Var6 = new ey8("SHARED_COST", 5);
        f = ey8Var6;
        ey8 ey8Var7 = new ey8("VOIP", 6);
        g = ey8Var7;
        ey8 ey8Var8 = new ey8("PERSONAL_NUMBER", 7);
        X = ey8Var8;
        ey8 ey8Var9 = new ey8("PAGER", 8);
        Y = ey8Var9;
        ey8 ey8Var10 = new ey8("UAN", 9);
        Z = ey8Var10;
        ey8 ey8Var11 = new ey8("VOICEMAIL", 10);
        y1 = ey8Var11;
        ey8 ey8Var12 = new ey8("UNKNOWN", 11);
        z1 = ey8Var12;
        A1 = new ey8[]{ey8Var, ey8Var2, ey8Var3, ey8Var4, ey8Var5, ey8Var6, ey8Var7, ey8Var8, ey8Var9, ey8Var10, ey8Var11, ey8Var12};
    }

    public static ey8 valueOf(String str) {
        return (ey8) Enum.valueOf(ey8.class, str);
    }

    public static ey8[] values() {
        return (ey8[]) A1.clone();
    }
}
