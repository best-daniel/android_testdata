package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d20 {
    public static final d20 a;
    public static final d20 b;
    public static final d20 c;
    public static final d20 d;
    public static final d20 e;
    public static final /* synthetic */ d20[] f;

    static {
        d20 d20Var = new d20("ENROLLED", 0);
        a = d20Var;
        d20 d20Var2 = new d20("UNAVAILABLE", 1);
        b = d20Var2;
        d20 d20Var3 = new d20("ACTION_REQUIRED", 2);
        c = d20Var3;
        d20 d20Var4 = new d20("REJECTED", 3);
        d = d20Var4;
        d20 d20Var5 = new d20("TRANSIENT_FAILURE", 4);
        e = d20Var5;
        f = new d20[]{d20Var, d20Var2, d20Var3, d20Var4, d20Var5};
    }

    public static d20 valueOf(String str) {
        return (d20) Enum.valueOf(d20.class, str);
    }

    public static d20[] values() {
        return (d20[]) f.clone();
    }
}
