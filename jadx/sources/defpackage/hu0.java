package defpackage;

import android.content.Context;
import android.graphics.Point;
import androidx.media3.common.ParserException;
import androidx.media3.common.b;
import androidx.media3.decoder.DecoderException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hu0 extends v6b {
    public final Context n;
    public final int o;

    public hu0(Context context) {
        super(new gr3[1], new fu0[1]);
        this.n = context;
        this.o = -1;
    }

    @Override // defpackage.v6b
    public final gr3 f() {
        return new gr3(1);
    }

    @Override // defpackage.v6b
    public final hr3 g() {
        return new fu0(this);
    }

    @Override // defpackage.v6b
    public final DecoderException h(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    @Override // defpackage.v6b
    public final DecoderException i(gr3 gr3Var, hr3 hr3Var, boolean z) {
        fu0 fu0Var = (fu0) hr3Var;
        ByteBuffer byteBuffer = gr3Var.e;
        byteBuffer.getClass();
        crf.q(byteBuffer.hasArray());
        crf.f(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.o;
            if (iMax == -1) {
                Context context = this.n;
                if (context != null) {
                    Point pointP = mmc.p(context);
                    int i = pointP.x;
                    int i2 = pointP.y;
                    b bVar = gr3Var.c;
                    if (bVar != null) {
                        int i3 = bVar.R;
                        if (i3 != -1) {
                            i *= i3;
                        }
                        int i4 = bVar.S;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                    }
                    iMax = (Math.max(i, i2) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            fu0Var.e = twe.a(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            fu0Var.c = gr3Var.g;
            return null;
        } catch (ParserException e) {
            return new ImageDecoderException("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new ImageDecoderException(e2);
        }
    }
}
