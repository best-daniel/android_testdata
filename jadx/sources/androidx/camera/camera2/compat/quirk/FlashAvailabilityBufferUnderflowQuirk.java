package androidx.camera.camera2.compat.quirk;

import defpackage.qi9;
import defpackage.u15;
import defpackage.x40;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class FlashAvailabilityBufferUnderflowQuirk implements qi9 {
    public static final Set a;

    static {
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = "sprd".toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = "lemp".toLowerCase(locale);
        lowerCase2.getClass();
        u15 u15Var = new u15(lowerCase, lowerCase2);
        locale.getClass();
        String lowerCase3 = "sprd".toLowerCase(locale);
        lowerCase3.getClass();
        String lowerCase4 = "DM20C".toLowerCase(locale);
        lowerCase4.getClass();
        a = x40.O(new u15[]{u15Var, new u15(lowerCase3, lowerCase4)});
    }
}
