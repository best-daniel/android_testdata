package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b58 extends c3 {
    public transient a58 f;

    @Override // defpackage.c3, defpackage.r3
    public final Map b() {
        Map map = this.d;
        if (map instanceof NavigableMap) {
            return new i3(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new l3(this, (SortedMap) map) : new g3(this, map, 0);
    }

    @Override // defpackage.c3, defpackage.r3
    public final Set c() {
        Map map = this.d;
        if (map instanceof NavigableMap) {
            return new j3(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new m3(this, (SortedMap) map) : new h3(this, map);
    }

    @Override // defpackage.c3
    public final Collection e() {
        return (List) this.f.get();
    }
}
