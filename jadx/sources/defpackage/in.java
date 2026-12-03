package defpackage;

import android.media.ImageWriter;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class in implements ImageWriter.OnImageReleasedListener, jjc, AutoCloseable {
    public final ImageWriter a;
    public final int b;
    public final i90 c = xud.d(null);

    public in(ImageWriter imageWriter, int i) {
        this.a = imageWriter;
        this.b = i;
        imageWriter.getMaxImages();
        imageWriter.getFormat();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.jjc
    public final Object l(ms2 ms2Var) {
        if (ms2Var.equals(yo9.a(ImageWriter.class))) {
            return this.a;
        }
        return null;
    }

    @Override // android.media.ImageWriter.OnImageReleasedListener
    public final void onImageReleased(ImageWriter imageWriter) {
        if (this.c.a == null) {
            return;
        }
        lb8.a();
    }

    public final String toString() {
        return "ImageWriter-" + enb.a(this.a.getFormat()) + '-' + ((Object) ("Input-" + this.b));
    }
}
