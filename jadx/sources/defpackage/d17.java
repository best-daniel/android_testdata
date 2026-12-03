package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d17 {
    public static final d17 a;
    public static final d17 b;
    public static final /* synthetic */ d17[] c;

    /* JADX INFO: Fake field, exist only in values array */
    d17 EF0;

    static {
        d17 d17Var = new d17("SYNCHRONIZED", 0);
        d17 d17Var2 = new d17("PUBLICATION", 1);
        a = d17Var2;
        d17 d17Var3 = new d17("NONE", 2);
        b = d17Var3;
        c = new d17[]{d17Var, d17Var2, d17Var3};
    }

    public static d17 valueOf(String str) {
        return (d17) Enum.valueOf(d17.class, str);
    }

    public static d17[] values() {
        return (d17[]) c.clone();
    }
}
