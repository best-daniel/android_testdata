package defpackage;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c41 implements iu9 {
    public final /* synthetic */ int a;
    public final ku0 b;

    public c41(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new ku0();
                break;
            default:
                this.b = new ku0();
                break;
        }
    }

    @Override // defpackage.iu9
    public final fu9 a(Object obj, int i, int i2, tm8 tm8Var) {
        int i3 = this.a;
        ku0 ku0Var = this.b;
        switch (i3) {
            case 0:
                return ku0Var.c(ImageDecoder.createSource((ByteBuffer) obj), i, i2, tm8Var);
            default:
                return ku0Var.c(ImageDecoder.createSource(k41.b((InputStream) obj)), i, i2, tm8Var);
        }
    }

    @Override // defpackage.iu9
    public final boolean b(Object obj, tm8 tm8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }
}
