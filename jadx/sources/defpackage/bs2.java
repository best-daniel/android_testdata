package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bs2 extends uu0 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(rq6.a);

    @Override // defpackage.rq6
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.uu0
    public final Bitmap c(ou0 ou0Var, Bitmap bitmap, int i, int i2) {
        Bitmap bitmapN;
        Lock lock = occ.d;
        int iMin = Math.min(i, i2);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        Bitmap.Config config2 = config.equals(bitmap.getConfig()) ? config : Bitmap.Config.ARGB_8888;
        if (config2.equals(bitmap.getConfig())) {
            bitmapN = bitmap;
        } else {
            bitmapN = ou0Var.n(bitmap.getWidth(), bitmap.getHeight(), config2);
            new Canvas(bitmapN).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapN2 = ou0Var.n(iMin, iMin, config);
        bitmapN2.setHasAlpha(true);
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapN2);
            canvas.drawCircle(f2, f2, f2, occ.b);
            canvas.drawBitmap(bitmapN, (Rect) null, rectF, occ.c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapN.equals(bitmap)) {
                ou0Var.h(bitmapN);
            }
            return bitmapN2;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // defpackage.rq6
    public final boolean equals(Object obj) {
        return obj instanceof bs2;
    }

    @Override // defpackage.rq6
    public final int hashCode() {
        return 1101716364;
    }
}
