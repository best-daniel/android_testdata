package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class id2 {
    public static final id2 a;
    public static final id2 b;
    public static final /* synthetic */ id2[] c;

    static {
        id2 id2Var = new id2("HAIRLINE", 0);
        a = id2Var;
        id2 id2Var2 = new id2("SHADOW", 1);
        b = id2Var2;
        c = new id2[]{id2Var, id2Var2};
    }

    public static id2 valueOf(String str) {
        return (id2) Enum.valueOf(id2.class, str);
    }

    public static id2[] values() {
        return (id2[]) c.clone();
    }
}
