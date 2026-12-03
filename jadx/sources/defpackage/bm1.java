package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bm1 implements ma5 {
    public final /* synthetic */ int a;

    public /* synthetic */ bm1(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    @Override // defpackage.ma5
    public final Object invoke() {
        boolean z;
        int i = this.a;
        iic iicVar = iic.a;
        boolean z2 = true;
        switch (i) {
            case 0:
                return null;
            case 1:
                jq1[] jq1VarArrValues = jq1.values();
                jq1VarArrValues.getClass();
                return new if3(jq1VarArrValues, "com.pickle.client.protocol.wire.CharacterBodyKind");
            case 2:
                return jq1.Companion.serializer();
            case 3:
                return new gq8(0.0f, 0.0f, 0.0f, 0.0f);
            case 4:
                return Double.valueOf(jl9.a.c());
            case 5:
                return Double.valueOf(System.nanoTime() / 1.0E9d);
            case 6:
                return Double.valueOf(6.0d);
            case 7:
                return Double.valueOf(20.0d);
            case 8:
                return new tv1((String) null, 3);
            case 9:
                return Float.valueOf(0.0f);
            case 10:
                return Boolean.FALSE;
            case 11:
                return Double.valueOf(System.currentTimeMillis() / 1000.0d);
            case 12:
                return iicVar;
            case 13:
                List listX = sob.X(cz1.b, new char[]{' ', '\n'}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listX) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                int iD = kq7.d(kv2.d(arrayList, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    String str = (String) obj2;
                    linkedHashMap.put(sob.d0(str, '='), jv2.V(sob.X(sob.a0('=', str, str), new char[]{'+'}, 6), "", null, null, new aw1(9), 30));
                }
                return linkedHashMap;
            case 14:
                return new k40(va6.a, 0);
            case 15:
                return null;
            case 16:
                i08 i08Var = u12.a;
                if (owc.b("MULTI_PROCESS")) {
                    WeakHashMap weakHashMap = lwc.a;
                    if (!owc.f.a()) {
                        throw owc.a();
                    }
                    if (qwc.a.getStatics().isMultiProcessEnabled()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                t12 t12Var = t12.a;
                i08Var.getClass();
                if (z) {
                    List list = u12.c;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!((Boolean) t12Var.invoke(it.next())).booleanValue()) {
                                z2 = false;
                            }
                        }
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 17:
                return new k40(wo2.a, 0);
            case 18:
                return new k40(gq2.a, 0);
            case 19:
                return new k40(lp2.a, 0);
            case 20:
                return new k40(wo2.a, 0);
            case 21:
                return new k40(gq2.a, 0);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new k40(lp2.a, 0);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return null;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return Double.valueOf(1.25d);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return null;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return Boolean.TRUE;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return Float.valueOf(0.0f);
            default:
                return Float.valueOf(0.0f);
        }
    }
}
