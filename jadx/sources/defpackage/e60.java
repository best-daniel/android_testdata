package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e60 {
    public static final e60 a;
    public static final e60 b;
    public static final e60 c;
    public static final e60 d;
    public static final /* synthetic */ e60[] e;

    static {
        e60 e60Var = new e60("MINIMIZED", 0);
        a = e60Var;
        e60 e60Var2 = new e60("ON_SCREEN", 1);
        b = e60Var2;
        e60 e60Var3 = new e60("NEEDS_APP", 2);
        c = e60Var3;
        e60 e60Var4 = new e60("REFUSED", 3);
        d = e60Var4;
        e = new e60[]{e60Var, e60Var2, e60Var3, e60Var4};
    }

    public static e60 valueOf(String str) {
        return (e60) Enum.valueOf(e60.class, str);
    }

    public static e60[] values() {
        return (e60[]) e.clone();
    }
}
