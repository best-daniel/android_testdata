package defpackage;

import com.squareup.moshi.JsonDataException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h40 extends cn6 {
    public static final g40 d = new g40(0);
    public static final g40 e = new g40(3);
    public final /* synthetic */ int a = 2;
    public final cn6 b;
    public final Object c;

    public h40(m18 m18Var, Type type, Type type2) {
        Set set = lmc.a;
        this.b = m18Var.a(type, set, null);
        this.c = m18Var.a(type2, set, null);
    }

    @Override // defpackage.cn6
    public final Object fromJson(ro6 ro6Var) {
        int i = this.a;
        Object obj = this.c;
        cn6 cn6Var = this.b;
        switch (i) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ro6Var.a();
                while (ro6Var.l()) {
                    arrayList.add(cn6Var.fromJson(ro6Var));
                }
                ro6Var.f();
                Object objNewInstance = Array.newInstance((Class<?>) obj, arrayList.size());
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Array.set(objNewInstance, i2, arrayList.get(i2));
                }
                return objNewInstance;
            case 1:
                e57 e57Var = new e57();
                ro6Var.c();
                while (ro6Var.l()) {
                    ro6Var.D();
                    Object objFromJson = cn6Var.fromJson(ro6Var);
                    Object objFromJson2 = ((cn6) obj).fromJson(ro6Var);
                    Object objPut = e57Var.put(objFromJson, objFromJson2);
                    if (objPut != null) {
                        StringBuilder sb = new StringBuilder("Map key '");
                        sb.append(objFromJson);
                        String strI = ro6Var.i();
                        sb.append("' has multiple values at path ");
                        sb.append(strI);
                        sb.append(": ");
                        sb.append(objPut);
                        sb.append(" and ");
                        sb.append(objFromJson2);
                        throw new JsonDataException(sb.toString());
                    }
                }
                ro6Var.h();
                return e57Var;
            default:
                return cn6Var.fromJson(ro6Var);
        }
    }

    @Override // defpackage.cn6
    public boolean isLenient() {
        switch (this.a) {
            case 2:
                return this.b.isLenient();
            default:
                return super.isLenient();
        }
    }

    @Override // defpackage.cn6
    public final void toJson(pp6 pp6Var, Object obj) {
        int i = this.a;
        Object obj2 = this.c;
        cn6 cn6Var = this.b;
        switch (i) {
            case 0:
                pp6Var.a();
                int length = Array.getLength(obj);
                for (int i2 = 0; i2 < length; i2++) {
                    cn6Var.toJson(pp6Var, Array.get(obj, i2));
                }
                pp6Var.h();
                return;
            case 1:
                pp6Var.c();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    if (entry.getKey() == null) {
                        throw new JsonDataException("Map key is null at ".concat(pp6Var.l()));
                    }
                    int iT = pp6Var.t();
                    if (iT != 5 && iT != 3) {
                        oq3.j("Nesting problem.");
                        return;
                    } else {
                        pp6Var.X = true;
                        cn6Var.toJson(pp6Var, entry.getKey());
                        ((cn6) obj2).toJson(pp6Var, entry.getValue());
                    }
                }
                pp6Var.i();
                return;
            default:
                String str = pp6Var.e;
                if (str == null) {
                    str = "";
                }
                pp6Var.z((String) obj2);
                try {
                    cn6Var.toJson(pp6Var, obj);
                    return;
                } finally {
                    pp6Var.z(str);
                }
        }
    }

    public final String toString() {
        int i = this.a;
        Object obj = this.c;
        cn6 cn6Var = this.b;
        switch (i) {
            case 0:
                return cn6Var + ".array()";
            case 1:
                return "JsonAdapter(" + cn6Var + "=" + ((cn6) obj) + ")";
            default:
                StringBuilder sb = new StringBuilder();
                sb.append(cn6Var);
                sb.append(".indent(\"");
                return ch0.l(sb, (String) obj, "\")");
        }
    }

    public h40(cn6 cn6Var, String str) {
        this.b = cn6Var;
        this.c = str;
    }

    public h40(Class cls, cn6 cn6Var) {
        this.c = cls;
        this.b = cn6Var;
    }
}
