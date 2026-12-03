package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs6 {
    public static final fs6 a;
    public static final fs6 b;
    public static final fs6 c;
    public static final fs6 d;
    public static final /* synthetic */ fs6[] e;

    static {
        fs6 fs6Var = new fs6("NONE", 0);
        a = fs6Var;
        fs6 fs6Var2 = new fs6("SPINNER", 1);
        b = fs6Var2;
        fs6 fs6Var3 = new fs6("CODE_ENTRY", 2);
        c = fs6Var3;
        fs6 fs6Var4 = new fs6("CODE_DISPLAY", 3);
        d = fs6Var4;
        e = new fs6[]{fs6Var, fs6Var2, fs6Var3, fs6Var4};
    }

    public static fs6 valueOf(String str) {
        return (fs6) Enum.valueOf(fs6.class, str);
    }

    public static fs6[] values() {
        return (fs6[]) e.clone();
    }
}
