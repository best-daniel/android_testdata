package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bnb implements lrb {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public bnb(sec secVar, HashMap map, HashMap map2, HashMap map3) {
        this.a = secVar;
        this.d = map2;
        this.e = map3;
        this.c = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        secVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.b = jArr;
    }

    @Override // defpackage.lrb
    public int a(long j) {
        long[] jArr = (long[]) this.b;
        int iA = mmc.a(jArr, j, false);
        if (iA < jArr.length) {
            return iA;
        }
        return -1;
    }

    @Override // defpackage.lrb
    public long b(int i) {
        return ((long[]) this.b)[i];
    }

    @Override // defpackage.lrb
    public List c(long j) {
        sec secVar = (sec) this.a;
        Map map = (Map) this.c;
        HashMap map2 = (HashMap) this.d;
        HashMap map3 = (HashMap) this.e;
        ArrayList arrayList = new ArrayList();
        secVar.g(j, secVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        secVar.i(j, false, secVar.h, treeMap);
        secVar.h(j, map, map2, secVar.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                uec uecVar = (uec) map2.get(pair.first);
                uecVar.getClass();
                arrayList2.add(new wk3(null, null, null, bitmapDecodeByteArray, uecVar.c, 0, uecVar.e, uecVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, uecVar.f, uecVar.g, false, -16777216, uecVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            uec uecVar2 = (uec) map2.get(entry.getKey());
            uecVar2.getClass();
            vk3 vk3Var = (vk3) entry.getValue();
            CharSequence charSequence = vk3Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (l24 l24Var : (l24[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), l24.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(l24Var), spannableStringBuilder.getSpanEnd(l24Var), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = uecVar2.c;
            int i10 = uecVar2.d;
            vk3Var.e = f;
            vk3Var.f = i10;
            vk3Var.g = uecVar2.e;
            vk3Var.h = uecVar2.b;
            vk3Var.l = uecVar2.f;
            float f2 = uecVar2.i;
            int i11 = uecVar2.h;
            vk3Var.k = f2;
            vk3Var.j = i11;
            vk3Var.p = uecVar2.j;
            arrayList2.add(vk3Var.a());
        }
        return arrayList2;
    }

    @Override // defpackage.lrb
    public int e() {
        return ((long[]) this.b).length;
    }

    public /* synthetic */ bnb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }
}
