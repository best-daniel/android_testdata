package defpackage;

import android.app.NotificationManager;
import android.content.Intent;
import android.net.Uri;
import com.pickle.client.interpreter.binding.ServerDocumentRejection;
import com.pickle.client.protocol.account.AccountApiRequestError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eb3 {
    public static final Set a = x40.O(new String[]{"profile", "character", "miniAppTabs"});
    public static final Set b = x40.O(new String[]{"timer", "bgm"});
    public static final Set c = x40.O(new Integer[]{400, 403, 404, 410, 422});

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(p73 p73Var, LinkedHashMap linkedHashMap, kf3 kf3Var) {
        ka3 ka3Var;
        if (kf3Var instanceof ka3) {
            ka3Var = (ka3) kf3Var;
            int i = ka3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ka3Var.d = i - Integer.MIN_VALUE;
            } else {
                ka3Var = new ka3(kf3Var);
            }
        } else {
            ka3Var = new ka3(kf3Var);
        }
        Object objD = ka3Var.c;
        int i2 = ka3Var.d;
        if (i2 == 0) {
            mwc.g(objD);
            q7 q7Var = p73Var.a.Q;
            ka3Var.a = p73Var;
            ka3Var.b = linkedHashMap;
            ka3Var.d = 1;
            objD = q7Var.d("PUT", "api/character/settings", linkedHashMap, ka3Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            linkedHashMap = ka3Var.b;
            p73Var = ka3Var.a;
            mwc.g(objD);
        }
        jc6 jc6VarZ = Z((xwb) objD);
        if (!jc6VarZ.a) {
            return jc6VarZ;
        }
        p73Var.b(fn4.a, new t93(0, linkedHashMap));
        return jc6VarZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object B(p73 p73Var, String str, String str2, kf3 kf3Var) {
        la3 la3Var;
        if (kf3Var instanceof la3) {
            la3Var = (la3) kf3Var;
            int i = la3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                la3Var.b = i - Integer.MIN_VALUE;
            } else {
                la3Var = new la3(kf3Var);
            }
        } else {
            la3Var = new la3(kf3Var);
        }
        Object objQ = la3Var.a;
        int i2 = la3Var.b;
        if (i2 == 0) {
            mwc.g(objQ);
            q7 q7Var = p73Var.a.Q;
            la3Var.b = 1;
            objQ = q7Var.q(str, str2, la3Var);
            zh3 zh3Var = zh3.a;
            if (objQ == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objQ);
        }
        return Z((xwb) objQ);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object C(p73 p73Var, String str, String str2, String str3, String str4, kf3 kf3Var) {
        ma3 ma3Var;
        if (kf3Var instanceof ma3) {
            ma3Var = (ma3) kf3Var;
            int i = ma3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ma3Var.b = i - Integer.MIN_VALUE;
            } else {
                ma3Var = new ma3(kf3Var);
            }
        } else {
            ma3Var = new ma3(kf3Var);
        }
        Object objD = ma3Var.a;
        int i2 = ma3Var.b;
        if (i2 == 0) {
            mwc.g(objD);
            q7 q7Var = p73Var.a.Q;
            Map mapG = jq7.g(new lr8("kind", new ip6(str3)), new lr8("mode", new ip6(str4)));
            ma3Var.b = 1;
            q7Var.getClass();
            objD = q7Var.d("PUT", "api/integrations/" + str + "/" + str2 + "/permissions", mapG, ma3Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        return Z((xwb) objD);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object D(p73 p73Var, String str, String str2, kf3 kf3Var) {
        na3 na3Var;
        if (kf3Var instanceof na3) {
            na3Var = (na3) kf3Var;
            int i = na3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                na3Var.b = i - Integer.MIN_VALUE;
            } else {
                na3Var = new na3(kf3Var);
            }
        } else {
            na3Var = new na3(kf3Var);
        }
        Object objD = na3Var.a;
        int i2 = na3Var.b;
        if (i2 == 0) {
            mwc.g(objD);
            q7 q7Var = p73Var.a.Q;
            Map mapSingletonMap = Collections.singletonMap("audience", new ip6(str2));
            mapSingletonMap.getClass();
            na3Var.b = 1;
            q7Var.getClass();
            objD = q7Var.d("PUT", "api/character/sharing/connections/" + str, mapSingletonMap, na3Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        return Z((xwb) objD);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object E(p73 p73Var, String str, kf3 kf3Var) {
        oa3 oa3Var;
        if (kf3Var instanceof oa3) {
            oa3Var = (oa3) kf3Var;
            int i = oa3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                oa3Var.d = i - Integer.MIN_VALUE;
            } else {
                oa3Var = new oa3(kf3Var);
            }
        } else {
            oa3Var = new oa3(kf3Var);
        }
        Object objD = oa3Var.c;
        int i2 = oa3Var.d;
        if (i2 == 0) {
            mwc.g(objD);
            q7 q7Var = p73Var.a.Q;
            oa3Var.a = p73Var;
            oa3Var.b = str;
            oa3Var.d = 1;
            q7Var.getClass();
            Map mapSingletonMap = Collections.singletonMap("name", new ip6(str));
            mapSingletonMap.getClass();
            objD = q7Var.d("POST", "api/character", mapSingletonMap, oa3Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = oa3Var.b;
            p73Var = oa3Var.a;
            mwc.g(objD);
        }
        jc6 jc6VarZ = Z((xwb) objD);
        if (jc6VarZ.a) {
            p73Var.getClass();
            str.getClass();
            p73Var.j(new ad2(str, 13));
            mq1 mq1Var = p73Var.a.U0;
            String str2 = p73Var.c;
            mq1Var.getClass();
            str2.getClass();
            mq1Var.a.a(s4f.d("character.name", str2), str);
        }
        return jc6VarZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object F(p73 p73Var, LinkedHashMap linkedHashMap, kf3 kf3Var) {
        pa3 pa3Var;
        if (kf3Var instanceof pa3) {
            pa3Var = (pa3) kf3Var;
            int i = pa3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                pa3Var.b = i - Integer.MIN_VALUE;
            } else {
                pa3Var = new pa3(kf3Var);
            }
        } else {
            pa3Var = new pa3(kf3Var);
        }
        Object objD = pa3Var.a;
        int i2 = pa3Var.b;
        if (i2 == 0) {
            mwc.g(objD);
            q7 q7Var = p73Var.a.Q;
            pa3Var.b = 1;
            objD = q7Var.d("PUT", "api/notification-settings", linkedHashMap, pa3Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        return Z((xwb) objD);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object G(p73 p73Var, String str, kf3 kf3Var) {
        qa3 qa3Var;
        if (kf3Var instanceof qa3) {
            qa3Var = (qa3) kf3Var;
            int i = qa3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                qa3Var.d = i - Integer.MIN_VALUE;
            } else {
                qa3Var = new qa3(kf3Var);
            }
        } else {
            qa3Var = new qa3(kf3Var);
        }
        Object objD = qa3Var.c;
        int i2 = qa3Var.d;
        if (i2 == 0) {
            mwc.g(objD);
            q7 q7Var = p73Var.a.Q;
            qa3Var.a = p73Var;
            qa3Var.b = str;
            qa3Var.d = 1;
            q7Var.getClass();
            Map mapSingletonMap = Collections.singletonMap("voice", new ip6(str));
            mapSingletonMap.getClass();
            objD = q7Var.d("POST", "api/character", mapSingletonMap, qa3Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = qa3Var.b;
            p73Var = qa3Var.a;
            mwc.g(objD);
        }
        jc6 jc6VarZ = Z((xwb) objD);
        if (jc6VarZ.a) {
            p73Var.b(fn4.a, new ad2(str, 12));
        }
        return jc6VarZ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object H(p73 p73Var, String str, Map map, kf3 kf3Var) {
        ra3 ra3Var;
        List listB;
        String strE;
        List listB2;
        String strE2;
        List listB3;
        String strX;
        List<jp6> listB4;
        String strE3;
        Boolean boolF;
        String strX2;
        sq1 sq1VarA;
        if (kf3Var instanceof ra3) {
            ra3Var = (ra3) kf3Var;
            int i = ra3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ra3Var.e = i - Integer.MIN_VALUE;
            } else {
                ra3Var = new ra3(kf3Var);
            }
        } else {
            ra3Var = new ra3(kf3Var);
        }
        Object objM = ra3Var.d;
        int i2 = ra3Var.e;
        ArrayList arrayList = null;
        arrayList = null;
        char c2 = 1;
        if (i2 == 0) {
            mwc.g(objM);
            bca bcaVar = p73Var.A.b;
            q7 q7Var = p73Var.a.Q;
            gca gcaVarL = L(str, map);
            ra3Var.a = p73Var;
            ra3Var.b = str;
            ra3Var.c = map;
            ra3Var.e = 1;
            objM = M(bcaVar, q7Var, gcaVarL, ra3Var);
            zh3 zh3Var = zh3.a;
            if (objM == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = ra3Var.c;
            str = ra3Var.b;
            p73Var = ra3Var.a;
            mwc.g(objM);
        }
        b bVar = (b) objM;
        jp6.Companion.getClass();
        final jp6 jp6VarA = ep6.a(bVar);
        int iHashCode = str.hashCode();
        pt2 pt2Var = el5.b;
        final int i3 = 0;
        List<jp6> list = bn4.a;
        switch (iHashCode) {
            case -566235171:
                if (str.equals("scheduled-actions")) {
                    jp6 jp6VarH = jp6VarA.h("active");
                    if (jp6VarH == null || (listB = jp6VarH.b()) == null) {
                        listB = list;
                    }
                    jp6 jp6VarH2 = jp6VarA.h("paused");
                    if (jp6VarH2 != null && (listB2 = jp6VarH2.b()) != null) {
                        list = listB2;
                    }
                    ArrayList arrayListE0 = jv2.e0(listB, list);
                    p73Var.A.d.clear();
                    int size = arrayListE0.size();
                    while (i3 < size) {
                        Object obj = arrayListE0.get(i3);
                        i3++;
                        jp6 jp6VarH3 = ((jp6) obj).h("name");
                        if (jp6VarH3 != null && (strE = jp6VarH3.e()) != null) {
                            p73Var.A.d.put(strE, Boolean.TRUE);
                        }
                    }
                }
                return bVar;
            case -309425751:
                if (str.equals("profile")) {
                    String str2 = ((h73) p73Var.e.a.getValue()).l.b0;
                    p73Var.b(q2b.k(a2b.Z), new Function1() { // from class: s93
                        /* JADX WARN: Code duplicated, block: B:100:0x013c  */
                        /* JADX WARN: Code duplicated, block: B:103:0x0146  */
                        /* JADX WARN: Code duplicated, block: B:107:0x0153  */
                        /* JADX WARN: Code duplicated, block: B:110:0x015e  */
                        /* JADX WARN: Code duplicated, block: B:114:0x016b  */
                        /* JADX WARN: Code duplicated, block: B:117:0x0176  */
                        /* JADX WARN: Code duplicated, block: B:121:0x0183  */
                        /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
                        /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
                        /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
                        /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
                        /* JADX WARN: Code duplicated, block: B:68:0x00da  */
                        /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
                        /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
                        /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
                        /* JADX WARN: Code duplicated, block: B:79:0x0100  */
                        /* JADX WARN: Code duplicated, block: B:84:0x010d  */
                        /* JADX WARN: Code duplicated, block: B:86:0x0112  */
                        /* JADX WARN: Code duplicated, block: B:88:0x011a  */
                        /* JADX WARN: Code duplicated, block: B:93:0x0127  */
                        /* JADX WARN: Code duplicated, block: B:96:0x0132  */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            String strE4;
                            List<jp6> listB5;
                            String strE5;
                            String strE6;
                            String strE7;
                            String strE8;
                            jq1 jq1VarA;
                            String strE9;
                            String strE10;
                            String strE11;
                            String str3;
                            String strE12;
                            String str4;
                            jp6 jp6VarH4;
                            int iDoubleValue;
                            String strE13;
                            String str5;
                            String strE14;
                            String str6;
                            jp6 jp6VarH5;
                            String str7;
                            jp6 jp6VarH6;
                            double dDoubleValue;
                            jp6 jp6VarH7;
                            double dDoubleValue2;
                            jp6 jp6VarH8;
                            double dDoubleValue3;
                            Double dC;
                            Double dC2;
                            Double dC3;
                            String strE15;
                            jp6 jp6VarH9;
                            jp6 jp6VarH10;
                            Double dC4;
                            jp6 jp6VarH11;
                            Double dC5;
                            jp6 jp6VarH12;
                            String strE16;
                            String strE17;
                            int i4 = i3;
                            jp6 jp6Var = jp6VarA;
                            switch (i4) {
                                case 0:
                                    g73 g73Var = (g73) obj2;
                                    g73Var.getClass();
                                    jp6 jp6VarH13 = jp6Var.h("display_name");
                                    String str8 = (jp6VarH13 == null || (strE8 = jp6VarH13.e()) == null) ? "" : strE8;
                                    jp6 jp6VarH14 = jp6Var.h("avatar_url");
                                    String str9 = (jp6VarH14 == null || (strE7 = jp6VarH14.e()) == null) ? "" : strE7;
                                    jp6 jp6VarH15 = jp6Var.h("handle");
                                    if (jp6VarH15 == null || (strE4 = jp6VarH15.e()) == null) {
                                        strE4 = g73Var.c0;
                                    }
                                    String str10 = strE4;
                                    jp6 jp6VarH16 = jp6Var.h("bio");
                                    String str11 = (jp6VarH16 == null || (strE6 = jp6VarH16.e()) == null) ? "" : strE6;
                                    jp6 jp6VarH17 = jp6Var.h("links");
                                    if (jp6VarH17 == null || (listB5 = jp6VarH17.b()) == null) {
                                        listB5 = bn4.a;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (jp6 jp6Var2 : listB5) {
                                        hb9.Companion.getClass();
                                        hb9 hb9VarA = gb9.a(jp6Var2);
                                        if (hb9VarA != null) {
                                            arrayList2.add(hb9VarA);
                                        }
                                    }
                                    jp6 jp6VarH18 = jp6Var.h("profile_url");
                                    if (jp6VarH18 == null || (strE5 = jp6VarH18.e()) == null) {
                                        strE5 = g73Var.f0;
                                    }
                                    return g73.a(g73Var, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, str8, str10, str9, str11, strE5, arrayList2, null, null, null, null, null, -1, -132120577);
                                default:
                                    g73 g73Var2 = (g73) obj2;
                                    g73Var2.getClass();
                                    jp6 jp6VarH19 = jp6Var.h("body_kind");
                                    Integer numValueOf = null;
                                    String strE18 = jp6VarH19 != null ? jp6VarH19.e() : null;
                                    if (strE18 != null) {
                                        jq1.Companion.getClass();
                                        jq1VarA = iq1.a(strE18);
                                    } else {
                                        jq1VarA = g73Var2.p;
                                    }
                                    jp6 jp6VarH20 = jp6Var.h("avatar_url");
                                    String str12 = (jp6VarH20 == null || (strE17 = jp6VarH20.e()) == null) ? "" : strE17;
                                    String str13 = jq1VarA == jq1.CRITTER ? str12 : null;
                                    jp6 jp6VarH21 = jp6Var.h("voice");
                                    String str14 = (jp6VarH21 == null || (strE16 = jp6VarH21.e()) == null) ? "" : strE16;
                                    jp6 jp6VarH22 = jp6Var.h("jaum_glyph");
                                    if (jp6VarH22 == null || (strE9 = jp6VarH22.e()) == null) {
                                        strE9 = g73Var2.q;
                                    }
                                    String str15 = strE9;
                                    jp6 jp6VarH23 = jp6Var.h("jaum_material");
                                    if (jp6VarH23 == null || (strE10 = jp6VarH23.e()) == null) {
                                        strE10 = g73Var2.r;
                                    }
                                    String str16 = strE10;
                                    if (strE18 != null) {
                                        jp6 jp6VarH24 = jp6Var.h("jaum_color");
                                        if (jp6VarH24 == null || (strE11 = jp6VarH24.e()) == null) {
                                            str3 = "";
                                        }
                                        if (strE18 != null) {
                                            jp6VarH12 = jp6Var.h("solid_color");
                                            if (jp6VarH12 != null || (strE12 = jp6VarH12.e()) == null) {
                                                str4 = "";
                                            }
                                            if (strE18 != null) {
                                                jp6VarH11 = jp6Var.h("jaum_portrait_version");
                                                if (jp6VarH11 != null && (dC5 = jp6VarH11.c()) != null) {
                                                    numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                                }
                                            } else {
                                                numValueOf = g73Var2.x;
                                            }
                                            Integer num = numValueOf;
                                            jp6VarH4 = jp6Var.h("jars_remaining");
                                            if (jp6VarH4 != null || (dC4 = jp6VarH4.c()) == null) {
                                                iDoubleValue = g73Var2.w;
                                            } else {
                                                iDoubleValue = (int) dC4.doubleValue();
                                            }
                                            int i5 = iDoubleValue;
                                            if (strE18 != null) {
                                                jp6VarH10 = jp6Var.h("critter_species_name");
                                                if (jp6VarH10 != null || (strE13 = jp6VarH10.e()) == null) {
                                                    str5 = "";
                                                }
                                                if (strE18 != null) {
                                                    jp6VarH9 = jp6Var.h("critter_drawn_at");
                                                    if (jp6VarH9 != null || (strE14 = jp6VarH9.e()) == null) {
                                                        str6 = "";
                                                    }
                                                    jp6VarH5 = jp6Var.h("map_visibility");
                                                    if (jp6VarH5 != null || (strE15 = jp6VarH5.e()) == null) {
                                                        str7 = "";
                                                    } else {
                                                        str7 = strE15;
                                                    }
                                                    jp6VarH6 = jp6Var.h("roam_radius_m");
                                                    if (jp6VarH6 != null || (dC3 = jp6VarH6.c()) == null) {
                                                        dDoubleValue = g73Var2.z;
                                                    } else {
                                                        dDoubleValue = dC3.doubleValue();
                                                    }
                                                    double d = dDoubleValue;
                                                    jp6VarH7 = jp6Var.h("roam_radius_mi");
                                                    if (jp6VarH7 != null || (dC2 = jp6VarH7.c()) == null) {
                                                        dDoubleValue2 = g73Var2.A;
                                                    } else {
                                                        dDoubleValue2 = dC2.doubleValue();
                                                    }
                                                    double d2 = dDoubleValue2;
                                                    jp6VarH8 = jp6Var.h("outing_radius_m");
                                                    if (jp6VarH8 != null || (dC = jp6VarH8.c()) == null) {
                                                        dDoubleValue3 = g73Var2.B;
                                                    } else {
                                                        dDoubleValue3 = dC.doubleValue();
                                                    }
                                                    return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i5, num, str7, d, d2, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                                }
                                                strE14 = g73Var2.v;
                                                str6 = strE14;
                                                jp6VarH5 = jp6Var.h("map_visibility");
                                                if (jp6VarH5 != null) {
                                                    str7 = "";
                                                } else {
                                                    str7 = "";
                                                }
                                                jp6VarH6 = jp6Var.h("roam_radius_m");
                                                if (jp6VarH6 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d3 = dDoubleValue;
                                                jp6VarH7 = jp6Var.h("roam_radius_mi");
                                                if (jp6VarH7 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d4 = dDoubleValue2;
                                                jp6VarH8 = jp6Var.h("outing_radius_m");
                                                if (jp6VarH8 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i5, num, str7, d3, d4, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE13 = g73Var2.u;
                                            str5 = strE13;
                                            if (strE18 != null) {
                                                jp6VarH9 = jp6Var.h("critter_drawn_at");
                                                if (jp6VarH9 != null) {
                                                }
                                                str6 = "";
                                                jp6VarH5 = jp6Var.h("map_visibility");
                                                if (jp6VarH5 != null) {
                                                    str7 = "";
                                                } else {
                                                    str7 = "";
                                                }
                                                jp6VarH6 = jp6Var.h("roam_radius_m");
                                                if (jp6VarH6 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d5 = dDoubleValue;
                                                jp6VarH7 = jp6Var.h("roam_radius_mi");
                                                if (jp6VarH7 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d6 = dDoubleValue2;
                                                jp6VarH8 = jp6Var.h("outing_radius_m");
                                                if (jp6VarH8 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i5, num, str7, d5, d6, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE14 = g73Var2.v;
                                            str6 = strE14;
                                            jp6VarH5 = jp6Var.h("map_visibility");
                                            if (jp6VarH5 != null) {
                                                str7 = "";
                                            } else {
                                                str7 = "";
                                            }
                                            jp6VarH6 = jp6Var.h("roam_radius_m");
                                            if (jp6VarH6 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d7 = dDoubleValue;
                                            jp6VarH7 = jp6Var.h("roam_radius_mi");
                                            if (jp6VarH7 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d8 = dDoubleValue2;
                                            jp6VarH8 = jp6Var.h("outing_radius_m");
                                            if (jp6VarH8 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i5, num, str7, d7, d8, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE12 = g73Var2.t;
                                        str4 = strE12;
                                        if (strE18 != null) {
                                            jp6VarH11 = jp6Var.h("jaum_portrait_version");
                                            if (jp6VarH11 != null) {
                                                numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                            }
                                        } else {
                                            numValueOf = g73Var2.x;
                                        }
                                        Integer num2 = numValueOf;
                                        jp6VarH4 = jp6Var.h("jars_remaining");
                                        if (jp6VarH4 != null) {
                                            iDoubleValue = g73Var2.w;
                                        } else {
                                            iDoubleValue = g73Var2.w;
                                        }
                                        int i6 = iDoubleValue;
                                        if (strE18 != null) {
                                            jp6VarH10 = jp6Var.h("critter_species_name");
                                            if (jp6VarH10 != null) {
                                            }
                                            str5 = "";
                                            if (strE18 != null) {
                                                jp6VarH9 = jp6Var.h("critter_drawn_at");
                                                if (jp6VarH9 != null) {
                                                }
                                                str6 = "";
                                                jp6VarH5 = jp6Var.h("map_visibility");
                                                if (jp6VarH5 != null) {
                                                    str7 = "";
                                                } else {
                                                    str7 = "";
                                                }
                                                jp6VarH6 = jp6Var.h("roam_radius_m");
                                                if (jp6VarH6 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d9 = dDoubleValue;
                                                jp6VarH7 = jp6Var.h("roam_radius_mi");
                                                if (jp6VarH7 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d10 = dDoubleValue2;
                                                jp6VarH8 = jp6Var.h("outing_radius_m");
                                                if (jp6VarH8 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i6, num2, str7, d9, d10, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE14 = g73Var2.v;
                                            str6 = strE14;
                                            jp6VarH5 = jp6Var.h("map_visibility");
                                            if (jp6VarH5 != null) {
                                                str7 = "";
                                            } else {
                                                str7 = "";
                                            }
                                            jp6VarH6 = jp6Var.h("roam_radius_m");
                                            if (jp6VarH6 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d11 = dDoubleValue;
                                            jp6VarH7 = jp6Var.h("roam_radius_mi");
                                            if (jp6VarH7 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d12 = dDoubleValue2;
                                            jp6VarH8 = jp6Var.h("outing_radius_m");
                                            if (jp6VarH8 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i6, num2, str7, d11, d12, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE13 = g73Var2.u;
                                        str5 = strE13;
                                        if (strE18 != null) {
                                            jp6VarH9 = jp6Var.h("critter_drawn_at");
                                            if (jp6VarH9 != null) {
                                            }
                                            str6 = "";
                                            jp6VarH5 = jp6Var.h("map_visibility");
                                            if (jp6VarH5 != null) {
                                                str7 = "";
                                            } else {
                                                str7 = "";
                                            }
                                            jp6VarH6 = jp6Var.h("roam_radius_m");
                                            if (jp6VarH6 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d13 = dDoubleValue;
                                            jp6VarH7 = jp6Var.h("roam_radius_mi");
                                            if (jp6VarH7 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d14 = dDoubleValue2;
                                            jp6VarH8 = jp6Var.h("outing_radius_m");
                                            if (jp6VarH8 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i6, num2, str7, d13, d14, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE14 = g73Var2.v;
                                        str6 = strE14;
                                        jp6VarH5 = jp6Var.h("map_visibility");
                                        if (jp6VarH5 != null) {
                                            str7 = "";
                                        } else {
                                            str7 = "";
                                        }
                                        jp6VarH6 = jp6Var.h("roam_radius_m");
                                        if (jp6VarH6 != null) {
                                            dDoubleValue = g73Var2.z;
                                        } else {
                                            dDoubleValue = g73Var2.z;
                                        }
                                        double d15 = dDoubleValue;
                                        jp6VarH7 = jp6Var.h("roam_radius_mi");
                                        if (jp6VarH7 != null) {
                                            dDoubleValue2 = g73Var2.A;
                                        } else {
                                            dDoubleValue2 = g73Var2.A;
                                        }
                                        double d16 = dDoubleValue2;
                                        jp6VarH8 = jp6Var.h("outing_radius_m");
                                        if (jp6VarH8 != null) {
                                            dDoubleValue3 = g73Var2.B;
                                        } else {
                                            dDoubleValue3 = g73Var2.B;
                                        }
                                        return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i6, num2, str7, d15, d16, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                    }
                                    strE11 = g73Var2.s;
                                    str3 = strE11;
                                    if (strE18 != null) {
                                        jp6VarH12 = jp6Var.h("solid_color");
                                        if (jp6VarH12 != null) {
                                        }
                                        str4 = "";
                                        if (strE18 != null) {
                                            jp6VarH11 = jp6Var.h("jaum_portrait_version");
                                            if (jp6VarH11 != null) {
                                                numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                            }
                                        } else {
                                            numValueOf = g73Var2.x;
                                        }
                                        Integer num3 = numValueOf;
                                        jp6VarH4 = jp6Var.h("jars_remaining");
                                        if (jp6VarH4 != null) {
                                            iDoubleValue = g73Var2.w;
                                        } else {
                                            iDoubleValue = g73Var2.w;
                                        }
                                        int i7 = iDoubleValue;
                                        if (strE18 != null) {
                                            jp6VarH10 = jp6Var.h("critter_species_name");
                                            if (jp6VarH10 != null) {
                                            }
                                            str5 = "";
                                            if (strE18 != null) {
                                                jp6VarH9 = jp6Var.h("critter_drawn_at");
                                                if (jp6VarH9 != null) {
                                                }
                                                str6 = "";
                                                jp6VarH5 = jp6Var.h("map_visibility");
                                                if (jp6VarH5 != null) {
                                                    str7 = "";
                                                } else {
                                                    str7 = "";
                                                }
                                                jp6VarH6 = jp6Var.h("roam_radius_m");
                                                if (jp6VarH6 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d17 = dDoubleValue;
                                                jp6VarH7 = jp6Var.h("roam_radius_mi");
                                                if (jp6VarH7 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d18 = dDoubleValue2;
                                                jp6VarH8 = jp6Var.h("outing_radius_m");
                                                if (jp6VarH8 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i7, num3, str7, d17, d18, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE14 = g73Var2.v;
                                            str6 = strE14;
                                            jp6VarH5 = jp6Var.h("map_visibility");
                                            if (jp6VarH5 != null) {
                                                str7 = "";
                                            } else {
                                                str7 = "";
                                            }
                                            jp6VarH6 = jp6Var.h("roam_radius_m");
                                            if (jp6VarH6 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d19 = dDoubleValue;
                                            jp6VarH7 = jp6Var.h("roam_radius_mi");
                                            if (jp6VarH7 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d110 = dDoubleValue2;
                                            jp6VarH8 = jp6Var.h("outing_radius_m");
                                            if (jp6VarH8 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i7, num3, str7, d19, d110, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE13 = g73Var2.u;
                                        str5 = strE13;
                                        if (strE18 != null) {
                                            jp6VarH9 = jp6Var.h("critter_drawn_at");
                                            if (jp6VarH9 != null) {
                                            }
                                            str6 = "";
                                            jp6VarH5 = jp6Var.h("map_visibility");
                                            if (jp6VarH5 != null) {
                                                str7 = "";
                                            } else {
                                                str7 = "";
                                            }
                                            jp6VarH6 = jp6Var.h("roam_radius_m");
                                            if (jp6VarH6 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d111 = dDoubleValue;
                                            jp6VarH7 = jp6Var.h("roam_radius_mi");
                                            if (jp6VarH7 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d112 = dDoubleValue2;
                                            jp6VarH8 = jp6Var.h("outing_radius_m");
                                            if (jp6VarH8 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i7, num3, str7, d111, d112, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE14 = g73Var2.v;
                                        str6 = strE14;
                                        jp6VarH5 = jp6Var.h("map_visibility");
                                        if (jp6VarH5 != null) {
                                            str7 = "";
                                        } else {
                                            str7 = "";
                                        }
                                        jp6VarH6 = jp6Var.h("roam_radius_m");
                                        if (jp6VarH6 != null) {
                                            dDoubleValue = g73Var2.z;
                                        } else {
                                            dDoubleValue = g73Var2.z;
                                        }
                                        double d113 = dDoubleValue;
                                        jp6VarH7 = jp6Var.h("roam_radius_mi");
                                        if (jp6VarH7 != null) {
                                            dDoubleValue2 = g73Var2.A;
                                        } else {
                                            dDoubleValue2 = g73Var2.A;
                                        }
                                        double d114 = dDoubleValue2;
                                        jp6VarH8 = jp6Var.h("outing_radius_m");
                                        if (jp6VarH8 != null) {
                                            dDoubleValue3 = g73Var2.B;
                                        } else {
                                            dDoubleValue3 = g73Var2.B;
                                        }
                                        return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i7, num3, str7, d113, d114, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                    }
                                    strE12 = g73Var2.t;
                                    str4 = strE12;
                                    if (strE18 != null) {
                                        jp6VarH11 = jp6Var.h("jaum_portrait_version");
                                        if (jp6VarH11 != null) {
                                            numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                        }
                                    } else {
                                        numValueOf = g73Var2.x;
                                    }
                                    Integer num4 = numValueOf;
                                    jp6VarH4 = jp6Var.h("jars_remaining");
                                    if (jp6VarH4 != null) {
                                        iDoubleValue = g73Var2.w;
                                    } else {
                                        iDoubleValue = g73Var2.w;
                                    }
                                    int i8 = iDoubleValue;
                                    if (strE18 != null) {
                                        jp6VarH10 = jp6Var.h("critter_species_name");
                                        if (jp6VarH10 != null) {
                                        }
                                        str5 = "";
                                        if (strE18 != null) {
                                            jp6VarH9 = jp6Var.h("critter_drawn_at");
                                            if (jp6VarH9 != null) {
                                            }
                                            str6 = "";
                                            jp6VarH5 = jp6Var.h("map_visibility");
                                            if (jp6VarH5 != null) {
                                                str7 = "";
                                            } else {
                                                str7 = "";
                                            }
                                            jp6VarH6 = jp6Var.h("roam_radius_m");
                                            if (jp6VarH6 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d115 = dDoubleValue;
                                            jp6VarH7 = jp6Var.h("roam_radius_mi");
                                            if (jp6VarH7 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d116 = dDoubleValue2;
                                            jp6VarH8 = jp6Var.h("outing_radius_m");
                                            if (jp6VarH8 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i8, num4, str7, d115, d116, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE14 = g73Var2.v;
                                        str6 = strE14;
                                        jp6VarH5 = jp6Var.h("map_visibility");
                                        if (jp6VarH5 != null) {
                                            str7 = "";
                                        } else {
                                            str7 = "";
                                        }
                                        jp6VarH6 = jp6Var.h("roam_radius_m");
                                        if (jp6VarH6 != null) {
                                            dDoubleValue = g73Var2.z;
                                        } else {
                                            dDoubleValue = g73Var2.z;
                                        }
                                        double d117 = dDoubleValue;
                                        jp6VarH7 = jp6Var.h("roam_radius_mi");
                                        if (jp6VarH7 != null) {
                                            dDoubleValue2 = g73Var2.A;
                                        } else {
                                            dDoubleValue2 = g73Var2.A;
                                        }
                                        double d118 = dDoubleValue2;
                                        jp6VarH8 = jp6Var.h("outing_radius_m");
                                        if (jp6VarH8 != null) {
                                            dDoubleValue3 = g73Var2.B;
                                        } else {
                                            dDoubleValue3 = g73Var2.B;
                                        }
                                        return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i8, num4, str7, d117, d118, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                    }
                                    strE13 = g73Var2.u;
                                    str5 = strE13;
                                    if (strE18 != null) {
                                        jp6VarH9 = jp6Var.h("critter_drawn_at");
                                        if (jp6VarH9 != null) {
                                        }
                                        str6 = "";
                                        jp6VarH5 = jp6Var.h("map_visibility");
                                        if (jp6VarH5 != null) {
                                            str7 = "";
                                        } else {
                                            str7 = "";
                                        }
                                        jp6VarH6 = jp6Var.h("roam_radius_m");
                                        if (jp6VarH6 != null) {
                                            dDoubleValue = g73Var2.z;
                                        } else {
                                            dDoubleValue = g73Var2.z;
                                        }
                                        double d119 = dDoubleValue;
                                        jp6VarH7 = jp6Var.h("roam_radius_mi");
                                        if (jp6VarH7 != null) {
                                            dDoubleValue2 = g73Var2.A;
                                        } else {
                                            dDoubleValue2 = g73Var2.A;
                                        }
                                        double d1110 = dDoubleValue2;
                                        jp6VarH8 = jp6Var.h("outing_radius_m");
                                        if (jp6VarH8 != null) {
                                            dDoubleValue3 = g73Var2.B;
                                        } else {
                                            dDoubleValue3 = g73Var2.B;
                                        }
                                        return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i8, num4, str7, d119, d1110, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                    }
                                    strE14 = g73Var2.v;
                                    str6 = strE14;
                                    jp6VarH5 = jp6Var.h("map_visibility");
                                    if (jp6VarH5 != null) {
                                        str7 = "";
                                    } else {
                                        str7 = "";
                                    }
                                    jp6VarH6 = jp6Var.h("roam_radius_m");
                                    if (jp6VarH6 != null) {
                                        dDoubleValue = g73Var2.z;
                                    } else {
                                        dDoubleValue = g73Var2.z;
                                    }
                                    double d1111 = dDoubleValue;
                                    jp6VarH7 = jp6Var.h("roam_radius_mi");
                                    if (jp6VarH7 != null) {
                                        dDoubleValue2 = g73Var2.A;
                                    } else {
                                        dDoubleValue2 = g73Var2.A;
                                    }
                                    double d1112 = dDoubleValue2;
                                    jp6VarH8 = jp6Var.h("outing_radius_m");
                                    if (jp6VarH8 != null) {
                                        dDoubleValue3 = g73Var2.B;
                                    } else {
                                        dDoubleValue3 = g73Var2.B;
                                    }
                                    return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str12, str13, str14, jq1VarA, str15, str16, str3, str4, str5, str6, i8, num4, str7, d1111, d1112, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                            }
                        }
                    });
                    V(p73Var, str2);
                    return bVar;
                }
                return bVar;
            case 2159059:
                if (str.equals("handoffs")) {
                    jp6 jp6VarH4 = jp6VarA.h("items");
                    if (jp6VarH4 != null && (listB3 = jp6VarH4.b()) != null) {
                        list = listB3;
                    }
                    p73Var.A.c.clear();
                    for (jp6 jp6Var : list) {
                        jp6 jp6VarH5 = jp6Var.h("name");
                        if (jp6VarH5 != null && (strE2 = jp6VarH5.e()) != null) {
                            jp6 jp6VarH6 = jp6Var.h("state");
                            String strE4 = jp6VarH6 != null ? jp6VarH6.e() : null;
                            pt2Var.getClass();
                            el5 el5VarL = pt2.l(strE4);
                            if (el5VarL != null) {
                                p73Var.A.c.put(strE2, el5VarL);
                            }
                        }
                    }
                }
                return bVar;
            case 397376342:
                if (str.equals("scheduled-action") && (strX = X("name", map)) != null) {
                    LinkedHashMap linkedHashMap = p73Var.A.d;
                    jp6 jp6VarH7 = jp6VarA.h("registered_at");
                    linkedHashMap.put(strX, Boolean.valueOf((jp6VarH7 == null || jp6VarH7.equals(fp6.a)) ? false : true));
                    return bVar;
                }
                return bVar;
            case 472407272:
                if (str.equals("miniAppTabs") && !p73Var.H) {
                    ArrayList arrayList2 = new ArrayList();
                    jp6 jp6VarH8 = jp6VarA.h("tabs");
                    if (jp6VarH8 != null && (listB4 = jp6VarH8.b()) != null) {
                        for (jp6 jp6Var2 : listB4) {
                            if (arrayList2.size() < 20) {
                                jp6 jp6VarH9 = jp6Var2.h("id");
                                if (jp6VarH9 != null && (strE3 = jp6VarH9.e()) != null) {
                                    kp9 kp9Var = ks1.f;
                                    if (l5f.b(strE3)) {
                                        if (!arrayList2.isEmpty()) {
                                            int size2 = arrayList2.size();
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 < size2) {
                                                    Object obj2 = arrayList2.get(i4);
                                                    i4++;
                                                    if (((zy7) obj2).a.equals(strE3)) {
                                                    }
                                                }
                                            }
                                        }
                                        jp6 jp6VarH10 = jp6Var2.h("title");
                                        String strE5 = yif.e(jp6VarH10 != null ? jp6VarH10.e() : null);
                                        jp6 jp6VarH11 = jp6Var2.h("icon");
                                        String strD = yif.d(jp6VarH11 != null ? jp6VarH11.e() : null);
                                        jp6 jp6VarH12 = jp6Var2.h("dot");
                                        arrayList2.add(new zy7(strE3, strE5, strD, (jp6VarH12 == null || (boolF = jp6VarH12.f()) == null) ? false : boolF.booleanValue()));
                                    }
                                }
                            } else {
                                arrayList = arrayList2;
                            }
                        }
                        arrayList = arrayList2;
                    }
                    if (arrayList != null) {
                        lha lhaVar = p73Var.a.r0;
                        lhaVar.getClass();
                        ny7 ny7Var = lhaVar.b;
                        List list2 = (List) ny7Var.b;
                        if (list2 != null) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            int size3 = arrayList.size();
                            int i5 = 0;
                            while (i5 < size3) {
                                Object obj3 = arrayList.get(i5);
                                i5++;
                                linkedHashSet.add(((zy7) obj3).a());
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj4 : list2) {
                                String str3 = (String) obj4;
                                str3.getClass();
                                if (zob.t(str3, "mini-app:", false)) {
                                    kp9 kp9Var2 = ks1.f;
                                    if (!l5f.b(sob.S(str3, "mini-app:")) || linkedHashSet.contains(str3)) {
                                    }
                                }
                                arrayList3.add(obj4);
                            }
                            if (!arrayList3.equals(list2)) {
                                ny7Var.F(arrayList3);
                            }
                        }
                        lhaVar.Z(arrayList);
                        return bVar;
                    }
                }
                return bVar;
            case 692806304:
                if (str.equals("handoff") && (strX2 = X("name", map)) != null) {
                    jp6 jp6VarH13 = jp6VarA.h("state");
                    String strE6 = jp6VarH13 != null ? jp6VarH13.e() : null;
                    pt2Var.getClass();
                    el5 el5VarL2 = pt2.l(strE6);
                    if (el5VarL2 != null) {
                        p73Var.A.c.put(strX2, el5VarL2);
                        return bVar;
                    }
                }
                return bVar;
            case 1564195625:
                if (str.equals("character")) {
                    jp6 jp6VarH14 = jp6VarA.h("name");
                    String strE7 = jp6VarH14 != null ? jp6VarH14.e() : null;
                    if (strE7 != null && strE7.length() != 0) {
                        p73Var.getClass();
                        p73Var.j(new ad2(strE7, 13));
                        mq1 mq1Var = p73Var.a.U0;
                        String str4 = p73Var.c;
                        mq1Var.getClass();
                        str4.getClass();
                        mq1Var.a.a(s4f.d("character.name", str4), strE7);
                        jp6 jp6VarH15 = jp6VarA.h("status");
                        if (jp6VarH15 != null) {
                            rq1 rq1Var = sq1.Companion;
                            rq1Var.getClass();
                            Map mapD = jp6VarH15.d();
                            if (mapD != null) {
                                rq1Var.getClass();
                                sq1VarA = rq1.a(mapD);
                            } else {
                                sq1VarA = null;
                            }
                            if (sq1VarA != null) {
                                b(p73Var, sq1VarA);
                            }
                        }
                        a2b a2bVar = jp6VarA.h("body_kind") != null ? a2b.y1 : null;
                        Set setK = a2bVar != null ? q2b.k(a2bVar) : fn4.a;
                        final char c3 = c2 == true ? 1 : 0;
                        p73Var.b(setK, new Function1() { // from class: s93
                            /* JADX WARN: Code duplicated, block: B:100:0x013c  */
                            /* JADX WARN: Code duplicated, block: B:103:0x0146  */
                            /* JADX WARN: Code duplicated, block: B:107:0x0153  */
                            /* JADX WARN: Code duplicated, block: B:110:0x015e  */
                            /* JADX WARN: Code duplicated, block: B:114:0x016b  */
                            /* JADX WARN: Code duplicated, block: B:117:0x0176  */
                            /* JADX WARN: Code duplicated, block: B:121:0x0183  */
                            /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
                            /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
                            /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
                            /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
                            /* JADX WARN: Code duplicated, block: B:68:0x00da  */
                            /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
                            /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
                            /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
                            /* JADX WARN: Code duplicated, block: B:79:0x0100  */
                            /* JADX WARN: Code duplicated, block: B:84:0x010d  */
                            /* JADX WARN: Code duplicated, block: B:86:0x0112  */
                            /* JADX WARN: Code duplicated, block: B:88:0x011a  */
                            /* JADX WARN: Code duplicated, block: B:93:0x0127  */
                            /* JADX WARN: Code duplicated, block: B:96:0x0132  */
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                String strE8;
                                List<jp6> listB5;
                                String strE9;
                                String strE10;
                                String strE11;
                                String strE12;
                                jq1 jq1VarA;
                                String strE13;
                                String strE14;
                                String strE15;
                                String str5;
                                String strE16;
                                String str6;
                                jp6 jp6VarH16;
                                int iDoubleValue;
                                String strE17;
                                String str7;
                                String strE18;
                                String str8;
                                jp6 jp6VarH17;
                                String str9;
                                jp6 jp6VarH18;
                                double dDoubleValue;
                                jp6 jp6VarH19;
                                double dDoubleValue2;
                                jp6 jp6VarH20;
                                double dDoubleValue3;
                                Double dC;
                                Double dC2;
                                Double dC3;
                                String strE19;
                                jp6 jp6VarH21;
                                jp6 jp6VarH110;
                                Double dC4;
                                jp6 jp6VarH111;
                                Double dC5;
                                jp6 jp6VarH112;
                                String strE110;
                                String strE111;
                                int i6 = c3;
                                jp6 jp6Var3 = jp6VarA;
                                switch (i6) {
                                    case 0:
                                        g73 g73Var = (g73) obj5;
                                        g73Var.getClass();
                                        jp6 jp6VarH113 = jp6Var3.h("display_name");
                                        String str10 = (jp6VarH113 == null || (strE12 = jp6VarH113.e()) == null) ? "" : strE12;
                                        jp6 jp6VarH114 = jp6Var3.h("avatar_url");
                                        String str11 = (jp6VarH114 == null || (strE11 = jp6VarH114.e()) == null) ? "" : strE11;
                                        jp6 jp6VarH115 = jp6Var3.h("handle");
                                        if (jp6VarH115 == null || (strE8 = jp6VarH115.e()) == null) {
                                            strE8 = g73Var.c0;
                                        }
                                        String str12 = strE8;
                                        jp6 jp6VarH116 = jp6Var3.h("bio");
                                        String str13 = (jp6VarH116 == null || (strE10 = jp6VarH116.e()) == null) ? "" : strE10;
                                        jp6 jp6VarH117 = jp6Var3.h("links");
                                        if (jp6VarH117 == null || (listB5 = jp6VarH117.b()) == null) {
                                            listB5 = bn4.a;
                                        }
                                        ArrayList arrayList4 = new ArrayList();
                                        for (jp6 jp6Var4 : listB5) {
                                            hb9.Companion.getClass();
                                            hb9 hb9VarA = gb9.a(jp6Var4);
                                            if (hb9VarA != null) {
                                                arrayList4.add(hb9VarA);
                                            }
                                        }
                                        jp6 jp6VarH118 = jp6Var3.h("profile_url");
                                        if (jp6VarH118 == null || (strE9 = jp6VarH118.e()) == null) {
                                            strE9 = g73Var.f0;
                                        }
                                        return g73.a(g73Var, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, str10, str12, str11, str13, strE9, arrayList4, null, null, null, null, null, -1, -132120577);
                                    default:
                                        g73 g73Var2 = (g73) obj5;
                                        g73Var2.getClass();
                                        jp6 jp6VarH119 = jp6Var3.h("body_kind");
                                        Integer numValueOf = null;
                                        String strE112 = jp6VarH119 != null ? jp6VarH119.e() : null;
                                        if (strE112 != null) {
                                            jq1.Companion.getClass();
                                            jq1VarA = iq1.a(strE112);
                                        } else {
                                            jq1VarA = g73Var2.p;
                                        }
                                        jp6 jp6VarH22 = jp6Var3.h("avatar_url");
                                        String str14 = (jp6VarH22 == null || (strE111 = jp6VarH22.e()) == null) ? "" : strE111;
                                        String str15 = jq1VarA == jq1.CRITTER ? str14 : null;
                                        jp6 jp6VarH23 = jp6Var3.h("voice");
                                        String str16 = (jp6VarH23 == null || (strE110 = jp6VarH23.e()) == null) ? "" : strE110;
                                        jp6 jp6VarH24 = jp6Var3.h("jaum_glyph");
                                        if (jp6VarH24 == null || (strE13 = jp6VarH24.e()) == null) {
                                            strE13 = g73Var2.q;
                                        }
                                        String str17 = strE13;
                                        jp6 jp6VarH25 = jp6Var3.h("jaum_material");
                                        if (jp6VarH25 == null || (strE14 = jp6VarH25.e()) == null) {
                                            strE14 = g73Var2.r;
                                        }
                                        String str18 = strE14;
                                        if (strE112 != null) {
                                            jp6 jp6VarH26 = jp6Var3.h("jaum_color");
                                            if (jp6VarH26 == null || (strE15 = jp6VarH26.e()) == null) {
                                                str5 = "";
                                            }
                                            if (strE112 != null) {
                                                jp6VarH112 = jp6Var3.h("solid_color");
                                                if (jp6VarH112 != null || (strE16 = jp6VarH112.e()) == null) {
                                                    str6 = "";
                                                }
                                                if (strE112 != null) {
                                                    jp6VarH111 = jp6Var3.h("jaum_portrait_version");
                                                    if (jp6VarH111 != null && (dC5 = jp6VarH111.c()) != null) {
                                                        numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                                    }
                                                } else {
                                                    numValueOf = g73Var2.x;
                                                }
                                                Integer num4 = numValueOf;
                                                jp6VarH16 = jp6Var3.h("jars_remaining");
                                                if (jp6VarH16 != null || (dC4 = jp6VarH16.c()) == null) {
                                                    iDoubleValue = g73Var2.w;
                                                } else {
                                                    iDoubleValue = (int) dC4.doubleValue();
                                                }
                                                int i8 = iDoubleValue;
                                                if (strE112 != null) {
                                                    jp6VarH110 = jp6Var3.h("critter_species_name");
                                                    if (jp6VarH110 != null || (strE17 = jp6VarH110.e()) == null) {
                                                        str7 = "";
                                                    }
                                                    if (strE112 != null) {
                                                        jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                                        if (jp6VarH21 != null || (strE18 = jp6VarH21.e()) == null) {
                                                            str8 = "";
                                                        }
                                                        jp6VarH17 = jp6Var3.h("map_visibility");
                                                        if (jp6VarH17 != null || (strE19 = jp6VarH17.e()) == null) {
                                                            str9 = "";
                                                        } else {
                                                            str9 = strE19;
                                                        }
                                                        jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                        if (jp6VarH18 != null || (dC3 = jp6VarH18.c()) == null) {
                                                            dDoubleValue = g73Var2.z;
                                                        } else {
                                                            dDoubleValue = dC3.doubleValue();
                                                        }
                                                        double d1111 = dDoubleValue;
                                                        jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                        if (jp6VarH19 != null || (dC2 = jp6VarH19.c()) == null) {
                                                            dDoubleValue2 = g73Var2.A;
                                                        } else {
                                                            dDoubleValue2 = dC2.doubleValue();
                                                        }
                                                        double d1112 = dDoubleValue2;
                                                        jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                        if (jp6VarH20 != null || (dC = jp6VarH20.c()) == null) {
                                                            dDoubleValue3 = g73Var2.B;
                                                        } else {
                                                            dDoubleValue3 = dC.doubleValue();
                                                        }
                                                        return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i8, num4, str9, d1111, d1112, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                                    }
                                                    strE18 = g73Var2.v;
                                                    str8 = strE18;
                                                    jp6VarH17 = jp6Var3.h("map_visibility");
                                                    if (jp6VarH17 != null) {
                                                        str9 = "";
                                                    } else {
                                                        str9 = "";
                                                    }
                                                    jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                    if (jp6VarH18 != null) {
                                                        dDoubleValue = g73Var2.z;
                                                    } else {
                                                        dDoubleValue = g73Var2.z;
                                                    }
                                                    double d1113 = dDoubleValue;
                                                    jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                    if (jp6VarH19 != null) {
                                                        dDoubleValue2 = g73Var2.A;
                                                    } else {
                                                        dDoubleValue2 = g73Var2.A;
                                                    }
                                                    double d1114 = dDoubleValue2;
                                                    jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                    if (jp6VarH20 != null) {
                                                        dDoubleValue3 = g73Var2.B;
                                                    } else {
                                                        dDoubleValue3 = g73Var2.B;
                                                    }
                                                    return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i8, num4, str9, d1113, d1114, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                                }
                                                strE17 = g73Var2.u;
                                                str7 = strE17;
                                                if (strE112 != null) {
                                                    jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                                    if (jp6VarH21 != null) {
                                                    }
                                                    str8 = "";
                                                    jp6VarH17 = jp6Var3.h("map_visibility");
                                                    if (jp6VarH17 != null) {
                                                        str9 = "";
                                                    } else {
                                                        str9 = "";
                                                    }
                                                    jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                    if (jp6VarH18 != null) {
                                                        dDoubleValue = g73Var2.z;
                                                    } else {
                                                        dDoubleValue = g73Var2.z;
                                                    }
                                                    double d1115 = dDoubleValue;
                                                    jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                    if (jp6VarH19 != null) {
                                                        dDoubleValue2 = g73Var2.A;
                                                    } else {
                                                        dDoubleValue2 = g73Var2.A;
                                                    }
                                                    double d1116 = dDoubleValue2;
                                                    jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                    if (jp6VarH20 != null) {
                                                        dDoubleValue3 = g73Var2.B;
                                                    } else {
                                                        dDoubleValue3 = g73Var2.B;
                                                    }
                                                    return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i8, num4, str9, d1115, d1116, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                                }
                                                strE18 = g73Var2.v;
                                                str8 = strE18;
                                                jp6VarH17 = jp6Var3.h("map_visibility");
                                                if (jp6VarH17 != null) {
                                                    str9 = "";
                                                } else {
                                                    str9 = "";
                                                }
                                                jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                if (jp6VarH18 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d1117 = dDoubleValue;
                                                jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                if (jp6VarH19 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d1118 = dDoubleValue2;
                                                jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                if (jp6VarH20 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i8, num4, str9, d1117, d1118, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE16 = g73Var2.t;
                                            str6 = strE16;
                                            if (strE112 != null) {
                                                jp6VarH111 = jp6Var3.h("jaum_portrait_version");
                                                if (jp6VarH111 != null) {
                                                    numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                                }
                                            } else {
                                                numValueOf = g73Var2.x;
                                            }
                                            Integer num5 = numValueOf;
                                            jp6VarH16 = jp6Var3.h("jars_remaining");
                                            if (jp6VarH16 != null) {
                                                iDoubleValue = g73Var2.w;
                                            } else {
                                                iDoubleValue = g73Var2.w;
                                            }
                                            int i9 = iDoubleValue;
                                            if (strE112 != null) {
                                                jp6VarH110 = jp6Var3.h("critter_species_name");
                                                if (jp6VarH110 != null) {
                                                }
                                                str7 = "";
                                                if (strE112 != null) {
                                                    jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                                    if (jp6VarH21 != null) {
                                                    }
                                                    str8 = "";
                                                    jp6VarH17 = jp6Var3.h("map_visibility");
                                                    if (jp6VarH17 != null) {
                                                        str9 = "";
                                                    } else {
                                                        str9 = "";
                                                    }
                                                    jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                    if (jp6VarH18 != null) {
                                                        dDoubleValue = g73Var2.z;
                                                    } else {
                                                        dDoubleValue = g73Var2.z;
                                                    }
                                                    double d1119 = dDoubleValue;
                                                    jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                    if (jp6VarH19 != null) {
                                                        dDoubleValue2 = g73Var2.A;
                                                    } else {
                                                        dDoubleValue2 = g73Var2.A;
                                                    }
                                                    double d11110 = dDoubleValue2;
                                                    jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                    if (jp6VarH20 != null) {
                                                        dDoubleValue3 = g73Var2.B;
                                                    } else {
                                                        dDoubleValue3 = g73Var2.B;
                                                    }
                                                    return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i9, num5, str9, d1119, d11110, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                                }
                                                strE18 = g73Var2.v;
                                                str8 = strE18;
                                                jp6VarH17 = jp6Var3.h("map_visibility");
                                                if (jp6VarH17 != null) {
                                                    str9 = "";
                                                } else {
                                                    str9 = "";
                                                }
                                                jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                if (jp6VarH18 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d11111 = dDoubleValue;
                                                jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                if (jp6VarH19 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d11112 = dDoubleValue2;
                                                jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                if (jp6VarH20 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i9, num5, str9, d11111, d11112, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE17 = g73Var2.u;
                                            str7 = strE17;
                                            if (strE112 != null) {
                                                jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                                if (jp6VarH21 != null) {
                                                }
                                                str8 = "";
                                                jp6VarH17 = jp6Var3.h("map_visibility");
                                                if (jp6VarH17 != null) {
                                                    str9 = "";
                                                } else {
                                                    str9 = "";
                                                }
                                                jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                if (jp6VarH18 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d11113 = dDoubleValue;
                                                jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                if (jp6VarH19 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d11114 = dDoubleValue2;
                                                jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                if (jp6VarH20 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i9, num5, str9, d11113, d11114, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE18 = g73Var2.v;
                                            str8 = strE18;
                                            jp6VarH17 = jp6Var3.h("map_visibility");
                                            if (jp6VarH17 != null) {
                                                str9 = "";
                                            } else {
                                                str9 = "";
                                            }
                                            jp6VarH18 = jp6Var3.h("roam_radius_m");
                                            if (jp6VarH18 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d11115 = dDoubleValue;
                                            jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                            if (jp6VarH19 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d11116 = dDoubleValue2;
                                            jp6VarH20 = jp6Var3.h("outing_radius_m");
                                            if (jp6VarH20 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i9, num5, str9, d11115, d11116, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE15 = g73Var2.s;
                                        str5 = strE15;
                                        if (strE112 != null) {
                                            jp6VarH112 = jp6Var3.h("solid_color");
                                            if (jp6VarH112 != null) {
                                            }
                                            str6 = "";
                                            if (strE112 != null) {
                                                jp6VarH111 = jp6Var3.h("jaum_portrait_version");
                                                if (jp6VarH111 != null) {
                                                    numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                                }
                                            } else {
                                                numValueOf = g73Var2.x;
                                            }
                                            Integer num6 = numValueOf;
                                            jp6VarH16 = jp6Var3.h("jars_remaining");
                                            if (jp6VarH16 != null) {
                                                iDoubleValue = g73Var2.w;
                                            } else {
                                                iDoubleValue = g73Var2.w;
                                            }
                                            int i10 = iDoubleValue;
                                            if (strE112 != null) {
                                                jp6VarH110 = jp6Var3.h("critter_species_name");
                                                if (jp6VarH110 != null) {
                                                }
                                                str7 = "";
                                                if (strE112 != null) {
                                                    jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                                    if (jp6VarH21 != null) {
                                                    }
                                                    str8 = "";
                                                    jp6VarH17 = jp6Var3.h("map_visibility");
                                                    if (jp6VarH17 != null) {
                                                        str9 = "";
                                                    } else {
                                                        str9 = "";
                                                    }
                                                    jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                    if (jp6VarH18 != null) {
                                                        dDoubleValue = g73Var2.z;
                                                    } else {
                                                        dDoubleValue = g73Var2.z;
                                                    }
                                                    double d11117 = dDoubleValue;
                                                    jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                    if (jp6VarH19 != null) {
                                                        dDoubleValue2 = g73Var2.A;
                                                    } else {
                                                        dDoubleValue2 = g73Var2.A;
                                                    }
                                                    double d11118 = dDoubleValue2;
                                                    jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                    if (jp6VarH20 != null) {
                                                        dDoubleValue3 = g73Var2.B;
                                                    } else {
                                                        dDoubleValue3 = g73Var2.B;
                                                    }
                                                    return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i10, num6, str9, d11117, d11118, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                                }
                                                strE18 = g73Var2.v;
                                                str8 = strE18;
                                                jp6VarH17 = jp6Var3.h("map_visibility");
                                                if (jp6VarH17 != null) {
                                                    str9 = "";
                                                } else {
                                                    str9 = "";
                                                }
                                                jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                if (jp6VarH18 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d11119 = dDoubleValue;
                                                jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                if (jp6VarH19 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d111110 = dDoubleValue2;
                                                jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                if (jp6VarH20 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i10, num6, str9, d11119, d111110, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE17 = g73Var2.u;
                                            str7 = strE17;
                                            if (strE112 != null) {
                                                jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                                if (jp6VarH21 != null) {
                                                }
                                                str8 = "";
                                                jp6VarH17 = jp6Var3.h("map_visibility");
                                                if (jp6VarH17 != null) {
                                                    str9 = "";
                                                } else {
                                                    str9 = "";
                                                }
                                                jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                if (jp6VarH18 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d111111 = dDoubleValue;
                                                jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                if (jp6VarH19 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d111112 = dDoubleValue2;
                                                jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                if (jp6VarH20 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i10, num6, str9, d111111, d111112, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE18 = g73Var2.v;
                                            str8 = strE18;
                                            jp6VarH17 = jp6Var3.h("map_visibility");
                                            if (jp6VarH17 != null) {
                                                str9 = "";
                                            } else {
                                                str9 = "";
                                            }
                                            jp6VarH18 = jp6Var3.h("roam_radius_m");
                                            if (jp6VarH18 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d111113 = dDoubleValue;
                                            jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                            if (jp6VarH19 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d111114 = dDoubleValue2;
                                            jp6VarH20 = jp6Var3.h("outing_radius_m");
                                            if (jp6VarH20 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i10, num6, str9, d111113, d111114, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE16 = g73Var2.t;
                                        str6 = strE16;
                                        if (strE112 != null) {
                                            jp6VarH111 = jp6Var3.h("jaum_portrait_version");
                                            if (jp6VarH111 != null) {
                                                numValueOf = Integer.valueOf((int) dC5.doubleValue());
                                            }
                                        } else {
                                            numValueOf = g73Var2.x;
                                        }
                                        Integer num7 = numValueOf;
                                        jp6VarH16 = jp6Var3.h("jars_remaining");
                                        if (jp6VarH16 != null) {
                                            iDoubleValue = g73Var2.w;
                                        } else {
                                            iDoubleValue = g73Var2.w;
                                        }
                                        int i11 = iDoubleValue;
                                        if (strE112 != null) {
                                            jp6VarH110 = jp6Var3.h("critter_species_name");
                                            if (jp6VarH110 != null) {
                                            }
                                            str7 = "";
                                            if (strE112 != null) {
                                                jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                                if (jp6VarH21 != null) {
                                                }
                                                str8 = "";
                                                jp6VarH17 = jp6Var3.h("map_visibility");
                                                if (jp6VarH17 != null) {
                                                    str9 = "";
                                                } else {
                                                    str9 = "";
                                                }
                                                jp6VarH18 = jp6Var3.h("roam_radius_m");
                                                if (jp6VarH18 != null) {
                                                    dDoubleValue = g73Var2.z;
                                                } else {
                                                    dDoubleValue = g73Var2.z;
                                                }
                                                double d111115 = dDoubleValue;
                                                jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                                if (jp6VarH19 != null) {
                                                    dDoubleValue2 = g73Var2.A;
                                                } else {
                                                    dDoubleValue2 = g73Var2.A;
                                                }
                                                double d111116 = dDoubleValue2;
                                                jp6VarH20 = jp6Var3.h("outing_radius_m");
                                                if (jp6VarH20 != null) {
                                                    dDoubleValue3 = g73Var2.B;
                                                } else {
                                                    dDoubleValue3 = g73Var2.B;
                                                }
                                                return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i11, num7, str9, d111115, d111116, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                            }
                                            strE18 = g73Var2.v;
                                            str8 = strE18;
                                            jp6VarH17 = jp6Var3.h("map_visibility");
                                            if (jp6VarH17 != null) {
                                                str9 = "";
                                            } else {
                                                str9 = "";
                                            }
                                            jp6VarH18 = jp6Var3.h("roam_radius_m");
                                            if (jp6VarH18 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d111117 = dDoubleValue;
                                            jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                            if (jp6VarH19 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d111118 = dDoubleValue2;
                                            jp6VarH20 = jp6Var3.h("outing_radius_m");
                                            if (jp6VarH20 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i11, num7, str9, d111117, d111118, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE17 = g73Var2.u;
                                        str7 = strE17;
                                        if (strE112 != null) {
                                            jp6VarH21 = jp6Var3.h("critter_drawn_at");
                                            if (jp6VarH21 != null) {
                                            }
                                            str8 = "";
                                            jp6VarH17 = jp6Var3.h("map_visibility");
                                            if (jp6VarH17 != null) {
                                                str9 = "";
                                            } else {
                                                str9 = "";
                                            }
                                            jp6VarH18 = jp6Var3.h("roam_radius_m");
                                            if (jp6VarH18 != null) {
                                                dDoubleValue = g73Var2.z;
                                            } else {
                                                dDoubleValue = g73Var2.z;
                                            }
                                            double d111119 = dDoubleValue;
                                            jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                            if (jp6VarH19 != null) {
                                                dDoubleValue2 = g73Var2.A;
                                            } else {
                                                dDoubleValue2 = g73Var2.A;
                                            }
                                            double d1111110 = dDoubleValue2;
                                            jp6VarH20 = jp6Var3.h("outing_radius_m");
                                            if (jp6VarH20 != null) {
                                                dDoubleValue3 = g73Var2.B;
                                            } else {
                                                dDoubleValue3 = g73Var2.B;
                                            }
                                            return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i11, num7, str9, d111119, d1111110, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                        }
                                        strE18 = g73Var2.v;
                                        str8 = strE18;
                                        jp6VarH17 = jp6Var3.h("map_visibility");
                                        if (jp6VarH17 != null) {
                                            str9 = "";
                                        } else {
                                            str9 = "";
                                        }
                                        jp6VarH18 = jp6Var3.h("roam_radius_m");
                                        if (jp6VarH18 != null) {
                                            dDoubleValue = g73Var2.z;
                                        } else {
                                            dDoubleValue = g73Var2.z;
                                        }
                                        double d1111111 = dDoubleValue;
                                        jp6VarH19 = jp6Var3.h("roam_radius_mi");
                                        if (jp6VarH19 != null) {
                                            dDoubleValue2 = g73Var2.A;
                                        } else {
                                            dDoubleValue2 = g73Var2.A;
                                        }
                                        double d1111112 = dDoubleValue2;
                                        jp6VarH20 = jp6Var3.h("outing_radius_m");
                                        if (jp6VarH20 != null) {
                                            dDoubleValue3 = g73Var2.B;
                                        } else {
                                            dDoubleValue3 = g73Var2.B;
                                        }
                                        return g73.a(g73Var2, null, null, false, null, 0, null, null, null, null, null, null, null, str14, str15, str16, jq1VarA, str17, str18, str5, str6, str7, str8, i11, num7, str9, d1111111, d1111112, dDoubleValue3, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268431361, -1);
                                }
                            }
                        });
                        r93.A(p73Var);
                        r93.C(p73Var);
                        return bVar;
                    }
                }
                return bVar;
            default:
                return bVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object I(q7 q7Var, gca gcaVar, String str, kf3 kf3Var) {
        sa3 sa3Var;
        wq7 wq7VarD;
        String str2;
        if (kf3Var instanceof sa3) {
            sa3Var = (sa3) kf3Var;
            int i = sa3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                sa3Var.b = i - Integer.MIN_VALUE;
            } else {
                sa3Var = new sa3(kf3Var);
            }
        } else {
            sa3Var = new sa3(kf3Var);
        }
        sa3 sa3Var2 = sa3Var;
        Object objX = sa3Var2.a;
        int i2 = sa3Var2.b;
        l34 l34Var = null;
        try {
            if (i2 == 0) {
                mwc.g(objX);
                String str3 = gcaVar.b;
                Map mapO = jq7.o(gcaVar.d);
                String str4 = gcaVar.c;
                sa3Var2.b = 1;
                objX = q7Var.x(str3, mapO, str4, str, sa3Var2);
                Object obj = zh3.a;
                if (objX == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objX);
            }
            fca fcaVar = (fca) objX;
            kp9 kp9Var = l34.b;
            String str5 = fcaVar.d;
            if (str5 != null) {
                List listX = sob.X(str5, new char[]{';'}, 6);
                ArrayList arrayList = new ArrayList(kv2.d(listX, 10));
                Iterator it = listX.iterator();
                while (it.hasNext()) {
                    String lowerCase = sob.k0((String) it.next()).toString().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    arrayList.add(lowerCase);
                }
                if (rg6.d(jv2.N(arrayList), "allow")) {
                    if (arrayList.size() == 1) {
                        l34Var = new l34(null);
                    } else if (arrayList.size() == 2 && (wq7VarD = l34.b.d((CharSequence) arrayList.get(1))) != null && (str2 = (String) ((uq7) wq7VarD.a()).get(1)) != null) {
                        l34Var = new l34(Double.valueOf(Double.parseDouble(str2)));
                    }
                }
            }
            jp6 jp6Var = fcaVar.a;
            byte[] bArr = fcaVar.c;
            return (jp6Var == null || bArr == null) ? new vva(l34Var) : new uva(jp6Var.g(), bArr, fcaVar.b, l34Var);
        } catch (AccountApiRequestError e) {
            Integer num = e.b;
            if (num == null || !c.contains(num)) {
                throw e;
            }
            return new wva(e.a, num.intValue());
        }
    }

    public static final wx3 J(p73 p73Var, List list, String str) {
        p73Var.getClass();
        bca bcaVar = p73Var.A.b;
        vwa vwaVar = bcaVar.b;
        int i = vwaVar.p;
        wx3 wx3Var = list.isEmpty() ? vwaVar.l : (wx3) vwaVar.c(list).c;
        bcaVar.e(list);
        uq2 uq2Var = p73Var.B;
        ss1 ss1Var = uq2Var.f;
        by8 by8Var = uq2Var.c;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            ((HashMap) ss1Var.X).put(str2, Integer.valueOf(ss1Var.c(str2) + 1));
            ((y52) ss1Var.f).e("kind:" + str2);
        }
        if (!list.isEmpty()) {
            ss1Var.a();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (a.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        x(p73Var, arrayList, i);
        if (list.contains("handoffs")) {
            Map map = r93.a;
            uq2Var.e.m();
        }
        if (str == null && !list.contains("phone_call")) {
            return wx3Var;
        }
        Map map2 = r93.a;
        if (str == null || str.length() == 0) {
            by8Var.b();
            return wx3Var;
        }
        by8Var.a(str);
        return wx3Var;
    }

    public static /* synthetic */ wx3 K(p73 p73Var, List list) {
        return J(p73Var, list, null);
    }

    public static final gca L(String str, Map map) {
        str.getClass();
        map.getClass();
        lr8 lr8VarO = o(str, map);
        String str2 = (String) lr8VarO.a;
        Map map2 = (Map) lr8VarO.b;
        h20.b.getClass();
        return new gca(str, str2, map2, h20.c.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object M(bca bcaVar, q7 q7Var, gca gcaVar, kf3 kf3Var) throws AccountApiRequestError {
        ta3 ta3Var;
        if (kf3Var instanceof ta3) {
            ta3Var = (ta3) kf3Var;
            int i = ta3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ta3Var.b = i - Integer.MIN_VALUE;
            } else {
                ta3Var = new ta3(kf3Var);
            }
        } else {
            ta3Var = new ta3(kf3Var);
        }
        Object objK = ta3Var.a;
        int i2 = ta3Var.b;
        try {
            if (i2 == 0) {
                mwc.g(objK);
                jf3 jf3Var = null;
                fs1 fs1Var = new fs1((Object) q7Var, jf3Var, false, (Object) gcaVar, 27);
                ta3Var.b = 1;
                objK = bcaVar.k(gcaVar, fs1Var, ta3Var);
                Object obj = zh3.a;
                if (objK == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objK);
            }
            return (b) objK;
        } catch (ServerDocumentRejection e) {
            throw new AccountApiRequestError(e.a, new Integer(e.b));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object N(p73 p73Var, String str, kf3 kf3Var) {
        ua3 ua3Var;
        if (kf3Var instanceof ua3) {
            ua3Var = (ua3) kf3Var;
            int i = ua3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ua3Var.c = i - Integer.MIN_VALUE;
            } else {
                ua3Var = new ua3(kf3Var);
            }
        } else {
            ua3Var = new ua3(kf3Var);
        }
        Object objT = ua3Var.b;
        int i2 = ua3Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objT);
                if (str.length() == 0) {
                    gj4 gj4Var = jc6.d;
                    return gj4.j("invalid_params");
                }
                q7 q7Var = p73Var.a.Q;
                ua3Var.a = p73Var;
                ua3Var.c = 1;
                objT = q7Var.t(str, ua3Var);
                zh3 zh3Var = zh3.a;
                if (objT == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                p73Var = ua3Var.a;
                mwc.g(objT);
            }
            p73Var.b(fn4.a, new ad2((String) objT, 11));
            r93.e(p73Var);
            return jc6.e;
        } catch (AccountApiRequestError e) {
            gj4 gj4Var2 = jc6.d;
            return gj4.j(e.a);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            gj4 gj4Var3 = jc6.d;
            return gj4.j("transport");
        }
    }

    public static final void O(p73 p73Var, String str, String str2, String str3, String str4) {
        String strM;
        p73Var.getClass();
        w10 w10Var = p73Var.a;
        lha lhaVar = w10Var.r0;
        yj3 yj3Var = ((h73) p73Var.e.a.getValue()).l.j;
        if (yj3Var != null ? rg6.d(yj3Var.f, Boolean.TRUE) : false) {
            return;
        }
        if (str3 == null) {
            ega egaVarU = lhaVar.u();
            if (egaVarU instanceof efa) {
                strM = ((efa) egaVarU).b;
            } else if (egaVarU instanceof dga) {
                strM = ((dga) egaVarU).b;
            } else if (egaVarU instanceof yea) {
                strM = oe9.m("handoffs/", ((yea) egaVarU).b, "/plan.md");
            } else if (egaVarU instanceof afa) {
                strM = oe9.m("handoffs/", ((afa) egaVarU).b, "/result.md");
            } else if (egaVarU instanceof zea) {
                strM = ch0.i("handoffs/", ((zea) egaVarU).b);
            } else if (rg6.d(egaVarU, ufa.b)) {
                strM = "Scheduled Actions";
            } else if (egaVarU instanceof rfa) {
                strM = oe9.m("scheduled-actions/", ((rfa) egaVarU).b, "/action.md");
            } else {
                strM = egaVarU instanceof qfa ? oe9.m("scheduled-actions/", ((qfa) egaVarU).b, "/action.md") : "home";
            }
            str3 = strM;
        }
        Set set = lha.E;
        lhaVar.O(true);
        wye.e(w10Var.c, null, null, new pn(w10Var.Q, str, str2, str3, str4, (jf3) null, 10), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9 == r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r9 == r5) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P(defpackage.p73 r6, defpackage.wwb r7, defpackage.ma5 r8, defpackage.kf3 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.va3
            if (r0 == 0) goto L13
            r0 = r9
            va3 r0 = (defpackage.va3) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            va3 r0 = new va3
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.a
            int r1 = r0.b
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.mwc.g(r9)     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L78 com.pickle.client.protocol.account.AccountApiRequestError -> L7a
            goto L68
        L29:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r4
        L2f:
            defpackage.mwc.g(r9)
            goto L54
        L33:
            defpackage.mwc.g(r9)
            rvb r9 = r7.c()
            rvb r1 = defpackage.rvb.d
            zh3 r5 = defpackage.zh3.a
            if (r9 != r1) goto L5b
            if (r8 != 0) goto L43
            goto L49
        L43:
            l83 r4 = new l83
            r9 = 3
            r4.<init>(r6, r8, r9)
        L49:
            p9 r6 = r6.b
            r0.b = r3
            java.lang.Object r9 = r6.e(r7, r4, r0)
            if (r9 != r5) goto L54
            goto L67
        L54:
            xwb r9 = (defpackage.xwb) r9
            jc6 r6 = Z(r9)
            return r6
        L5b:
            w10 r6 = r6.a     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L78 com.pickle.client.protocol.account.AccountApiRequestError -> L7a
            q7 r6 = r6.Q     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L78 com.pickle.client.protocol.account.AccountApiRequestError -> L7a
            r0.b = r2     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L78 com.pickle.client.protocol.account.AccountApiRequestError -> L7a
            java.lang.Object r9 = r6.i(r7, r0)     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L78 com.pickle.client.protocol.account.AccountApiRequestError -> L7a
            if (r9 != r5) goto L68
        L67:
            return r5
        L68:
            xwb r9 = (defpackage.xwb) r9     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L78 com.pickle.client.protocol.account.AccountApiRequestError -> L7a
            jc6 r6 = Z(r9)     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L78 com.pickle.client.protocol.account.AccountApiRequestError -> L7a
            return r6
        L6f:
            gj4 r6 = defpackage.jc6.d
            java.lang.String r6 = "transport"
            jc6 r6 = defpackage.gj4.j(r6)
            goto L83
        L78:
            r6 = move-exception
            throw r6
        L7a:
            r6 = move-exception
            gj4 r7 = defpackage.jc6.d
            java.lang.String r6 = r6.a
            jc6 r6 = defpackage.gj4.j(r6)
        L83:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb3.P(p73, wwb, ma5, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Q(Function1 function1, kf3 kf3Var) {
        wa3 wa3Var;
        if (kf3Var instanceof wa3) {
            wa3Var = (wa3) kf3Var;
            int i = wa3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wa3Var.b = i - Integer.MIN_VALUE;
            } else {
                wa3Var = new wa3(kf3Var);
            }
        } else {
            wa3Var = new wa3(kf3Var);
        }
        Object obj = wa3Var.a;
        int i2 = wa3Var.b;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                wa3Var.b = 1;
                Object objInvoke = function1.invoke(wa3Var);
                Object obj2 = zh3.a;
                if (objInvoke == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object R(p73 p73Var, String str, String str2, String str3, String str4, String str5, kf3 kf3Var) {
        xa3 xa3Var;
        if (kf3Var instanceof xa3) {
            xa3Var = (xa3) kf3Var;
            int i = xa3Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                xa3Var.X = i - Integer.MIN_VALUE;
            } else {
                xa3Var = new xa3(kf3Var);
            }
        } else {
            xa3Var = new xa3(kf3Var);
        }
        Object objD = xa3Var.g;
        int i2 = xa3Var.X;
        if (i2 == 0) {
            mwc.g(objD);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ih1.u(str, linkedHashMap, "kind");
            if (str2 != null && str2.length() != 0) {
                ih1.u(str2, linkedHashMap, "glyph");
            }
            if (str3 != null && str3.length() != 0) {
                ih1.u(str3, linkedHashMap, "material");
            }
            if (str4 != null && str4.length() != 0) {
                ih1.u(str4, linkedHashMap, "color");
            }
            if (str5 != null && str5.length() != 0) {
                ih1.u(str5, linkedHashMap, "solid_color");
            }
            q7 q7Var = p73Var.a.Q;
            xa3Var.a = p73Var;
            xa3Var.b = str;
            xa3Var.c = str2;
            xa3Var.d = str3;
            xa3Var.e = str4;
            xa3Var.f = str5;
            xa3Var.X = 1;
            objD = q7Var.d("POST", "api/character/body", linkedHashMap, xa3Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str5 = xa3Var.f;
            str4 = xa3Var.e;
            str3 = xa3Var.d;
            str2 = xa3Var.c;
            str = xa3Var.b;
            p73Var = xa3Var.a;
            mwc.g(objD);
        }
        String str6 = str2;
        String str7 = str;
        Object obj = objD;
        String str8 = str5;
        String str9 = str3;
        jc6 jc6VarZ = Z((xwb) obj);
        if (!jc6VarZ.a) {
            return jc6VarZ;
        }
        p73Var.b(fn4.a, new ec(str7, str6, str4, str9, str8));
        r93.A(p73Var);
        return jc6VarZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object S(p73 p73Var, String str, boolean z, kf3 kf3Var) {
        ya3 ya3Var;
        int i;
        bca bcaVar;
        String str2;
        boolean z2;
        if (kf3Var instanceof ya3) {
            ya3Var = (ya3) kf3Var;
            int i2 = ya3Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ya3Var.f = i2 - Integer.MIN_VALUE;
            } else {
                ya3Var = new ya3(kf3Var);
            }
        } else {
            ya3Var = new ya3(kf3Var);
        }
        Object objS = ya3Var.e;
        int i3 = ya3Var.f;
        int i4 = 1;
        if (i3 == 0) {
            mwc.g(objS);
            bca bcaVar2 = p73Var.A.b;
            qa2 qa2Var = new qa2(str, i4, z);
            int iD = bcaVar2.d("explore-sections");
            bcaVar2.b(iD, qa2Var);
            ab3 ab3Var = new ab3(bcaVar2, p73Var, str, z, null);
            ya3Var.a = str;
            ya3Var.b = bcaVar2;
            ya3Var.c = z;
            ya3Var.d = iD;
            ya3Var.f = 1;
            objS = bcaVar2.s(iD, ab3Var, ya3Var);
            zh3 zh3Var = zh3.a;
            if (objS == zh3Var) {
                return zh3Var;
            }
            i = iD;
            bcaVar = bcaVar2;
            str2 = str;
            z2 = z;
        } else {
            if (i3 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = ya3Var.d;
            z2 = ya3Var.c;
            bcaVar = ya3Var.b;
            str2 = ya3Var.a;
            mwc.g(objS);
        }
        String str3 = (String) objS;
        if (str3 != null) {
            bcaVar.o(i, new qa2(str2, 2, z2));
            return str3;
        }
        bcaVar.f(i);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object T(p73 p73Var, kf3 kf3Var) {
        bb3 bb3Var;
        if (kf3Var instanceof bb3) {
            bb3Var = (bb3) kf3Var;
            int i = bb3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bb3Var.c = i - Integer.MIN_VALUE;
            } else {
                bb3Var = new bb3(kf3Var);
            }
        } else {
            bb3Var = new bb3(kf3Var);
        }
        Object obj = bb3Var.b;
        int i2 = bb3Var.c;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            bca bcaVar = p73Var.A.b;
            bb3Var.a = p73Var;
            bb3Var.c = 1;
            int i3 = bca.p;
            if (bcaVar.p(bn4.a, bb3Var) != zh3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        p73Var = bb3Var.a;
        mwc.g(obj);
        q34 q34Var = p73Var.B.e;
        bb3Var.a = null;
        bb3Var.c = 2;
        Object objQ = q34Var.q(bb3Var);
        return objQ == zh3Var ? zh3Var : objQ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object U(Function1 function1, kf3 kf3Var) {
        cb3 cb3Var;
        String str;
        if (kf3Var instanceof cb3) {
            cb3Var = (cb3) kf3Var;
            int i = cb3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cb3Var.b = i - Integer.MIN_VALUE;
            } else {
                cb3Var = new cb3(kf3Var);
            }
        } else {
            cb3Var = new cb3(kf3Var);
        }
        Object obj = cb3Var.a;
        int i2 = cb3Var.b;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    mwc.g(obj);
                    return null;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            cb3Var.b = 1;
            Object objInvoke = function1.invoke(cb3Var);
            Object obj2 = zh3.a;
            if (objInvoke == obj2) {
                return obj2;
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AccountApiRequestError accountApiRequestError = e2 instanceof AccountApiRequestError ? (AccountApiRequestError) e2 : null;
            return (accountApiRequestError == null || (str = accountApiRequestError.a) == null) ? "network" : str;
        }
    }

    public static final void V(p73 p73Var, String str) {
        String str2 = ((h73) p73Var.e.a.getValue()).l.b0;
        if (str2 == null || str2.equals(str)) {
            return;
        }
        nn6 nn6Var = p73Var.a.V0;
        String str3 = p73Var.c;
        nn6Var.getClass();
        str3.getClass();
        rz rzVar = (rz) nn6Var.a;
        String strConcat = "profile.display_name.".concat(str3);
        if (str2.length() == 0) {
            str2 = null;
        }
        rzVar.a(strConcat, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object W(p73 p73Var, String str, String str2, boolean z, kf3 kf3Var) {
        db3 db3Var;
        if (kf3Var instanceof db3) {
            db3Var = (db3) kf3Var;
            int i = db3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                db3Var.b = i - Integer.MIN_VALUE;
            } else {
                db3Var = new db3(kf3Var);
            }
        } else {
            db3Var = new db3(kf3Var);
        }
        Object objP = db3Var.a;
        int i2 = db3Var.b;
        if (i2 == 0) {
            mwc.g(objP);
            q7 q7Var = p73Var.a.Q;
            db3Var.b = 1;
            objP = q7Var.p(str, str2, z, db3Var);
            zh3 zh3Var = zh3.a;
            if (objP == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objP);
        }
        return Z((xwb) objP);
    }

    public static final String X(String str, Map map) {
        b bVar = (b) map.get(str);
        if (bVar != null) {
            return Y(bVar);
        }
        return null;
    }

    public static final String Y(b bVar) {
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (!dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                return dVar.a();
            }
        }
        return null;
    }

    public static final jc6 Z(xwb xwbVar) {
        LinkedHashMap linkedHashMap;
        xwbVar.getClass();
        if (!xwbVar.a()) {
            gj4 gj4Var = jc6.d;
            String str = xwbVar.b;
            if (str == null) {
                str = "";
            }
            return gj4.j(str);
        }
        gj4 gj4Var2 = jc6.d;
        Map map = xwbVar.d;
        if (map != null) {
            linkedHashMap = new LinkedHashMap(kq7.d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), ((jp6) entry.getValue()).g());
            }
        } else {
            linkedHashMap = null;
        }
        return gj4.r(linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p73 p73Var, String str, String str2, b bVar, kf3 kf3Var) {
        z93 z93Var;
        if (kf3Var instanceof z93) {
            z93Var = (z93) kf3Var;
            int i = z93Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                z93Var.b = i - Integer.MIN_VALUE;
            } else {
                z93Var = new z93(kf3Var);
            }
        } else {
            z93Var = new z93(kf3Var);
        }
        Object objE = z93Var.a;
        int i2 = z93Var.b;
        if (i2 == 0) {
            mwc.g(objE);
            p9 p9Var = p73Var.b;
            jp6.Companion.getClass();
            bvb bvbVar = new bvb(str, str2, ep6.a(bVar));
            z93Var.b = 1;
            List list = p9.h;
            objE = p9Var.e(bvbVar, null, z93Var);
            zh3 zh3Var = zh3.a;
            if (objE == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objE);
        }
        return Boolean.valueOf(((xwb) objE).a());
    }

    public static final void b(p73 p73Var, sq1 sq1Var) {
        p73Var.getClass();
        p73Var.b(q2b.k(a2b.Y), new ze2(sq1Var, 14));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:130:0x0262  */
    /* JADX WARN: Code duplicated, block: B:175:0x0331  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:257:0x0472  */
    /* JADX WARN: Code duplicated, block: B:259:0x0476  */
    /* JADX WARN: Code duplicated, block: B:313:0x052f  */
    /* JADX WARN: Code duplicated, block: B:333:0x057a  */
    /* JADX WARN: Code duplicated, block: B:380:0x0627  */
    /* JADX WARN: Code duplicated, block: B:396:0x0678  */
    /* JADX WARN: Code duplicated, block: B:540:0x0901  */
    /* JADX WARN: Code duplicated, block: B:562:0x0938  */
    /* JADX WARN: Code duplicated, block: B:623:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:681:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:696:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:742:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:762:0x0c96  */
    /* JADX WARN: Code duplicated, block: B:790:0x0d25  */
    /* JADX WARN: Code duplicated, block: B:96:0x019e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r21v35, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r21v36, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r21v41 */
    /* JADX WARN: Type inference failed for: r21v42 */
    /* JADX WARN: Type inference failed for: r51v0, types: [java.lang.Object, java.lang.String] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r21v3 java.lang.Object, still in use, count: 2, list:
          (r21v3 java.lang.Object) from 0x0c8f: PHI (r21 I:??) = (r21v1 java.lang.Object), (r21v3 java.lang.Object) binds: [B:758:0x0c8d, B:806:0x0c8f] A[DONT_GENERATE, DONT_INLINE]
          (r21v3 java.lang.Object) from 0x0c82: CHECK_CAST (hg8) (r21v3 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static final void c(defpackage.p73 r50, java.lang.String r51, byte[] r52) {
        /*
            Method dump skipped, instruction units count: 3446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb3.c(p73, java.lang.String, byte[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0104  */
    public static final void d(p73 p73Var, byte[] bArr) {
        jp6 jp6Var;
        String strE;
        jp6 jp6Var2;
        jp6 jp6Var3;
        p73Var.getClass();
        qha qhaVar = p73Var.A;
        zyc zycVarH = ro0.h(bArr);
        if (zycVarH == null) {
            return;
        }
        boolean z = zycVarH instanceof yyc;
        if (z) {
            yyc yycVar = (yyc) zycVarH;
            if (yycVar.a.equals("widgets/timer")) {
                Map map = yycVar.c;
                Double dC = (!((map == null || (jp6Var3 = (jp6) map.get("running")) == null) ? false : rg6.d(jp6Var3.f(), Boolean.TRUE)) || (jp6Var2 = (jp6) map.get("ends_at_epoch_ms")) == null) ? null : jp6Var2.c();
                String str = "";
                if (dC != null && map != null && (jp6Var = (jp6) map.get("title")) != null && (strE = jp6Var.e()) != null) {
                    str = strE;
                }
                qhaVar.h.setValue(dC);
                z71 z71Var = p73Var.a.T;
                qhaVar.j = z71Var;
                z71Var.getClass();
                if (dC == null) {
                    o55 o55Var = (o55) z71Var.f;
                    if (o55Var != null) {
                        z71Var.f = null;
                        boolean z2 = System.currentTimeMillis() >= o55Var.a - 1000;
                        if (((o55) z71Var.g) != null) {
                            z71Var.g = null;
                            NotificationManager notificationManager = (NotificationManager) z71Var.e;
                            if (notificationManager != null) {
                                if (z2) {
                                    vf8 vf8VarA = z71Var.a();
                                    vf8VarA.e = vf8.c(i48.b.a());
                                    vf8VarA.f = vf8.c(i48.a.a());
                                    vf8VarA.l = false;
                                    vf8VarA.d(2, false);
                                    vf8VarA.d(16, true);
                                    vf8VarA.w = 300000L;
                                    notificationManager.notify(4002, vf8VarA.a());
                                } else {
                                    notificationManager.cancel(4002);
                                }
                            }
                        }
                    }
                } else {
                    z71Var.f = new o55((long) dC.doubleValue(), str);
                    z71Var.e();
                }
            }
        }
        if (z) {
            if (b.contains(sob.S(((yyc) zycVarH).a, "widgets/"))) {
                clb clbVar = qhaVar.i;
                clbVar.k(null, Long.valueOf(((Number) clbVar.getValue()).longValue() + 1));
            } else if (zycVarH instanceof uyc) {
                clb clbVar2 = qhaVar.i;
                clbVar2.k(null, Long.valueOf(((Number) clbVar2.getValue()).longValue() + 1));
            }
        } else if (zycVarH instanceof uyc) {
            clb clbVar3 = qhaVar.i;
            clbVar3.k(null, Long.valueOf(((Number) clbVar3.getValue()).longValue() + 1));
        }
        Collection collectionValues = qhaVar.f.values();
        collectionValues.getClass();
        for (Object obj : jv2.v0(collectionValues)) {
            obj.getClass();
            ((Function1) obj).invoke(zycVarH);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(p73 p73Var, wwb wwbVar, kf3 kf3Var) {
        aa3 aa3Var;
        if (kf3Var instanceof aa3) {
            aa3Var = (aa3) kf3Var;
            int i = aa3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aa3Var.c = i - Integer.MIN_VALUE;
            } else {
                aa3Var = new aa3(kf3Var);
            }
        } else {
            aa3Var = new aa3(kf3Var);
        }
        Object objE = aa3Var.b;
        int i2 = aa3Var.c;
        sq1 sq1VarA = null;
        if (i2 == 0) {
            mwc.g(objE);
            p9 p9Var = p73Var.b;
            aa3Var.a = p73Var;
            aa3Var.c = 1;
            List list = p9.h;
            objE = p9Var.e(wwbVar, null, aa3Var);
            zh3 zh3Var = zh3.a;
            if (objE == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p73Var = aa3Var.a;
            mwc.g(objE);
        }
        xwb xwbVar = (xwb) objE;
        if (!xwbVar.a()) {
            return Boolean.FALSE;
        }
        Map map = xwbVar.d;
        if (map != null) {
            rq1 rq1Var = sq1.Companion;
            hp6 hp6Var = new hp6(map);
            rq1Var.getClass();
            Map mapD = hp6Var.d();
            if (mapD != null) {
                rq1Var.getClass();
                sq1VarA = rq1.a(mapD);
            }
            if (sq1VarA != null) {
                b(p73Var, sq1VarA);
                r93.A(p73Var);
            }
        }
        pl5 pl5Var = p73Var.a.r0.r;
        if (pl5Var != null) {
            pl5Var.invoke("success_notification");
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(p73 p73Var, kf3 kf3Var) {
        ba3 ba3Var;
        if (kf3Var instanceof ba3) {
            ba3Var = (ba3) kf3Var;
            int i = ba3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ba3Var.c = i - Integer.MIN_VALUE;
            } else {
                ba3Var = new ba3(kf3Var);
            }
        } else {
            ba3Var = new ba3(kf3Var);
        }
        Object objE = ba3Var.b;
        int i2 = ba3Var.c;
        if (i2 == 0) {
            mwc.g(objE);
            p9 p9Var = p73Var.b;
            ba3Var.a = p73Var;
            ba3Var.c = 1;
            List list = p9.h;
            objE = p9Var.e(gvb.a, null, ba3Var);
            zh3 zh3Var = zh3.a;
            if (objE == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p73Var = ba3Var.a;
            mwc.g(objE);
        }
        if (!((xwb) objE).a()) {
            return Boolean.FALSE;
        }
        pl5 pl5Var = p73Var.a.r0.r;
        if (pl5Var != null) {
            pl5Var.invoke("success_notification");
        }
        return Boolean.TRUE;
    }

    public static final String g() {
        h20.b.getClass();
        int iOrdinal = h20.c.ordinal();
        if (iOrdinal == 0) {
            return "피클";
        }
        if (iOrdinal == 1) {
            return "Pickle";
        }
        if (iOrdinal == 2) {
            return "ピクル";
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return "Pickle";
        }
        x21.d();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(p73 p73Var, String str, kf3 kf3Var) {
        ca3 ca3Var;
        if (kf3Var instanceof ca3) {
            ca3Var = (ca3) kf3Var;
            int i = ca3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ca3Var.b = i - Integer.MIN_VALUE;
            } else {
                ca3Var = new ca3(kf3Var);
            }
        } else {
            ca3Var = new ca3(kf3Var);
        }
        Object obj = ca3Var.a;
        int i2 = ca3Var.b;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                if (str.length() == 0) {
                    gj4 gj4Var = jc6.d;
                    return gj4.j("invalid_params");
                }
                q7 q7Var = p73Var.a.Q;
                ca3Var.b = 1;
                Object objF = q7Var.f(str, ca3Var);
                zh3 zh3Var = zh3.a;
                if (objF == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            return jc6.e;
        } catch (AccountApiRequestError e) {
            gj4 gj4Var2 = jc6.d;
            return gj4.j(e.a);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            gj4 gj4Var3 = jc6.d;
            return gj4.j("transport");
        }
    }

    public static final String i(p73 p73Var) {
        p73Var.getClass();
        String str = ((h73) p73Var.e.a.getValue()).l.k;
        return (((Boolean) p73Var.h.invoke()).booleanValue() || !rg6.d(str, "Pickle")) ? str : g();
    }

    public static final b j(b bVar, Function1 function1) {
        Map map;
        Map mapSingletonMap;
        bVar.getClass();
        c cVar = bVar instanceof c ? (c) bVar : null;
        if (cVar != null) {
            Object obj = cVar.get("sections");
            a aVar = obj instanceof a ? (a) obj : null;
            if (aVar != null) {
                ArrayList arrayList = new ArrayList(kv2.d(aVar, 10));
                for (Object cVar2 : aVar.a) {
                    c cVar3 = cVar2 instanceof c ? (c) cVar2 : null;
                    if (cVar3 != null) {
                        Object obj2 = cVar3.get("items");
                        a aVar2 = obj2 instanceof a ? (a) obj2 : null;
                        if (aVar2 != null) {
                            List<Object> list = aVar2.a;
                            ArrayList arrayList2 = new ArrayList(list.size());
                            for (Object obj3 : list) {
                                if (!(obj3 instanceof c) || (obj3 = (c) function1.invoke(obj3)) != null) {
                                    arrayList2.add(obj3);
                                }
                            }
                            a aVar3 = new a(arrayList2);
                            if (cVar3.isEmpty()) {
                                mapSingletonMap = Collections.singletonMap("items", aVar3);
                                mapSingletonMap.getClass();
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap(cVar3);
                                linkedHashMap.put("items", aVar3);
                                mapSingletonMap = linkedHashMap;
                            }
                            cVar2 = new c(mapSingletonMap);
                        }
                    }
                    arrayList.add(cVar2);
                }
                a aVar4 = new a(arrayList);
                if (cVar.isEmpty()) {
                    Map mapSingletonMap2 = Collections.singletonMap("sections", aVar4);
                    mapSingletonMap2.getClass();
                    map = mapSingletonMap2;
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(cVar);
                    linkedHashMap2.put("sections", aVar4);
                    map = linkedHashMap2;
                }
                return new c(map);
            }
        }
        return bVar;
    }

    public static final String k(c cVar) {
        cVar.getClass();
        b bVar = (b) cVar.get("offer_id");
        if (bVar != null) {
            return Y(bVar);
        }
        return null;
    }

    public static final void l(p73 p73Var, w34 w34Var) {
        p73Var.getClass();
        w10 w10Var = p73Var.a;
        wye.e(w10Var.c, null, null, new qn(w10Var.y, w34Var, w10Var.W, (jf3) null, 20), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(p73 p73Var, String str, kf3 kf3Var) {
        da3 da3Var;
        Map mapSingletonMap;
        bca bcaVar;
        if (kf3Var instanceof da3) {
            da3Var = (da3) kf3Var;
            int i = da3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                da3Var.d = i - Integer.MIN_VALUE;
            } else {
                da3Var = new da3(kf3Var);
            }
        } else {
            da3Var = new da3(kf3Var);
        }
        Object obj = da3Var.c;
        int i2 = da3Var.d;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(obj);
            mapSingletonMap = Collections.singletonMap("name", tn6.c(str));
            mapSingletonMap.getClass();
            bca bcaVar2 = p73Var.A.b;
            int i3 = bcaVar2.b.p;
            ea eaVar = new ea(p73Var, mapSingletonMap, jf3Var, 7);
            da3Var.a = mapSingletonMap;
            da3Var.b = bcaVar2;
            da3Var.d = 1;
            Object objJ = bcaVar2.j("handoff", i3, eaVar, da3Var);
            zh3 zh3Var = zh3.a;
            if (objJ == zh3Var) {
                return zh3Var;
            }
            obj = objJ;
            bcaVar = bcaVar2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bcaVar = da3Var.b;
            mapSingletonMap = da3Var.a;
            mwc.g(obj);
        }
        hca hcaVar = (hca) obj;
        int i4 = bca.p;
        bcaVar.m(cqd.d("handoff", mapSingletonMap), "handoff", hcaVar.a, hcaVar.b);
        return hcaVar.a;
    }

    public static final el5 n(b bVar) {
        b bVar2;
        String strY = null;
        c cVar = bVar instanceof c ? (c) bVar : null;
        if (cVar != null && (bVar2 = (b) cVar.get("state")) != null) {
            strY = Y(bVar2);
        }
        el5.b.getClass();
        return pt2.l(strY);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final lr8 o(String str, Map map) {
        str.getClass();
        map.getClass();
        int iHashCode = str.hashCode();
        cn4 cn4Var = cn4.a;
        switch (iHashCode) {
            case -2036640166:
                if (str.equals("social-link")) {
                    String strX = X("kind", map);
                    return new lr8("api/profile/links/".concat(strX != null ? strX : ""), cn4Var);
                }
                break;
            case -1824445809:
                if (str.equals("phone_call")) {
                    String strX2 = X("call_id", map);
                    return new lr8("api/phone-calls/".concat(strX2 != null ? strX2 : ""), cn4Var);
                }
                break;
            case -1378241396:
                if (str.equals("bubble")) {
                    String strX3 = X("path", map);
                    return new lr8("api/bubbles/".concat(strX3 != null ? strX3 : ""), cn4Var);
                }
                break;
            case -1003406089:
                if (str.equals("notification_settings")) {
                    return new lr8("api/notification-settings", cn4Var);
                }
                break;
            case -961447887:
                if (str.equals("handle_check")) {
                    String strX4 = X("handle", map);
                    Map mapSingletonMap = Collections.singletonMap("handle", strX4 != null ? strX4 : "");
                    mapSingletonMap.getClass();
                    return new lr8("api/profile/handle/check", mapSingletonMap);
                }
                break;
            case -907358394:
                if (str.equals("character_colors")) {
                    return new lr8("api/character/colors", cn4Var);
                }
                break;
            case -309425751:
                if (str.equals("profile")) {
                    Map mapSingletonMap2 = Collections.singletonMap("region", Locale.getDefault().getCountry());
                    mapSingletonMap2.getClass();
                    return new lr8("api/profile", mapSingletonMap2);
                }
                break;
            case 111981106:
                if (str.equals("vault")) {
                    return new lr8("api/vault", cn4Var);
                }
                break;
            case 224189799:
                if (str.equals("bubbles")) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (String str2 : kv2.n("cursor", "date")) {
                        String strX5 = X(str2, map);
                        if (strX5 != null && strX5.length() != 0) {
                            linkedHashMap.put(str2, strX5);
                        }
                    }
                    return new lr8("api/bubbles", linkedHashMap);
                }
                break;
            case 1564195625:
                if (str.equals("character")) {
                    return new lr8("api/character", cn4Var);
                }
                break;
            case 1824243588:
                if (str.equals("character_avatar_history")) {
                    return new lr8("api/character/avatar/history", cn4Var);
                }
                break;
            case 1970385017:
                if (str.equals("character_settings")) {
                    return new lr8("api/character/settings", cn4Var);
                }
                break;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : jv2.m0(map.entrySet(), new p55(16))) {
            String str3 = (String) entry.getKey();
            b bVar = (b) entry.getValue();
            String strA = null;
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar != null) {
                if (!dVar.c()) {
                    dVar = null;
                }
                if (dVar != null) {
                    strA = dVar.a();
                }
            }
            if (strA != null && strA.length() != 0) {
                linkedHashMap2.put(str3, strA);
            }
        }
        return new lr8("api/screens/".concat(str), linkedHashMap2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object p(p73 p73Var, String str, kf3 kf3Var) {
        ea3 ea3Var;
        Object value;
        h73 h73Var;
        z1b z1bVar;
        p73 p73Var2 = p73Var;
        String str2 = str;
        if (kf3Var instanceof ea3) {
            ea3Var = (ea3) kf3Var;
            int i = ea3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ea3Var.d = i - Integer.MIN_VALUE;
            } else {
                ea3Var = new ea3(kf3Var);
            }
        } else {
            ea3Var = new ea3(kf3Var);
        }
        Object objE = ea3Var.c;
        int i2 = ea3Var.d;
        if (i2 == 0) {
            mwc.g(objE);
            clb clbVar = p73Var2.d;
            do {
                value = clbVar.getValue();
                h73Var = (h73) value;
                z1bVar = h73Var.p;
                z1bVar.getClass();
            } while (!clbVar.a(value, h73.a(h73Var, null, null, null, false, false, false, false, null, false, null, null, null, null, null, z1b.a(z1bVar, q2b.h(z1bVar.a, str2), false, false, false, 14), 0, 98303)));
            p9 p9Var = p73Var2.b;
            xvb xvbVar = new xvb(str2);
            ea3Var.a = p73Var2;
            ea3Var.b = str2;
            ea3Var.d = 1;
            List list = p9.h;
            objE = p9Var.e(xvbVar, null, ea3Var);
            zh3 zh3Var = zh3.a;
            if (objE == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = ea3Var.b;
            p73 p73Var3 = ea3Var.a;
            mwc.g(objE);
            str2 = str3;
            p73Var2 = p73Var3;
        }
        boolean zA = ((xwb) objE).a();
        if (zA) {
            p73Var2.b(fn4.a, new ad2(str2, 10));
        }
        return Boolean.valueOf(zA);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    public static final void q(p73 p73Var, String str, String str2) {
        Object so9Var;
        p73Var.getClass();
        qha qhaVar = p73Var.A;
        cf3 cf3Var = p73Var.a.c;
        String strS = sob.S(str, "/");
        int i = 1;
        List listX = sob.X(strS, new char[]{'/'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        to9 to9Var = to9.a;
        qo9 qo9Var = qo9.a;
        jf3 jf3Var = null;
        if (zIsEmpty) {
            so9Var = null;
        } else if (arrayList.size() == 1) {
            String str3 = (String) arrayList.get(0);
            if (rg6.d(str3, "handoffs")) {
                so9Var = qo9Var;
            } else if (rg6.d(str3, "scheduled-actions")) {
                so9Var = to9Var;
            } else {
                so9Var = null;
            }
        } else if (rg6.d(arrayList.get(0), "widgets") && arrayList.size() == 2) {
            if (b.contains(arrayList.get(1))) {
                so9Var = null;
            } else {
                so9Var = new uo9(strS);
            }
        } else if (rg6.d(arrayList.get(0), "sheets")) {
            so9Var = new ro9(strS);
        } else if (rg6.d(arrayList.get(0), "handoffs") && arrayList.size() == 2) {
            so9Var = new po9((String) arrayList.get(1));
        } else if (rg6.d(arrayList.get(0), "handoffs") && arrayList.size() == 3 && x40.O(new String[]{"plan.md", "log.md", "result.md"}).contains(arrayList.get(2))) {
            so9Var = new po9((String) arrayList.get(1));
        } else if (rg6.d(arrayList.get(0), "scheduled-actions") && arrayList.size() == 2) {
            so9Var = new so9((String) arrayList.get(1));
        } else if (rg6.d(arrayList.get(0), "scheduled-actions") && arrayList.size() == 3 && rg6.d(arrayList.get(2), "action.md")) {
            so9Var = new so9((String) arrayList.get(1));
        } else {
            so9Var = null;
        }
        if (so9Var == null) {
            return;
        }
        if (so9Var instanceof ro9) {
            w(p73Var, new efa(((ro9) so9Var).a, null));
            return;
        }
        if (so9Var instanceof uo9) {
            rea reaVar = ega.a;
            String str4 = ((uo9) so9Var).a;
            String strC0 = sob.c0('/', str4, str4);
            reaVar.getClass();
            w(p73Var, new dga(str4, rea.d(strC0), str2));
            return;
        }
        if (so9Var instanceof po9) {
            String str5 = ((po9) so9Var).a;
            el5 el5Var = (el5) qhaVar.c.get(str5);
            if (el5Var == null) {
                wye.e(cf3Var, null, null, new r73(p73Var, str5, jf3Var, i), 3);
                return;
            }
            ega.a.getClass();
            w(p73Var, el5Var == el5.PLANNED ? new yea(str5) : new zea(str5, rea.d(str5)));
            wye.e(cf3Var, null, null, new fs1(el5Var, p73Var, str5, jf3Var, 26), 3);
            return;
        }
        if (so9Var instanceof so9) {
            String str6 = ((so9) so9Var).a;
            Boolean bool = (Boolean) qhaVar.d.get(str6);
            if (bool != null) {
                w(p73Var, bool.booleanValue() ? new rfa(str6, null, null, true) : new qfa(str6));
                return;
            } else {
                wye.e(cf3Var, null, null, new r73(str6, p73Var, null), 3);
                return;
            }
        }
        if (so9Var.equals(qo9Var)) {
            w(p73Var, new yfa(null, null));
        } else if (so9Var.equals(to9Var)) {
            w(p73Var, ufa.b);
        } else {
            x21.d();
        }
    }

    public static final void r(p73 p73Var, String str) {
        Object ev9Var;
        String scheme;
        p73Var.getClass();
        try {
            ev9Var = Uri.parse(str);
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        Uri uri = (Uri) ev9Var;
        if (uri == null || (scheme = uri.getScheme()) == null || scheme.length() == 0) {
            return;
        }
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
        intentAddFlags.getClass();
        try {
            p73Var.a.a.startActivity(intentAddFlags);
        } catch (Throwable unused) {
        }
    }

    public static final void s(p73 p73Var) {
        p73Var.getClass();
        rea reaVar = ega.a;
        w10 w10Var = p73Var.a;
        cy2 cy2Var = (cy2) w10Var.o0.j.getValue();
        reaVar.getClass();
        ega egaVarB = rea.b("usage", cn4.a, cy2Var);
        if (egaVarB == null) {
            return;
        }
        lha.P(w10Var.r0, egaVarB, null, null, 14);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final Object t(p73 p73Var, wwb wwbVar, ma5 ma5Var, jf3 jf3Var) {
        ga3 ga3Var;
        ?? r2;
        jo9 jo9Var;
        Object objP;
        Object value;
        h73 h73Var;
        z1b z1bVar;
        ?? r3;
        Throwable th;
        clb clbVar;
        Object value2;
        h73 h73Var2;
        Object value3;
        h73 h73Var3;
        z1b z1bVar2;
        Object value4;
        h73 h73Var4;
        p73 p73Var2 = p73Var;
        wwb wwbVar2 = wwbVar;
        if (jf3Var instanceof ga3) {
            ga3Var = (ga3) jf3Var;
            int i = ga3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ga3Var.f = i - Integer.MIN_VALUE;
            } else {
                ga3Var = new ga3(jf3Var);
            }
        } else {
            ga3Var = new ga3(jf3Var);
        }
        Object obj = ga3Var.e;
        int i2 = ga3Var.f;
        boolean z = true;
        if (i2 == 0) {
            mwc.g(obj);
            r2 = wwbVar2 instanceof gwb;
            if (r2 != 0) {
                p73Var2.getClass();
                clb clbVar2 = p73Var2.d;
                do {
                    value = clbVar2.getValue();
                    h73Var = (h73) value;
                    z1bVar = h73Var.p;
                    z1bVar.getClass();
                } while (!clbVar2.a(value, h73.a(h73Var, null, null, null, false, false, false, false, null, false, null, null, null, null, null, z1b.a(z1bVar, null, false, true, false, 11), 0, 98303)));
            }
            jo9Var = new jo9();
            try {
                ga3Var.a = p73Var2;
                ga3Var.b = wwbVar2;
                ga3Var.c = jo9Var;
                ga3Var.d = r2 == true ? 1 : 0;
                ga3Var.f = 1;
                objP = P(p73Var2, wwbVar2, ma5Var, ga3Var);
                zh3 zh3Var = zh3.a;
                r2 = r2;
                if (objP == zh3Var) {
                    return zh3Var;
                }
            } catch (Throwable th2) {
                th = th2;
                r3 = r2;
                if (r3 != 0) {
                    p73Var2.getClass();
                    clbVar = p73Var2.d;
                    do {
                        value2 = clbVar.getValue();
                        h73Var2 = (h73) value2;
                    } while (!clbVar.a(value2, h73.a(h73Var2, null, null, null, false, false, false, false, null, false, null, null, null, null, null, u(h73Var2.p), 0, 98303)));
                }
                throw th;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i3 = ga3Var.d;
            jo9Var = ga3Var.c;
            wwbVar2 = ga3Var.b;
            p73 p73Var3 = ga3Var.a;
            try {
                mwc.g(obj);
                r2 = i3;
                p73Var2 = p73Var3;
                objP = obj;
            } catch (Throwable th3) {
                th = th3;
                r3 = i3;
                p73Var2 = p73Var3;
                if (r3 != 0 && !jo9Var.a) {
                    p73Var2.getClass();
                    clbVar = p73Var2.d;
                    do {
                        value2 = clbVar.getValue();
                        h73Var2 = (h73) value2;
                    } while (!clbVar.a(value2, h73.a(h73Var2, null, null, null, false, false, false, false, null, false, null, null, null, null, null, u(h73Var2.p), 0, 98303)));
                }
                throw th;
            }
        }
        jc6 jc6Var = (jc6) objP;
        if (r2 == 0 || !jc6Var.a) {
            z = false;
        }
        jo9Var.a = z;
        jc6 jc6Var2 = (jc6) objP;
        if (r2 != 0 && !z) {
            p73Var2.getClass();
            clb clbVar3 = p73Var2.d;
            do {
                value4 = clbVar3.getValue();
                h73Var4 = (h73) value4;
            } while (!clbVar3.a(value4, h73.a(h73Var4, null, null, null, false, false, false, false, null, false, null, null, null, null, null, u(h73Var4.p), 0, 98303)));
        }
        boolean z2 = jo9Var.a;
        fn4 fn4Var = fn4.a;
        if (z2) {
            go7 go7Var = nb3.a;
            p73Var2.getClass();
            p73Var2.b(fn4Var, new ad2("", 16));
        }
        if (jc6Var2.a) {
            if (wwbVar2 instanceof hwb) {
                String str = ((h73) p73Var2.e.a.getValue()).l.b0;
                p73Var2.b(fn4Var, new ze2((hwb) wwbVar2, 13));
                V(p73Var2, str);
            }
            if (wwbVar2 instanceof tvb) {
                p73Var2.getClass();
                clb clbVar4 = p73Var2.d;
                do {
                    value3 = clbVar4.getValue();
                    h73Var3 = (h73) value3;
                    z1bVar2 = h73Var3.p;
                    z1bVar2.getClass();
                } while (!clbVar4.a(value3, h73.a(h73Var3, null, null, null, false, false, false, false, null, false, null, null, null, null, null, z1b.a(z1bVar2, null, false, false, true, 7), 0, 98303)));
            }
        }
        return jc6Var2;
    }

    public static final z1b u(z1b z1bVar) {
        z1bVar.getClass();
        return z1b.a(z1bVar, null, false, false, false, 11);
    }

    public static final String v(String str) {
        if (!zob.t(str, "phone-calls/", false) || str.length() == 12) {
            return null;
        }
        return sob.S(str, "phone-calls/");
    }

    public static final void w(p73 p73Var, ega egaVar) {
        w10 w10Var = p73Var.a;
        lha lhaVar = w10Var.r0;
        if (egaVar.c((cy2) w10Var.o0.j.getValue()) != null) {
            lha.P(lhaVar, egaVar, null, null, 14);
            return;
        }
        Set set = lha.E;
        lhaVar.O(true);
        lhaVar.d0("");
    }

    public static final void x(p73 p73Var, Collection collection, int i) {
        p73Var.getClass();
        collection.getClass();
        if (collection.isEmpty()) {
            return;
        }
        wye.e(p73Var.a.c, null, null, new qn(collection, p73Var.A.b, i, p73Var, (jf3) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object y(p73 p73Var, String str, kf3 kf3Var) {
        ha3 ha3Var;
        int i;
        bca bcaVar;
        if (kf3Var instanceof ha3) {
            ha3Var = (ha3) kf3Var;
            int i2 = ha3Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ha3Var.d = i2 - Integer.MIN_VALUE;
            } else {
                ha3Var = new ha3(kf3Var);
            }
        } else {
            ha3Var = new ha3(kf3Var);
        }
        Object objS = ha3Var.c;
        int i3 = ha3Var.d;
        if (i3 == 0) {
            mwc.g(objS);
            bca bcaVar2 = p73Var.A.b;
            int iD = bcaVar2.d("explore-sections");
            ia3 ia3Var = new ia3(iD, p73Var, null, bcaVar2, str);
            ha3Var.a = bcaVar2;
            ha3Var.b = iD;
            ha3Var.d = 1;
            objS = bcaVar2.s(iD, ia3Var, ha3Var);
            zh3 zh3Var = zh3.a;
            if (objS == zh3Var) {
                return zh3Var;
            }
            i = iD;
            bcaVar = bcaVar2;
        } else {
            if (i3 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = ha3Var.b;
            bcaVar = ha3Var.a;
            mwc.g(objS);
        }
        String str2 = (String) objS;
        bcaVar.f(i);
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object z(Function1 function1, kf3 kf3Var) {
        ja3 ja3Var;
        if (kf3Var instanceof ja3) {
            ja3Var = (ja3) kf3Var;
            int i = ja3Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ja3Var.b = i - Integer.MIN_VALUE;
            } else {
                ja3Var = new ja3(kf3Var);
            }
        } else {
            ja3Var = new ja3(kf3Var);
        }
        Object obj = ja3Var.a;
        int i2 = ja3Var.b;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            ja3Var.b = 1;
            Object objInvoke = function1.invoke(ja3Var);
            Object obj2 = zh3.a;
            return objInvoke == obj2 ? obj2 : objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }
}
