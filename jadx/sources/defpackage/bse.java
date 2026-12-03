package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bse {
    public static final bse a;
    public static final /* synthetic */ bse[] b;

    static {
        bse bseVar = new bse("DEFAULT", 0);
        a = bseVar;
        b = new bse[]{bseVar, new bse("SIGNED", 1), new bse("FIXED", 2)};
    }

    public static bse[] values() {
        return (bse[]) b.clone();
    }
}
