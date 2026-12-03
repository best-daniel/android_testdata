package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f78 {
    public static final f78 a;
    public static final f78 b;
    public static final f78 c;
    public static final /* synthetic */ f78[] d;

    static {
        f78 f78Var = new f78("Default", 0);
        a = f78Var;
        f78 f78Var2 = new f78("UserInput", 1);
        b = f78Var2;
        f78 f78Var3 = new f78("PreventUserInput", 2);
        c = f78Var3;
        d = new f78[]{f78Var, f78Var2, f78Var3};
    }

    public static f78 valueOf(String str) {
        return (f78) Enum.valueOf(f78.class, str);
    }

    public static f78[] values() {
        return (f78[]) d.clone();
    }
}
