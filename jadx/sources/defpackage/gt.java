package defpackage;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gt implements iu9 {
    public final /* synthetic */ int a;
    public final c96 b;

    public /* synthetic */ gt(c96 c96Var, int i) {
        this.a = i;
        this.b = c96Var;
    }

    @Override // defpackage.iu9
    public final fu9 a(Object obj, int i, int i2, tm8 tm8Var) {
        switch (this.a) {
            case 0:
                return c96.k(ImageDecoder.createSource((ByteBuffer) obj), i, i2, tm8Var);
            default:
                return c96.k(ImageDecoder.createSource(k41.b((InputStream) obj)), i, i2, tm8Var);
        }
    }

    @Override // defpackage.iu9
    public final boolean b(Object obj, tm8 tm8Var) throws IOException {
        int i = this.a;
        c96 c96Var = this.b;
        switch (i) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = use.c((ArrayList) c96Var.b, (ByteBuffer) obj);
                if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeC == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
            default:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = use.b((ArrayList) c96Var.b, (InputStream) obj, (wx6) c96Var.c);
                if (imageHeaderParser$ImageTypeB != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
        }
    }
}
