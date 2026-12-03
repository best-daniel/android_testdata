package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gaa {
    public static final gaa a;
    public static final gaa b;
    public static final /* synthetic */ gaa[] c;

    static {
        gaa gaaVar = new gaa("FILL", 0);
        a = gaaVar;
        gaa gaaVar2 = new gaa("FIT", 1);
        b = gaaVar2;
        c = new gaa[]{gaaVar, gaaVar2};
    }

    public static gaa valueOf(String str) {
        return (gaa) Enum.valueOf(gaa.class, str);
    }

    public static gaa[] values() {
        return (gaa[]) c.clone();
    }
}
