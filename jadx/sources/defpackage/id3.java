package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class id3 {
    public final /* synthetic */ int a;
    public final ArrayList b;
    public final HashMap c;

    public id3() {
        this.a = 1;
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    public vg8 b(jfc jfcVar) {
        vg8 j13Var;
        String str;
        vg8 nfVar;
        Type type = jfcVar.b;
        Class cls = jfcVar.a;
        HashMap map = this.c;
        vg8 ikeVar = null;
        if (map.get(type) != null) {
            lb8.a();
            return null;
        }
        if (map.get(cls) != null) {
            lb8.a();
            return null;
        }
        if (EnumSet.class.isAssignableFrom(cls)) {
            j13Var = new uf5(type);
        } else {
            j13Var = cls == EnumMap.class ? new j13(type) : null;
        }
        if (j13Var != null) {
            return j13Var;
        }
        da6.h(this.b);
        if (Modifier.isAbstract(cls.getModifiers())) {
            nfVar = null;
        } else {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                qg6 qg6Var = cp9.a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e) {
                    str = "Failed making constructor '" + cp9.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                }
                nfVar = str != null ? new nf(str, 4) : new h9d(declaredConstructor, 15);
            } catch (NoSuchMethodException unused) {
                nfVar = null;
            }
        }
        if (nfVar != null) {
            return nfVar;
        }
        int i = 20;
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                ikeVar = new qff();
            } else {
                int i2 = 19;
                if (Set.class.isAssignableFrom(cls)) {
                    ikeVar = new mnf(i2);
                } else {
                    ikeVar = Queue.class.isAssignableFrom(cls) ? new tsf(i2) : new pt2(i);
                }
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                ikeVar = new gj4(i);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                ikeVar = new mm5();
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                ikeVar = new i08();
            } else if (type instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                byte b = 0;
                Type type2 = actualTypeArguments[0];
                Objects.requireNonNull(type2);
                Type typeB = tg5.b(type2);
                Class clsH = tg5.h(typeB);
                typeB.hashCode();
                if (String.class.isAssignableFrom(clsH)) {
                    ikeVar = new ike(i);
                } else {
                    ikeVar = new j48(i, b);
                }
            } else {
                ikeVar = new ike(i);
            }
        }
        if (ikeVar != null) {
            return ikeVar;
        }
        String strA = a(cls);
        return strA != null ? new fo1(strA, 3) : new h9d(cls, 14);
    }

    public synchronized List c(String str) {
        List arrayList;
        try {
            if (!this.b.contains(str)) {
                this.b.add(str);
            }
            arrayList = (List) this.c.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.c.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized ArrayList d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            List<ju9> list = (List) this.c.get((String) obj);
            if (list != null) {
                for (ju9 ju9Var : list) {
                    if ((ju9Var.a.isAssignableFrom(cls) && cls2.isAssignableFrom(ju9Var.b)) && !arrayList.contains(ju9Var.b)) {
                        arrayList.add(ju9Var.b);
                    }
                }
            }
        }
        return arrayList;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.c.toString();
            default:
                return super.toString();
        }
    }

    public id3(HashMap map, ArrayList arrayList) {
        this.a = 0;
        this.c = map;
        this.b = arrayList;
    }
}
