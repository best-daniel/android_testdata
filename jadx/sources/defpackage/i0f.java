package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.concurrent.futures.b;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0f {
    public static final ike a = new ike(25);

    public static ao6 a(Function1 function1) {
        xm6 xm6Var = ym6.d;
        xm6Var.getClass();
        hn6 hn6Var = new hn6();
        kn6 kn6Var = xm6Var.a;
        hn6Var.a = kn6Var.a;
        hn6Var.b = kn6Var.e;
        hn6Var.c = kn6Var.b;
        hn6Var.d = kn6Var.c;
        String str = kn6Var.f;
        hn6Var.e = kn6Var.g;
        String str2 = kn6Var.h;
        es2 es2Var = kn6Var.j;
        boolean z = kn6Var.i;
        hn6Var.f = kn6Var.d;
        hn6Var.g = xm6Var.b;
        boolean z2 = kn6Var.k;
        function1.invoke(hn6Var);
        if (!str.equals("    ")) {
            oq3.n("Indent should not be specified when default printing mode is used");
            return null;
        }
        kn6 kn6Var2 = new kn6(hn6Var.a, hn6Var.c, hn6Var.d, hn6Var.f, hn6Var.b, str, hn6Var.e, str2, z, es2Var, z2);
        z71 z71Var = hn6Var.g;
        z71Var.getClass();
        ao6 ao6Var = new ao6(kn6Var2, z71Var);
        if (z71Var != tva.a) {
            boolean z3 = kn6Var2.j != es2.a;
            for (Map.Entry entry : ((Map) z71Var.c).entrySet()) {
                vp6 vp6Var = (vp6) entry.getKey();
                hf3 hf3Var = (hf3) entry.getValue();
                if (hf3Var instanceof ff3) {
                    vp6Var.getClass();
                } else {
                    if (!(hf3Var instanceof gf3)) {
                        x21.d();
                        return null;
                    }
                    vp6Var.getClass();
                }
            }
            for (Map.Entry entry2 : ((Map) z71Var.d).entrySet()) {
                vp6 vp6Var2 = (vp6) entry2.getKey();
                for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                    vp6 vp6Var3 = (vp6) entry3.getKey();
                    KSerializer kSerializer = (KSerializer) entry3.getValue();
                    vp6Var2.getClass();
                    vp6Var3.getClass();
                    kSerializer.getClass();
                    twe tweVarA = kSerializer.getDescriptor().a();
                    if ((tweVarA instanceof n59) || rg6.d(tweVarA, hva.d)) {
                        s16.o("Serializer for ", ((ms2) vp6Var3).g(), " can't be registered as a subclass for polymorphic serialization because its kind ", tweVarA, " is not concrete. To work with multiple hierarchies, register it as a base class.");
                        return null;
                    }
                    if (z3 && (rg6.d(tweVarA, cpb.e) || rg6.d(tweVarA, cpb.f) || (tweVarA instanceof q99) || (tweVarA instanceof iva))) {
                        s16.o("Serializer for ", ((ms2) vp6Var3).g(), " of kind ", tweVarA, " cannot be serialized polymorphically with class discriminator.");
                        return null;
                    }
                }
            }
            for (Map.Entry entry4 : ((Map) z71Var.e).entrySet()) {
                vp6 vp6Var4 = (vp6) entry4.getKey();
                Function1 function2 = (Function1) entry4.getValue();
                vp6Var4.getClass();
                function2.getClass();
                gfc.d(1, function2);
            }
            for (Map.Entry entry5 : ((Map) z71Var.g).entrySet()) {
                vp6 vp6Var5 = (vp6) entry5.getKey();
                Function1 function3 = (Function1) entry5.getValue();
                vp6Var5.getClass();
                function3.getClass();
                gfc.d(1, function3);
            }
        }
        return ao6Var;
    }

    public static q91 b(o91 o91Var) {
        b bVar = new b();
        bVar.c = new zt9();
        q91 q91Var = new q91(bVar);
        bVar.b = q91Var;
        bVar.a = o91Var.getClass();
        try {
            Object objL = o91Var.l(bVar);
            if (objL == null) {
                return q91Var;
            }
            bVar.a = objL;
            return q91Var;
        } catch (Exception e) {
            q91Var.c(e);
            return q91Var;
        }
    }

    public static final y68 c(bb5 bb5Var, Composer composer, Object obj) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = j.f(obj);
            qc5Var.o0(objS);
        }
        y68 y68Var = (y68) objS;
        boolean zI = qc5Var.i(bb5Var);
        Object objS2 = qc5Var.S();
        if (zI || objS2 == j48Var) {
            objS2 = new wbb(bb5Var, y68Var, null, 0);
            qc5Var.o0(objS2);
        }
        xze.f((bb5) objS2, qc5Var, iic.a);
        return y68Var;
    }

    public static final y68 d(Long l, Object obj, bb5 bb5Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = j.f(l);
            qc5Var.o0(objS);
        }
        y68 y68Var = (y68) objS;
        boolean zI = qc5Var.i(bb5Var);
        Object objS2 = qc5Var.S();
        if (zI || objS2 == j48Var) {
            objS2 = new wbb(bb5Var, y68Var, null, 1);
            qc5Var.o0(objS2);
        }
        xze.f((bb5) objS2, qc5Var, obj);
        return y68Var;
    }
}
