package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dpc {
    public final q40 a;
    public final q40 b;
    public final q40 c;

    public dpc(q40 q40Var, q40 q40Var2, q40 q40Var3) {
        this.a = q40Var;
        this.b = q40Var2;
        this.c = q40Var3;
    }

    public abstract epc a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        q40 q40Var = this.c;
        Class cls2 = (Class) q40Var.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        q40Var.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        q40 q40Var = this.a;
        Method method = (Method) q40Var.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, dpc.class.getClassLoader()).getDeclaredMethod("read", dpc.class);
        q40Var.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        q40 q40Var = this.b;
        Method method = (Method) q40Var.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, dpc.class);
        q40Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((epc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((epc) this).e.readParcelable(epc.class.getClassLoader());
    }

    public final fpc h() {
        String string = ((epc) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (fpc) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            lb8.p("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            lb8.p("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            lb8.p("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            lb8.p("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((epc) this).e.writeInt(i);
    }

    public final void k(fpc fpcVar) {
        if (fpcVar == null) {
            ((epc) this).e.writeString(null);
            return;
        }
        try {
            ((epc) this).e.writeString(b(fpcVar.getClass()).getName());
            epc epcVarA = a();
            try {
                d(fpcVar.getClass()).invoke(null, fpcVar, epcVarA);
                Parcel parcel = epcVarA.e;
                int i = epcVarA.i;
                if (i >= 0) {
                    int i2 = epcVarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                lb8.p("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                lb8.p("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                lb8.p("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                lb8.p("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            lb8.p(fpcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
