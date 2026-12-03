package defpackage;

import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b93 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ji1 b;

    public /* synthetic */ b93(ji1 ji1Var, int i) {
        this.a = i;
        this.b = ji1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        byte[] byteArray = null;
        iic iicVar = iic.a;
        ji1 ji1Var = this.b;
        switch (i) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                if (ji1Var.t() instanceof of8) {
                    ji1Var.resumeWith(byteArray);
                }
                break;
            case 1:
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    bitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                    byteArray = byteArrayOutputStream2.toByteArray();
                }
                if (ji1Var.t() instanceof of8) {
                    ji1Var.resumeWith(byteArray);
                }
                break;
            case 2:
                Bitmap bitmap3 = (Bitmap) obj;
                if (ji1Var.t() instanceof of8) {
                    ji1Var.resumeWith(bitmap3);
                }
                break;
            case 3:
                ji1Var.resumeWith((Location) obj);
                break;
            case 4:
                ji1Var.resumeWith(obj);
                break;
            case 5:
                ji1Var.resumeWith(iicVar);
                break;
            case 6:
                ji1Var.resumeWith((Location) obj);
                break;
            default:
                Uri uri = ((gre) obj).a;
                if (uri != null) {
                    ji1Var.resumeWith(new fge(uri));
                    Log.i("PlaceSearchViewModelImpl", "Successfully resolved photo URI.");
                } else {
                    Log.i("PlaceSearchViewModelImpl", "No URI returned, falling back to placeholder image.");
                    ji1Var.resumeWith(sie.a);
                }
                break;
        }
        return iicVar;
    }
}
