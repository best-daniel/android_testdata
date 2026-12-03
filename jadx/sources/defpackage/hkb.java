package defpackage;

import com.squareup.moshi.JsonDataException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hkb extends cn6 {
    public final Class a;
    public final String[] b;
    public final Enum[] c;
    public final po6 d;

    public hkb(Class cls) {
        this.a = cls;
        try {
            Enum[] enumArr = (Enum[]) cls.getEnumConstants();
            this.c = enumArr;
            this.b = new String[enumArr.length];
            int i = 0;
            while (true) {
                Enum[] enumArr2 = this.c;
                if (i >= enumArr2.length) {
                    this.d = po6.a(this.b);
                    return;
                }
                String strName = enumArr2[i].name();
                String[] strArr = this.b;
                Field field = cls.getField(strName);
                Set set = lmc.a;
                zm6 zm6Var = (zm6) field.getAnnotation(zm6.class);
                if (zm6Var != null) {
                    String strName2 = zm6Var.name();
                    if (!WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR.equals(strName2)) {
                        strName = strName2;
                    }
                }
                strArr[i] = strName;
                i++;
            }
        } catch (NoSuchFieldException e) {
            throw new AssertionError("Missing field in ".concat(cls.getName()), e);
        }
    }

    @Override // defpackage.cn6
    public final Object fromJson(ro6 ro6Var) {
        int iN = ro6Var.N(this.d);
        if (iN != -1) {
            return this.c[iN];
        }
        String strI = ro6Var.i();
        String strB = ro6Var.B();
        throw new JsonDataException("Expected one of " + Arrays.asList(this.b) + " but was " + strB + " at path " + strI);
    }

    @Override // defpackage.cn6
    public final void toJson(pp6 pp6Var, Object obj) {
        pp6Var.J(this.b[((Enum) obj).ordinal()]);
    }

    public final String toString() {
        return "JsonAdapter(" + this.a.getName() + ")";
    }
}
