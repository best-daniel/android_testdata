package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bh6 {
    public static final bh6 a;
    public static final bh6 b;
    public static final bh6 c;
    public static final bh6 d;
    public static final /* synthetic */ bh6[] e;

    static {
        bh6 bh6Var = new bh6("IGNORED", 0);
        a = bh6Var;
        bh6 bh6Var2 = new bh6("SCHEDULED", 1);
        b = bh6Var2;
        bh6 bh6Var3 = new bh6("DEFERRED", 2);
        c = bh6Var3;
        bh6 bh6Var4 = new bh6("IMMINENT", 3);
        d = bh6Var4;
        e = new bh6[]{bh6Var, bh6Var2, bh6Var3, bh6Var4};
    }

    public static bh6 valueOf(String str) {
        return (bh6) Enum.valueOf(bh6.class, str);
    }

    public static bh6[] values() {
        return (bh6[]) e.clone();
    }
}
