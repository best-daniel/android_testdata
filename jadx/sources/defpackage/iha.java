package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class iha {
    public static final iha a;
    public static final iha b;
    public static final /* synthetic */ iha[] c;

    static {
        iha ihaVar = new iha("MEDIUM", 0);
        a = ihaVar;
        iha ihaVar2 = new iha("LARGE", 1);
        b = ihaVar2;
        c = new iha[]{ihaVar, ihaVar2};
    }

    public static iha valueOf(String str) {
        return (iha) Enum.valueOf(iha.class, str);
    }

    public static iha[] values() {
        return (iha[]) c.clone();
    }
}
