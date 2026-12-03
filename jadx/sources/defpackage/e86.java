package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.domain.MFAReducersKt;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreen;
import com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e86 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e86(r48 r48Var, w58 w58Var, jsa jsaVar) {
        this.a = 21;
        this.b = w58Var;
        this.c = jsaVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:156:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166 A[LOOP:1: B:55:0x012f->B:65:0x0166, LOOP_END] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws NoSuchMethodException, ClassNotFoundException, IOException {
        nk8 nk8VarG;
        int i = this.a;
        boolean z = true;
        int i2 = 0;
        iic iicVar = iic.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                d86 d86Var = (d86) obj3;
                b86 b86Var = (b86) obj2;
                d86Var.a.b(b86Var);
                ((tbb) d86Var.b).setValue(Boolean.TRUE);
                return new ip(12, d86Var, b86Var);
            case 1:
                ((b94) obj).getClass();
                return new ip(14, (ll5) obj3, (nl5) obj2);
            case 2:
                ls lsVar = (ls) obj3;
                ls lsVar2 = (ls) obj2;
                ((b94) obj).getClass();
                if (lsVar != null) {
                    lsVar2.getClass();
                    lsVar.f.add(lsVar2);
                }
                return new ip(13, lsVar, lsVar2);
            case 3:
                mz3 mz3Var = (mz3) obj3;
                nq4 nq4Var = (nq4) obj2;
                ((b94) obj).getClass();
                mz3Var.getClass();
                nq4Var.getClass();
                HashMap map = mz3Var.Z;
                Integer num = (Integer) map.get(nq4Var);
                map.put(nq4Var, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                return new ip(15, mz3Var, nq4Var);
            case 4:
                bra braVar = (bra) obj3;
                Function1 function1 = (Function1) obj2;
                ehb ehbVar = (ehb) obj;
                ehbVar.getClass();
                LinkedHashSet linkedHashSetB = ehbVar.b((ehb) braVar.a);
                braVar.a = ehbVar;
                if (!linkedHashSetB.isEmpty()) {
                    function1.invoke(linkedHashSetB);
                }
                return iicVar;
            case 5:
                ((b) obj).getClass();
                ((eca) obj3).a((iz2) obj2);
                return iicVar;
            case 6:
                rk6.f.post(new l1(18, (b85) obj3, (qk6) obj2, (Bitmap) obj));
                return iicVar;
            case 7:
                bb5 bb5Var = (bb5) obj3;
                y68 y68Var = (y68) obj2;
                String str = (String) obj;
                str.getClass();
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                while (i2 < length) {
                    char cCharAt = str.charAt(i2);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i2++;
                }
                String strF0 = sob.f0(6, sb.toString());
                y68Var.setValue(strF0);
                if (strF0.length() == 6) {
                    Map mapSingletonMap = Collections.singletonMap("code", tn6.c(strF0));
                    mapSingletonMap.getClass();
                    bb5Var.invoke("enter_transfer_code", mapSingletonMap);
                }
                return iicVar;
            case 8:
                wx6 wx6Var = (wx6) obj2;
                y65 y65VarP = ((rbc) obj3).p(((Integer) obj).intValue());
                int i3 = y65VarP.a;
                List list = y65VarP.b;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i4 = 0;
                while (i2 < size) {
                    int i5 = (int) ((dj5) list.get(i2)).a;
                    arrayList.add(new lr8(Integer.valueOf(i3), new bd3(wx6Var.a(i4, i5))));
                    i3++;
                    i4 += i5;
                    i2++;
                }
                return arrayList;
            case 9:
                wx6 wx6Var2 = (wx6) obj3;
                vx6 vx6Var = (vx6) obj2;
                int iIntValue = ((Integer) obj).intValue();
                rbc rbcVar = (rbc) wx6Var2.f;
                int i6 = rbcVar.b;
                int iU = rbcVar.U(iIntValue);
                return vx6Var.A0(iIntValue, 0, iU, vx6Var.d, wx6Var2.a(0, iU));
            case 10:
                ((pi5) obj3).g(((Number) ((yr) obj).e()).floatValue());
                ((zy6) obj2).c.invoke();
                return iicVar;
            case 11:
                t07 t07Var = (t07) obj3;
                t07Var.c.i(obj2);
                return new ip(16, t07Var, obj2);
            case 12:
                return new t07((e9a) obj3, (Map) obj, (a9a) obj2);
            case 13:
                p09 p09Var = (p09) obj3;
                l17 l17Var = (l17) obj2;
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                uv6 uv6VarB = o09Var.b();
                if (uv6VarB != null) {
                    l17Var.I1 = uv6VarB;
                }
                o09.l(o09Var, p09Var, c28.m(0, 0, p09Var));
                return iicVar;
            case 14:
                o09 o09Var2 = (o09) obj;
                ArrayList arrayListG = yue.g((List) obj3, (ma5) ((im1) obj2).b);
                if (arrayListG != null) {
                    int size2 = arrayListG.size();
                    while (i2 < size2) {
                        lr8 lr8Var = (lr8) arrayListG.get(i2);
                        p09 p09Var2 = (p09) lr8Var.a;
                        ma5 ma5Var = (ma5) lr8Var.b;
                        o09.l(o09Var2, p09Var2, ma5Var != null ? ((pa6) ma5Var.invoke()).a : 0L);
                        i2++;
                    }
                }
                return iicVar;
            case 15:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.b(((Number) ((ma5) obj2).invoke()).floatValue() * ((Number) ((yr) obj3).e()).floatValue());
                return iicVar;
            case 16:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) obj3;
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                if (((Boolean) ((y68) obj2).getValue()).booleanValue()) {
                    animatedImageDrawable.setBounds(0, 0, qr7.o(Float.intBitsToFloat((int) (pc4Var.f() >> 32))), qr7.o(Float.intBitsToFloat((int) (pc4Var.f() & 4294967295L))));
                    animatedImageDrawable.draw(dk.a(pc4Var.p0().B()));
                }
                return iicVar;
            case 17:
                return MFAReducersKt.handleAdditionalPrimaryAuthRequired$lambda$1((IB2BAuthDataWithMFA) obj3, (List) obj2, (B2BUIState) obj);
            case 18:
                ns2 ns2Var = (ns2) obj;
                ns2Var.getClass();
                ns2.a(ns2Var, "key", ((KSerializer) obj3).getDescriptor());
                ns2.a(ns2Var, "value", ((KSerializer) obj2).getDescriptor());
                return iicVar;
            case 19:
                p09 p09Var3 = (p09) obj3;
                o09 o09Var3 = (o09) obj;
                o09Var3.getClass();
                o09.v(o09Var3, p09Var3, c28.m(0, 0, p09Var3), ((ns7) obj2).C1, 2);
                return iicVar;
            case 20:
                yr yrVar = (yr) obj2;
                fw9 fw9Var2 = (fw9) obj;
                float fK = ((mbb) ((w4b) obj3).d.k).k();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (fw9Var2.D1 & 4294967295L));
                if (!Float.isNaN(fK) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                    float fFloatValue = ((Number) yrVar.e()).floatValue();
                    fw9Var2.m(a08.d(fw9Var2, fFloatValue));
                    fw9Var2.n(a08.e(fw9Var2, fFloatValue));
                    fw9Var2.v(icf.a(0.5f, (fK + fIntBitsToFloat) / fIntBitsToFloat));
                }
                return iicVar;
            case 21:
                csa csaVar = (csa) obj;
                r48.n((w58) obj3, (jsa) obj2, csaVar, 0, csaVar.f.a.a.b.length());
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((v48) obj3).c.add(new s48((nua) obj2, obj));
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                v48 v48Var = (v48) obj2;
                if (((Set) obj3).contains(obj)) {
                    q68 q68Var = v48Var.b;
                    r68 r68Var = v48Var.d;
                    Object objG = q68Var.g(obj);
                    if (objG != null) {
                        if (objG instanceof r68) {
                            r68 r68Var2 = (r68) objG;
                            Object[] objArr = r68Var2.b;
                            long[] jArr = r68Var2.a;
                            int length2 = jArr.length - 2;
                            if (length2 >= 0) {
                                int i7 = 0;
                                while (true) {
                                    long j = jArr[i7];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                        for (int i9 = 0; i9 < i8; i9++) {
                                            if ((255 & j) < 128) {
                                                r68Var.a((nua) objArr[(i7 << 3) + i9]);
                                            }
                                            j >>= 8;
                                        }
                                        if (i8 == 8) {
                                            if (i7 != length2) {
                                                i7++;
                                            }
                                        }
                                    } else if (i7 != length2) {
                                        i7++;
                                    }
                                }
                            }
                        } else {
                            r68Var.a((nua) objG);
                        }
                    }
                }
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                List list2 = (List) obj2;
                bc8 bc8Var = (bc8) obj;
                bc8Var.getClass();
                String str2 = bc8Var.c;
                if (str2.equals(((bc8) obj3).c)) {
                    z = false;
                } else if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((bc8) it.next()).c.equals(str2)) {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return OTPConfirmationScreen.Content$lambda$7$lambda$6((OTPConfirmationScreenViewModel) obj3, (StytchProductConfig) obj2, (String) obj);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                rh8 rh8Var = (rh8) obj3;
                p09 p09Var4 = (p09) obj2;
                o09 o09Var4 = (o09) obj;
                boolean z2 = rh8Var.E1;
                float f = rh8Var.C1;
                if (z2) {
                    o09.m(o09Var4, p09Var4, o09Var4.z0(f), o09Var4.z0(rh8Var.D1));
                } else {
                    o09Var4.j(0.0f, o09Var4.z0(f), o09Var4.z0(rh8Var.D1), p09Var4);
                }
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                uh8 uh8Var = (uh8) obj3;
                p09 p09Var5 = (p09) obj2;
                o09 o09Var5 = (o09) obj;
                long j2 = ((pa6) uh8Var.C1.invoke(o09Var5)).a;
                if (uh8Var.D1) {
                    o09.o(o09Var5, p09Var5, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                } else {
                    o09.u(o09Var5, p09Var5, (int) (j2 >> 32), (int) (j2 & 4294967295L), null, 12);
                }
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ek8 ek8Var = (ek8) obj3;
                String str3 = (String) obj;
                if (rg6.d(ek8Var.e(), (lz2) obj2)) {
                    if (str3 != null) {
                        nk8.b.getClass();
                        nk8VarG = dy6.g(str3);
                        if (nk8VarG == null) {
                            nk8VarG = ek8Var.b;
                        }
                    } else {
                        nk8VarG = ek8Var.b;
                    }
                    Integer num2 = (Integer) ek8Var.h.get(nk8VarG);
                    ek8Var.j(nk8VarG, num2 != null ? num2.intValue() : 0);
                }
                return iicVar;
            default:
                dq8 dq8Var = (dq8) obj3;
                p09 p09Var6 = (p09) obj2;
                o09 o09Var6 = (o09) obj;
                boolean z3 = dq8Var.G1;
                float f2 = dq8Var.C1;
                if (z3) {
                    o09.m(o09Var6, p09Var6, o09Var6.z0(f2), o09Var6.z0(dq8Var.D1));
                } else {
                    o09Var6.j(0.0f, o09Var6.z0(f2), o09Var6.z0(dq8Var.D1), p09Var6);
                }
                return iicVar;
        }
    }

    public /* synthetic */ e86(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
