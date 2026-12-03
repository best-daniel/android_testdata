package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bb0 {
    public static final bb0 a;
    public static final bb0 b;
    public static final bb0 c;
    public static final /* synthetic */ bb0[] d;

    static {
        bb0 bb0Var = new bb0("IMAGE", 0);
        a = bb0Var;
        bb0 bb0Var2 = new bb0("VIDEO", 1);
        b = bb0Var2;
        bb0 bb0Var3 = new bb0("FILE", 2);
        c = bb0Var3;
        d = new bb0[]{bb0Var, bb0Var2, bb0Var3};
    }

    public static bb0 valueOf(String str) {
        return (bb0) Enum.valueOf(bb0.class, str);
    }

    public static bb0[] values() {
        return (bb0[]) d.clone();
    }
}
