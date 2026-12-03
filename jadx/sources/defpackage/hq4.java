package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hq4 {
    public static final hq4 b = new hq4(new hdc((sw4) null, (e9b) null, (so1) null, (haa) null, (LinkedHashMap) null, 127));
    public final hdc a;

    public hq4(hdc hdcVar) {
        this.a = hdcVar;
    }

    public final hq4 a(hq4 hq4Var) {
        hdc hdcVar = hq4Var.a;
        sw4 sw4Var = hdcVar.a;
        hdc hdcVar2 = this.a;
        if (sw4Var == null) {
            sw4Var = hdcVar2.a;
        }
        e9b e9bVar = hdcVar.b;
        if (e9bVar == null) {
            e9bVar = hdcVar2.b;
        }
        so1 so1Var = hdcVar.c;
        if (so1Var == null) {
            so1Var = hdcVar2.c;
        }
        haa haaVar = hdcVar.d;
        if (haaVar == null) {
            haaVar = hdcVar2.d;
        }
        return new hq4(new hdc(sw4Var, e9bVar, so1Var, haaVar, jq7.j(hdcVar2.f, hdcVar.f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hq4) && ((hq4) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        hdc hdcVar = this.a;
        sw4 sw4Var = hdcVar.a;
        sb.append(sw4Var != null ? sw4Var.toString() : null);
        sb.append(",\nSlide - ");
        e9b e9bVar = hdcVar.b;
        sb.append(e9bVar != null ? e9bVar.toString() : null);
        sb.append(",\nShrink - ");
        so1 so1Var = hdcVar.c;
        sb.append(so1Var != null ? so1Var.toString() : null);
        sb.append(",\nScale - ");
        haa haaVar = hdcVar.d;
        sb.append(haaVar != null ? haaVar.toString() : null);
        return sb.toString();
    }
}
