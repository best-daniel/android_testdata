package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a8a {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(9);
        a = map;
        map.put("xx-small", new b6a(7, 0.694f));
        map.put("x-small", new b6a(7, 0.833f));
        map.put("small", new b6a(7, 10.0f));
        map.put("medium", new b6a(7, 12.0f));
        map.put("large", new b6a(7, 14.4f));
        map.put("x-large", new b6a(7, 17.3f));
        map.put("xx-large", new b6a(7, 20.7f));
        map.put("smaller", new b6a(9, 83.33f));
        map.put("larger", new b6a(9, 120.0f));
    }
}
