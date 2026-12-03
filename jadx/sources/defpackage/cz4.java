package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cz4 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ File b;

    public /* synthetic */ cz4(File file, int i) {
        this.a = i;
        this.b = file;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        File file = this.b;
        switch (i) {
            case 0:
                synchronized (dz4.d) {
                    dz4.c.remove(file.getAbsolutePath());
                }
                return iic.a;
            default:
                return jj7.e(file);
        }
    }
}
