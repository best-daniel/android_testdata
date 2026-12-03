package com.google.protobuf;

import defpackage.aba;
import defpackage.fd5;
import defpackage.g8a;
import defpackage.h9d;
import defpackage.hjc;
import defpackage.lb8;
import defpackage.me9;
import defpackage.ms4;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.sb6;
import defpackage.x21;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, e> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected l unknownFields;

    public e() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = l.f;
    }

    public static void d(e eVar) throws InvalidProtocolBufferException {
        if (!i(eVar, true)) {
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        }
    }

    public static e g(Class cls) {
        e eVar = defaultInstanceMap.get(cls);
        if (eVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                eVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                ms4.k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (eVar != null) {
            return eVar;
        }
        try {
            e eVar2 = (e) ((e) hjc.a.allocateInstance(cls)).f(6);
            if (eVar2 != null) {
                defaultInstanceMap.put(cls, eVar2);
                return eVar2;
            }
            g8a.p();
            return null;
        } catch (InstantiationException e2) {
            x21.q(e2);
            return null;
        }
    }

    public static Object h(Method method, e eVar, Object... objArr) {
        try {
            return method.invoke(eVar, objArr);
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

    public static final boolean i(e eVar, boolean z) {
        byte bByteValue = ((Byte) eVar.f(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        me9 me9Var = me9.c;
        me9Var.getClass();
        boolean zC = me9Var.a(eVar.getClass()).c(eVar);
        if (z) {
            eVar.f(2);
        }
        return zC;
    }

    public static sb6 m(sb6 sb6Var) {
        int size = sb6Var.size();
        return sb6Var.d(size == 0 ? 10 : size * 2);
    }

    public static void o(Class cls, e eVar) {
        eVar.l();
        defaultInstanceMap.put(cls, eVar);
    }

    @Override // com.google.protobuf.a
    public final int a(aba abaVar) {
        int i;
        int i2;
        if (j()) {
            if (abaVar == null) {
                me9 me9Var = me9.c;
                me9Var.getClass();
                i2 = me9Var.a(getClass()).i(this);
            } else {
                i2 = abaVar.i(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            oq3.j(oe9.j(i2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (abaVar == null) {
            me9 me9Var2 = me9.c;
            me9Var2.getClass();
            i = me9Var2.a(getClass()).i(this);
        } else {
            i = abaVar.i(this);
        }
        p(i);
        return i;
    }

    @Override // com.google.protobuf.a
    public final void c(d dVar) {
        me9 me9Var = me9.c;
        me9Var.getClass();
        aba abaVarA = me9Var.a(getClass());
        h9d h9dVar = dVar.a;
        if (h9dVar == null) {
            h9dVar = new h9d(dVar);
        }
        abaVarA.g(this, h9dVar);
    }

    public final fd5 e() {
        return (fd5) f(5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        me9 me9Var = me9.c;
        me9Var.getClass();
        return me9Var.a(getClass()).j(this, (e) obj);
    }

    public abstract Object f(int i);

    public final int hashCode() {
        if (j()) {
            me9 me9Var = me9.c;
            me9Var.getClass();
            return me9Var.a(getClass()).h(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        me9 me9Var2 = me9.c;
        me9Var2.getClass();
        int iH = me9Var2.a(getClass()).h(this);
        this.memoizedHashCode = iH;
        return iH;
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void k() {
        me9 me9Var = me9.c;
        me9Var.getClass();
        me9Var.a(getClass()).b(this);
        l();
    }

    public final void l() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final e n() {
        return (e) f(4);
    }

    public final void p(int i) {
        if (i < 0) {
            oq3.j(oe9.j(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final fd5 q() {
        fd5 fd5Var = (fd5) f(5);
        if (fd5Var.a.equals(this)) {
            return fd5Var;
        }
        fd5Var.g();
        fd5.h(fd5Var.b, this);
        return fd5Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = f.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        f.c(this, sb, 0);
        return sb.toString();
    }
}
