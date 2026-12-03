package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d92 {
    public static final d92 a;
    public static final d92 b;
    public static final d92 c;
    public static final /* synthetic */ d92[] d;

    static {
        d92 d92Var = new d92("TOP", 0);
        a = d92Var;
        d92 d92Var2 = new d92("CENTER", 1);
        b = d92Var2;
        d92 d92Var3 = new d92("BOUNDS_BOTTOM", 2);
        c = d92Var3;
        d = new d92[]{d92Var, d92Var2, d92Var3};
    }

    public static d92 valueOf(String str) {
        return (d92) Enum.valueOf(d92.class, str);
    }

    public static d92[] values() {
        return (d92[]) d.clone();
    }
}
