package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ff0 {
    public static final ff0 a;
    public static final ff0 b;
    public static final ff0 c;
    public static final ff0 d;
    public static final ff0 e;
    public static final /* synthetic */ ff0[] f;

    static {
        ff0 ff0Var = new ff0("NONE", 0);
        a = ff0Var;
        ff0 ff0Var2 = new ff0("PENDING", 1);
        b = ff0Var2;
        ff0 ff0Var3 = new ff0("ATTACHED", 2);
        c = ff0Var3;
        ff0 ff0Var4 = new ff0("FAILED", 3);
        d = ff0Var4;
        ff0 ff0Var5 = new ff0("ENDED", 4);
        e = ff0Var5;
        f = new ff0[]{ff0Var, ff0Var2, ff0Var3, ff0Var4, ff0Var5};
    }

    public static ff0 valueOf(String str) {
        return (ff0) Enum.valueOf(ff0.class, str);
    }

    public static ff0[] values() {
        return (ff0[]) f.clone();
    }
}
