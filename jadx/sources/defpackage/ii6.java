package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ii6 {
    public final List a;
    public final Map b;

    public ii6(List list, HashMap map) {
        this.a = list;
        this.b = Collections.unmodifiableMap(map);
    }
}
