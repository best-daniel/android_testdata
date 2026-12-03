package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class apc {
    public static final apc a;
    public static final apc b;
    public static final /* synthetic */ apc[] c;

    /* JADX INFO: Fake field, exist only in values array */
    apc EF0;

    static {
        apc apcVar = new apc("STRICT", 0);
        apc apcVar2 = new apc("LOG", 1);
        a = apcVar2;
        apc apcVar3 = new apc("QUIET", 2);
        b = apcVar3;
        c = new apc[]{apcVar, apcVar2, apcVar3};
    }

    public static apc valueOf(String str) {
        return (apc) Enum.valueOf(apc.class, str);
    }

    public static apc[] values() {
        return (apc[]) c.clone();
    }
}
