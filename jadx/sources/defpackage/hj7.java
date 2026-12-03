package defpackage;

import com.pickle.client.app.auth.LoginSessionRequestError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hj7 {
    public static final MediaType h;
    public final HttpUrl a;
    public final OkHttpClient b;
    public final ma5 c;
    public final String d;
    public final wy e;
    public final OkHttpClient f;
    public volatile ew g;

    static {
        kp9 kp9Var = MediaType.d;
        h = MediaType.Companion.a("application/json");
    }

    public hj7(HttpUrl httpUrl, String str, wy wyVar) {
        v6.a.getClass();
        OkHttpClient okHttpClientA = u6.a();
        vn6 vn6Var = new vn6(16);
        httpUrl.getClass();
        okHttpClientA.getClass();
        this.a = httpUrl;
        this.b = okHttpClientA;
        this.c = vn6Var;
        this.d = str;
        this.e = wyVar;
        OkHttpClient.Builder builderC = okHttpClientA.c();
        builderC.f = false;
        builderC.i = false;
        builderC.j = false;
        this.f = new OkHttpClient(builderC);
    }

    public static LoginSessionRequestError b() {
        return new LoginSessionRequestError("invalid_response", 200, null, null, null, null, 252);
    }

    public static c d(c cVar, x20 x20Var) {
        Map mapSingletonMap;
        if (x20Var == null) {
            return cVar;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long l = x20Var.c;
        if (l != null) {
            d dVarB = tn6.b(Long.valueOf(l.longValue()));
            dVarB.getClass();
        }
        String str = x20Var.d;
        if (str != null) {
        }
        String str2 = x20Var.e;
        if (str2 != null) {
        }
        c cVar2 = new c(linkedHashMap);
        cVar.getClass();
        if (cVar.isEmpty()) {
            mapSingletonMap = Collections.singletonMap("app_proof", cVar2);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(cVar);
            linkedHashMap2.put("app_proof", cVar2);
            mapSingletonMap = linkedHashMap2;
        }
        return new c(mapSingletonMap);
    }

    public static /* synthetic */ Object l(hj7 hj7Var, String str, c cVar, OkHttpClient okHttpClient, kf3 kf3Var, int i) {
        if ((i & 8) != 0) {
            okHttpClient = hj7Var.b;
        }
        return hj7Var.k(str, cVar, cn4.a, okHttpClient, kf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object n(qi7 qi7Var, ew ewVar, kf3 kf3Var) {
        cj7 cj7Var;
        boolean zBooleanValue;
        if (kf3Var instanceof cj7) {
            cj7Var = (cj7) kf3Var;
            int i = cj7Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cj7Var.b = i - Integer.MIN_VALUE;
            } else {
                cj7Var = new cj7(kf3Var);
            }
        } else {
            cj7Var = new cj7(kf3Var);
        }
        Object objG = cj7Var.a;
        int i2 = cj7Var.b;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objG);
            String str = qi7Var.f;
            zBooleanValue = false;
            Object[] objArr = 0;
            if (str != null) {
                cj7Var.b = 1;
                objG = wye.g(ewVar.h, new yv(ewVar, str, jf3Var, objArr == true ? 1 : 0), cj7Var);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(objG);
        zBooleanValue = ((Boolean) objG).booleanValue();
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dd, code lost:
    
        if (r3 == r10) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object o(defpackage.jo9 r21, defpackage.oo9 r22, defpackage.ew r23, defpackage.qi7 r24, defpackage.hj7 r25, defpackage.c20 r26, com.pickle.client.app.auth.LoginSessionRequestError r27, defpackage.kf3 r28) throws com.pickle.client.app.auth.LoginSessionRequestError {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj7.o(jo9, oo9, ew, qi7, hj7, c20, com.pickle.client.app.auth.LoginSessionRequestError, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, String str3, String str4, kf3 kf3Var) throws LoginSessionRequestError {
        si7 si7Var;
        String strE;
        Double dC;
        if (kf3Var instanceof si7) {
            si7Var = (si7) kf3Var;
            int i = si7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                si7Var.c = i - Integer.MIN_VALUE;
            } else {
                si7Var = new si7(this, kf3Var);
            }
        } else {
            si7Var = new si7(this, kf3Var);
        }
        Object objL = si7Var.a;
        int i2 = si7Var.c;
        if (i2 == 0) {
            mwc.g(objL);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c cVar = new c(linkedHashMap);
            si7Var.c = 1;
            objL = l(this, "api/app-attestation/keys", cVar, this.f, si7Var, 4);
            zh3 zh3Var = zh3.a;
            if (objL == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objL);
        }
        Map map = (Map) objL;
        jp6 jp6Var = (jp6) map.get("key_ticket");
        if (jp6Var != null && (strE = jp6Var.e()) != null) {
            String str5 = strE.length() > 0 ? strE : null;
            if (str5 != null) {
                jp6 jp6Var2 = (jp6) map.get("expires_in");
                if (jp6Var2 == null || (dC = jp6Var2.c()) == null) {
                    throw b();
                }
                return new f20(str5, (int) dC.doubleValue());
            }
        }
        throw b();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0232  */
    /* JADX WARN: Code duplicated, block: B:104:0x023d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0242  */
    /* JADX WARN: Code duplicated, block: B:117:0x026c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0274  */
    /* JADX WARN: Code duplicated, block: B:125:0x028a  */
    /* JADX WARN: Code duplicated, block: B:127:0x028d  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0153  */
    /* JADX WARN: Code duplicated, block: B:41:0x0158  */
    /* JADX WARN: Code duplicated, block: B:43:0x015b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0164  */
    /* JADX WARN: Code duplicated, block: B:47:0x0169  */
    /* JADX WARN: Code duplicated, block: B:58:0x018b  */
    /* JADX WARN: Code duplicated, block: B:60:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:63:0x019d  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0203  */
    /* JADX WARN: Code duplicated, block: B:92:0x020d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0212  */
    /* JADX WARN: Code duplicated, block: B:96:0x021d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0222  */
    public final Object c(pi7 pi7Var, kf3 kf3Var) throws LoginSessionRequestError {
        ti7 ti7Var;
        pi7 pi7Var2;
        lr8 lr8Var;
        qi7 qi7Var;
        Map map;
        jp6 jp6Var;
        String strE;
        int iHashCode;
        jp6 jp6Var2;
        String strE2;
        String str;
        jp6 jp6Var3;
        String strE3;
        jp6 jp6Var4;
        String strE4;
        jp6 jp6Var5;
        String strE5;
        jp6 jp6Var6;
        String strE6;
        jp6 jp6Var7;
        String strE7;
        jp6 jp6Var8;
        List listB;
        ArrayList arrayList;
        Iterator it;
        jp6 jp6Var9;
        String strE8;
        String strE9;
        zna znaVarE;
        if (kf3Var instanceof ti7) {
            ti7Var = (ti7) kf3Var;
            int i = ti7Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ti7Var.e = i - Integer.MIN_VALUE;
            } else {
                ti7Var = new ti7(this, kf3Var);
            }
        } else {
            ti7Var = new ti7(this, kf3Var);
        }
        Object objM = ti7Var.c;
        Object obj = zh3.a;
        int i2 = ti7Var.e;
        if (i2 == 0) {
            mwc.g(objM);
            String str2 = nq7.a;
            pi7Var2 = pi7Var;
            ti7Var.a = pi7Var2;
            ti7Var.e = 1;
            Object objW = nq7.c.w(ti7Var);
            if (objW != obj) {
                objW = iic.a;
            }
            if (objW != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            pi7 pi7Var3 = ti7Var.a;
            mwc.g(objM);
            pi7Var2 = pi7Var3;
        } else {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qi7Var = ti7Var.b;
            mwc.g(objM);
        }
        map = (Map) objM;
        jp6Var = (jp6) map.get("status");
        if (jp6Var != null) {
            strE = jp6Var.e();
        } else {
            strE = null;
        }
        if (strE != null) {
            iHashCode = strE.hashCode();
            if (iHashCode != -1292907214) {
                if (iHashCode != -1179159893) {
                    if (iHashCode == 914464452 && strE.equals("second_factor_required")) {
                        jp6Var7 = (jp6) map.get("challenge_id");
                        if (jp6Var7 != null && (strE7 = jp6Var7.e()) != null) {
                            if (strE7.length() <= 0) {
                                strE7 = null;
                            }
                            if (strE7 != null) {
                                jp6Var8 = (jp6) map.get("methods");
                                if (jp6Var8 != null) {
                                    listB = jp6Var8.b();
                                } else {
                                    listB = null;
                                }
                                if (listB == null) {
                                    listB = bn4.a;
                                }
                                arrayList = new ArrayList();
                                it = listB.iterator();
                                while (it.hasNext()) {
                                    strE9 = ((jp6) it.next()).e();
                                    if (strE9 != null) {
                                        zna.b.getClass();
                                        znaVarE = jr6.e(strE9);
                                    } else {
                                        znaVarE = null;
                                    }
                                    if (znaVarE != null) {
                                        arrayList.add(znaVarE);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    throw b();
                                }
                                jp6Var9 = (jp6) map.get("phone");
                                if (jp6Var9 != null || (strE8 = jp6Var9.e()) == null) {
                                    strE8 = "";
                                }
                                return new ek7(new yna(strE7, strE8, arrayList));
                            }
                        }
                        throw b();
                    }
                } else if (strE.equals("issued")) {
                    jp6Var3 = (jp6) map.get("user_id");
                    if (jp6Var3 != null) {
                        strE3 = jp6Var3.e();
                    } else {
                        strE3 = null;
                    }
                    jp6Var4 = (jp6) map.get("login_session_token");
                    if (jp6Var4 != null) {
                        strE4 = jp6Var4.e();
                    } else {
                        strE4 = null;
                    }
                    jp6Var5 = (jp6) map.get("login_session_jwt");
                    if (jp6Var5 != null) {
                        strE5 = jp6Var5.e();
                    } else {
                        strE5 = null;
                    }
                    jp6Var6 = (jp6) map.get("expires_at");
                    if (jp6Var6 != null) {
                        strE6 = jp6Var6.e();
                    } else {
                        strE6 = null;
                    }
                    if (strE3 != null || strE4 == null || strE5 == null || strE6 == null) {
                        throw b();
                    }
                    mh6 mh6Var = new mh6(strE3, strE4, strE5, strE6);
                    xub xubVar = qi7Var.g;
                    return new ck7(mh6Var, xubVar.d() ? (ht9) xubVar.getValue() : null, qi7Var.i);
                }
            } else if (strE.equals("phone_verification_required")) {
                jp6Var2 = (jp6) map.get("identity_ticket");
                if (jp6Var2 != null && (strE2 = jp6Var2.e()) != null) {
                    str = strE2.length() > 0 ? strE2 : null;
                    if (str != null) {
                        return new dk7(str);
                    }
                }
                throw b();
            }
        }
        throw b();
        if (pi7Var2 instanceof oi7) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str3 = ((oi7) pi7Var2).a;
            lr8Var = new lr8(new c(linkedHashMap), str3);
        } else if (pi7Var2 instanceof li7) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            li7 li7Var = (li7) pi7Var2;
            String str4 = li7Var.b;
            lr8Var = new lr8(new c(linkedHashMap2), str4);
        } else if (pi7Var2 instanceof mi7) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            mi7 mi7Var = (mi7) pi7Var2;
            String str5 = mi7Var.a;
            lr8Var = new lr8(new c(linkedHashMap3), str5);
        } else {
            if (!(pi7Var2 instanceof ni7)) {
                x21.d();
                return null;
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            ni7 ni7Var = (ni7) pi7Var2;
            String str6 = ni7Var.a;
            lr8Var = new lr8(new c(linkedHashMap4), str6);
        }
        qi7 qi7Var2 = new qi7(z20.d, (String) lr8Var.b, "api/login-sessions", (c) lr8Var.a, cn4.a, null);
        ti7Var.a = null;
        ti7Var.b = qi7Var2;
        ti7Var.e = 2;
        objM = m(qi7Var2, ti7Var);
        if (objM != obj) {
            qi7Var = qi7Var2;
            map = (Map) objM;
            jp6Var = (jp6) map.get("status");
            if (jp6Var != null) {
                strE = jp6Var.e();
            } else {
                strE = null;
            }
            if (strE != null) {
                iHashCode = strE.hashCode();
                if (iHashCode != -1292907214) {
                    if (iHashCode != -1179159893) {
                        if (iHashCode == 914464452) {
                            jp6Var7 = (jp6) map.get("challenge_id");
                            if (jp6Var7 != null) {
                                if (strE7.length() <= 0) {
                                    strE7 = null;
                                }
                                if (strE7 != null) {
                                    jp6Var8 = (jp6) map.get("methods");
                                    if (jp6Var8 != null) {
                                        listB = jp6Var8.b();
                                    } else {
                                        listB = null;
                                    }
                                    if (listB == null) {
                                        listB = bn4.a;
                                    }
                                    arrayList = new ArrayList();
                                    it = listB.iterator();
                                    while (it.hasNext()) {
                                        strE9 = ((jp6) it.next()).e();
                                        if (strE9 != null) {
                                            zna.b.getClass();
                                            znaVarE = jr6.e(strE9);
                                        } else {
                                            znaVarE = null;
                                        }
                                        if (znaVarE != null) {
                                            arrayList.add(znaVarE);
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        throw b();
                                    }
                                    jp6Var9 = (jp6) map.get("phone");
                                    if (jp6Var9 != null) {
                                        strE8 = "";
                                    } else {
                                        strE8 = "";
                                    }
                                    return new ek7(new yna(strE7, strE8, arrayList));
                                }
                            }
                            throw b();
                        }
                    } else if (strE.equals("issued")) {
                        jp6Var3 = (jp6) map.get("user_id");
                        if (jp6Var3 != null) {
                            strE3 = jp6Var3.e();
                        } else {
                            strE3 = null;
                        }
                        jp6Var4 = (jp6) map.get("login_session_token");
                        if (jp6Var4 != null) {
                            strE4 = jp6Var4.e();
                        } else {
                            strE4 = null;
                        }
                        jp6Var5 = (jp6) map.get("login_session_jwt");
                        if (jp6Var5 != null) {
                            strE5 = jp6Var5.e();
                        } else {
                            strE5 = null;
                        }
                        jp6Var6 = (jp6) map.get("expires_at");
                        if (jp6Var6 != null) {
                            strE6 = jp6Var6.e();
                        } else {
                            strE6 = null;
                        }
                        if (strE3 != null) {
                        }
                        throw b();
                    }
                } else if (strE.equals("phone_verification_required")) {
                    jp6Var2 = (jp6) map.get("identity_ticket");
                    if (jp6Var2 != null) {
                        if (strE2.length() > 0) {
                        }
                        if (str != null) {
                            return new dk7(str);
                        }
                    }
                    throw b();
                }
            }
            throw b();
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, kf3 kf3Var) throws LoginSessionRequestError {
        ui7 ui7Var;
        qi7 qi7Var;
        String strE;
        String strE2;
        if (kf3Var instanceof ui7) {
            ui7Var = (ui7) kf3Var;
            int i = ui7Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ui7Var.d = i - Integer.MIN_VALUE;
            } else {
                ui7Var = new ui7(this, kf3Var);
            }
        } else {
            ui7Var = new ui7(this, kf3Var);
        }
        Object objM = ui7Var.b;
        int i2 = ui7Var.d;
        if (i2 == 0) {
            mwc.g(objM);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c cVar = new c(linkedHashMap);
            Map mapSingletonMap = Collections.singletonMap("X-Pickle-Login-Session-Rotation", "1");
            mapSingletonMap.getClass();
            qi7 qi7Var2 = new qi7(z20.e, str, "api/login-sessions/refresh", cVar, mapSingletonMap, str2);
            ui7Var.a = qi7Var2;
            ui7Var.d = 1;
            objM = m(qi7Var2, ui7Var);
            Object obj = zh3.a;
            if (objM == obj) {
                return obj;
            }
            qi7Var = qi7Var2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qi7Var = ui7Var.a;
            mwc.g(objM);
        }
        Map map = (Map) objM;
        jp6 jp6Var = (jp6) map.get("login_session_jwt");
        if (jp6Var == null || (strE = jp6Var.e()) == null) {
            throw b();
        }
        jp6 jp6Var2 = (jp6) map.get("expires_at");
        if (jp6Var2 == null || (strE2 = jp6Var2.e()) == null) {
            throw b();
        }
        jp6 jp6Var3 = (jp6) map.get("login_session_token");
        String strE3 = jp6Var3 != null ? jp6Var3.e() : null;
        xub xubVar = qi7Var.g;
        return new ri7(strE, strE2, strE3, xubVar.d() ? (ht9) xubVar.getValue() : null, qi7Var.i);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(String str, kf3 kf3Var) {
        vi7 vi7Var;
        if (kf3Var instanceof vi7) {
            vi7Var = (vi7) kf3Var;
            int i = vi7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vi7Var.c = i - Integer.MIN_VALUE;
            } else {
                vi7Var = new vi7(this, kf3Var);
            }
        } else {
            vi7Var = new vi7(this, kf3Var);
        }
        vi7 vi7Var2 = vi7Var;
        Object obj = vi7Var2.a;
        int i2 = vi7Var2.c;
        if (i2 == 0) {
            mwc.g(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c cVar = new c(linkedHashMap);
            vi7Var2.c = 1;
            Object objL = l(this, "api/login-sessions/phone-code/not-received", cVar, null, vi7Var2, 12);
            zh3 zh3Var = zh3.a;
            if (objL == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(kf3 kf3Var) throws LoginSessionRequestError {
        wi7 wi7Var;
        String strE;
        Double dC;
        if (kf3Var instanceof wi7) {
            wi7Var = (wi7) kf3Var;
            int i = wi7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wi7Var.c = i - Integer.MIN_VALUE;
            } else {
                wi7Var = new wi7(this, kf3Var);
            }
        } else {
            wi7Var = new wi7(this, kf3Var);
        }
        wi7 wi7Var2 = wi7Var;
        Object objL = wi7Var2.a;
        int i2 = wi7Var2.c;
        if (i2 == 0) {
            mwc.g(objL);
            wi7Var2.c = 1;
            objL = l(this, "api/app-attestation/challenges", null, null, wi7Var2, 12);
            zh3 zh3Var = zh3.a;
            if (objL == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objL);
        }
        Map map = (Map) objL;
        jp6 jp6Var = (jp6) map.get("challenge");
        if (jp6Var != null && (strE = jp6Var.e()) != null) {
            String str = strE.length() > 0 ? strE : null;
            if (str != null) {
                jp6 jp6Var2 = (jp6) map.get("expires_in");
                if (jp6Var2 == null || (dC = jp6Var2.c()) == null) {
                    throw b();
                }
                return new y20(str, (int) dC.doubleValue());
            }
        }
        throw b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object h(String str, String str2, String str3, String str4, kf3 kf3Var) throws LoginSessionRequestError {
        xi7 xi7Var;
        String strE;
        Double dC;
        if (kf3Var instanceof xi7) {
            xi7Var = (xi7) kf3Var;
            int i = xi7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xi7Var.c = i - Integer.MIN_VALUE;
            } else {
                xi7Var = new xi7(this, kf3Var);
            }
        } else {
            xi7Var = new xi7(this, kf3Var);
        }
        Object objM = xi7Var.a;
        int i2 = xi7Var.c;
        if (i2 == 0) {
            mwc.g(objM);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str4 != null) {
            }
            if (str3.length() > 0) {
            }
            qi7 qi7Var = new qi7(z20.c, str, "api/login-sessions/phone-code", new c(linkedHashMap), cn4.a, null);
            xi7Var.c = 1;
            objM = m(qi7Var, xi7Var);
            Object obj = zh3.a;
            if (objM == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objM);
        }
        Map map = (Map) objM;
        jp6 jp6Var = (jp6) map.get("pending_id");
        if (jp6Var != null && (strE = jp6Var.e()) != null) {
            String str5 = strE.length() > 0 ? strE : null;
            if (str5 != null) {
                jp6 jp6Var2 = (jp6) map.get("expires_in");
                return new cy8(str5, (jp6Var2 == null || (dC = jp6Var2.c()) == null) ? 0 : (int) dC.doubleValue());
            }
        }
        throw b();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object i(String str, kf3 kf3Var) {
        yi7 yi7Var;
        Double dC;
        if (kf3Var instanceof yi7) {
            yi7Var = (yi7) kf3Var;
            int i = yi7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yi7Var.c = i - Integer.MIN_VALUE;
            } else {
                yi7Var = new yi7(this, kf3Var);
            }
        } else {
            yi7Var = new yi7(this, kf3Var);
        }
        yi7 yi7Var2 = yi7Var;
        Object objL = yi7Var2.a;
        int i2 = yi7Var2.c;
        if (i2 == 0) {
            mwc.g(objL);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c cVar = new c(linkedHashMap);
            yi7Var2.c = 1;
            objL = l(this, "api/login-sessions/second-factor/phone-code", cVar, null, yi7Var2, 12);
            zh3 zh3Var = zh3.a;
            if (objL == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objL);
        }
        jp6 jp6Var = (jp6) ((Map) objL).get("expires_in");
        return new Integer((jp6Var == null || (dC = jp6Var.c()) == null) ? 0 : (int) dC.doubleValue());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
    
        if (r1 == r7) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.String r19, defpackage.kf3 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            iic r6 = defpackage.iic.a
            boolean r2 = r1 instanceof defpackage.zi7
            if (r2 == 0) goto L1a
            r2 = r1
            zi7 r2 = (defpackage.zi7) r2
            int r3 = r2.d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.d = r3
        L18:
            r4 = r2
            goto L20
        L1a:
            zi7 r2 = new zi7
            r2.<init>(r0, r1)
            goto L18
        L20:
            java.lang.Object r1 = r4.b
            zh3 r7 = defpackage.zh3.a
            int r2 = r4.d
            r3 = 2
            r5 = 1
            r8 = 0
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L39
            if (r2 != r3) goto L33
            defpackage.mwc.g(r1)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            goto L9b
        L33:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r0)
            return r8
        L39:
            java.lang.String r2 = r4.a
            defpackage.mwc.g(r1)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            goto L67
        L3f:
            defpackage.mwc.g(r1)
            ew r11 = r0.g     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            if (r11 == 0) goto L6a
            z20 r10 = defpackage.z20.f     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r13 = r19
            r4.a = r13     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r4.d = r5     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            java.util.List r1 = defpackage.ew.x     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            oh3 r1 = r11.h     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            aw r9 = new aw     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r16 = 0
            r17 = 0
            r15 = 0
            r14 = 0
            r12 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            java.lang.Object r1 = defpackage.wye.g(r1, r9, r4)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            if (r1 != r7) goto L65
            goto L9a
        L65:
            r2 = r19
        L67:
            x20 r1 = (defpackage.x20) r1     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            goto L6d
        L6a:
            r2 = r19
            r1 = r8
        L6d:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r5.<init>()     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            java.lang.String r9 = "login_session_token"
            kotlinx.serialization.json.d r2 = defpackage.tn6.c(r2)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r2.getClass()     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            java.lang.Object r2 = r5.put(r9, r2)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            kotlinx.serialization.json.b r2 = (kotlinx.serialization.json.b) r2     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            kotlinx.serialization.json.c r2 = new kotlinx.serialization.json.c     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r2.<init>(r5)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            kotlinx.serialization.json.c r2 = d(r2, r1)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            java.lang.String r1 = "api/login-sessions/revoke"
            okhttp3.OkHttpClient r5 = r0.f     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r4.a = r8     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r4.d = r3     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            r3 = r5
            r5 = 4
            java.lang.Object r1 = l(r0, r1, r2, r3, r4, r5)     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
            if (r1 != r7) goto L9b
        L9a:
            return r7
        L9b:
            java.util.Map r1 = (java.util.Map) r1     // Catch: com.pickle.client.app.auth.LoginSessionRequestError -> L9d
        L9d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj7.j(java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(String str, c cVar, Map map, OkHttpClient okHttpClient, kf3 kf3Var) throws LoginSessionRequestError {
        aj7 aj7Var;
        if (kf3Var instanceof aj7) {
            aj7Var = (aj7) kf3Var;
            int i = aj7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aj7Var.c = i - Integer.MIN_VALUE;
            } else {
                aj7Var = new aj7(this, kf3Var);
            }
        } else {
            aj7Var = new aj7(this, kf3Var);
        }
        aj7 aj7Var2 = aj7Var;
        Object objP = aj7Var2.a;
        int i2 = aj7Var2.c;
        try {
            if (i2 == 0) {
                mwc.g(objP);
                aj7Var2.c = 1;
                objP = p(str, cVar, map, okHttpClient, aj7Var2);
                Object obj = zh3.a;
                if (objP == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objP);
            }
            return (Map) objP;
        } catch (IOException unused) {
            throw new LoginSessionRequestError("transport", null, null, null, null, null, 252);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:28|40|132|41|(1:119)(1:44)) */
    /* JADX WARN: Code duplicated, block: B:101:0x0311  */
    /* JADX WARN: Code duplicated, block: B:106:0x0338 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x033a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0345  */
    /* JADX WARN: Code duplicated, block: B:113:0x0347  */
    /* JADX WARN: Code duplicated, block: B:115:0x034c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0375 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x038f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0397  */
    /* JADX WARN: Code duplicated, block: B:128:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:14:0x0065 A[PHI: r0 r1 r2 r3 r5 r6 r7 r13 r14
      0x0065: PHI (r0v16 int) = (r0v15 int), (r0v19 int) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r1v12 java.lang.Object) = (r1v1 java.lang.Object), (r1v28 java.lang.Object) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r2v4 bj7) = (r2v2 bj7), (r2v10 bj7) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r3v17 c20) = (r3v16 c20), (r3v20 c20) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r5v10 com.pickle.client.app.auth.LoginSessionRequestError) = (r5v9 com.pickle.client.app.auth.LoginSessionRequestError), (r5v14 com.pickle.client.app.auth.LoginSessionRequestError) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r6v10 jo9) = (r6v9 jo9), (r6v12 jo9) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r7v9 oo9) = (r7v8 oo9), (r7v12 oo9) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r13v9 ew) = (r13v8 ew), (r13v12 ew) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r14v4 qi7) = (r14v3 qi7), (r14v9 qi7) binds: [B:13:0x004e, B:102:0x032b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0094 A[PHI: r0 r1 r2 r3 r5 r6 r7 r13
      0x0094: PHI (r0v21 int) = (r0v13 int), (r0v22 int) binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r1v29 java.lang.Object) = (r1v1 java.lang.Object), (r1v38 java.lang.Object) binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r2v11 bj7) = (r2v2 bj7), (r2v12 bj7) binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r3v22 com.pickle.client.app.auth.LoginSessionRequestError) = 
      (r3v10 com.pickle.client.app.auth.LoginSessionRequestError)
      (r3v24 com.pickle.client.app.auth.LoginSessionRequestError)
     binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r5v16 jo9) = (r5v7 jo9), (r5v18 jo9) binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r6v14 oo9) = (r6v7 oo9), (r6v16 oo9) binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r7v14 ew) = (r7v6 ew), (r7v19 ew) binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r13v13 qi7) = (r13v6 qi7), (r13v18 qi7) binds: [B:16:0x0084, B:93:0x02c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:71:0x0226  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0266  */
    /* JADX WARN: Code duplicated, block: B:84:0x026e  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0305  */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x03a7, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x039c, code lost:
    
        r5 = r6;
        r3 = r7;
        r7 = r13;
        r6 = r0;
        r0 = r1;
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:?, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0141, code lost:
    
        if (r1 == r9) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0176, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0177, code lost:
    
        r13 = r3;
        r3 = r1;
        r1 = r13;
        r13 = r7;
        r7 = r2;
        r2 = r13;
        r13 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0196, code lost:
    
        r5 = r6.e;
        r14 = (defpackage.c20) r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a4, code lost:
    
        if (defpackage.rg6.d(r6.d, "key_mismatch") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01ae, code lost:
    
        if (defpackage.rg6.d(r6.d, "counter_behind") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b0, code lost:
    
        if (r13 != 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01b6, code lost:
    
        r7.a = r3;
        r7.b = r2;
        r7.c = r1;
        r7.d = r0;
        r7.e = r6;
        r7.f = null;
        r7.g = null;
        r7.X = null;
        r7.Y = null;
        r7.Z = r11;
        r7.B1 = 4;
        r5 = defpackage.wye.g(r2.h, new defpackage.aw(r3.a, r2, r3.h, r3.b, r3.f, r5, (defpackage.jf3) null, 0), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01ee, code lost:
    
        if (r5 != r9) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01f2, code lost:
    
        r13 = r7;
        r7 = r2;
        r2 = r13;
        r13 = r3;
        r3 = r0;
        r0 = r6;
        r6 = r1;
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0217, code lost:
    
        if (r1 == r9) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x022d, code lost:
    
        if (r14 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x022f, code lost:
    
        r12 = r14.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0236, code lost:
    
        throw r6.a(r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0237, code lost:
    
        if (r14 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0239, code lost:
    
        r7.a = r3;
        r7.b = r2;
        r7.c = r1;
        r7.d = r0;
        r7.e = r6;
        r7.f = r14;
        r7.g = null;
        r7.X = null;
        r7.Y = null;
        r7.Z = r13;
        r7.B1 = 6;
        r10 = o(r0, r1, r2, r3, r4, r14, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0255, code lost:
    
        if (r10 != r9) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0259, code lost:
    
        r14 = r3;
        r3 = r14;
        r5 = r6;
        r6 = r0;
        r0 = r13;
        r13 = r2;
        r2 = r7;
        r7 = r1;
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0278, code lost:
    
        r7.a = r3;
        r7.b = r2;
        r7.c = r1;
        r7.d = r0;
        r7.e = r6;
        r7.f = null;
        r7.g = null;
        r7.X = null;
        r7.Y = null;
        r7.Z = r13;
        r7.B1 = 7;
        r4 = n(r3, r2, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0293, code lost:
    
        if (r4 != r9) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0297, code lost:
    
        r5 = r7;
        r7 = r2;
        r2 = r5;
        r5 = r0;
        r0 = r13;
        r13 = r3;
        r3 = r6;
        r6 = r1;
        r1 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0376 -> B:121:0x037f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x038a -> B:123:0x038d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0226 -> B:127:0x039c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.qi7 r25, defpackage.kf3 r26) throws com.pickle.client.app.auth.LoginSessionRequestError {
        /*
            Method dump skipped, instruction units count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj7.m(qi7, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0106  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object p(String str, c cVar, Map map, OkHttpClient okHttpClient, kf3 kf3Var) throws LoginSessionRequestError {
        ej7 ej7Var;
        RequestBody$Companion$toRequestBody$3 requestBody$Companion$toRequestBody$3A;
        String str2;
        String strE;
        Map mapD;
        String strJ;
        String strE2;
        Double dC;
        String strE3;
        String strE4;
        if (kf3Var instanceof ej7) {
            ej7Var = (ej7) kf3Var;
            int i = ej7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ej7Var.c = i - Integer.MIN_VALUE;
            } else {
                ej7Var = new ej7(this, kf3Var);
            }
        } else {
            ej7Var = new ej7(this, kf3Var);
        }
        Object objG = ej7Var.a;
        int i2 = ej7Var.c;
        Long l = null;
        if (i2 == 0) {
            mwc.g(objG);
            if (cVar == null) {
                int i3 = RequestBody.a;
                requestBody$Companion$toRequestBody$3A = RequestBody.Companion.a(7, null, new byte[0]);
            } else {
                jp6.Companion.getClass();
                String strD = ep6.b.d(b.Companion.serializer(), cVar);
                int i4 = RequestBody.a;
                requestBody$Companion$toRequestBody$3A = RequestBody.Companion.a(6, h, zob.j(strD));
            }
            Request.Builder builder = new Request.Builder();
            HttpUrl.Builder builderF = this.a.f();
            builderF.b(str);
            builder.a = builderF.e();
            builder.b("POST", requestBody$Companion$toRequestBody$3A);
            builder.a("X-Pickle-Sign-In-Flow", "3");
            String id = TimeZone.getDefault().getID();
            id.getClass();
            builder.a("X-Client-Timezone", id);
            builder.a("X-Pickle-Onboarding-Flow", "4");
            for (Map.Entry entry : map.entrySet()) {
                builder.a((String) entry.getKey(), (String) entry.getValue());
            }
            String string = sob.k0(this.d).toString();
            if (string.length() <= 0) {
                string = null;
                break;
            }
            for (int i5 = 0; i5 < string.length(); i5++) {
                char cCharAt = string.charAt(i5);
                if (' ' > cCharAt || cCharAt >= 127) {
                    string = null;
                    break;
                }
            }
            if (string != null) {
                builder.a("X-Client-Device-Model", string);
            }
            try {
                str2 = (String) this.e.invoke();
            } catch (SecurityException unused) {
                str2 = null;
            }
            if (str2 == null) {
                strE = null;
            } else {
                if (sob.K(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    xwb xwbVar = q7.d;
                    strE = he0.e(str2);
                } else {
                    strE = null;
                }
            }
            if (strE != null) {
                builder.a("X-Client-Device-Name", strE);
            }
            zs2.a(builder);
            h20.b.getClass();
            g20.d(builder, null);
            nq7.c(builder);
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            fj7 fj7Var = new fj7(okHttpClient, builder, null);
            ej7Var.c = 1;
            objG = wye.g(ut3Var, fj7Var, ej7Var);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        lr8 lr8Var = (lr8) objG;
        int iIntValue = ((Number) lr8Var.a).intValue();
        byte[] bArr = (byte[]) lr8Var.b;
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c(bArr);
        if (jp6VarC == null || (mapD = jp6VarC.d()) == null) {
            mapD = cn4.a;
        }
        if (200 <= iIntValue && iIntValue < 300) {
            return mapD;
        }
        jp6 jp6Var = (jp6) mapD.get("detail");
        if (jp6Var == null || (strJ = jp6Var.e()) == null) {
            strJ = oe9.j(iIntValue, "http_");
        }
        String str3 = strJ;
        Integer num = new Integer(iIntValue);
        jp6 jp6Var2 = (jp6) mapD.get("method");
        String str4 = (jp6Var2 == null || (strE4 = jp6Var2.e()) == null) ? "" : strE4;
        jp6 jp6Var3 = (jp6) mapD.get("reason");
        String str5 = (jp6Var3 == null || (strE3 = jp6Var3.e()) == null) ? "" : strE3;
        jp6 jp6Var4 = (jp6) mapD.get("counter_floor");
        if (jp6Var4 != null && (dC = jp6Var4.c()) != null) {
            l = new Long((long) dC.doubleValue());
        }
        Long l2 = l;
        jp6 jp6Var5 = (jp6) mapD.get("remediation");
        throw new LoginSessionRequestError(str3, num, str4, str5, l2, (jp6Var5 == null || (strE2 = jp6Var5.e()) == null) ? "" : strE2, 96);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object q(qi7 qi7Var, x20 x20Var, kf3 kf3Var) throws LoginSessionRequestError {
        gj7 gj7Var;
        ew ewVar;
        x20 x20Var2;
        qi7 qi7Var2;
        Object objK;
        qi7 qi7Var3 = qi7Var;
        if (kf3Var instanceof gj7) {
            gj7Var = (gj7) kf3Var;
            int i = gj7Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                gj7Var.d = i - Integer.MIN_VALUE;
            } else {
                gj7Var = new gj7(this, kf3Var);
            }
        } else {
            gj7Var = new gj7(this, kf3Var);
        }
        gj7 gj7Var2 = gj7Var;
        Object objG = gj7Var2.b;
        Object obj = zh3.a;
        int i2 = gj7Var2.d;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                try {
                    qi7Var3.i = ((Number) this.c.invoke()).doubleValue();
                    String str = qi7Var3.c;
                    c cVarD = d(qi7Var3.d, x20Var);
                    Map map = qi7Var3.e;
                    OkHttpClient okHttpClient = this.f;
                    gj7Var2.a = qi7Var3;
                    gj7Var2.d = 1;
                    Object objP = p(str, cVarD, map, okHttpClient, gj7Var2);
                    if (objP == obj) {
                        return obj;
                    }
                    return objP;
                } catch (IOException unused) {
                    ewVar = this.g;
                    if (ewVar != null) {
                        gj7Var2.a = qi7Var3;
                        gj7Var2.d = 2;
                        objG = wye.g(ewVar.h, new aw(qi7Var3.a, ewVar, qi7Var3.h, qi7Var3.b, qi7Var3.f, (Object) null, (jf3) null, 0), gj7Var2);
                        if (objG != obj) {
                            qi7Var2 = qi7Var3;
                            x20Var2 = (x20) objG;
                            qi7Var3 = qi7Var2;
                            qi7Var3.i = ((Number) this.c.invoke()).doubleValue();
                            String str2 = qi7Var3.c;
                            c cVarD2 = d(qi7Var3.d, x20Var2);
                            Map map2 = qi7Var3.e;
                            OkHttpClient okHttpClient2 = this.f;
                            gj7Var2.a = null;
                            gj7Var2.d = 3;
                            objK = k(str2, cVarD2, map2, okHttpClient2, gj7Var2);
                            if (objK == obj) {
                                return objK;
                            }
                        }
                    } else {
                        x20Var2 = null;
                        qi7Var3.i = ((Number) this.c.invoke()).doubleValue();
                        String str3 = qi7Var3.c;
                        c cVarD3 = d(qi7Var3.d, x20Var2);
                        Map map3 = qi7Var3.e;
                        OkHttpClient okHttpClient3 = this.f;
                        gj7Var2.a = null;
                        gj7Var2.d = 3;
                        objK = k(str3, cVarD3, map3, okHttpClient3, gj7Var2);
                        if (objK == obj) {
                            return objK;
                        }
                    }
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            mwc.g(objG);
                            return objG;
                        }
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qi7Var2 = gj7Var2.a;
                    mwc.g(objG);
                    x20Var2 = (x20) objG;
                    qi7Var3 = qi7Var2;
                    qi7Var3.i = ((Number) this.c.invoke()).doubleValue();
                    String str4 = qi7Var3.c;
                    c cVarD4 = d(qi7Var3.d, x20Var2);
                    Map map4 = qi7Var3.e;
                    OkHttpClient okHttpClient4 = this.f;
                    gj7Var2.a = null;
                    gj7Var2.d = 3;
                    objK = k(str4, cVarD4, map4, okHttpClient4, gj7Var2);
                    if (objK == obj) {
                        return obj;
                    }
                    return objK;
                }
                qi7 qi7Var4 = gj7Var2.a;
                try {
                    mwc.g(objG);
                    return objG;
                } catch (IOException unused2) {
                    qi7Var3 = qi7Var4;
                }
            }
            ewVar = this.g;
            if (ewVar != null) {
                gj7Var2.a = qi7Var3;
                gj7Var2.d = 2;
                objG = wye.g(ewVar.h, new aw(qi7Var3.a, ewVar, qi7Var3.h, qi7Var3.b, qi7Var3.f, (Object) null, (jf3) null, 0), gj7Var2);
                if (objG != obj) {
                    qi7Var2 = qi7Var3;
                    x20Var2 = (x20) objG;
                    qi7Var3 = qi7Var2;
                    qi7Var3.i = ((Number) this.c.invoke()).doubleValue();
                    String str5 = qi7Var3.c;
                    c cVarD5 = d(qi7Var3.d, x20Var2);
                    Map map5 = qi7Var3.e;
                    OkHttpClient okHttpClient5 = this.f;
                    gj7Var2.a = null;
                    gj7Var2.d = 3;
                    objK = k(str5, cVarD5, map5, okHttpClient5, gj7Var2);
                    if (objK == obj) {
                        return objK;
                    }
                }
            } else {
                x20Var2 = null;
                qi7Var3.i = ((Number) this.c.invoke()).doubleValue();
                String str6 = qi7Var3.c;
                c cVarD6 = d(qi7Var3.d, x20Var2);
                Map map6 = qi7Var3.e;
                OkHttpClient okHttpClient6 = this.f;
                gj7Var2.a = null;
                gj7Var2.d = 3;
                objK = k(str6, cVarD6, map6, okHttpClient6, gj7Var2);
                if (objK == obj) {
                    return objK;
                }
            }
            return obj;
        } catch (InterruptedIOException unused3) {
            throw new LoginSessionRequestError("transport", null, null, null, null, null, 252);
        }
    }
}
