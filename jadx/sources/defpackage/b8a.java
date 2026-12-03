package defpackage;

import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b8a {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(13);
        a = map;
        map.put(StringResourceStyler.VALUE_NORMAL, 400);
        map.put(StringResourceStyler.VALUE_BOLD, 700);
        ih1.r(1, map, "bolder", -1, "lighter");
        ih1.r(100, map, "100", 200, "200");
        map.put("300", 300);
        map.put("400", 400);
        ih1.r(500, map, "500", 600, "600");
        ih1.v(map, "700", 700, 800, "800");
        map.put("900", 900);
    }
}
