package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a99 {
    public static final a99 a;
    public static final a99 b;
    public static final /* synthetic */ a99[] c;

    static {
        a99 a99Var = new a99("IDLE", 0);
        a = a99Var;
        a99 a99Var2 = new a99("STREAMING", 1);
        b = a99Var2;
        c = new a99[]{a99Var, a99Var2};
    }

    public static a99 valueOf(String str) {
        return (a99) Enum.valueOf(a99.class, str);
    }

    public static a99[] values() {
        return (a99[]) c.clone();
    }
}
