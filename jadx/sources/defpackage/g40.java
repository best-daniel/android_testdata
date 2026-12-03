package defpackage;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g40 implements bn6 {
    public final /* synthetic */ int a;

    public /* synthetic */ g40(int i) {
        this.a = i;
    }

    public static void b(Type type, Class cls) {
        Class<?> clsG = idf.g(type);
        if (cls.isAssignableFrom(clsG)) {
            StringBuilder sb = new StringBuilder("No JsonAdapter for ");
            sb.append(type);
            String simpleName = cls.getSimpleName();
            String simpleName2 = clsG.getSimpleName();
            sb.append(", you should probably use ");
            sb.append(simpleName);
            sb.append(" instead of ");
            sb.append(simpleName2);
            sb.append(" (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x025a  */
    /* JADX WARN: Code duplicated, block: B:190:0x038e  */
    /* JADX WARN: Code duplicated, block: B:192:0x039e  */
    /* JADX WARN: Code duplicated, block: B:194:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:206:0x03cf  */
    @Override // defpackage.bn6
    public final cn6 a(Type type, Set set, m18 m18Var) {
        cn6 cn6Var;
        vbf fs2Var;
        vbf hs2Var;
        Field[] declaredFields;
        int length;
        int i;
        int modifiers;
        zm6 zm6Var;
        Class clsG;
        Type[] actualTypeArguments;
        cn6 cn6VarNullSafe;
        Class<?> cls;
        Constructor<?> declaredConstructor;
        Object[] objArr;
        Type typeH = type;
        int i2 = this.a;
        Class cls2 = Integer.TYPE;
        int i3 = 0;
        int i4 = 1;
        cn6 cn6Var2 = null;
        switch (i2) {
            case 0:
                Type genericComponentType = typeH instanceof GenericArrayType ? ((GenericArrayType) typeH).getGenericComponentType() : typeH instanceof Class ? ((Class) typeH).getComponentType() : null;
                if (genericComponentType != null && set.isEmpty()) {
                    return new h40(idf.g(genericComponentType), m18Var.a(genericComponentType, lmc.a, null)).nullSafe();
                }
                return null;
            case 1:
                if ((typeH instanceof Class) || (typeH instanceof ParameterizedType)) {
                    Class clsG2 = idf.g(typeH);
                    if (!clsG2.isInterface() && !clsG2.isEnum() && set.isEmpty()) {
                        if (lmc.d(clsG2)) {
                            b(typeH, List.class);
                            b(typeH, Set.class);
                            b(typeH, Map.class);
                            b(typeH, Collection.class);
                            String str = "Platform " + clsG2;
                            if (typeH instanceof ParameterizedType) {
                                str = str + " in " + typeH;
                            }
                            oq3.n(str.concat(" requires explicit JsonAdapter to be registered"));
                            return null;
                        }
                        if (clsG2.isAnonymousClass()) {
                            oq3.n("Cannot serialize anonymous class ".concat(clsG2.getName()));
                            return null;
                        }
                        if (clsG2.isLocalClass()) {
                            oq3.n("Cannot serialize local class ".concat(clsG2.getName()));
                            return null;
                        }
                        if (clsG2.getEnclosingClass() != null && !Modifier.isStatic(clsG2.getModifiers())) {
                            oq3.n("Cannot serialize non-static nested class ".concat(clsG2.getName()));
                            return null;
                        }
                        if (Modifier.isAbstract(clsG2.getModifiers())) {
                            oq3.n("Cannot serialize abstract class ".concat(clsG2.getName()));
                            return null;
                        }
                        Class<? extends Annotation> cls3 = lmc.d;
                        if (cls3 != null && clsG2.isAnnotationPresent(cls3)) {
                            s16.v("Cannot serialize Kotlin type ", clsG2.getName(), ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
                            return null;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        Constructor declaredConstructor2 = clsG2.getDeclaredConstructor(null);
                                        declaredConstructor2.setAccessible(true);
                                        fs2Var = new fs2(declaredConstructor2, clsG2, i3);
                                    } catch (NoSuchMethodException unused) {
                                        Class<?> cls4 = Class.forName("sun.misc.Unsafe");
                                        Field declaredField = cls4.getDeclaredField("theUnsafe");
                                        declaredField.setAccessible(true);
                                        hs2Var = new gs2(cls4.getMethod("allocateInstance", Class.class), declaredField.get(null), clsG2);
                                        fs2Var = hs2Var;
                                        TreeMap treeMap = new TreeMap();
                                        while (typeH != Object.class) {
                                            Class clsG3 = idf.g(typeH);
                                            boolean zD = lmc.d(clsG3);
                                            declaredFields = clsG3.getDeclaredFields();
                                            length = declaredFields.length;
                                            i = i3;
                                            while (i < length) {
                                                Field field = declaredFields[i];
                                                modifiers = field.getModifiers();
                                                if (Modifier.isStatic(modifiers)) {
                                                    cn6Var = cn6Var2;
                                                } else {
                                                    cn6Var = cn6Var2;
                                                }
                                                i++;
                                                cn6Var2 = cn6Var;
                                            }
                                            Class clsG4 = idf.g(typeH);
                                            typeH = lmc.h(typeH, clsG4, clsG4.getGenericSuperclass(), new LinkedHashSet());
                                            i3 = 0;
                                        }
                                        return new js2(fs2Var, treeMap).nullSafe();
                                    }
                                } catch (Exception unused2) {
                                    cn6Var = null;
                                    oq3.n("cannot construct instances of ".concat(clsG2.getName()));
                                }
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused3) {
                                Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                                declaredMethod.setAccessible(true);
                                int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, cls2);
                                declaredMethod2.setAccessible(true);
                                hs2Var = new hs2(declaredMethod2, clsG2, iIntValue);
                                fs2Var = hs2Var;
                                TreeMap treeMap2 = new TreeMap();
                                while (typeH != Object.class) {
                                    Class clsG5 = idf.g(typeH);
                                    boolean zD2 = lmc.d(clsG5);
                                    declaredFields = clsG5.getDeclaredFields();
                                    length = declaredFields.length;
                                    i = i3;
                                    while (i < length) {
                                        Field field2 = declaredFields[i];
                                        modifiers = field2.getModifiers();
                                        if (Modifier.isStatic(modifiers)) {
                                            cn6Var = cn6Var2;
                                        } else {
                                            cn6Var = cn6Var2;
                                        }
                                        i++;
                                        cn6Var2 = cn6Var;
                                    }
                                    Class clsG6 = idf.g(typeH);
                                    typeH = lmc.h(typeH, clsG6, clsG6.getGenericSuperclass(), new LinkedHashSet());
                                    i3 = 0;
                                }
                                return new js2(fs2Var, treeMap2).nullSafe();
                            } catch (IllegalAccessException unused4) {
                                cn6Var = null;
                                lb8.q();
                            }
                            break;
                        } catch (IllegalAccessException unused5) {
                            cn6Var = null;
                            lb8.q();
                        } catch (NoSuchMethodException unused6) {
                            Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                            declaredMethod3.setAccessible(true);
                            fs2Var = new fs2(declaredMethod3, clsG2, i4);
                            break;
                        } catch (InvocationTargetException e) {
                            lmc.i(e);
                            throw null;
                        }
                        TreeMap treeMap3 = new TreeMap();
                        while (typeH != Object.class) {
                            Class clsG7 = idf.g(typeH);
                            boolean zD3 = lmc.d(clsG7);
                            declaredFields = clsG7.getDeclaredFields();
                            length = declaredFields.length;
                            i = i3;
                            while (i < length) {
                                Field field3 = declaredFields[i];
                                modifiers = field3.getModifiers();
                                if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers) || (!(Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || !zD3) || ((zm6Var = (zm6) field3.getAnnotation(zm6.class)) != null && zm6Var.ignore()))) {
                                    cn6Var = cn6Var2;
                                } else {
                                    Type typeH2 = lmc.h(typeH, clsG7, field3.getGenericType(), new LinkedHashSet());
                                    Set setE = lmc.e(field3.getAnnotations());
                                    cn6Var = cn6Var2;
                                    String name = field3.getName();
                                    cn6 cn6VarA = m18Var.a(typeH2, setE, name);
                                    field3.setAccessible(true);
                                    if (zm6Var != null) {
                                        String strName = zm6Var.name();
                                        if (!WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR.equals(strName)) {
                                            name = strName;
                                        }
                                    }
                                    is2 is2Var = (is2) treeMap3.put(name, new is2(name, field3, cn6VarA));
                                    if (is2Var != null) {
                                        oq3.k("Conflicting fields:\n    ", is2Var.b, "\n    ", field3);
                                    }
                                }
                                i++;
                                cn6Var2 = cn6Var;
                            }
                            Class clsG8 = idf.g(typeH);
                            typeH = lmc.h(typeH, clsG8, clsG8.getGenericSuperclass(), new LinkedHashSet());
                            i3 = 0;
                        }
                        return new js2(fs2Var, treeMap3).nullSafe();
                    }
                    cn6Var = null;
                } else {
                    cn6Var = null;
                }
                return cn6Var;
            case 2:
                Class clsG9 = idf.g(typeH);
                if (!set.isEmpty()) {
                    return null;
                }
                if (clsG9 == List.class || clsG9 == Collection.class) {
                    return new fv2(m18Var.a(idf.a(typeH), lmc.a, null), 0).nullSafe();
                }
                if (clsG9 == Set.class) {
                    return new fv2(m18Var.a(idf.a(typeH), lmc.a, null), 1).nullSafe();
                }
                return null;
            case 3:
                if (!set.isEmpty() || (clsG = idf.g(typeH)) != Map.class) {
                    return null;
                }
                if (typeH == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (!Map.class.isAssignableFrom(clsG)) {
                        g8a.b();
                        return null;
                    }
                    Type typeH3 = lmc.h(typeH, clsG, lmc.c(typeH, clsG, Map.class), new LinkedHashSet());
                    actualTypeArguments = typeH3 instanceof ParameterizedType ? ((ParameterizedType) typeH3).getActualTypeArguments() : new Type[]{Object.class, Object.class};
                }
                return new h40(m18Var, actualTypeArguments[0], actualTypeArguments[1]).nullSafe();
            case 4:
                return null;
            default:
                if (!set.isEmpty()) {
                    return null;
                }
                Class cls5 = Boolean.TYPE;
                lw9 lw9Var = zmf.b;
                if (typeH == cls5) {
                    return lw9Var;
                }
                Class cls6 = Byte.TYPE;
                lw9 lw9Var2 = zmf.c;
                if (typeH == cls6) {
                    return lw9Var2;
                }
                Class cls7 = Character.TYPE;
                lw9 lw9Var3 = zmf.d;
                if (typeH == cls7) {
                    return lw9Var3;
                }
                Class cls8 = Double.TYPE;
                lw9 lw9Var4 = zmf.e;
                if (typeH == cls8) {
                    return lw9Var4;
                }
                Class cls9 = Float.TYPE;
                lw9 lw9Var5 = zmf.f;
                if (typeH == cls9) {
                    return lw9Var5;
                }
                lw9 lw9Var6 = zmf.g;
                if (typeH == cls2) {
                    return lw9Var6;
                }
                Class cls10 = Long.TYPE;
                lw9 lw9Var7 = zmf.h;
                if (typeH == cls10) {
                    return lw9Var7;
                }
                Class cls11 = Short.TYPE;
                lw9 lw9Var8 = zmf.i;
                if (typeH == cls11) {
                    return lw9Var8;
                }
                if (typeH == Boolean.class) {
                    return lw9Var.nullSafe();
                }
                if (typeH == Byte.class) {
                    return lw9Var2.nullSafe();
                }
                if (typeH == Character.class) {
                    return lw9Var3.nullSafe();
                }
                if (typeH == Double.class) {
                    return lw9Var4.nullSafe();
                }
                if (typeH == Float.class) {
                    return lw9Var5.nullSafe();
                }
                if (typeH == Integer.class) {
                    return lw9Var6.nullSafe();
                }
                if (typeH == Long.class) {
                    return lw9Var7.nullSafe();
                }
                if (typeH == Short.class) {
                    return lw9Var8.nullSafe();
                }
                if (typeH == String.class) {
                    return zmf.j.nullSafe();
                }
                if (typeH == Object.class) {
                    return new ikb(m18Var).nullSafe();
                }
                Class clsG10 = idf.g(typeH);
                Set set2 = lmc.a;
                in6 in6Var = (in6) clsG10.getAnnotation(in6.class);
                if (in6Var != null && in6Var.generateAdapter()) {
                    try {
                        try {
                            cls = Class.forName(clsG10.getName().replace("$", "_") + "JsonAdapter", true, clsG10.getClassLoader());
                            try {
                                if (typeH instanceof ParameterizedType) {
                                    Type[] actualTypeArguments2 = ((ParameterizedType) typeH).getActualTypeArguments();
                                    try {
                                        declaredConstructor = cls.getDeclaredConstructor(m18.class, Type[].class);
                                        objArr = new Object[]{m18Var, actualTypeArguments2};
                                    } catch (NoSuchMethodException unused7) {
                                        declaredConstructor = cls.getDeclaredConstructor(Type[].class);
                                        objArr = new Object[]{actualTypeArguments2};
                                    }
                                } else {
                                    try {
                                        declaredConstructor = cls.getDeclaredConstructor(m18.class);
                                        objArr = new Object[]{m18Var};
                                    } catch (NoSuchMethodException unused8) {
                                        declaredConstructor = cls.getDeclaredConstructor(null);
                                        objArr = new Object[0];
                                    }
                                }
                                declaredConstructor.setAccessible(true);
                                cn6VarNullSafe = ((cn6) declaredConstructor.newInstance(objArr)).nullSafe();
                            } catch (NoSuchMethodException e2) {
                                e = e2;
                                if ((typeH instanceof ParameterizedType) || cls.getTypeParameters().length == 0) {
                                    s16.r("Failed to find the generated JsonAdapter constructor for ", typeH, e);
                                    return null;
                                }
                                StringBuilder sb = new StringBuilder("Failed to find the generated JsonAdapter constructor for '");
                                sb.append(typeH);
                                String canonicalName = cls.getCanonicalName();
                                sb.append("'. Suspiciously, the type was not parameterized but the target class '");
                                sb.append(canonicalName);
                                sb.append("' is generic. Consider using Types#newParameterizedType() to define these missing type variables.");
                                throw new RuntimeException(sb.toString(), e);
                            }
                        } catch (NoSuchMethodException e3) {
                            e = e3;
                            cls = null;
                        }
                    } catch (ClassNotFoundException e4) {
                        s16.r("Failed to find the generated JsonAdapter class for ", typeH, e4);
                        return null;
                    } catch (IllegalAccessException e5) {
                        s16.r("Failed to access the generated JsonAdapter for ", typeH, e5);
                        return null;
                    } catch (InstantiationException e6) {
                        s16.r("Failed to instantiate the generated JsonAdapter for ", typeH, e6);
                        return null;
                    } catch (InvocationTargetException e7) {
                        lmc.i(e7);
                        throw null;
                    }
                    break;
                } else {
                    cn6VarNullSafe = null;
                }
                if (cn6VarNullSafe != null) {
                    return cn6VarNullSafe;
                }
                if (clsG10.isEnum()) {
                    return new hkb(clsG10).nullSafe();
                }
                return null;
        }
    }
}
