package defpackage;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.e;
import androidx.datastore.preferences.protobuf.f;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gy4 {
    public static final /* synthetic */ int c = 0;
    public final fab a = fab.f();
    public boolean b;

    static {
        new gy4(0);
    }

    public gy4(int i) {
        a();
        a();
    }

    public static void b(e eVar, v1d v1dVar, int i, Object obj) {
        if (v1dVar == v1d.d) {
            eVar.B(i, 3);
            ((a) obj).b(eVar);
            eVar.B(i, 4);
        }
        eVar.B(i, v1dVar.b);
        switch (v1dVar.ordinal()) {
            case 0:
                eVar.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                eVar.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                eVar.F(((Long) obj).longValue());
                break;
            case 3:
                eVar.F(((Long) obj).longValue());
                break;
            case 4:
                eVar.w(((Integer) obj).intValue());
                break;
            case 5:
                eVar.u(((Long) obj).longValue());
                break;
            case 6:
                eVar.s(((Integer) obj).intValue());
                break;
            case 7:
                eVar.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof b51)) {
                    eVar.A((String) obj);
                } else {
                    eVar.q((b51) obj);
                }
                break;
            case 9:
                ((a) obj).b(eVar);
                break;
            case 10:
                a aVar = (a) obj;
                eVar.D(((f) aVar).a(null));
                aVar.b(eVar);
                break;
            case 11:
                if (!(obj instanceof b51)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    eVar.D(length);
                    eVar.n(bArr, 0, length);
                } else {
                    eVar.q((b51) obj);
                }
                break;
            case 12:
                eVar.D(((Integer) obj).intValue());
                break;
            case 13:
                eVar.w(((Integer) obj).intValue());
                break;
            case 14:
                eVar.s(((Integer) obj).intValue());
                break;
            case 15:
                eVar.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                eVar.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                eVar.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        fab fabVar = this.a;
        int size = fabVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryC = fabVar.c(i);
            if (entryC.getValue() instanceof f) {
                f fVar = (f) entryC.getValue();
                fVar.getClass();
                ne9 ne9Var = ne9.c;
                ne9Var.getClass();
                ne9Var.a(fVar.getClass()).b(fVar);
                fVar.h();
            }
        }
        if (!fabVar.c) {
            if (fabVar.a.size() > 0) {
                fabVar.c(0).getKey().getClass();
                lb8.a();
                return;
            } else {
                Iterator it = fabVar.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    lb8.a();
                    return;
                }
            }
        }
        if (!fabVar.c) {
            fabVar.b = fabVar.b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(fabVar.b);
            fabVar.e = fabVar.e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(fabVar.e);
            fabVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        gy4 gy4Var = new gy4();
        fab fabVar = this.a;
        if (fabVar.a.size() > 0) {
            Map.Entry entryC = fabVar.c(0);
            if (entryC.getKey() != null) {
                lb8.a();
                return null;
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = fabVar.d().iterator();
        if (!it.hasNext()) {
            return gy4Var;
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
        if (this == obj) {
            return true;
        }
        if (obj instanceof gy4) {
            return this.a.equals(((gy4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public gy4() {
    }
}
