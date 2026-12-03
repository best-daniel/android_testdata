package defpackage;

import androidx.datastore.preferences.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dd5 implements nx7 {
    public static final dd5 b = new dd5(0);
    public final /* synthetic */ int a;

    public /* synthetic */ dd5(int i) {
        this.a = i;
    }

    @Override // defpackage.nx7
    public final rl9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!f.class.isAssignableFrom(cls)) {
                    oq3.n("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (rl9) f.d(cls.asSubclass(f.class)).c(3);
                } catch (Exception e) {
                    lb8.p("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.nx7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
