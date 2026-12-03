package com.google.crypto.tink.shaded.protobuf;

import defpackage.c51;
import defpackage.cu2;
import defpackage.ed5;
import defpackage.g8a;
import defpackage.gjc;
import defpackage.jv4;
import defpackage.ke9;
import defpackage.lb8;
import defpackage.ms4;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.s16;
import defpackage.x21;
import defpackage.yn7;
import defpackage.z41;
import defpackage.zaa;
import java.io.IOException;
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

    public static void h(f fVar) throws InvalidProtocolBufferException {
        if (!n(fVar, true)) {
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        }
    }

    public static f k(Class cls) {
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
            f fVarB = ((f) gjc.a.allocateInstance(cls)).b();
            if (fVarB != null) {
                defaultInstanceMap.put(cls, fVarB);
                return fVarB;
            }
            g8a.p();
            return null;
        } catch (InstantiationException e2) {
            x21.q(e2);
            return null;
        }
    }

    public static Object m(Method method, f fVar, Object... objArr) {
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

    public static final boolean n(f fVar, boolean z) {
        byte bByteValue = ((Byte) fVar.j(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        ke9 ke9Var = ke9.c;
        ke9Var.getClass();
        boolean zC = ke9Var.a(fVar.getClass()).c(fVar);
        if (z) {
            fVar.j(2);
        }
        return zC;
    }

    public static f s(f fVar, c51 c51Var, jv4 jv4Var) throws InvalidProtocolBufferException {
        z41 z41Var = (z41) c51Var;
        byte[] bArr = z41Var.d;
        int iJ = z41Var.j();
        int size = z41Var.size();
        b bVar = new b(bArr, iJ, size, true);
        try {
            bVar.t(size);
            f fVarT = t(fVar, bVar, jv4Var);
            bVar.b(0);
            h(fVarT);
            return fVarT;
        } catch (InvalidProtocolBufferException e) {
            s16.t(e);
            return null;
        }
    }

    public static f t(f fVar, cu2 cu2Var, jv4 jv4Var) throws InvalidProtocolBufferException {
        f fVarR = fVar.r();
        try {
            ke9 ke9Var = ke9.c;
            ke9Var.getClass();
            zaa zaaVarA = ke9Var.a(fVarR.getClass());
            d dVar = (d) cu2Var.c;
            if (dVar == null) {
                dVar = new d(cu2Var);
            }
            zaaVarA.e(fVarR, dVar, jv4Var);
            zaaVarA.b(fVarR);
            return fVarR;
        } catch (InvalidProtocolBufferException e) {
            if (e.a) {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    public static void u(Class cls, f fVar) {
        fVar.p();
        defaultInstanceMap.put(cls, fVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    public final int a(zaa zaaVar) {
        int iH;
        int iH2;
        if (o()) {
            if (zaaVar == null) {
                ke9 ke9Var = ke9.c;
                ke9Var.getClass();
                iH2 = ke9Var.a(getClass()).h(this);
            } else {
                iH2 = zaaVar.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            oq3.j(oe9.j(iH2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (zaaVar == null) {
            ke9 ke9Var2 = ke9.c;
            ke9Var2.getClass();
            iH = ke9Var2.a(getClass()).h(this);
        } else {
            iH = zaaVar.h(this);
        }
        v(iH);
        return iH;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ke9 ke9Var = ke9.c;
        ke9Var.getClass();
        return ke9Var.a(getClass()).f(this, (f) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    public final void g(e eVar) {
        ke9 ke9Var = ke9.c;
        ke9Var.getClass();
        zaa zaaVarA = ke9Var.a(getClass());
        yn7 yn7Var = eVar.a;
        if (yn7Var == null) {
            yn7Var = new yn7(eVar);
        }
        zaaVarA.j(this, yn7Var);
    }

    public final int hashCode() {
        if (o()) {
            ke9 ke9Var = ke9.c;
            ke9Var.getClass();
            return ke9Var.a(getClass()).g(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        ke9 ke9Var2 = ke9.c;
        ke9Var2.getClass();
        int iG = ke9Var2.a(getClass()).g(this);
        this.memoizedHashCode = iG;
        return iG;
    }

    public final ed5 i() {
        return (ed5) j(5);
    }

    public abstract Object j(int i);

    @Override // defpackage.ox7
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final f b() {
        return (f) j(6);
    }

    public final boolean o() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void p() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final ed5 d() {
        return (ed5) j(5);
    }

    public final f r() {
        return (f) j(4);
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

    public final void v(int i) {
        if (i < 0) {
            oq3.j(oe9.j(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final ed5 w() {
        ed5 ed5Var = (ed5) j(5);
        if (!ed5Var.a.equals(this)) {
            ed5Var.h();
            f fVar = ed5Var.b;
            ke9 ke9Var = ke9.c;
            ke9Var.getClass();
            ke9Var.a(fVar.getClass()).a(fVar, this);
        }
        return ed5Var;
    }
}
