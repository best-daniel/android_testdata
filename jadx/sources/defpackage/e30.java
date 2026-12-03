package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e30 {
    public static final e30 a;
    public static final e30 b;
    public static final e30 c;
    public static final /* synthetic */ e30[] d;

    static {
        e30 e30Var = new e30("LOADED", 0);
        a = e30Var;
        e30 e30Var2 = new e30("UNAVAILABLE", 1);
        b = e30Var2;
        e30 e30Var3 = new e30("FAILED", 2);
        c = e30Var3;
        d = new e30[]{e30Var, e30Var2, e30Var3};
    }

    public static e30 valueOf(String str) {
        return (e30) Enum.valueOf(e30.class, str);
    }

    public static e30[] values() {
        return (e30[]) d.clone();
    }
}
