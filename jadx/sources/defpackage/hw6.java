package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hw6 {
    public static final hw6 a;
    public static final hw6 b;
    public static final hw6 c;
    public static final hw6 d;
    public static final hw6 e;
    public static final /* synthetic */ hw6[] f;

    static {
        hw6 hw6Var = new hw6("Measuring", 0);
        a = hw6Var;
        hw6 hw6Var2 = new hw6("LookaheadMeasuring", 1);
        b = hw6Var2;
        hw6 hw6Var3 = new hw6("LayingOut", 2);
        c = hw6Var3;
        hw6 hw6Var4 = new hw6("LookaheadLayingOut", 3);
        d = hw6Var4;
        hw6 hw6Var5 = new hw6("Idle", 4);
        e = hw6Var5;
        f = new hw6[]{hw6Var, hw6Var2, hw6Var3, hw6Var4, hw6Var5};
    }

    public static hw6 valueOf(String str) {
        return (hw6) Enum.valueOf(hw6.class, str);
    }

    public static hw6[] values() {
        return (hw6[]) f.clone();
    }
}
