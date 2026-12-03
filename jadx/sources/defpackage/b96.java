package defpackage;

import android.graphics.Bitmap;
import android.media.Image;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b96 {
    public volatile Bitmap a;
    public volatile jcc b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public b96(Bitmap bitmap) {
        brf.h(bitmap);
        this.a = bitmap;
        this.c = bitmap.getWidth();
        this.d = bitmap.getHeight();
        b(0);
        this.e = 0;
        this.f = -1;
    }

    public static void b(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        brf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
    }

    public final Image.Plane[] a() {
        if (this.b == null) {
            return null;
        }
        return ((Image) this.b.b).getPlanes();
    }

    public b96(Image image, int i, int i2, int i3) {
        this.b = new jcc(image, 11);
        this.c = i;
        this.d = i2;
        b(i3);
        this.e = i3;
        this.f = 35;
    }
}
