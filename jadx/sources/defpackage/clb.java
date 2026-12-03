package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class clb extends i4 implements z68, u25, pb5 {
    public static final /* synthetic */ long f = b50.a.objectFieldOffset(clb.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int e;

    public clb(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.z68
    public final boolean a(Object obj, Object obj2) {
        ee eeVar = kaf.a;
        if (obj == null) {
            obj = eeVar;
        }
        if (obj2 == null) {
            obj2 = eeVar;
        }
        return k(obj, obj2);
    }

    @Override // defpackage.pb5
    public final u25 b(lh3 lh3Var, int i, d21 d21Var) {
        return (((i < 0 || i >= 2) && i != -2) || d21Var != d21.b) ? hmf.e(this, lh3Var, i, d21Var) : this;
    }

    @Override // defpackage.v68
    public final void c() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d8 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006c, B:30:0x0076, B:33:0x007d, B:34:0x0081, B:36:0x0084, B:46:0x00a5, B:49:0x00b5, B:50:0x00d1, B:56:0x00e1, B:53:0x00d8, B:55:0x00de, B:38:0x008a, B:42:0x0091, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00d1->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b4 -> B:28:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // defpackage.u25
    public final java.lang.Object collect(defpackage.x25 r14, defpackage.jf3 r15) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.clb.collect(x25, jf3):java.lang.Object");
    }

    @Override // defpackage.v68
    public final boolean d(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // defpackage.v68, defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        setValue(obj);
        return iic.a;
    }

    @Override // defpackage.z68, defpackage.zkb
    public final Object getValue() {
        Object objectVolatile = b50.a.getObjectVolatile(this, f);
        if (objectVolatile == kaf.a) {
            return null;
        }
        return objectVolatile;
    }

    @Override // defpackage.i4
    public final j4 h() {
        return new dlb();
    }

    @Override // defpackage.i4
    public final j4[] i() {
        return new dlb[2];
    }

    public final boolean k(Object obj, Object obj2) {
        int i;
        j4[] j4VarArr;
        ee eeVar;
        synchronized (this) {
            Unsafe unsafe = b50.a;
            long j = f;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !rg6.d(objectVolatile, obj)) {
                return false;
            }
            if (rg6.d(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.e;
            if ((i2 & 1) != 0) {
                this.e = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.e = i3;
            j4[] j4VarArr2 = this.a;
            while (true) {
                dlb[] dlbVarArr = (dlb[]) j4VarArr2;
                if (dlbVarArr != null) {
                    for (dlb dlbVar : dlbVarArr) {
                        if (dlbVar != null) {
                            AtomicReference atomicReference = dlbVar.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 == null || obj3 == (eeVar = anf.b)) {
                                    break;
                                }
                                ee eeVar2 = anf.a;
                                if (obj3 != eeVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, eeVar2)) {
                                            ((ji1) obj3).resumeWith(iic.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, eeVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.e;
                    if (i == i3) {
                        this.e = i3 + 1;
                        return true;
                    }
                    j4VarArr = this.a;
                }
                j4VarArr2 = j4VarArr;
                i3 = i;
            }
        }
    }

    @Override // defpackage.z68
    public final void setValue(Object obj) {
        if (obj == null) {
            obj = kaf.a;
        }
        k(null, obj);
    }
}
