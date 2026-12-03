package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fa8 extends ca8 {
    public final vb8 h;
    public final Object i;
    public final ArrayList j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa8(vb8 vb8Var, Object obj, Map map) {
        super(vb8Var.b(zlf.b(ga8.class)), null, map);
        vb8Var.getClass();
        obj.getClass();
        map.getClass();
        this.j = new ArrayList();
        this.h = vb8Var;
        this.i = obj;
    }

    public final ea8 c() {
        ea8 ea8Var = (ea8) super.a();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int iHashCode = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ba8 ba8Var = (ba8) obj;
            if (ba8Var != null) {
                qhb qhbVar = ea8Var.Z;
                int i2 = ba8Var.f;
                String str = ba8Var.g;
                if (i2 == 0 && str == null) {
                    oq3.n("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                    return null;
                }
                String str2 = ea8Var.g;
                if (str2 != null && rg6.d(str, str2)) {
                    lb8.u("Destination ", ba8Var, " cannot have the same route as graph ", ea8Var);
                    return null;
                }
                if (i2 == ea8Var.f) {
                    lb8.u("Destination ", ba8Var, " cannot have the same id as graph ", ea8Var);
                    return null;
                }
                ba8 ba8Var2 = (ba8) ymf.e(qhbVar, i2);
                if (ba8Var2 == ba8Var) {
                    continue;
                } else {
                    if (ba8Var.b != null) {
                        oq3.j("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                        return null;
                    }
                    if (ba8Var2 != null) {
                        ba8Var2.b = null;
                    }
                    ba8Var.b = ea8Var;
                    qhbVar.e(ba8Var.f, ba8Var);
                }
            }
        }
        Object obj2 = this.i;
        if (obj2 == null) {
            if (this.c != null) {
                oq3.j("You must set a start destination route");
                return null;
            }
            oq3.j("You must set a start destination id");
            return null;
        }
        KSerializer kSerializerJ = bxe.j(yo9.a(obj2.getClass()));
        ps psVar = new ps(obj2, 1);
        int iD = zid.d(kSerializerJ);
        ba8 ba8VarI = ea8Var.i(iD, ea8Var, false, null);
        if (ba8VarI == null) {
            x21.m("Cannot find startDestination ", kSerializerJ.getDescriptor().b(), " from NavGraph. Ensure the starting NavDestination was added with route from KClass.");
            return null;
        }
        String str3 = (String) psVar.invoke(ba8VarI);
        if (str3 == null) {
            ea8Var.y1 = iHashCode;
            ea8Var.A1 = str3;
        } else if (str3.equals(ea8Var.g)) {
            lb8.u("Start destination ", str3, " cannot use the same route as the graph ", ea8Var);
        } else if (sob.K(str3)) {
            oq3.n("Cannot have an empty start destination route");
        } else {
            iHashCode = "android-app://androidx.navigation/".concat(str3).hashCode();
            ea8Var.y1 = iHashCode;
            ea8Var.A1 = str3;
        }
        ea8Var.y1 = iD;
        return ea8Var;
    }

    public final void d(z33 z33Var) {
        this.j.add(z33Var.a());
    }
}
