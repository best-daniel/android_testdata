package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ba9 {
    public static final ba9 a;
    public static final ba9 b;
    public static final ba9 c;
    public static final /* synthetic */ ba9[] d;

    static {
        ba9 ba9Var = new ba9("DEFAULT", 0);
        a = ba9Var;
        ba9 ba9Var2 = new ba9("VERY_LOW", 1);
        b = ba9Var2;
        ba9 ba9Var3 = new ba9("HIGHEST", 2);
        c = ba9Var3;
        d = new ba9[]{ba9Var, ba9Var2, ba9Var3};
    }

    public static ba9 valueOf(String str) {
        return (ba9) Enum.valueOf(ba9.class, str);
    }

    public static ba9[] values() {
        return (ba9[]) d.clone();
    }
}
