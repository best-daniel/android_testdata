package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class arc {
    public static final arc a;
    public static final /* synthetic */ arc[] b;

    /* JADX INFO: Fake field, exist only in values array */
    arc EF0;

    static {
        arc arcVar = new arc("LOW", 0);
        arc arcVar2 = new arc("MEDIUM", 1);
        arc arcVar3 = new arc("HIGH", 2);
        a = arcVar3;
        b = new arc[]{arcVar, arcVar2, arcVar3};
    }

    public static arc valueOf(String str) {
        return (arc) Enum.valueOf(arc.class, str);
    }

    public static arc[] values() {
        return (arc[]) b.clone();
    }
}
