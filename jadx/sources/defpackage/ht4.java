package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ht4 {
    public static final ht4 b = new ht4(new hdc((sw4) null, (e9b) null, (so1) null, (haa) null, (LinkedHashMap) null, 127));
    public static final ht4 c = new ht4(new hdc((sw4) null, (e9b) null, (so1) null, (haa) null, (LinkedHashMap) null, 95));
    public final hdc a;

    public ht4(hdc hdcVar) {
        this.a = hdcVar;
    }

    public final ht4 a(ht4 ht4Var) {
        hdc hdcVar = ht4Var.a;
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
        return new ht4(new hdc(sw4Var, e9bVar, so1Var, haaVar, hdcVar.e || hdcVar2.e, jq7.j(hdcVar2.f, hdcVar.f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ht4) && ((ht4) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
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
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(hdcVar.e);
        return sb.toString();
    }
}
