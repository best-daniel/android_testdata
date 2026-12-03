package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gv7 {
    public static final /* synthetic */ gv7[] a = {new gv7("JOINED", 0), new gv7("NOT_JOINED", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    gv7 EF5;

    public static gv7 valueOf(String str) {
        return (gv7) Enum.valueOf(gv7.class, str);
    }

    public static gv7[] values() {
        return (gv7[]) a.clone();
    }
}
