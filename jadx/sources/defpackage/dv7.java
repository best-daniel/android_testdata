package defpackage;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dv7 implements k08 {
    public final /* synthetic */ int a;
    public final Context b;

    public dv7(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = context.getApplicationContext();
                break;
            case 2:
                this.b = context.getApplicationContext();
                break;
            default:
                this.b = context;
                break;
        }
    }

    @Override // defpackage.k08
    public final j08 a(Object obj, int i, int i2, tm8 tm8Var) {
        Long l;
        int i3 = this.a;
        Context context = this.b;
        switch (i3) {
            case 0:
                Uri uri = (Uri) obj;
                return new j08(new zg8(uri), new cv7(0, context, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                return new j08(new zg8(uri2), wy4.d(context, uri2, new l7c(context.getContentResolver())));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) tm8Var.c(b.d)) == null || l.longValue() != -1) {
                    return null;
                }
                return new j08(new zg8(uri3), wy4.d(context, uri3, new uf5(context.getContentResolver())));
        }
    }

    @Override // defpackage.k08
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                return cdf.l((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return cdf.l(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return cdf.l(uri2) && uri2.getPathSegments().contains("video");
        }
    }
}
