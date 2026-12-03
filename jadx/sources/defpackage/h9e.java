package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h9e implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ h9e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                p2e p2eVar = (p2e) obj;
                p2e p2eVarA = p2eVar.a();
                try {
                    a();
                    return;
                } finally {
                    p2eVar.b(p2eVarA);
                }
            default:
                tge tgeVar = (tge) obj;
                try {
                    if (tgeVar.X == null) {
                        throw new IOException("Unable to perform write due to unavailable sink.");
                    }
                    a();
                    return;
                } catch (Exception e) {
                    tgeVar.d.j(e);
                    return;
                }
        }
    }
}
