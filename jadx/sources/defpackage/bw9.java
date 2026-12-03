package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bw9 {
    public static final bw9 a;
    public static final bw9 b;
    public static final bw9 c;
    public static final /* synthetic */ bw9[] d;

    static {
        bw9 bw9Var = new bw9("NONE", 0);
        a = bw9Var;
        bw9 bw9Var2 = new bw9("SEND", 1);
        b = bw9Var2;
        bw9 bw9Var3 = new bw9("SWALLOW", 2);
        c = bw9Var3;
        d = new bw9[]{bw9Var, bw9Var2, bw9Var3};
    }

    public static bw9 valueOf(String str) {
        return (bw9) Enum.valueOf(bw9.class, str);
    }

    public static bw9[] values() {
        return (bw9[]) d.clone();
    }
}
