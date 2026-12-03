package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dl8 {
    public static final /* synthetic */ dl8[] a = {new dl8("ALIVE", 0), new dl8("DELETED", 1), new dl8("SUSPENDED", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    dl8 EF5;

    public static dl8 valueOf(String str) {
        return (dl8) Enum.valueOf(dl8.class, str);
    }

    public static dl8[] values() {
        return (dl8[]) a.clone();
    }
}
