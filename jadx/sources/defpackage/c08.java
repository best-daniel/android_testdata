package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c08 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c08(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Collection collection;
        int i = this.a;
        int i2 = 1;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                oz7 oz7Var = (oz7) obj2;
                oz7Var.show();
                return new qz6(oz7Var, i2);
            case 1:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return ((Boolean) ((tbb) ((pr7) obj2).b).getValue()).booleanValue() ? pc6.a(pc6Var, null, null, null, false, false, false, null, null, null, false, null, null, null, false, false, true, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -131073) : pc6Var;
            case 2:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                c28.n(fw9Var, ((Number) ((gu) obj2).getValue()).floatValue());
                return iic.a;
            case 3:
                the theVar = (the) obj2;
                ((b94) obj).getClass();
                theVar.b++;
                return new qz6(theVar, 2);
            case 4:
                ((n78) obj2).h(null);
                return iic.a;
            case 5:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.c(((c5b) obj2).e, euaVar);
                return iic.a;
            case 6:
                ns2 ns2Var = (ns2) obj;
                ns2Var.getClass();
                List list = (List) ((if3) obj2).c;
                list.getClass();
                ns2Var.b = list;
                return iic.a;
            case 7:
                pc6 pc6Var2 = (pc6) obj;
                pc6Var2.getClass();
                return pc6.a(pc6Var2, null, null, null, false, false, false, null, null, null, false, null, null, null, false, false, false, 0.0d, null, null, null, (fic) obj2, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -4194305);
            case 8:
                a61 a61Var = (a61) obj;
                a61Var.getClass();
                onf onfVarA = ((vn8) obj2).E1.a(a61Var.a.f(), a61Var.a.getLayoutDirection(), a61Var);
                ko koVarA = oo.a();
                if (onfVarA instanceof sn8) {
                    ko.c(koVarA, ((sn8) onfVarA).a);
                } else if (onfVarA instanceof tn8) {
                    ko.d(koVarA, ((tn8) onfVarA).a);
                } else {
                    if (!(onfVarA instanceof rn8)) {
                        x21.d();
                        return null;
                    }
                    ko.b(koVarA, ((rn8) onfVarA).a);
                }
                return a61Var.d(new c08(koVarA, 9));
            case 9:
                ko koVar = (ko) obj2;
                nw6 nw6Var = (nw6) obj;
                nw6Var.getClass();
                b20 b20Var = nw6Var.a.b;
                long jL = b20Var.L();
                b20Var.B().i();
                try {
                    ((h9d) b20Var.a).m(koVar, 1);
                    nw6Var.a();
                    return iic.a;
                } finally {
                    ch0.u(b20Var, jL);
                }
            case 10:
                float fFloatValue = ((Float) obj).floatValue();
                dr8 dr8Var = ((hr8) obj2).b;
                ((obb) dr8Var.q).m(dr8Var.j(dr8Var.d.c() + qr7.o(dr8Var.o() != 0 ? fFloatValue / dr8Var.o() : 0.0f)));
                return iic.a;
            case 11:
                py8 py8Var = (py8) obj;
                py8Var.getClass();
                return Boolean.valueOf(py8Var.a.equals(((ny8) obj2).c));
            case 12:
                ((b94) obj).getClass();
                return new qz6((l09) obj2, 5);
            case 13:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return serialDescriptor.g(iIntValue) + ": " + serialDescriptor.i(iIntValue).b();
            case 14:
                ns2 ns2Var2 = (ns2) obj;
                ns2Var2.getClass();
                ns2.a(ns2Var2, "type", lob.b);
                ns2.a(ns2Var2, "value", swe.e("kotlinx.serialization.Polymorphic<" + ((ms2) ((o59) obj2).a).g() + '>', hva.d, new SerialDescriptor[0]));
                ns2Var2.b = bn4.a;
                return iic.a;
            case 15:
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                c28.n(fw9Var2, ((Number) ((v79) obj2).D1.e()).floatValue());
                return iic.a;
            case 16:
                ((f40) ((v7) obj2).f).addLast(obj);
                return iic.a;
            case 17:
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                long jF = pc4Var.f();
                float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat((int) (jF >> 32)), Float.intBitsToFloat((int) (jF & 4294967295L))) - (((p24) obj2).c() * 106.0f));
                pc4.m0(pc4Var, qv2.c(0.5f, qv2.b), 0L, 0L, 0.0f, 126);
                pc4.a0(pc4Var, qv2.i, fMax / 2.0f, pc4Var.B0(), 0.0f, null, 56);
                return iic.a;
            case 18:
                i13 i13Var = ((bt9) obj2).b;
                iic iicVar = iic.a;
                i13Var.S(iicVar);
                return iicVar;
            case 19:
                eb ebVar = (eb) obj;
                ebVar.getClass();
                ((l21) ((uf9) obj2).e.e).m(new zs9(ebVar));
                return iic.a;
            case 20:
                ((f40) ((x7a) obj2).f).addLast(obj);
                return iic.a;
            case 21:
                p25 p25Var = (p25) obj2;
                eua euaVar2 = (eua) obj;
                if (p25Var.invoke() > 0.0f) {
                    pc9 pc9Var = new pc9(p25Var.invoke(), new vt2(1.0f));
                    fq6[] fq6VarArr = cua.a;
                    dua duaVar = aua.c;
                    fq6 fq6Var = cua.a[1];
                    euaVar2.a(duaVar, pc9Var);
                }
                return iic.a;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                x23 x23Var = (x23) obj2;
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                if (((qh9) x23Var.f) == qh9Var) {
                    x23Var.f = null;
                }
                return iic.a;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((b63) obj2).y(obj);
                return iic.a;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ym9 ym9Var = (ym9) obj2;
                Throwable th = (Throwable) obj;
                CancellationException cancellationExceptionA = mqf.a("Recomposer effect job completed", th);
                synchronized (ym9Var.c) {
                    try {
                        dm6 dm6Var = ym9Var.d;
                        if (dm6Var != null) {
                            clb clbVar = ym9Var.u;
                            vm9 vm9Var = vm9.b;
                            clbVar.getClass();
                            clbVar.k(null, vm9Var);
                            dm6Var.cancel(cancellationExceptionA);
                            ym9Var.r = null;
                            dm6Var.invokeOnCompletion(new iq8(13, ym9Var, th));
                        } else {
                            ym9Var.e = cancellationExceptionA;
                            clb clbVar2 = ym9Var.u;
                            vm9 vm9Var2 = vm9.a;
                            clbVar2.getClass();
                            clbVar2.k(null, vm9Var2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return iic.a;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((cn9) obj2).a((hj4) obj);
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                sq9 sq9Var = (sq9) obj;
                sq9Var.getClass();
                return Boolean.valueOf(((er9) obj2).i.contains(sq9Var.a));
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                m57 m57Var = (m57) obj2;
                eua euaVar3 = (eua) obj;
                euaVar3.getClass();
                qta qtaVar = euaVar3 instanceof qta ? (qta) euaVar3 : null;
                if (qtaVar != null) {
                    Object objG = qtaVar.a.g(pta.x);
                    collection = (List) (objG != null ? objG : null);
                    if (collection == null) {
                        collection = bn4.a;
                    }
                } else {
                    collection = bn4.a;
                }
                cua.e(euaVar3, jv2.e0(collection, m57Var));
                return iic.a;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((g8) obj).getClass();
                ((mz9) obj2).l();
                return iic.a;
            default:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                ((xb9) obj2).d(bArr);
                return iic.a;
        }
    }

    public /* synthetic */ c08(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
