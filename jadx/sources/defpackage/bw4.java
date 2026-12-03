package defpackage;

import android.util.Log;
import androidx.window.extensions.WindowExtensionsProvider;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bw4 {
    public static final String a = yo9.a(bw4.class).g();

    public static int a() {
        apc apcVar = apc.a;
        apc apcVar2 = epd.a;
        String str = a;
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            if (apcVar2 != apcVar) {
                return 0;
            }
            Log.d(str, "Embedding extension version not found");
            return 0;
        } catch (NullPointerException unused2) {
            if (apcVar2 != apcVar) {
                return 0;
            }
            Log.d(str, "Error with Extension implementation");
            return 0;
        } catch (UnsupportedOperationException unused3) {
            if (apcVar2 != apcVar) {
                return 0;
            }
            Log.d(str, "Stub Extension");
            return 0;
        }
    }
}
