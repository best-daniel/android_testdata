package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e12 {
    public static final Set a = x40.O(new String[]{"member_added", "member_removed", "room_renamed"});

    public static final List a(String str, Map map) {
        List listB;
        jp6 jp6Var = (jp6) map.get(str);
        if (jp6Var == null || (listB = jp6Var.b()) == null) {
            return bn4.a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            String strE = ((jp6) it.next()).e();
            if (strE != null) {
                arrayList.add(strE);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x01c7 A[DONT_INVERT, PHI: r17
      0x01c7: PHI (r17v12 rp2) = (r17v5 rp2), (r17v7 rp2), (r17v13 rp2) binds: [B:104:0x01c3, B:63:0x00fd, B:20:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:126:0x0201  */
    /* JADX WARN: Code duplicated, block: B:135:0x0220  */
    /* JADX WARN: Code duplicated, block: B:138:0x0227  */
    /* JADX WARN: Code duplicated, block: B:142:0x022f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0236 A[PHI: r17
      0x0236: PHI (r17v3 rp2) = 
      (r17v2 rp2)
      (r17v5 rp2)
      (r17v6 rp2)
      (r17v6 rp2)
      (r17v6 rp2)
      (r17v7 rp2)
      (r17v12 rp2)
      (r17v12 rp2)
      (r17v12 rp2)
      (r17v12 rp2)
      (r17v12 rp2)
      (r17v12 rp2)
      (r17v12 rp2)
     binds: [B:16:0x0047, B:104:0x01c3, B:66:0x0109, B:76:0x0131, B:77:0x0133, B:63:0x00fd, B:106:0x01c7, B:108:0x01cf, B:139:0x0229, B:141:0x022d, B:131:0x0219, B:133:0x021d, B:119:0x01ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0044. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static t42 b(pz0 pz0Var, yo2 yo2Var) {
        String strE;
        rp2 rp2Var;
        rp2 pp2Var;
        Double dC;
        ArrayList arrayList;
        yo2 yo2Var2;
        rp2 op2Var;
        List listB;
        int iDoubleValue;
        Double dC2;
        String str;
        int iHashCode;
        Double dC3;
        Map map = (Map) pz0Var.c;
        jp6 jp6Var = (jp6) map.get("kind");
        if (jp6Var == null || (strE = jp6Var.e()) == null) {
            return null;
        }
        jp6 jp6Var2 = (jp6) map.get("seq");
        Integer numValueOf = (jp6Var2 == null || (dC3 = jp6Var2.c()) == null) ? null : Integer.valueOf((int) dC3.doubleValue());
        if (numValueOf != null) {
            switch (strE.hashCode()) {
                case -2078118715:
                    rp2Var = null;
                    if (!strE.equals("subagent")) {
                        pp2Var = rp2Var;
                    } else if (yo2Var != null) {
                        pp2Var = rp2Var;
                    } else {
                        str = yo2Var.a;
                        if (rg6.d(str, strE)) {
                            pp2Var = rp2Var;
                        } else {
                            String str2 = yo2Var.z;
                            iHashCode = str.hashCode();
                            if (iHashCode != -2078118715) {
                                if (str.equals("subagent") && (yo2Var.n == null || yo2Var.o == null)) {
                                    pp2Var = rp2Var;
                                } else {
                                    pp2Var = new pp2(yo2Var);
                                }
                            } else if (iHashCode != -887328209) {
                                if (str.equals("system")) {
                                    Set set = lq2.l;
                                    if (naf.d(yo2Var) != null && !rg6.d(str2, "chat_response_interrupted") && !rg6.d(str2, "social_departure") && (!jv2.I(a, str2) || yo2Var.A == null)) {
                                        pp2Var = rp2Var;
                                        break;
                                    }
                                }
                                pp2Var = new pp2(yo2Var);
                            } else if (iHashCode == 717817685 && str.equals("agent_request") && yo2Var.m == null) {
                                pp2Var = rp2Var;
                            } else {
                                pp2Var = new pp2(yo2Var);
                            }
                        }
                    }
                    break;
                case -1262445785:
                    rp2Var = null;
                    if (strE.equals("agent_request_state")) {
                        jp6 jp6Var3 = (jp6) map.get("id");
                        String strE2 = jp6Var3 != null ? jp6Var3.e() : null;
                        jp6 jp6Var4 = (jp6) map.get("state");
                        String strE3 = jp6Var4 != null ? jp6Var4.e() : null;
                        if (strE2 != null && strE3 != null) {
                            int iIntValue = numValueOf.intValue();
                            jp6 jp6Var5 = (jp6) map.get("option_id");
                            String strE4 = jp6Var5 != null ? jp6Var5.e() : null;
                            jp6 jp6Var6 = (jp6) map.get("screenshot");
                            String strE5 = jp6Var6 != null ? jp6Var6.e() : null;
                            jp6 jp6Var7 = (jp6) map.get("option_ids");
                            if (jp6Var7 == null || (listB = jp6Var7.b()) == null) {
                                arrayList = null;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = listB.iterator();
                                while (it.hasNext()) {
                                    String strE6 = ((jp6) it.next()).e();
                                    if (strE6 != null) {
                                        arrayList2.add(strE6);
                                    }
                                }
                                arrayList = arrayList2;
                            }
                            b bVar = (b) ((c) pz0Var.b).get("answer_message");
                            if (bVar != null) {
                                ao6 ao6Var = tq2.a;
                                yo2Var2 = (yo2) tq2.a(yo2.Companion.serializer(), bVar);
                            } else {
                                yo2Var2 = null;
                            }
                            op2Var = new op2(new np2(iIntValue, strE2, strE3, strE4, strE5, arrayList, yo2Var2));
                            pp2Var = op2Var;
                            break;
                        }
                    }
                    pp2Var = rp2Var;
                    break;
                case -887328209:
                    rp2Var = null;
                    if (!strE.equals("system")) {
                        pp2Var = rp2Var;
                    } else if (yo2Var != null) {
                        pp2Var = rp2Var;
                    } else {
                        str = yo2Var.a;
                        if (rg6.d(str, strE)) {
                            pp2Var = rp2Var;
                        } else {
                            String str3 = yo2Var.z;
                            iHashCode = str.hashCode();
                            if (iHashCode != -2078118715) {
                                if (str.equals("subagent")) {
                                    pp2Var = rp2Var;
                                }
                                pp2Var = new pp2(yo2Var);
                            } else if (iHashCode != -887328209) {
                                if (str.equals("system")) {
                                    Set set2 = lq2.l;
                                    if (naf.d(yo2Var) != null) {
                                    }
                                }
                                pp2Var = new pp2(yo2Var);
                            } else {
                                if (iHashCode == 717817685) {
                                    pp2Var = rp2Var;
                                }
                                pp2Var = new pp2(yo2Var);
                            }
                        }
                    }
                    break;
                case -867509719:
                    if (strE.equals("reaction")) {
                        jp6 jp6Var8 = (jp6) map.get("target_id");
                        String strE7 = jp6Var8 != null ? jp6Var8.e() : null;
                        jp6 jp6Var9 = (jp6) map.get("actor");
                        String strE8 = jp6Var9 != null ? jp6Var9.e() : null;
                        jp6 jp6Var10 = (jp6) map.get("emoji");
                        String strE9 = jp6Var10 != null ? jp6Var10.e() : null;
                        jp6 jp6Var11 = (jp6) map.get("at");
                        Double dC4 = jp6Var11 != null ? jp6Var11.c() : null;
                        if (strE7 != null && strE8 != null && strE9 != null && dC4 != null) {
                            int iIntValue2 = numValueOf.intValue();
                            jp6 jp6Var12 = (jp6) map.get("part");
                            if (jp6Var12 == null || (dC2 = jp6Var12.c()) == null) {
                                rp2Var = null;
                                iDoubleValue = 0;
                            } else {
                                rp2Var = null;
                                iDoubleValue = (int) dC2.doubleValue();
                            }
                            op2Var = new qp2(new iq2(iIntValue2, strE7, iDoubleValue, strE8, strE9, dC4.doubleValue()));
                            pp2Var = op2Var;
                        }
                    }
                    rp2Var = null;
                    pp2Var = rp2Var;
                    break;
                case 3045982:
                    if (strE.equals("call")) {
                        rp2Var = null;
                        if (yo2Var != null) {
                            str = yo2Var.a;
                            if (rg6.d(str, strE)) {
                                String str4 = yo2Var.z;
                                iHashCode = str.hashCode();
                                if (iHashCode != -2078118715) {
                                    if (str.equals("subagent")) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else if (iHashCode != -887328209) {
                                    if (str.equals("system")) {
                                        Set set3 = lq2.l;
                                        if (naf.d(yo2Var) != null) {
                                        }
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else {
                                    if (iHashCode == 717817685) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                }
                            }
                        }
                    } else {
                        rp2Var = null;
                    }
                    pp2Var = rp2Var;
                    break;
                case 3599307:
                    if (strE.equals("user")) {
                        rp2Var = null;
                        if (yo2Var != null) {
                            str = yo2Var.a;
                            if (rg6.d(str, strE)) {
                                String str5 = yo2Var.z;
                                iHashCode = str.hashCode();
                                if (iHashCode != -2078118715) {
                                    if (str.equals("subagent")) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else if (iHashCode != -887328209) {
                                    if (str.equals("system")) {
                                        Set set4 = lq2.l;
                                        if (naf.d(yo2Var) != null) {
                                        }
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else {
                                    if (iHashCode == 717817685) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                }
                            }
                        }
                    } else {
                        rp2Var = null;
                    }
                    pp2Var = rp2Var;
                    break;
                case 717817685:
                    if (strE.equals("agent_request")) {
                        rp2Var = null;
                        if (yo2Var != null) {
                            str = yo2Var.a;
                            if (rg6.d(str, strE)) {
                                String str6 = yo2Var.z;
                                iHashCode = str.hashCode();
                                if (iHashCode != -2078118715) {
                                    if (str.equals("subagent")) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else if (iHashCode != -887328209) {
                                    if (str.equals("system")) {
                                        Set set5 = lq2.l;
                                        if (naf.d(yo2Var) != null) {
                                        }
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else {
                                    if (iHashCode == 717817685) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                }
                            }
                        }
                    } else {
                        rp2Var = null;
                    }
                    pp2Var = rp2Var;
                    break;
                case 1429828318:
                    if (strE.equals("assistant")) {
                        rp2Var = null;
                        if (yo2Var != null) {
                            str = yo2Var.a;
                            if (rg6.d(str, strE)) {
                                String str7 = yo2Var.z;
                                iHashCode = str.hashCode();
                                if (iHashCode != -2078118715) {
                                    if (str.equals("subagent")) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else if (iHashCode != -887328209) {
                                    if (str.equals("system")) {
                                        Set set6 = lq2.l;
                                        if (naf.d(yo2Var) != null) {
                                        }
                                    }
                                    pp2Var = new pp2(yo2Var);
                                } else {
                                    if (iHashCode == 717817685) {
                                    }
                                    pp2Var = new pp2(yo2Var);
                                }
                            }
                        }
                    } else {
                        rp2Var = null;
                    }
                    pp2Var = rp2Var;
                    break;
                default:
                    rp2Var = null;
                    pp2Var = rp2Var;
                    break;
            }
        } else {
            rp2Var = null;
            pp2Var = rp2Var;
        }
        jp6 jp6Var13 = (jp6) map.get("channel");
        String strE10 = jp6Var13 != null ? jp6Var13.e() : rp2Var;
        jp6 jp6Var14 = (jp6) map.get("prev_seq");
        return new t42(strE, strE10, numValueOf, pp2Var, (jp6Var14 == null || (dC = jp6Var14.c()) == null) ? rp2Var : Integer.valueOf((int) dC.doubleValue()));
    }
}
