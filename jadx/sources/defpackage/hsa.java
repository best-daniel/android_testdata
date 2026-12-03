package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hsa {
    public static final hsa a;
    public static final hsa b;
    public static final /* synthetic */ hsa[] c;

    static {
        hsa hsaVar = new hsa("EditableText", 0);
        a = hsaVar;
        hsa hsaVar2 = new hsa("StaticText", 1);
        b = hsaVar2;
        c = new hsa[]{hsaVar, hsaVar2};
    }

    public static hsa valueOf(String str) {
        return (hsa) Enum.valueOf(hsa.class, str);
    }

    public static hsa[] values() {
        return (hsa[]) c.clone();
    }
}
