package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cd5 implements mx7 {
    public static final cd5 b = new cd5(0);
    public final /* synthetic */ int a;

    public /* synthetic */ cd5(int i) {
        this.a = i;
    }

    @Override // defpackage.mx7
    public final ql9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!e.class.isAssignableFrom(cls)) {
                    oq3.n("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (ql9) e.g(cls.asSubclass(e.class)).f(3);
                } catch (Exception e) {
                    lb8.p("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.mx7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
