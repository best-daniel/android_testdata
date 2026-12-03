package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h92 {
    public static final h92 a;
    public static final h92 b;
    public static final /* synthetic */ h92[] c;

    static {
        h92 h92Var = new h92("SYNCHRONOUS", 0);
        a = h92Var;
        h92 h92Var2 = new h92("DEFERRED", 1);
        b = h92Var2;
        c = new h92[]{h92Var, h92Var2};
    }

    public static h92 valueOf(String str) {
        return (h92) Enum.valueOf(h92.class, str);
    }

    public static h92[] values() {
        return (h92[]) c.clone();
    }
}
