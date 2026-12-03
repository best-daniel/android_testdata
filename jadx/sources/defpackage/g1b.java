package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g1b {
    public static final g1b a;
    public static final g1b b;
    public static final /* synthetic */ g1b[] c;

    static {
        g1b g1bVar = new g1b("CONNECT", 0);
        a = g1bVar;
        g1b g1bVar2 = new g1b("NUDGE", 1);
        b = g1bVar2;
        c = new g1b[]{g1bVar, g1bVar2};
    }

    public static g1b valueOf(String str) {
        return (g1b) Enum.valueOf(g1b.class, str);
    }

    public static g1b[] values() {
        return (g1b[]) c.clone();
    }
}
