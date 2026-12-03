package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aqf extends i56 {
    public final ImageView d;
    public final h6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqf(ImageView imageView, h6 h6Var) {
        super(imageView);
        imageView.getClass();
        this.d = imageView;
        this.e = h6Var;
    }

    @Override // defpackage.i56, defpackage.jzb
    public final void h(Drawable drawable) {
        super.h(drawable);
        this.e.invoke(this.d);
    }

    @Override // defpackage.i56
    public final /* bridge */ /* synthetic */ void l(Object obj) {
        this.d.setImageBitmap((Bitmap) obj);
    }
}
