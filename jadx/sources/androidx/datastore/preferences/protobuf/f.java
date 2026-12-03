package androidx.datastore.preferences.protobuf;

import defpackage.bba;
import defpackage.g8a;
import defpackage.ijc;
import defpackage.lb8;
import defpackage.ms4;
import defpackage.ne9;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.vz9;
import defpackage.x21;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, f> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected l unknownFields;

    public f() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = l.f;
    }

    public static f d(Class cls) {
        f fVar = defaultInstanceMap.get(cls);
        if (fVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                fVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                ms4.k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (fVar != null) {
            return fVar;
        }
        try {
            f fVar2 = (f) ((f) ijc.a.allocateInstance(cls)).c(6);
            if (fVar2 != null) {
                defaultInstanceMap.put(cls, fVar2);
                return fVar2;
            }
            g8a.p();
            return null;
        } catch (InstantiationException e2) {
            x21.q(e2);
            return null;
        }
    }

    public static Object e(Method method, f fVar, Object... objArr) {
        try {
            return method.invoke(fVar, objArr);
        } catch (IllegalAccessException e) {
            lb8.p("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            lb8.p("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(f fVar, boolean z) {
        byte bByteValue = ((Byte) fVar.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        ne9 ne9Var = ne9.c;
        ne9Var.getClass();
        boolean zC = ne9Var.a(fVar.getClass()).c(fVar);
        if (z) {
            fVar.c(2);
        }
        return zC;
    }

    public static void j(Class cls, f fVar) {
        fVar.h();
        defaultInstanceMap.put(cls, fVar);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public final int a(bba bbaVar) {
        int iF;
        int iF2;
        if (g()) {
            if (bbaVar == null) {
                ne9 ne9Var = ne9.c;
                ne9Var.getClass();
                iF2 = ne9Var.a(getClass()).f(this);
            } else {
                iF2 = bbaVar.f(this);
            }
            if (iF2 >= 0) {
                return iF2;
            }
            oq3.j(oe9.j(iF2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (bbaVar == null) {
            ne9 ne9Var2 = ne9.c;
            ne9Var2.getClass();
            iF = ne9Var2.a(getClass()).f(this);
        } else {
            iF = bbaVar.f(this);
        }
        k(iF);
        return iF;
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public final void b(e eVar) {
        ne9 ne9Var = ne9.c;
        ne9Var.getClass();
        bba bbaVarA = ne9Var.a(getClass());
        vz9 vz9Var = eVar.a;
        if (vz9Var == null) {
            vz9Var = new vz9(eVar);
        }
        bbaVarA.g(this, vz9Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ne9 ne9Var = ne9.c;
        ne9Var.getClass();
        return ne9Var.a(getClass()).i(this, (f) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            ne9 ne9Var = ne9.c;
            ne9Var.getClass();
            return ne9Var.a(getClass()).h(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        ne9 ne9Var2 = ne9.c;
        ne9Var2.getClass();
        int iH = ne9Var2.a(getClass()).h(this);
        this.memoizedHashCode = iH;
        return iH;
    }

    public final f i() {
        return (f) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            oq3.j(oe9.j(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = g.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        g.c(this, sb, 0);
        return sb.toString();
    }
}
