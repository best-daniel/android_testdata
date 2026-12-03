package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class es2 {
    public static final es2 a;
    public static final es2 b;
    public static final es2 c;
    public static final /* synthetic */ es2[] d;

    static {
        es2 es2Var = new es2("NONE", 0);
        a = es2Var;
        es2 es2Var2 = new es2("ALL_JSON_OBJECTS", 1);
        b = es2Var2;
        es2 es2Var3 = new es2("POLYMORPHIC", 2);
        c = es2Var3;
        d = new es2[]{es2Var, es2Var2, es2Var3};
    }

    public static es2 valueOf(String str) {
        return (es2) Enum.valueOf(es2.class, str);
    }

    public static es2[] values() {
        return (es2[]) d.clone();
    }
}
