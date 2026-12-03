package defpackage;

import java.util.Map;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b14 {
    public final b a;
    public final b b;
    public final b c;
    public final b d;
    public final Map e;
    public final Map f;
    public final b g;
    public final Map h;
    public final Map i;
    public final dpa j;
    public final b k;
    public final b l;
    public final String m;

    public b14(b bVar, b bVar2, b bVar3, b bVar4, Map map, Map map2, b bVar5, Map map3, Map map4, dpa dpaVar, b bVar6, b bVar7, String str) {
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
        this.e = map;
        this.f = map2;
        this.g = bVar5;
        this.h = map3;
        this.i = map4;
        this.j = dpaVar;
        this.k = bVar6;
        this.l = bVar7;
        this.m = str;
    }

    public static b14 a(b14 b14Var, b bVar, b bVar2, dpa dpaVar, int i) {
        b bVar3 = b14Var.a;
        b bVar4 = b14Var.b;
        b bVar5 = b14Var.c;
        b bVar6 = (i & 8) != 0 ? b14Var.d : bVar;
        Map map = b14Var.e;
        Map map2 = b14Var.f;
        b bVar7 = (i & 64) != 0 ? b14Var.g : bVar2;
        Map map3 = b14Var.h;
        Map map4 = b14Var.i;
        dpa dpaVar2 = (i & 512) != 0 ? b14Var.j : dpaVar;
        b bVar8 = b14Var.k;
        b bVar9 = b14Var.l;
        String str = b14Var.m;
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        bVar6.getClass();
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        return new b14(bVar3, bVar4, bVar5, bVar6, map, map2, bVar7, map3, map4, dpaVar2, bVar8, bVar9, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b14)) {
            return false;
        }
        b14 b14Var = (b14) obj;
        return rg6.d(this.a, b14Var.a) && rg6.d(this.b, b14Var.b) && rg6.d(this.c, b14Var.c) && rg6.d(this.d, b14Var.d) && rg6.d(this.e, b14Var.e) && rg6.d(this.f, b14Var.f) && rg6.d(this.g, b14Var.g) && rg6.d(this.h, b14Var.h) && rg6.d(this.i, b14Var.i) && rg6.d(this.j, b14Var.j) && rg6.d(this.k, b14Var.k) && rg6.d(this.l, b14Var.l) && rg6.d(this.m, b14Var.m);
    }

    public final int hashCode() {
        int iJ = ksb.j(this.f, ksb.j(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31), 31);
        b bVar = this.g;
        int iJ2 = ksb.j(this.i, ksb.j(this.h, (iJ + (bVar == null ? 0 : bVar.hashCode())) * 31, 31), 31);
        dpa dpaVar = this.j;
        int iHashCode = (iJ2 + (dpaVar == null ? 0 : dpaVar.hashCode())) * 31;
        b bVar2 = this.k;
        int iHashCode2 = (iHashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        b bVar3 = this.l;
        int iHashCode3 = (iHashCode2 + (bVar3 == null ? 0 : bVar3.hashCode())) * 31;
        String str = this.m;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DefinitionSections(tokens=");
        sb.append(this.a);
        sb.append(", styles=");
        sb.append(this.b);
        sb.append(", motion=");
        sb.append(this.c);
        sb.append(", navigation=");
        sb.append(this.d);
        sb.append(", images=");
        sb.append(this.e);
        sb.append(", videos=");
        sb.append(this.f);
        sb.append(", stageObjects=");
        sb.append(this.g);
        sb.append(", stageObjectAssets=");
        sb.append(this.h);
        sb.append(", samples=");
        sb.append(this.i);
        sb.append(", secureProgram=");
        sb.append(this.j);
        sb.append(", blockedWords=");
        sb.append(this.k);
        sb.append(", keyTransferCover=");
        sb.append(this.l);
        sb.append(", assetsBaseUrl=");
        return ch0.l(sb, this.m, ")");
    }
}
