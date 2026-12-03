package defpackage;

import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import com.google.protobuf.a;
import com.google.protobuf.d;
import com.google.protobuf.e;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fy4 {
    public static final /* synthetic */ int c = 0;
    public final eab a = new eab(16);
    public boolean b;

    static {
        new fy4(0);
    }

    public fy4(int i) {
        a();
        a();
    }

    public static void b(d dVar, u1d u1dVar, int i, Object obj) throws CodedOutputStream$OutOfSpaceException {
        if (u1dVar == u1d.d) {
            dVar.r(i, 3);
            ((a) obj).c(dVar);
            dVar.r(i, 4);
        }
        dVar.r(i, u1dVar.b);
        switch (u1dVar.ordinal()) {
            case 0:
                dVar.o(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                dVar.n(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                dVar.t(((Long) obj).longValue());
                break;
            case 3:
                dVar.t(((Long) obj).longValue());
                break;
            case 4:
                dVar.p(((Integer) obj).intValue());
                break;
            case 5:
                dVar.o(((Long) obj).longValue());
                break;
            case 6:
                dVar.n(((Integer) obj).intValue());
                break;
            case 7:
                dVar.k(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof d51)) {
                    dVar.q((String) obj);
                } else {
                    dVar.m((d51) obj);
                }
                break;
            case 9:
                ((a) obj).c(dVar);
                break;
            case 10:
                a aVar = (a) obj;
                dVar.s(((e) aVar).a(null));
                aVar.c(dVar);
                break;
            case 11:
                if (!(obj instanceof d51)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    dVar.s(length);
                    dVar.l(bArr, 0, length);
                } else {
                    dVar.m((d51) obj);
                }
                break;
            case 12:
                dVar.s(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof mb6)) {
                    dVar.p(((Integer) obj).intValue());
                } else {
                    dVar.p(((mb6) obj).a());
                }
                break;
            case 14:
                dVar.n(((Integer) obj).intValue());
                break;
            case 15:
                dVar.o(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                dVar.s((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                dVar.t((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        eab eabVar;
        if (this.b) {
            return;
        }
        int i = 0;
        while (true) {
            eabVar = this.a;
            if (i >= eabVar.b.size()) {
                break;
            }
            Map.Entry entryC = eabVar.c(i);
            if (entryC.getValue() instanceof e) {
                ((e) entryC.getValue()).k();
            }
            i++;
        }
        if (!eabVar.d) {
            if (eabVar.b.size() > 0) {
                eabVar.c(0).getKey().getClass();
                lb8.a();
                return;
            } else {
                Iterator it = eabVar.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    lb8.a();
                    return;
                }
            }
        }
        if (!eabVar.d) {
            eabVar.c = eabVar.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(eabVar.c);
            eabVar.f = eabVar.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(eabVar.f);
            eabVar.d = true;
        }
        this.b = true;
    }

    public final Object clone() {
        fy4 fy4Var = new fy4();
        eab eabVar = this.a;
        if (eabVar.b.size() > 0) {
            Map.Entry entryC = eabVar.c(0);
            if (entryC.getKey() != null) {
                lb8.a();
                return null;
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = eabVar.d().iterator();
        if (!it.hasNext()) {
            return fy4Var;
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
        if (obj instanceof fy4) {
            return this.a.equals(((fy4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public fy4() {
    }
}
