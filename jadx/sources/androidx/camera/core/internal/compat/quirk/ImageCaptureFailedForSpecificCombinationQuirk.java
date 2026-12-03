package androidx.camera.core.internal.compat.quirk;

import defpackage.elc;
import defpackage.gkc;
import defpackage.glc;
import defpackage.n36;
import defpackage.qi9;
import defpackage.r89;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements qi9 {
    public static final HashSet a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean b(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() == 3) {
            Iterator it = linkedHashSet.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                gkc gkcVar = (gkc) it.next();
                if (gkcVar instanceof r89) {
                    z = true;
                } else if (gkcVar instanceof n36) {
                    z3 = true;
                } else if (gkcVar.i.h(elc.l0)) {
                    z2 = gkcVar.i.u() == glc.d;
                }
            }
            if (z && z2 && z3) {
                return true;
            }
        }
        return false;
    }
}
