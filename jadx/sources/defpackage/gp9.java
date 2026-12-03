package defpackage;

import com.google.gson.JsonParseException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gp9 extends ep9 {
    public static final HashMap e;
    public final Constructor b;
    public final Object[] c;
    public final HashMap d;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        e = map;
    }

    public gp9(Class cls, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.d = new HashMap();
        qg6 qg6Var = cp9.a;
        Constructor constructorE = qg6Var.e(cls);
        this.b = constructorE;
        cp9.d(constructorE);
        String[] strArrF = qg6Var.f(cls);
        for (int i = 0; i < strArrF.length; i++) {
            this.d.put(strArrF[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.b.getParameterTypes();
        this.c = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.c[i2] = e.get(parameterTypes[i2]);
        }
    }

    @Override // defpackage.ep9
    public final Object b() {
        return (Object[]) this.c.clone();
    }

    @Override // defpackage.ep9
    public final Object c(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e2) {
            qg6 qg6Var = cp9.a;
            lb8.p("Unexpected IllegalAccessException occurred (Gson 2.10). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
            return null;
        } catch (IllegalArgumentException | InstantiationException e3) {
            throw new RuntimeException("Failed to invoke constructor '" + cp9.b(constructor) + "' with args " + Arrays.toString(objArr), e3);
        } catch (InvocationTargetException e4) {
            lb8.p("Failed to invoke constructor '" + cp9.b(constructor) + "' with args " + Arrays.toString(objArr), e4.getCause());
            return null;
        }
    }

    @Override // defpackage.ep9
    public final void d(Object obj, so6 so6Var, dp9 dp9Var) {
        Object[] objArr = (Object[]) obj;
        String str = dp9Var.b;
        Integer num = (Integer) this.d.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + cp9.b(this.b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int iIntValue = num.intValue();
        Object objA = dp9Var.e.a(so6Var);
        if (objA != null || !dp9Var.f) {
            objArr[iIntValue] = objA;
        } else {
            StringBuilder sbR = hh3.r("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            sbR.append(so6Var.s(false));
            throw new JsonParseException(sbR.toString());
        }
    }
}
