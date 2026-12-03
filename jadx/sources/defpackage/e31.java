package defpackage;

import androidx.sqlite.driver.bundled.BundledSQLiteConnectionKt;
import androidx.sqlite.driver.bundled.BundledSQLiteDriverKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e31 {
    public final LinkedHashMap a;

    public e31(int i) {
        switch (i) {
            case 1:
                this.a = new LinkedHashMap();
                break;
            case 2:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public void a(ur2 ur2Var) {
        long[] jArr = ur2Var.e;
        if (jArr.length > 0) {
            Long lValueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.a;
            if (linkedHashMap.containsKey(lValueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(ur2Var.e[0]), ur2Var);
        }
    }

    public void b(ms2 ms2Var, Function1 function1) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(ms2Var)) {
            ms4.i("A `initializer` with the same `clazz` has already been added: ", 46, ms2Var.f());
        } else {
            linkedHashMap.put(ms2Var, new gtc(ms2Var, function1));
        }
    }

    public k86 c() {
        Collection collectionValues = this.a.values();
        collectionValues.getClass();
        gtc[] gtcVarArr = (gtc[]) collectionValues.toArray(new gtc[0]);
        return new k86((gtc[]) Arrays.copyOf(gtcVarArr, gtcVarArr.length));
    }

    public ur2 d() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ur2 ur2Var : this.a.values()) {
            arrayList.add(ur2Var.b);
            arrayList2.add(ur2Var.c);
            arrayList3.add(ur2Var.d);
            arrayList4.add(ur2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int i = (int) length;
        crf.b(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i));
        int[] iArr3 = new int[i];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return new ur2(iArr3, faf.f((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), faf.f((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), faf.f((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public c31 e(String str) {
        int i = d31.a;
        c31 c31Var = new c31(BundledSQLiteDriverKt.nativeOpen(str, 6));
        try {
            for (Map.Entry entry : this.a.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                str2.getClass();
                if (c31Var.b) {
                    qkd.k("connection is closed");
                    throw null;
                }
                BundledSQLiteConnectionKt.nativeLoadExtension(c31Var.a, str2, str3);
            }
            return c31Var;
        } catch (Throwable th) {
            c31Var.close();
            throw th;
        }
    }
}
