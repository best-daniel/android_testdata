package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a6e {
    public static final a6e a;
    public static final a6e b;
    public static final /* synthetic */ a6e[] c;

    static {
        a6e a6eVar = new a6e("UNARY", 0);
        a = a6eVar;
        a6e a6eVar2 = new a6e("CLIENT_STREAMING", 1);
        a6e a6eVar3 = new a6e("SERVER_STREAMING", 2);
        b = a6eVar3;
        c = new a6e[]{a6eVar, a6eVar2, a6eVar3, new a6e("BIDI_STREAMING", 3), new a6e("UNKNOWN", 4)};
    }

    public static a6e[] values() {
        return (a6e[]) c.clone();
    }
}
