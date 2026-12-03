package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h27 {
    public static final h27 a;
    public static final h27 b;
    public static final h27 c;
    public static final h27 d;
    public static final h27 e;
    public static final /* synthetic */ h27[] f;

    static {
        h27 h27Var = new h27("DESTROYED", 0);
        a = h27Var;
        h27 h27Var2 = new h27("INITIALIZED", 1);
        b = h27Var2;
        h27 h27Var3 = new h27("CREATED", 2);
        c = h27Var3;
        h27 h27Var4 = new h27("STARTED", 3);
        d = h27Var4;
        h27 h27Var5 = new h27("RESUMED", 4);
        e = h27Var5;
        f = new h27[]{h27Var, h27Var2, h27Var3, h27Var4, h27Var5};
    }

    public static h27 valueOf(String str) {
        return (h27) Enum.valueOf(h27.class, str);
    }

    public static h27[] values() {
        return (h27[]) f.clone();
    }

    public final boolean a(h27 h27Var) {
        return compareTo(h27Var) >= 0;
    }
}
