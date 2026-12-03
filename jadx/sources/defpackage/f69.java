package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f69 {
    public static final f69 a;
    public static final f69 b;
    public static final /* synthetic */ f69[] c;

    static {
        f69 f69Var = new f69("EXACT", 0);
        a = f69Var;
        f69 f69Var2 = new f69("INEXACT", 1);
        b = f69Var2;
        c = new f69[]{f69Var, f69Var2};
    }

    public static f69 valueOf(String str) {
        return (f69) Enum.valueOf(f69.class, str);
    }

    public static f69[] values() {
        return (f69[]) c.clone();
    }
}
