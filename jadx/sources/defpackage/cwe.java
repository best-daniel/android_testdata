package defpackage;

import com.google.android.gms.internal.play_billing.zzfv;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cwe {
    public static final /* synthetic */ int c = 0;
    public final n2f a = new n2f();
    public boolean b;

    static {
        new cwe(0);
    }

    public cwe(int i) {
        a();
        a();
    }

    public static void b(w0 w0Var, z5f z5fVar, int i, Object obj) throws zzfv {
        if (z5fVar == z5f.d) {
            w0Var.l0(i, 3);
            ((sre) obj).a(w0Var);
            w0Var.l0(i, 4);
            return;
        }
        w0Var.l0(i, z5fVar.b);
        d6f d6fVar = d6f.a;
        switch (z5fVar.ordinal()) {
            case 0:
                w0Var.h0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                w0Var.f0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                w0Var.p0(((Long) obj).longValue());
                break;
            case 3:
                w0Var.p0(((Long) obj).longValue());
                break;
            case 4:
                w0Var.j0(((Integer) obj).intValue());
                break;
            case 5:
                w0Var.h0(((Long) obj).longValue());
                break;
            case 6:
                w0Var.f0(((Integer) obj).intValue());
                break;
            case 7:
                w0Var.c0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof wse)) {
                    w0Var.k0((String) obj);
                } else {
                    wse wseVar = (wse) obj;
                    w0Var.n0(wseVar.f());
                    wseVar.j(w0Var);
                }
                break;
            case 9:
                ((sre) obj).a(w0Var);
                break;
            case 10:
                sre sreVar = (sre) obj;
                w0Var.n0(sreVar.d());
                sreVar.a(w0Var);
                break;
            case 11:
                if (!(obj instanceof wse)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    w0Var.n0(length);
                    w0Var.d0(bArr, 0, length);
                } else {
                    wse wseVar2 = (wse) obj;
                    w0Var.n0(wseVar2.f());
                    wseVar2.j(w0Var);
                }
                break;
            case 12:
                w0Var.n0(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof h8f)) {
                    w0Var.j0(((Integer) obj).intValue());
                } else {
                    w0Var.j0(((h8f) obj).a);
                }
                break;
            case 14:
                w0Var.f0(((Integer) obj).intValue());
                break;
            case 15:
                w0Var.h0(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                w0Var.n0((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                w0Var.p0((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        n2f n2fVar = this.a;
        int i = n2fVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = n2fVar.c(i2).a;
            if (obj instanceof zwe) {
                zwe zweVar = (zwe) obj;
                l1f.b.a(zweVar.getClass()).zzf(zweVar);
                zweVar.e();
            }
        }
        Iterator it = n2fVar.a().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof zwe) {
                zwe zweVar2 = (zwe) value;
                l1f.b.a(zweVar2.getClass()).zzf(zweVar2);
                zweVar2.e();
            }
        }
        if (!n2fVar.d) {
            if (n2fVar.b > 0) {
                n2fVar.c(0).getClass();
                throw null;
            }
            Iterator it2 = n2fVar.a().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getKey().getClass();
                lb8.a();
                return;
            }
        }
        if (!n2fVar.d) {
            n2fVar.c = n2fVar.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(n2fVar.c);
            n2fVar.f = n2fVar.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(n2fVar.f);
            n2fVar.d = true;
        }
        this.b = true;
    }

    public final Object clone() {
        cwe cweVar = new cwe();
        n2f n2fVar = this.a;
        if (n2fVar.b > 0) {
            n2fVar.c(0).getClass();
            throw null;
        }
        Iterator it = n2fVar.a().iterator();
        if (!it.hasNext()) {
            return cweVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            lb8.a();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof cwe) {
                n2f n2fVar = ((cwe) obj).a;
                n2f n2fVar2 = this.a;
                if (n2fVar2.size() == n2fVar.size() && n2fVar2.keySet().equals(n2fVar.keySet())) {
                    Iterator it = ((l40) n2fVar2.entrySet()).iterator();
                    do {
                        kab kabVar = (kab) it;
                        if (kabVar.hasNext()) {
                            Map.Entry entry = (Map.Entry) kabVar.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = n2fVar.get(key);
                            if (value == obj2) {
                                zEquals = true;
                            } else if (value == null || obj2 == null) {
                                zEquals = false;
                            } else if (value instanceof eye) {
                                zEquals = value.equals(obj2);
                            } else {
                                zEquals = obj2 instanceof eye ? obj2.equals(value) : value.equals(obj2);
                            }
                        }
                    } while (zEquals);
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public cwe() {
    }
}
