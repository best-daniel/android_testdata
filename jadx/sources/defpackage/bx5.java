package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bx5 {
    public static final bx5 a;
    public static final bx5 b;
    public static final bx5 c;
    public static final bx5 d;
    public static final bx5 e;
    public static final /* synthetic */ bx5[] f;

    static {
        bx5 bx5Var = new bx5("DEADLINE", 0);
        a = bx5Var;
        bx5 bx5Var2 = new bx5("LEAVE", 1);
        b = bx5Var2;
        bx5 bx5Var3 = new bx5("PACE", 2);
        c = bx5Var3;
        bx5 bx5Var4 = new bx5("FOLD", 3);
        d = bx5Var4;
        bx5 bx5Var5 = new bx5("STABLE", 4);
        e = bx5Var5;
        f = new bx5[]{bx5Var, bx5Var2, bx5Var3, bx5Var4, bx5Var5};
    }

    public static bx5 valueOf(String str) {
        return (bx5) Enum.valueOf(bx5.class, str);
    }

    public static bx5[] values() {
        return (bx5[]) f.clone();
    }
}
