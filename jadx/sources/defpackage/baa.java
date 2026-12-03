package defpackage;

import androidx.compose.runtime.Composer;
import com.pickle.client.secure.SecureBridgeError;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class baa implements bb5 {
    public final /* synthetic */ int a;

    public /* synthetic */ baa(int i) {
        this.a = 23;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        d dVarG;
        List list;
        ul6Var = null;
        ul6Var = null;
        ul6 ul6Var = null;
        switch (this.a) {
            case 0:
                z8a z8aVar = (z8a) obj;
                i47 i47Var = (i47) obj2;
                return kv2.a(daa.a(new f47(i47Var.a), daa.B, z8aVar), daa.a(new h47(i47Var.b), daa.C, z8aVar), daa.a(new g47(i47Var.c), daa.D, z8aVar));
            case 1:
                return Float.valueOf(((f47) obj2).a);
            case 2:
                return Integer.valueOf(((h47) obj2).a);
            case 3:
                return Integer.valueOf(((g47) obj2).a);
            case 4:
                return ((zoc) obj2).a;
            case 5:
                z8a z8aVar2 = (z8a) obj;
                tr8 tr8Var = (tr8) obj2;
                Object objA = daa.a(new c1c(tr8Var.a), daa.q, z8aVar2);
                Object objA2 = daa.a(new i2c(tr8Var.b), daa.r, z8aVar2);
                Object objA3 = daa.a(new k6c(tr8Var.c), daa.v, z8aVar2);
                x3c x3cVar = tr8Var.d;
                x3c x3cVar2 = x3c.c;
                Object objA4 = daa.a(x3cVar, daa.l, z8aVar2);
                Object objA5 = daa.a(tr8Var.e, kjf.a, z8aVar2);
                i47 i47Var2 = tr8Var.f;
                i47 i47Var3 = i47.d;
                return kv2.a(objA, objA2, objA3, objA4, objA5, daa.a(i47Var2, daa.A, z8aVar2), daa.a(new b47(tr8Var.g), kjf.c, z8aVar2), daa.a(new w06(tr8Var.h), daa.s, z8aVar2), daa.a(tr8Var.i, kjf.d, z8aVar2));
            case 6:
                return ((wjc) obj2).a;
            case 7:
                z8a z8aVar3 = (z8a) obj;
                jhb jhbVar = (jhb) obj2;
                qv2 qv2Var = new qv2(jhbVar.a.a());
                caa caaVar = daa.p;
                Object objA6 = daa.a(qv2Var, caaVar, z8aVar3);
                k6c k6cVar = new k6c(jhbVar.b);
                caa caaVar2 = daa.v;
                Object objA7 = daa.a(k6cVar, caaVar2, z8aVar3);
                w65 w65Var = jhbVar.c;
                w65 w65Var2 = w65.b;
                Object objA8 = daa.a(w65Var, daa.m, z8aVar3);
                Object objA9 = daa.a(jhbVar.d, daa.t, z8aVar3);
                Object objA10 = daa.a(jhbVar.e, daa.u, z8aVar3);
                String str = jhbVar.g;
                Object objA11 = daa.a(new k6c(jhbVar.h), caaVar2, z8aVar3);
                Object objA12 = daa.a(jhbVar.i, daa.n, z8aVar3);
                Object objA13 = daa.a(jhbVar.j, daa.k, z8aVar3);
                qg7 qg7Var = jhbVar.k;
                qg7 qg7Var2 = qg7.c;
                Object objA14 = daa.a(qg7Var, daa.y, z8aVar3);
                Object objA15 = daa.a(new qv2(jhbVar.l), caaVar, z8aVar3);
                Object objA16 = daa.a(jhbVar.m, daa.j, z8aVar3);
                b3b b3bVar = jhbVar.n;
                b3b b3bVar2 = b3b.d;
                return kv2.a(objA6, objA7, objA8, objA9, objA10, -1, str, objA11, objA12, objA13, objA14, objA15, objA16, daa.a(b3bVar, daa.o, z8aVar3));
            case 8:
                z8a z8aVar4 = (z8a) obj;
                k5c k5cVar = (k5c) obj2;
                jhb jhbVar2 = k5cVar.a;
                z9a z9aVar = daa.h;
                return kv2.a(daa.a(jhbVar2, z9aVar, z8aVar4), daa.a(k5cVar.b, z9aVar, z8aVar4), daa.a(k5cVar.c, z9aVar, z8aVar4), daa.a(k5cVar.d, z9aVar, z8aVar4));
            case 9:
                j19 j19Var = (j19) obj2;
                Boolean boolValueOf = Boolean.valueOf(j19Var.a);
                z9a z9aVar2 = daa.a;
                return kv2.a(boolValueOf, daa.a(new km4(j19Var.b), kjf.b, (z8a) obj));
            case 10:
                return Integer.valueOf(((km4) obj2).a);
            case 11:
                return Integer.valueOf(((b47) obj2).a);
            case 12:
                n5c n5cVar = (n5c) obj2;
                return kv2.a(daa.a(new m5c(n5cVar.a), kjf.e, (z8a) obj), Boolean.valueOf(n5cVar.b));
            case 13:
                return Integer.valueOf(((m5c) obj2).a);
            case 14:
                obj.getClass();
                obj2.getClass();
                return Boolean.valueOf(obj.equals(obj2));
            case 15:
                return Integer.valueOf(((gja) obj2).g());
            case 16:
                ((String) obj).getClass();
                ((eoa) obj2).getClass();
                return new gv9(new ev9(new SecureBridgeError("cancelled", "")));
            case 17:
                return Long.valueOf(((mta) obj2).d.get());
            case 18:
                vp6 vp6Var = (vp6) obj;
                List list2 = (List) obj2;
                vp6Var.getClass();
                list2.getClass();
                ArrayList arrayListN = bxe.n(tva.a, list2, true);
                arrayListN.getClass();
                return bxe.i(vp6Var, arrayListN, new wu3(list2, 2));
            case 19:
                vp6 vp6Var2 = (vp6) obj;
                List list3 = (List) obj2;
                vp6Var2.getClass();
                list3.getClass();
                ArrayList arrayListN2 = bxe.n(tva.a, list3, true);
                arrayListN2.getClass();
                KSerializer kSerializerI = bxe.i(vp6Var2, arrayListN2, new wu3(list3, 3));
                if (kSerializerI != null) {
                    return zye.g(kSerializerI);
                }
                return null;
            case 20:
                return ((w4b) obj2).c();
            case 21:
                fs7 fs7Var = (fs7) obj;
                int iIntValue = ((Integer) obj2).intValue();
                fs7Var.getClass();
                return Integer.valueOf(fs7Var.R(iIntValue));
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                fs7 fs7Var2 = (fs7) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                fs7Var2.getClass();
                return Integer.valueOf(fs7Var2.b(iIntValue2));
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((Integer) obj2).getClass();
                w2f.a((Composer) obj, bc3.h(1));
                return iic.a;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                emb embVar = (emb) obj;
                embVar.getClass();
                ((z1b) obj2).getClass();
                return e2b.a(Boolean.valueOf(embVar.b.b));
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                emb embVar2 = (emb) obj;
                embVar2.getClass();
                ((z1b) obj2).getClass();
                return e2b.d(embVar2.c.a);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                emb embVar3 = (emb) obj;
                embVar3.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var = embVar3.d.a;
                return e2b.a(yl6Var != null ? Boolean.valueOf(yl6Var.b) : null);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                emb embVar4 = (emb) obj;
                embVar4.getClass();
                ((z1b) obj2).getClass();
                yl6 yl6Var2 = embVar4.d.a;
                return e2b.d(Integer.valueOf(yl6Var2 != null ? yl6Var2.c : 0));
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                emb embVar5 = (emb) obj;
                z1b z1bVar = (z1b) obj2;
                embVar5.getClass();
                z1bVar.getClass();
                yl6 yl6Var3 = embVar5.d.a;
                if (!z1bVar.b && yl6Var3 != null && (list = yl6Var3.h) != null) {
                    ul6Var = (ul6) jv2.P(list);
                }
                return (ul6Var == null || (dVarG = e2b.g(ul6Var.a)) == null) ? JsonNull.INSTANCE : dVarG;
            default:
                emb embVar6 = (emb) obj;
                embVar6.getClass();
                ((z1b) obj2).getClass();
                sq1 sq1Var = embVar6.a.a;
                return e2b.d(Integer.valueOf(sq1Var != null ? sq1Var.b : 1));
        }
    }

    public /* synthetic */ baa(int i, byte b) {
        this.a = i;
    }
}
