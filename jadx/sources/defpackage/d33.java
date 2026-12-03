package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d33 implements bb5 {
    public final /* synthetic */ int a;

    public /* synthetic */ d33(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        List list;
        y12 y12VarG;
        b bVarG;
        y12 y12VarG2;
        b bVarG2;
        String str;
        int i = this.a;
        String str2 = "";
        List list2 = bn4.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    w50 w50Var = w50.a;
                    Modifier modifierL = m8b.l(r08.b, 20.0f);
                    y68 y68Var = azc.a;
                    w50Var.c("globe", modifierL, azc.b(qv2.c(0.3f, qv2.b), tcf.d(4287731619L)), qc5Var, 24630);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                }
                return iicVar;
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (!qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                }
                return iicVar;
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer4;
                if (qc5Var4.V(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    c5c.d(ou6.h0.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var4, 0, 0, 262142);
                } else {
                    qc5Var4.Y();
                }
                return iicVar;
            case 4:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                qc5 qc5Var5 = (qc5) composer5;
                if (qc5Var5.V(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    c5c.d(ou6.g0.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var5, 0, 0, 262142);
                } else {
                    qc5Var5.Y();
                }
                return iicVar;
            case 5:
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                qc5 qc5Var6 = (qc5) composer6;
                if (qc5Var6.V(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    c5c.d(ou6.y.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var6, 0, 0, 262142);
                } else {
                    qc5Var6.Y();
                }
                return iicVar;
            case 6:
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                qc5 qc5Var7 = (qc5) composer7;
                if (qc5Var7.V(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    c5c.d(ou6.k.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var7, 0, 0, 262142);
                } else {
                    qc5Var7.Y();
                }
                return iicVar;
            case 7:
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                qc5 qc5Var8 = (qc5) composer8;
                if (qc5Var8.V(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    c5c.d(ou6.o.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var8, 0, 0, 262142);
                } else {
                    qc5Var8.Y();
                }
                return iicVar;
            case 8:
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                qc5 qc5Var9 = (qc5) composer9;
                if (qc5Var9.V(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    c5c.d(ou6.n.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var9, 0, 0, 262142);
                } else {
                    qc5Var9.Y();
                }
                return iicVar;
            case 9:
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                qc5 qc5Var10 = (qc5) composer10;
                if (qc5Var10.V(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    c5c.d(ou6.Y.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var10, 0, 0, 262142);
                } else {
                    qc5Var10.Y();
                }
                return iicVar;
            case 10:
                Composer composer11 = (Composer) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                qc5 qc5Var11 = (qc5) composer11;
                if (!qc5Var11.V(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    qc5Var11.Y();
                }
                return iicVar;
            case 11:
                Composer composer12 = (Composer) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                qc5 qc5Var12 = (qc5) composer12;
                if (qc5Var12.V(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    yue.b("Cancel", null, gdf.g(16.0d, 400.0d, qc5Var12), null, 0, false, 0, 0, null, qc5Var12, 6, 1018);
                } else {
                    qc5Var12.Y();
                }
                return iicVar;
            case 12:
                Composer composer13 = (Composer) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                qc5 qc5Var13 = (qc5) composer13;
                if (!qc5Var13.V(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    qc5Var13.Y();
                }
                return iicVar;
            case 13:
                Composer composer14 = (Composer) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                qc5 qc5Var14 = (qc5) composer14;
                if (qc5Var14.V(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    c5c.d(rad.a.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var14, 0, 0, 262142);
                } else {
                    qc5Var14.Y();
                }
                return iicVar;
            case 14:
                Composer composer15 = (Composer) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                qc5 qc5Var15 = (qc5) composer15;
                if (qc5Var15.V(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    c5c.d(rad.b.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var15, 0, 0, 262142);
                } else {
                    qc5Var15.Y();
                }
                return iicVar;
            case 15:
                Composer composer16 = (Composer) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                qc5 qc5Var16 = (qc5) composer16;
                if (qc5Var16.V(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    c5c.d(rad.c.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var16, 0, 0, 262142);
                } else {
                    qc5Var16.Y();
                }
                return iicVar;
            case 16:
                Composer composer17 = (Composer) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                qc5 qc5Var17 = (qc5) composer17;
                if (qc5Var17.V(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    c5c.d(rad.d.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var17, 0, 0, 262142);
                } else {
                    qc5Var17.Y();
                }
                return iicVar;
            case 17:
                Composer composer18 = (Composer) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                qc5 qc5Var18 = (qc5) composer18;
                if (!qc5Var18.V(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    qc5Var18.Y();
                }
                return iicVar;
            case 18:
                String str3 = (String) obj;
                Map map = (Map) obj2;
                str3.getClass();
                map.getClass();
                return eb3.L(str3, map);
            case 19:
                p73 p73Var = (p73) obj;
                p73Var.getClass();
                m92 m92VarF = r93.f(p73Var, (jn2) obj2);
                return tn6.c(m92VarF != null ? m92VarF.b : "character");
            case 20:
                p73 p73Var2 = (p73) obj;
                p73Var2.getClass();
                m92 m92VarF2 = r93.f(p73Var2, (jn2) obj2);
                return tn6.b(Integer.valueOf(m92VarF2 != null ? m92VarF2.e : 2));
            case 21:
                p73 p73Var3 = (p73) obj;
                p73Var3.getClass();
                m92 m92VarF3 = r93.f(p73Var3, (jn2) obj2);
                if (m92VarF3 != null && !m92VarF3.b.equals("character")) {
                    str2 = m92VarF3.g;
                }
                return tn6.c(str2);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                p73 p73Var4 = (p73) obj;
                p73Var4.getClass();
                jn2 jn2VarI = r93.i(p73Var4, (jn2) obj2);
                return tn6.b(Integer.valueOf(jn2VarI != null ? jn2VarI.b.g().i : 0));
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                p73 p73Var5 = (p73) obj;
                p73Var5.getClass();
                m92 m92VarF4 = r93.f(p73Var5, (jn2) obj2);
                return tn6.c(m92VarF4 != null ? m92VarF4.l : "");
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                p73 p73Var6 = (p73) obj;
                p73Var6.getClass();
                m92 m92VarF5 = r93.f(p73Var6, (jn2) obj2);
                return tn6.c(m92VarF5 != null ? m92VarF5.m : "");
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                p73 p73Var7 = (p73) obj;
                p73Var7.getClass();
                jn2 jn2VarI2 = r93.i(p73Var7, (jn2) obj2);
                if (jn2VarI2 != null && (list = jn2VarI2.c.e().c) != null) {
                    list2 = list;
                }
                ArrayList arrayList = new ArrayList(kv2.d(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Map mapSingletonMap = Collections.singletonMap("path", tn6.c(((bu1) it.next()).a.a));
                    mapSingletonMap.getClass();
                    arrayList.add(new c(mapSingletonMap));
                }
                return new a(arrayList);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                p73 p73Var8 = (p73) obj;
                p73Var8.getClass();
                jn2 jn2VarI3 = r93.i(p73Var8, (jn2) obj2);
                return tn6.a(Boolean.valueOf(jn2VarI3 != null ? jn2VarI3.c.e().b : false));
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                p73 p73Var9 = (p73) obj;
                p73Var9.getClass();
                jn2 jn2VarI4 = r93.i(p73Var9, (jn2) obj2);
                return (jn2VarI4 == null || (y12VarG = f22.g(jn2VarI4.c)) == null || (bVarG = y12VarG.a.g()) == null) ? new a(list2) : bVarG;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                p73 p73Var10 = (p73) obj;
                p73Var10.getClass();
                jn2 jn2VarI5 = r93.i(p73Var10, (jn2) obj2);
                return (jn2VarI5 == null || (y12VarG2 = f22.g(jn2VarI5.c)) == null || (bVarG2 = y12VarG2.b.g()) == null) ? new a(list2) : bVarG2;
            default:
                p73 p73Var11 = (p73) obj;
                p73Var11.getClass();
                m92 m92VarF6 = r93.f(p73Var11, (jn2) obj2);
                String strE = (String) p73Var11.a.S0.e;
                if (m92VarF6 != null) {
                    String str4 = m92VarF6.b;
                    if (!str4.equals("character")) {
                        if (m92VarF6.b()) {
                            vf2 vf2Var = m92VarF6.d;
                            if (str4.equals("character_pair")) {
                                Set set = lq2.l;
                                strE = naf.j(vf2Var);
                            } else if (!str4.equals("character_direct") || m92VarF6.i || vf2Var == null || (str = vf2Var.f) == null) {
                                Set set2 = lq2.l;
                                strE = naf.e(vf2Var);
                            } else {
                                if (str.length() <= 0) {
                                    str = null;
                                }
                                if (str != null) {
                                    strE = str;
                                } else {
                                    Set set3 = lq2.l;
                                    strE = naf.e(vf2Var);
                                }
                            }
                        } else {
                            strE = m92VarF6.c;
                        }
                    }
                }
                return tn6.c(strE);
        }
    }
}
