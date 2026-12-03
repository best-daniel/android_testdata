package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bg4 {
    public static final /* synthetic */ bg4[] X;
    public static final bg4 a;
    public static final bg4 b;
    public static final bg4 c;
    public static final bg4 d;
    public static final bg4 e;
    public static final bg4 f;
    public static final bg4 g;

    static {
        bg4 bg4Var = new bg4("NEW", 0);
        a = bg4Var;
        bg4 bg4Var2 = new bg4("OK", 1);
        b = bg4Var2;
        bg4 bg4Var3 = new bg4("KEY_RATCHETED", 2);
        c = bg4Var3;
        bg4 bg4Var4 = new bg4("MISSING_KEY", 3);
        d = bg4Var4;
        bg4 bg4Var5 = new bg4("ENCRYPTION_FAILED", 4);
        e = bg4Var5;
        bg4 bg4Var6 = new bg4("DECRYPTION_FAILED", 5);
        f = bg4Var6;
        bg4 bg4Var7 = new bg4("INTERNAL_ERROR", 6);
        g = bg4Var7;
        X = new bg4[]{bg4Var, bg4Var2, bg4Var3, bg4Var4, bg4Var5, bg4Var6, bg4Var7};
    }

    public static bg4 valueOf(String str) {
        return (bg4) Enum.valueOf(bg4.class, str);
    }

    public static bg4[] values() {
        return (bg4[]) X.clone();
    }
}
