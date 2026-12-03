package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fke {
    public static final fke a;
    public static final fke b;
    public static final /* synthetic */ fke[] c;

    static {
        fke fkeVar = new fke("DEFAULT", 0);
        a = fkeVar;
        fke fkeVar2 = new fke("SEARCH", 1);
        b = fkeVar2;
        c = new fke[]{fkeVar, fkeVar2};
    }

    public static fke valueOf(String str) {
        return (fke) Enum.valueOf(fke.class, str);
    }

    public static fke[] values() {
        return (fke[]) c.clone();
    }
}
