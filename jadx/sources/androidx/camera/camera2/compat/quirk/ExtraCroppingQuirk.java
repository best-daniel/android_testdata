package androidx.camera.camera2.compat.quirk;

import android.util.Range;
import android.util.Size;
import defpackage.grf;
import defpackage.jq7;
import defpackage.lr8;
import defpackage.qi9;
import defpackage.qsb;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraCroppingQuirk implements qi9 {
    public static final LinkedHashMap a = jq7.i(new lr8("SM-T580", null), new lr8("SM-J710MN", new Range(21, 26)), new lr8("SM-A320FL", null), new lr8("SM-G570M", null), new lr8("SM-G610F", null), new lr8("SM-G610M", new Range(21, 26)));

    public static Size b(qsb qsbVar) {
        if (!grf.c()) {
            return null;
        }
        int iOrdinal = qsbVar.ordinal();
        if (iOrdinal == 0) {
            return new Size(1920, 1080);
        }
        if (iOrdinal == 1) {
            return new Size(1280, 720);
        }
        if (iOrdinal != 2) {
            return null;
        }
        return new Size(3264, 1836);
    }
}
