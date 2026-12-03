package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i3e {
    public static final i3e a;
    public static final /* synthetic */ i3e[] b;

    /* JADX INFO: Fake field, exist only in values array */
    i3e EF0;

    static {
        i3e i3eVar = new i3e("CT_UNKNOWN", 0);
        i3e i3eVar2 = new i3e("CT_INFO", 1);
        a = i3eVar2;
        b = new i3e[]{i3eVar, i3eVar2, new i3e("CT_WARNING", 2), new i3e("CT_ERROR", 3)};
    }

    public static i3e[] values() {
        return (i3e[]) b.clone();
    }
}
