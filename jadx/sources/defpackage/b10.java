package defpackage;

import com.pickle.client.platform.location.b;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b10 implements l8 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ b10(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.l8
    public final Object a(r7 r7Var, jf3 jf3Var) {
        Object value;
        switch (this.a) {
            case 0:
                b bVar = ((w10) this.b).C;
                bVar.p();
                bVar.t = false;
                return iic.a;
            case 1:
                ny7 ny7Var = ((w10) this.b).B;
                if (!rg6.d((mh7) ny7Var.c, null)) {
                    ny7Var.c = null;
                    xg7 xg7Var = (xg7) ny7Var.d;
                    if (xg7Var != null) {
                        ((clb) ny7Var.a).k(null, xg7Var);
                    }
                }
                return iic.a;
            case 2:
                ((w10) this.b).R0.p = null;
                return iic.a;
            case 3:
                clb clbVar = ((w10) this.b).r0.c;
                do {
                    value = clbVar.getValue();
                } while (!clbVar.a(value, kha.a((kha) value, null, null, null, null, false, null, null, false, 0.0d, 0.0d, null, false, null, null, false, null, 49151)));
                return iic.a;
            case 4:
                ((w10) this.b).F0.d();
                return iic.a;
            case 5:
                y0c y0cVar = ((w10) this.b).Z;
                f40<u0c> f40Var = y0cVar.p;
                ArrayList arrayList = new ArrayList(kv2.d(f40Var, 10));
                for (u0c u0cVar : f40Var) {
                    File file = u0cVar.c;
                    if (file != null) {
                        file.delete();
                    }
                    arrayList.add(new u0c(u0cVar.a, u0cVar.b, null));
                }
                f40Var.clear();
                f40Var.addAll(arrayList);
                File[] fileArrListFiles = y0cVar.j.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
                return iic.a;
            default:
                if (r7Var.a()) {
                    t8 t8Var = (t8) this.b;
                    synchronized (t8Var.b) {
                        t8Var.c = new LinkedHashMap();
                    }
                    wye.e(t8Var.d.b, null, null, new q8(t8Var, null, 0), 3);
                }
                return iic.a;
        }
    }
}
