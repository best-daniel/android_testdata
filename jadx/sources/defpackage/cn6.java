package defpackage;

import com.squareup.moshi.JsonDataException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cn6 {
    public final cn6 failOnUnknown() {
        return new an6(this, 2);
    }

    public final Object fromJson(String str) {
        z11 z11Var = new z11();
        z11Var.G0(str);
        zo6 zo6Var = new zo6(z11Var);
        Object objFromJson = fromJson(zo6Var);
        if (isLenient() || zo6Var.C() == qo6.Z) {
            return objFromJson;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    public abstract Object fromJson(ro6 ro6Var);

    public final Object fromJsonValue(Object obj) {
        mp6 mp6Var = new mp6();
        int[] iArr = mp6Var.b;
        int i = mp6Var.a;
        iArr[i] = 7;
        Object[] objArr = new Object[32];
        mp6Var.g = objArr;
        mp6Var.a = i + 1;
        objArr[i] = obj;
        try {
            return fromJson(mp6Var);
        } catch (IOException e) {
            oq3.h(e);
            return null;
        }
    }

    public cn6 indent(String str) {
        if (str != null) {
            return new h40(this, str);
        }
        s16.u("indent == null");
        return null;
    }

    public boolean isLenient() {
        return false;
    }

    public final cn6 lenient() {
        return new an6(this, 1);
    }

    public final cn6 nonNull() {
        return this instanceof if8 ? this : new if8(this);
    }

    public final cn6 nullSafe() {
        return this instanceof lg8 ? this : new lg8(this);
    }

    public final cn6 serializeNulls() {
        return new an6(this, 0);
    }

    public final String toJson(Object obj) {
        z11 z11Var = new z11();
        try {
            toJson(z11Var, obj);
            return z11Var.c0();
        } catch (IOException e) {
            oq3.h(e);
            return null;
        }
    }

    public abstract void toJson(pp6 pp6Var, Object obj);

    public final Object toJsonValue(Object obj) {
        op6 op6Var = new op6();
        op6Var.Z = new Object[32];
        op6Var.u(6);
        try {
            toJson(op6Var, obj);
            int i = op6Var.a;
            if (i > 1 || (i == 1 && op6Var.b[i - 1] != 7)) {
                throw new IllegalStateException("Incomplete document");
            }
            return op6Var.Z[0];
        } catch (IOException e) {
            oq3.h(e);
            return null;
        }
    }

    public final void toJson(p21 p21Var, Object obj) {
        toJson(new ap6(p21Var), obj);
    }

    public final Object fromJson(q21 q21Var) {
        return fromJson(new zo6(q21Var));
    }
}
