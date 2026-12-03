package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bl3 {
    public final p5a a;
    public final xub b = new xub(new wi2(this, 12));

    public bl3(p5a p5aVar) {
        this.a = p5aVar;
    }

    public final boolean a(String str) {
        Long lE = e(str);
        return (lE != null ? lE.longValue() : 0L) != 0;
    }

    public final Double b(String str) {
        int iC = c(str);
        p5a p5aVar = this.a;
        if (p5aVar.isNull(iC)) {
            return null;
        }
        return Double.valueOf(p5aVar.getDouble(iC));
    }

    public final int c(String str) {
        Integer num = (Integer) ((Map) this.b.getValue()).get(str);
        if (num != null) {
            return num.intValue();
        }
        oq3.n("unknown column ".concat(str));
        return 0;
    }

    public final Integer d(String str) {
        Long lE = e(str);
        if (lE != null) {
            return Integer.valueOf((int) lE.longValue());
        }
        return null;
    }

    public final Long e(String str) {
        int iC = c(str);
        p5a p5aVar = this.a;
        if (p5aVar.isNull(iC)) {
            return null;
        }
        return Long.valueOf(p5aVar.getLong(iC));
    }

    public final String f(String str) {
        int iC = c(str);
        p5a p5aVar = this.a;
        if (p5aVar.isNull(iC)) {
            return null;
        }
        return p5aVar.S(iC);
    }

    public final ArrayList g() {
        ArrayList arrayList = new ArrayList();
        while (true) {
            p5a p5aVar = this.a;
            if (!p5aVar.p0()) {
                return arrayList;
            }
            if (!p5aVar.isNull(0)) {
                arrayList.add(p5aVar.S(0));
            }
        }
    }
}
