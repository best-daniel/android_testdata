package defpackage;

import androidx.camera.core.ImageProcessingUtil;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c46 implements o75 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h46 b;

    public /* synthetic */ c46(h46 h46Var, h46 h46Var2, int i) {
        this.a = i;
        this.b = h46Var2;
    }

    @Override // defpackage.o75
    public final void a(p75 p75Var) throws Exception {
        int i = this.a;
        h46 h46Var = this.b;
        switch (i) {
            case 0:
                int i2 = ImageProcessingUtil.a;
                h46Var.close();
                break;
            default:
                int i3 = ImageProcessingUtil.a;
                h46Var.close();
                break;
        }
    }
}
