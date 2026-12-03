package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hoa {
    public static final hoa a;
    public static final hoa b;
    public static final hoa c;
    public static final /* synthetic */ hoa[] d;

    static {
        hoa hoaVar = new hoa("LOADING", 0);
        a = hoaVar;
        hoa hoaVar2 = new hoa("OPEN", 1);
        b = hoaVar2;
        hoa hoaVar3 = new hoa("CLOSED", 2);
        c = hoaVar3;
        d = new hoa[]{hoaVar, hoaVar2, hoaVar3};
    }

    public static hoa valueOf(String str) {
        return (hoa) Enum.valueOf(hoa.class, str);
    }

    public static hoa[] values() {
        return (hoa[]) d.clone();
    }
}
