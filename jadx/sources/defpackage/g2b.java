package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g2b {
    public static final g2b a;
    public static final g2b b;
    public static final g2b c;
    public static final g2b d;
    public static final g2b e;
    public static final g2b f;
    public static final /* synthetic */ g2b[] g;

    static {
        g2b g2bVar = new g2b("SESSION_RETRY", 0);
        a = g2bVar;
        g2b g2bVar2 = new g2b("ESTABLISHMENT_POLL", 1);
        b = g2bVar2;
        g2b g2bVar3 = new g2b("ESTABLISHMENT_SLOW", 2);
        c = g2bVar3;
        g2b g2bVar4 = new g2b("ESTABLISHMENT_DEADLINE", 3);
        d = g2bVar4;
        g2b g2bVar5 = new g2b("LADDER_RESET", 4);
        e = g2bVar5;
        g2b g2bVar6 = new g2b("REMOVAL_REASON_DEADLINE", 5);
        f = g2bVar6;
        g = new g2b[]{g2bVar, g2bVar2, g2bVar3, g2bVar4, g2bVar5, g2bVar6};
    }

    public static g2b valueOf(String str) {
        return (g2b) Enum.valueOf(g2b.class, str);
    }

    public static g2b[] values() {
        return (g2b[]) g.clone();
    }
}
