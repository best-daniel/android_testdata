package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e92 {
    public static final e92 a;
    public static final e92 b;
    public static final e92 c;
    public static final /* synthetic */ e92[] d;

    static {
        e92 e92Var = new e92("READ", 0);
        a = e92Var;
        e92 e92Var2 = new e92("INGESTED", 1);
        b = e92Var2;
        e92 e92Var3 = new e92("NEW", 2);
        c = e92Var3;
        d = new e92[]{e92Var, e92Var2, e92Var3};
    }

    public static e92 valueOf(String str) {
        return (e92) Enum.valueOf(e92.class, str);
    }

    public static e92[] values() {
        return (e92[]) d.clone();
    }
}
