package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import io.livekit.android.room.d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import livekit.org.webrtc.SessionDescription;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a31 extends mv6 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a31(Object obj, Object obj2, int i, int i2) {
        super(0);
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    @Override // defpackage.ma5
    public final Object invoke() throws IOException {
        int i = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                int i3 = 0;
                InputStream inputStreamOpenRawResource = ((Context) obj2).getResources().openRawResource(((TypedArray) obj).getResourceId(i2, 0));
                inputStreamOpenRawResource.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, zq1.a), 8192);
                try {
                    List listG = zua.g(new lc3(new pv2(bufferedReader, 1)));
                    bufferedReader.close();
                    ArrayList arrayList = new ArrayList(kv2.d(listG, 10));
                    Iterator it = listG.iterator();
                    while (it.hasNext()) {
                        List listY = sob.Y((String) it.next(), new String[]{","}, 6);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : listY) {
                            if (eic.a((String) obj3)) {
                                arrayList2.add(obj3);
                            }
                        }
                        arrayList.add(jv2.v0(arrayList2));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        if (!((List) obj4).isEmpty()) {
                            arrayList3.add(obj4);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                    int size2 = arrayList3.size();
                    while (i3 < size2) {
                        Object obj5 = arrayList3.get(i3);
                        i3++;
                        List list = (List) obj5;
                        arrayList4.add(new um4((String) jv2.N(list), jv2.J(list, 1)));
                    }
                    return arrayList4;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fcf.e(bufferedReader, th);
                        throw th2;
                    }
                }
            default:
                d dVar = ((ng9) obj2).b;
                dVar.getClass();
                cc7 cc7VarA = gya.a((SessionDescription) obj, Integer.valueOf(i2));
                dc7 dc7VarS = fc7.s();
                dc7VarS.g();
                ((fc7) dc7VarS.b).x(cc7VarA);
                dVar.q((fc7) dc7VarS.d());
                return iic.a;
        }
    }
}
