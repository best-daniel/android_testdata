package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ei1 implements a55 {
    public static final ei1 a = new ei1();
    public static Boolean b;

    @Override // defpackage.a55
    public final boolean b() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw hh3.s("canFocus is read before it is written");
    }

    @Override // defpackage.a55
    public final void d(boolean z) {
        b = Boolean.valueOf(z);
    }
}
