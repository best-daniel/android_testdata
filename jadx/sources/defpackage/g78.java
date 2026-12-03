package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g78 {
    public static final g78 a;
    public static final /* synthetic */ g78[] b;

    static {
        g78 g78Var = new g78("Default", 0);
        a = g78Var;
        b = new g78[]{g78Var, new g78("UserInput", 1), new g78("PreventUserInput", 2)};
    }

    public static g78 valueOf(String str) {
        return (g78) Enum.valueOf(g78.class, str);
    }

    public static g78[] values() {
        return (g78[]) b.clone();
    }
}
