package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cl8 {
    public static final /* synthetic */ cl8[] a = {new cl8("NONE", 0), new cl8("APPROVAL", 1), new cl8("CODE", 2), new cl8("UNDEFINED", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    cl8 EF5;

    public static cl8 valueOf(String str) {
        return (cl8) Enum.valueOf(cl8.class, str);
    }

    public static cl8[] values() {
        return (cl8[]) a.clone();
    }
}
