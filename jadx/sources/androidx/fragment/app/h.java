package androidx.fragment.app;

import defpackage.oe9;
import defpackage.t6b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final t6b a = new t6b(0);

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        t6b t6bVar = a;
        t6b t6bVar2 = (t6b) t6bVar.get(classLoader);
        if (t6bVar2 == null) {
            t6bVar2 = new t6b(0);
            t6bVar.put(classLoader, t6bVar2);
        }
        Class cls = (Class) t6bVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        t6bVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.InstantiationException(oe9.m("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.InstantiationException(oe9.m("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public abstract Fragment a(ClassLoader classLoader, String str);
}
