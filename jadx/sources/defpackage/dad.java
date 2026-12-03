package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dad extends ead {
    public static final ead e;

    static {
        ead eadVarA = new dad(null, new t6b(0)).a();
        e = eadVarA;
        dad dadVar = new dad(eadVarA, new t6b(0));
        boolean z = !dadVar.c;
        Boolean bool = Boolean.TRUE;
        crf.o("Can't mutate after handing to trace", z);
        crf.o("Key already present", !dadVar.b());
        dadVar.b.put(ead.d, bool);
        dadVar.a();
    }
}
