package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h00 {
    public static final h00 a;
    public static final h00 b;
    public static final h00 c;
    public static final h00 d;
    public static final h00 e;
    public static final h00 f;
    public static final /* synthetic */ h00[] g;

    static {
        h00 h00Var = new h00("IDLE", 0);
        a = h00Var;
        h00 h00Var2 = new h00("RESETTING", 1);
        b = h00Var2;
        h00 h00Var3 = new h00("DONE", 2);
        c = h00Var3;
        h00 h00Var4 = new h00("FAILED", 3);
        d = h00Var4;
        h00 h00Var5 = new h00("FAILED_MODE_ACTIVE", 4);
        e = h00Var5;
        h00 h00Var6 = new h00("FAILED_REJECTED", 5);
        f = h00Var6;
        g = new h00[]{h00Var, h00Var2, h00Var3, h00Var4, h00Var5, h00Var6};
    }

    public static h00 valueOf(String str) {
        return (h00) Enum.valueOf(h00.class, str);
    }

    public static h00[] values() {
        return (h00[]) g.clone();
    }
}
