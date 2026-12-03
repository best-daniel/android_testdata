package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eu9 {
    public static final eu9 a;
    public static final eu9 b;
    public static final /* synthetic */ eu9[] c;

    static {
        eu9 eu9Var = new eu9("Ltr", 0);
        a = eu9Var;
        eu9 eu9Var2 = new eu9("Rtl", 1);
        b = eu9Var2;
        c = new eu9[]{eu9Var, eu9Var2};
    }

    public static eu9 valueOf(String str) {
        return (eu9) Enum.valueOf(eu9.class, str);
    }

    public static eu9[] values() {
        return (eu9[]) c.clone();
    }
}
