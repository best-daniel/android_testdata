package defpackage;

import androidx.media3.ui.AspectRatioFrameLayout;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h50 implements Runnable {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h50(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                this.b = false;
                int i2 = AspectRatioFrameLayout.d;
                break;
            case 1:
                boolean z = this.b;
                imc.e();
                m30 m30Var = (m30) ((j10) obj).b;
                boolean z2 = m30Var.b;
                m30Var.b = z;
                if (z2 != z) {
                    ((r7b) m30Var.c).a(z);
                }
                break;
            default:
                dae daeVar = (dae) ((zle) obj).c;
                if (this.b) {
                    daeVar.m = true;
                    if (daeVar.i > 0) {
                        qmb qmbVar = daeVar.l;
                        qmbVar.a = false;
                        qmbVar.a();
                    }
                }
                daeVar.p = false;
                break;
        }
    }

    public h50(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.a = 0;
        this.c = aspectRatioFrameLayout;
    }
}
