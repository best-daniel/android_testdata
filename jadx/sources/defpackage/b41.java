package defpackage;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b41 implements iu9 {
    public final /* synthetic */ int a;
    public final ha4 b;

    public /* synthetic */ b41(ha4 ha4Var, int i) {
        this.a = i;
        this.b = ha4Var;
    }

    @Override // defpackage.iu9
    public final fu9 a(Object obj, int i, int i2, tm8 tm8Var) {
        switch (this.a) {
            case 0:
                ha4 ha4Var = this.b;
                return ha4Var.a(new zr2(29, (ByteBuffer) obj, ha4Var.d, ha4Var.c), i, i2, tm8Var, ha4.j);
            default:
                ha4 ha4Var2 = this.b;
                return ha4Var2.a(new i46((ParcelFileDescriptor) obj, ha4Var2.d, ha4Var2.c), i, i2, tm8Var, ha4.j);
        }
    }

    @Override // defpackage.iu9
    public final boolean b(Object obj, tm8 tm8Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }
}
