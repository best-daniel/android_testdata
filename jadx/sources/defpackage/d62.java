package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d62 {
    public static final d62 a;
    public static final d62 b;
    public static final d62 c;
    public static final d62 d;
    public static final /* synthetic */ d62[] e;

    static {
        d62 d62Var = new d62("EMPHASIZED", 0);
        a = d62Var;
        d62 d62Var2 = new d62("STRONGLY_EMPHASIZED", 1);
        b = d62Var2;
        d62 d62Var3 = new d62("CODE", 2);
        c = d62Var3;
        d62 d62Var4 = new d62("STRIKETHROUGH", 3);
        d = d62Var4;
        e = new d62[]{d62Var, d62Var2, d62Var3, d62Var4};
    }

    public static d62 valueOf(String str) {
        return (d62) Enum.valueOf(d62.class, str);
    }

    public static d62[] values() {
        return (d62[]) e.clone();
    }
}
