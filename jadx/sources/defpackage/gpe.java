package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gpe extends xge {
    private static final Map zzb = new ConcurrentHashMap();
    protected lxe zzc;
    private int zzd;

    public gpe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = lxe.f;
    }

    public static gpe d(Class cls) {
        Map map = zzb;
        gpe gpeVar = (gpe) map.get(cls);
        if (gpeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                gpeVar = (gpe) map.get(cls);
            } catch (ClassNotFoundException e) {
                ms4.k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (gpeVar != null) {
            return gpeVar;
        }
        try {
            gpe gpeVar2 = (gpe) ((gpe) cye.a.allocateInstance(cls)).l(6, null);
            if (gpeVar2 != null) {
                map.put(cls, gpeVar2);
                return gpeVar2;
            }
            g8a.p();
            return null;
        } catch (InstantiationException e2) {
            x21.q(e2);
            return null;
        }
    }

    public static Object e(Method method, gpe gpeVar, Object... objArr) {
        try {
            return method.invoke(gpeVar, objArr);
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

    public static void g(Class cls, gpe gpeVar) {
        gpeVar.f();
        zzb.put(cls, gpeVar);
    }

    public static final boolean i(gpe gpeVar, boolean z) {
        byte bByteValue = ((Byte) gpeVar.l(1, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zA = wte.c.a(gpeVar.getClass()).a(gpeVar);
        if (z) {
            gpeVar.l(2, true == zA ? gpeVar : null);
        }
        return zA;
    }

    @Override // defpackage.xge
    public final int a(pve pveVar) {
        if (j()) {
            int iE = pveVar.e(this);
            if (iE >= 0) {
                return iE;
            }
            oq3.j(oe9.j(iE, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = pveVar.e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
            return iE2;
        }
        oq3.j(oe9.j(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final int b() {
        if (j()) {
            int iE = wte.c.a(getClass()).e(this);
            if (iE >= 0) {
                return iE;
            }
            oq3.j(oe9.j(iE, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = wte.c.a(getClass()).e(this);
        if (iE2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
            return iE2;
        }
        oq3.j(oe9.j(iE2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final soe c() {
        return (soe) l(5, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return wte.c.a(getClass()).c(this, (gpe) obj);
    }

    public final void f() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void h() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (j()) {
            return wte.c.a(getClass()).b(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iB = wte.c.a(getClass()).b(this);
        this.zza = iB;
        return iB;
    }

    public final boolean j() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final void k(a aVar) {
        pve pveVarA = wte.c.a(getClass());
        r0d r0dVar = aVar.a;
        if (r0dVar == null) {
            r0dVar = new r0d(aVar);
        }
        pveVarA.f(this, r0dVar);
    }

    public abstract Object l(int i, gpe gpeVar);

    public final String toString() {
        String string = super.toString();
        char[] cArr = cte.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        cte.c(this, sb, 0);
        return sb.toString();
    }

    @Override // defpackage.yse
    public final boolean zzad() {
        return i(this, true);
    }
}
