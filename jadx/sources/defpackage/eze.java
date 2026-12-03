package defpackage;

import com.google.android.gms.internal.fido.zzhf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eze extends j0f {
    public final n6e a;
    public final int b;

    public eze(kje kjeVar) throws zzhf {
        kjeVar.getClass();
        this.a = kjeVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            n6e n6eVar = this.a;
            if (i >= n6eVar.size()) {
                break;
            }
            int iA = ((j0f) n6eVar.get(i)).a();
            if (i2 < iA) {
                i2 = iA;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 > 8) {
            throw new zzhf("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // defpackage.j0f
    public final int a() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        j0f j0fVar = (j0f) obj;
        int iZza = j0fVar.zza();
        int iC = j0f.c((byte) -128);
        if (iC != iZza) {
            return iC - j0fVar.zza();
        }
        n6e n6eVar = ((eze) j0fVar).a;
        n6e n6eVar2 = this.a;
        if (n6eVar2.size() != n6eVar.size()) {
            return n6eVar2.size() - n6eVar.size();
        }
        for (int i = 0; i < n6eVar2.size(); i++) {
            int iCompareTo = ((j0f) n6eVar2.get(i)).compareTo((j0f) n6eVar.get(i));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eze.class == obj.getClass()) {
            return this.a.equals(((eze) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(j0f.c((byte) -128)), this.a});
    }

    public final String toString() {
        n6e n6eVar = this.a;
        if (n6eVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int size = n6eVar.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((j0f) n6eVar.get(i)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(um6.b(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(um6.b(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            oq3.h(e);
            return null;
        }
    }

    @Override // defpackage.j0f
    public final int zza() {
        return j0f.c((byte) -128);
    }
}
