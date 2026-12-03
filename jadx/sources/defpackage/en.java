package defpackage;

import android.hardware.HardwareBuffer;
import android.media.Image;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class en implements j56 {
    public final Image a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public en(Image image) {
        this.a = image;
        this.b = image.getFormat();
        this.c = image.getWidth();
        this.d = image.getHeight();
        this.e = image.getTimestamp();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.jjc
    public final Object l(ms2 ms2Var) {
        boolean zEquals = ms2Var.equals(yo9.a(Image.class));
        Image image = this.a;
        if (zEquals) {
            return image;
        }
        if (ms2Var.equals(yo9.a(HardwareBuffer.class))) {
            return image.getHardwareBuffer();
        }
        return null;
    }

    public final String toString() {
        return "Image-" + enb.a(this.b) + "-w" + this.c + 'h' + this.d + "-t" + this.e;
    }
}
