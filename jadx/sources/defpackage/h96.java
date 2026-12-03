package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h96 {
    public static final h96 a;
    public static final h96 b;
    public static final h96 c;
    public static final /* synthetic */ h96[] d;

    static {
        h96 h96Var = new h96("Focused", 0);
        a = h96Var;
        h96 h96Var2 = new h96("UnfocusedEmpty", 1);
        b = h96Var2;
        h96 h96Var3 = new h96("UnfocusedNotEmpty", 2);
        c = h96Var3;
        d = new h96[]{h96Var, h96Var2, h96Var3};
    }

    public static h96 valueOf(String str) {
        return (h96) Enum.valueOf(h96.class, str);
    }

    public static h96[] values() {
        return (h96[]) d.clone();
    }
}
