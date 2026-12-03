package defpackage;

import android.graphics.Matrix;
import android.media.Image;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gn implements h46 {
    public final Image a;
    public final vz9[] b;
    public final vi0 c;

    public gn(Image image) {
        this.a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.b = new vz9[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.b[i] = new vz9(planes[i], 6);
            }
        } else {
            this.b = new vz9[0];
        }
        this.c = new vi0(myb.b, image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // defpackage.h46
    public final v36 T() {
        return this.c;
    }

    @Override // defpackage.h46
    public final Image b0() {
        return this.a;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.h46
    public final g46[] g() {
        return this.b;
    }

    @Override // defpackage.h46
    public final int getFormat() {
        return this.a.getFormat();
    }

    @Override // defpackage.h46
    public final int getHeight() {
        return this.a.getHeight();
    }

    @Override // defpackage.h46
    public final int getWidth() {
        return this.a.getWidth();
    }
}
