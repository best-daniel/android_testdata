package defpackage;

import android.graphics.drawable.Drawable;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.network.models.CommonAuthenticationData;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import com.stytch.sdk.ui.shared.components.StytchInputKt;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b9a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b9a(b9a b9aVar, fm6 fm6Var) {
        this.a = 27;
        this.b = b9aVar;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0330  */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0142  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        e14 e14Var;
        int i = this.a;
        boolean z = true;
        int i2 = 0;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                e9a e9aVar = ((c9a) obj3).c;
                return Boolean.valueOf(e9aVar != null ? e9aVar.b(obj) : true);
            case 1:
                uv6 uv6Var = (uv6) obj;
                uv6Var.getClass();
                ((rba) obj3).a = uv6Var;
                return iic.a;
            case 2:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(((bca) obj3).g.get(str) != null);
            case 3:
                f14 f14Var = (f14) obj3;
                String str2 = (String) obj;
                str2.getClass();
                if (f14Var == null) {
                    return null;
                }
                ArrayList arrayList = f14Var.a;
                int size = arrayList.size();
                do {
                    if (i2 < size) {
                        obj2 = arrayList.get(i2);
                        i2++;
                    } else {
                        obj2 = null;
                    }
                    e14Var = (e14) obj2;
                    if (e14Var != null) {
                        return e14Var.b;
                    }
                    return null;
                } while (!((e14) obj2).a.equals(str2));
                e14Var = (e14) obj2;
                if (e14Var != null) {
                    return e14Var.b;
                }
                return null;
            case 4:
                uv6 uv6Var2 = (uv6) obj;
                uv6Var2.getClass();
                ((lia) obj3).b = uv6Var2;
                return iic.a;
            case 5:
                wia wiaVar = (wia) obj3;
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                float f = -wiaVar.C1.i.k();
                fw9Var.z(f);
                wiaVar.C1.j = f;
                return iic.a;
            case 6:
                gja gjaVar = (gja) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                float fG = gjaVar.g() + fFloatValue + gjaVar.f;
                float fC = pj1.c(fG, 0.0f, gjaVar.f());
                z = fG == fC;
                float fG2 = fC - gjaVar.g();
                int iRound = Math.round(fG2);
                ((obb) gjaVar.a).m(gjaVar.g() + iRound);
                gjaVar.f = fG2 - iRound;
                if (!z) {
                    fFloatValue = fG2;
                }
                return Float.valueOf(fFloatValue);
            case 7:
                yja yjaVar = (yja) obj3;
                return new nh8(yjaVar.c(yjaVar.k, ((nh8) obj).a, yjaVar.j));
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                qoa qoaVar = ((apa) obj3).o;
                synchronized (qoaVar.b) {
                    if (qoaVar.g != zBooleanValue) {
                        qoaVar.g = zBooleanValue;
                    } else {
                        z = false;
                    }
                    break;
                }
                if (z) {
                    qoaVar.a();
                }
                return iic.a;
            case 9:
                ((b94) obj).getClass();
                return new qz6((jra) obj3, 11);
            case 10:
                b59 b59Var = (b59) obj;
                if (((c38) obj3).h(b59Var.c)) {
                    b59Var.a();
                }
                return iic.a;
            case 11:
                obj.getClass();
                return ((t6) obj3).invoke();
            case 12:
                t4b t4bVar = (t4b) obj3;
                h55 h55Var = (h55) obj;
                h55Var.getClass();
                boolean zA = h55Var.a();
                if (t4bVar.X != zA) {
                    t4bVar.X = zA;
                    t4bVar.S();
                }
                return iic.a;
            case 13:
                p7b p7bVar = (p7b) obj3;
                nua nuaVar = p7bVar.f;
                nuaVar.getClass();
                if (!rg6.d(p7bVar.f, nuaVar)) {
                    h69.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                r68 r68Var = p7bVar.e;
                Object obj4 = p7bVar.c;
                if (r68Var != null) {
                    if (obj4 != null) {
                        h69.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    r68Var.a(obj);
                } else if (obj4 == null) {
                    p7bVar.c = obj;
                } else {
                    r68 r68Var2 = taa.a;
                    r68 r68Var3 = new r68();
                    r68Var3.a(obj4);
                    r68Var3.a(obj);
                    p7bVar.e = r68Var3;
                    p7bVar.c = null;
                }
                return iic.a;
            case 14:
                ((mbb) obj3).m(((Float) obj).floatValue());
                return iic.a;
            case 15:
                ((obb) obj3).m(((Integer) obj).intValue());
                return iic.a;
            case 16:
                ((qbb) obj3).m(((Long) obj).longValue());
                return iic.a;
            case 17:
                ((tbb) obj3).setValue(obj);
                return iic.a;
            case 18:
                bcb bcbVar = (bcb) obj3;
                synchronized (bcbVar.g) {
                    acb acbVar = bcbVar.i;
                    acbVar.getClass();
                    Object obj5 = acbVar.b;
                    obj5.getClass();
                    int i3 = acbVar.d;
                    c68 c68Var = acbVar.c;
                    if (c68Var == null) {
                        c68Var = new c68();
                        acbVar.c = c68Var;
                        acbVar.f.m(obj5, c68Var);
                    }
                    acbVar.b(obj, i3, obj5, c68Var);
                }
                return iic.a;
            case 19:
                ((b94) obj).getClass();
                HashSet hashSet = kkb.a;
                obj3.getClass();
                kkb.a.add(obj3);
                return new qz6(obj3, 14);
            case 20:
                imb imbVar = (imb) obj3;
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                ((obb) imbVar.H1).k();
                jmb jmbVar = imbVar.C1;
                zf6 zf6Var = imbVar.D1.a;
                String str3 = imbVar.E1;
                boolean z2 = imbVar.F1;
                ot2 ot2Var = imbVar.G1;
                zf6Var.getClass();
                ((obb) jmbVar.g).k();
                int i4 = zf6Var.o != null ? zf6Var.q : 0;
                tf6 tf6Var = zf6Var.b;
                float fK = ((zf6Var.i.k() + (tf6Var != null ? ((Number) tf6Var.a.invoke()).intValue() : 0)) + i4) - jmbVar.e;
                if (str3 != null) {
                    uf6 uf6VarD = zf6Var.d();
                    z = rg6.d(uf6VarD != null ? (String) uf6VarD.a.d : null, str3);
                }
                float fC2 = z2 ? pj1.c(fK, 0.0f, jmbVar.f) : 0.0f;
                if (z) {
                    fC2 = Math.max(fK, 0.0f);
                } else if (ot2Var != null) {
                    float f2 = jmbVar.c;
                    fC2 = Math.min((((Number) ot2Var.f()).floatValue() * (fC2 - f2)) + f2, jmbVar.f);
                }
                jmbVar.d = fC2;
                fw9Var2.z(fC2);
                return iic.a;
            case 21:
                return StytchInputKt.StytchInput_sg9s6nI$lambda$4$lambda$3((v45) obj3, (ns6) obj);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return StytchResultExtKt.launchSessionUpdater$lambda$1((ConsumerSessionStorage) obj3, (CommonAuthenticationData) obj);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return com.stytch.sdk.b2b.extensions.StytchResultExtKt.launchSessionUpdater$lambda$2((B2BSessionStorage) obj3, (CommonAuthenticationData) obj);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ((b94) obj).getClass();
                return new qz6((g0c) obj3, 15);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                b59 b59Var2 = (b59) obj;
                b59Var2.a();
                ((lo5) obj3).invoke(Float.valueOf(Float.intBitsToFloat((int) (b59Var2.c & 4294967295L))));
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                Drawable drawable = (Drawable) obj3;
                pc4 pc4Var = (pc4) obj;
                qi1 qi1VarB = pc4Var.p0().B();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (pc4Var.f() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & pc4Var.f())));
                drawable.draw(dk.a(qi1VarB));
                return iic.a;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                b9a b9aVar = (b9a) obj3;
                ydc ydcVar = (ydc) obj;
                if (ydcVar instanceof bd) {
                    b9aVar.invoke(((bd) ydcVar).C1);
                    return Boolean.TRUE;
                }
                oq3.j("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((Function1) obj).invoke((o1c) obj3);
                return iic.a;
            default:
                f3c f3cVar = (f3c) obj3;
                float fFloatValue2 = ((Float) obj).floatValue();
                mbb mbbVar = f3cVar.a;
                float fK2 = mbbVar.k() + fFloatValue2;
                mbb mbbVar2 = f3cVar.b;
                if (fK2 > mbbVar2.k()) {
                    fFloatValue2 = mbbVar2.k() - mbbVar.k();
                } else if (fK2 < 0.0f) {
                    fFloatValue2 = -mbbVar.k();
                }
                mbbVar.m(mbbVar.k() + fFloatValue2);
                return Float.valueOf(fFloatValue2);
        }
    }

    public /* synthetic */ b9a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
