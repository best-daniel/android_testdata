package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ida {
    public static final ida a;
    public static final ida b;
    public static final ida c;
    public static final ida d;
    public static final /* synthetic */ ida[] e;

    static {
        ida idaVar = new ida("Awaited", 0);
        a = idaVar;
        ida idaVar2 = new ida("OnDeviceCopy", 1);
        b = idaVar2;
        ida idaVar3 = new ida("Replaced", 2);
        c = idaVar3;
        ida idaVar4 = new ida("Taken", 3);
        d = idaVar4;
        e = new ida[]{idaVar, idaVar2, idaVar3, idaVar4};
    }

    public static ida valueOf(String str) {
        return (ida) Enum.valueOf(ida.class, str);
    }

    public static ida[] values() {
        return (ida[]) e.clone();
    }
}
