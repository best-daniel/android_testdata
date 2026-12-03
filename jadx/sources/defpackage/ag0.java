package defpackage;

import android.os.Build;
import android.util.Base64;
import java.util.Objects;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ag0 implements yrb {
    public final /* synthetic */ int a;

    public /* synthetic */ ag0(int i) {
        this.a = i;
    }

    @Override // defpackage.yrb
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(mmc.x("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                return ejf.a(Executors.newSingleThreadExecutor());
            case 2:
                byte[] bArr = new byte[12];
                av3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new iu3();
            case 4:
                String strX = mmc.x("ro.vendor.api_level");
                if (strX == null) {
                    strX = "";
                }
                return oxe.o(strX);
            case 5:
                return hx3.class;
            default:
                throw new IllegalStateException();
        }
    }
}
