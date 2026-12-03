package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f79 {
    public static final f79 a;
    public static final /* synthetic */ f79[] b;

    /* JADX INFO: Fake field, exist only in values array */
    f79 EF0;

    static {
        f79 f79Var = new f79("SRGB", 0);
        f79 f79Var2 = new f79("DISPLAY_P3", 1);
        a = f79Var2;
        b = new f79[]{f79Var, f79Var2};
    }

    public static f79 valueOf(String str) {
        return (f79) Enum.valueOf(f79.class, str);
    }

    public static f79[] values() {
        return (f79[]) b.clone();
    }
}
