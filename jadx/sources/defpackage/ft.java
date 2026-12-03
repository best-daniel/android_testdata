package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ft implements fu9 {
    public final /* synthetic */ int a;
    public final Object b;

    public ft(byte[] bArr) {
        this.a = 1;
        arf.c(bArr, "Argument must not be null");
        this.b = bArr;
    }

    @Override // defpackage.fu9
    public final int a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) obj;
                return imc.k(Bitmap.Config.ARGB_8888) * animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth() * 2;
            case 1:
                return ((byte[]) obj).length;
            case 2:
                return 1;
            default:
                return imc.j((Bitmap) obj);
        }
    }

    @Override // defpackage.fu9
    public final void c() {
        switch (this.a) {
            case 0:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) this.b;
                animatedImageDrawable.stop();
                animatedImageDrawable.clearAnimationCallbacks();
                break;
        }
    }

    @Override // defpackage.fu9
    public final Class e() {
        switch (this.a) {
            case 0:
                return Drawable.class;
            case 1:
                return byte[].class;
            case 2:
                return this.b.getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // defpackage.fu9
    public final Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return (AnimatedImageDrawable) obj;
            case 1:
                return (byte[]) obj;
            case 2:
                return obj;
            default:
                return (Bitmap) obj;
        }
    }

    public /* synthetic */ ft(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public ft(Object obj) {
        this.a = 2;
        arf.c(obj, "Argument must not be null");
        this.b = obj;
    }

    private final void b() {
    }

    private final void d() {
    }

    private final void f() {
    }
}
