package defpackage;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.RectangularBounds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b4f implements o70 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b8f b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b4f(b8f b8fVar, Object obj, int i) {
        this.a = i;
        this.b = b8fVar;
        this.c = obj;
    }

    @Override // defpackage.o70
    public final n67 apply(Object obj) {
        int i = 3;
        switch (this.a) {
            case 0:
                b8f b8fVar = this.b;
                ymd ymdVar = (ymd) this.c;
                lvd lvdVar = (lvd) obj;
                Locale localeB = b8fVar.a.b();
                utd utdVarP = vtd.p();
                String strConcat = "places/".concat(String.valueOf(ymdVar.a));
                utdVarP.i();
                ((vtd) utdVarP.b).r(strConcat);
                String strF = prf.f(localeB);
                utdVarP.i();
                ((vtd) utdVarP.b).t(strF);
                AutocompleteSessionToken autocompleteSessionToken = ymdVar.c;
                if (autocompleteSessionToken != null) {
                    String string = autocompleteSessionToken.toString();
                    utdVarP.i();
                    ((vtd) utdVarP.b).u(string);
                }
                String languageTag = localeB.toLanguageTag();
                utdVarP.i();
                ((vtd) utdVarP.b).s(languageTag);
                vtd vtdVar = (vtd) utdVarP.d();
                v1e v1eVar = (v1e) lvdVar.a;
                z71 z71VarA = mvd.d;
                if (z71VarA == null) {
                    synchronized (mvd.class) {
                        try {
                            z71VarA = mvd.d;
                            if (z71VarA == null) {
                                z5e z5eVarJ = z71.j();
                                z5eVarJ.c = a6e.a;
                                z5eVarJ.d = z71.i("google.maps.places.v1.Places", "GetPlace");
                                z5eVarJ.e = true;
                                vtd vtdVarQ = vtd.q();
                                dyd dydVar = jje.a;
                                z5eVarJ.a = new ije(vtdVarQ);
                                z5eVarJ.b = new ije(kvd.f1());
                                z71VarA = z5eVarJ.a();
                                mvd.d = z71VarA;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return qje.a(v1eVar.d(z71VarA, (u1e) lvdVar.b), vtdVar);
            case 1:
                b8f b8fVar2 = this.b;
                sj0 sj0Var = (sj0) this.c;
                lvd lvdVar2 = (lvd) obj;
                Locale localeB2 = b8fVar2.a.b();
                gwd gwdVarP = kwd.p();
                String languageTag2 = localeB2.toLanguageTag();
                gwdVarP.i();
                ((kwd) gwdVarP.b).r(languageTag2);
                String strF2 = prf.f(localeB2);
                gwdVarP.i();
                ((kwd) gwdVarP.b).s(strF2);
                List list = sj0Var.a;
                if (list != null) {
                    gwdVarP.i();
                    ((kwd) gwdVarP.b).t(list);
                }
                List list2 = sj0Var.b;
                if (list2 != null) {
                    gwdVarP.i();
                    ((kwd) gwdVarP.b).u(list2);
                }
                List list3 = sj0Var.c;
                if (list3 != null) {
                    gwdVarP.i();
                    ((kwd) gwdVarP.b).v(list3);
                }
                List list4 = sj0Var.d;
                if (list4 != null) {
                    gwdVarP.i();
                    ((kwd) gwdVarP.b).w(list4);
                }
                iwd iwdVarP = jwd.p();
                psd psdVarE = lrf.e((CircularBounds) sj0Var.e);
                iwdVarP.i();
                ((jwd) iwdVarP.b).q(psdVarE);
                jwd jwdVar = (jwd) iwdVarP.d();
                gwdVarP.i();
                ((kwd) gwdVarP.b).x(jwdVar);
                gwdVarP.i();
                ((kwd) gwdVarP.b).y(2);
                kwd kwdVar = (kwd) gwdVarP.d();
                v1e v1eVar2 = (v1e) lvdVar2.a;
                z71 z71VarA2 = mvd.a;
                if (z71VarA2 == null) {
                    synchronized (mvd.class) {
                        try {
                            z71VarA2 = mvd.a;
                            if (z71VarA2 == null) {
                                z5e z5eVarJ2 = z71.j();
                                z5eVarJ2.c = a6e.a;
                                z5eVarJ2.d = z71.i("google.maps.places.v1.Places", "SearchNearby");
                                z5eVarJ2.e = true;
                                kwd kwdVarQ = kwd.q();
                                dyd dydVar2 = jje.a;
                                z5eVarJ2.a = new ije(kwdVarQ);
                                z5eVarJ2.b = new ije(owd.r());
                                z71VarA2 = z5eVarJ2.a();
                                mvd.a = z71VarA2;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return qje.a(v1eVar2.d(z71VarA2, (u1e) lvdVar2.b), kwdVar);
            case 2:
                b8f b8fVar3 = this.b;
                pqf pqfVar = (pqf) this.c;
                lvd lvdVar3 = (lvd) obj;
                Locale localeB3 = b8fVar3.a.b();
                pwd pwdVarP = qwd.p();
                String str = pqfVar.a;
                pwdVarP.i();
                ((qwd) pwdVarP.b).r(str);
                String str2 = pqfVar.b;
                if (str2 != null) {
                    pwdVarP.i();
                    ((qwd) pwdVarP.b).s(str2);
                }
                int i2 = pqfVar.c;
                if (i2 == 0) {
                    i = 2;
                } else {
                    int i3 = i2 - 1;
                    if (i3 == 1) {
                        i = 4;
                    } else if (i3 == 2) {
                        i = 5;
                    } else if (i3 == 3) {
                        i = 6;
                    }
                }
                pwdVarP.i();
                ((qwd) pwdVarP.b).v(i);
                String languageTag3 = localeB3.toLanguageTag();
                pwdVarP.i();
                ((qwd) pwdVarP.b).t(languageTag3);
                String strF3 = prf.f(localeB3);
                pwdVarP.i();
                ((qwd) pwdVarP.b).u(strF3);
                qwd qwdVar = (qwd) pwdVarP.d();
                v1e v1eVar3 = (v1e) lvdVar3.a;
                z71 z71VarA3 = mvd.f;
                if (z71VarA3 == null) {
                    synchronized (mvd.class) {
                        try {
                            z71VarA3 = mvd.f;
                            if (z71VarA3 == null) {
                                z5e z5eVarJ3 = z71.j();
                                z5eVarJ3.c = a6e.a;
                                z5eVarJ3.d = z71.i("google.maps.places.v1.Places", "SearchReviewPosts");
                                z5eVarJ3.e = true;
                                qwd qwdVarQ = qwd.q();
                                dyd dydVar3 = jje.a;
                                z5eVarJ3.a = new ije(qwdVarQ);
                                z5eVarJ3.b = new ije(swd.q());
                                z71VarA3 = z5eVarJ3.a();
                                mvd.f = z71VarA3;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                }
                return qje.a(v1eVar3.d(z71VarA3, (u1e) lvdVar3.b), qwdVar);
            case 3:
                b8f b8fVar4 = this.b;
                pi0 pi0Var = (pi0) this.c;
                lvd lvdVar4 = (lvd) obj;
                Locale localeB4 = b8fVar4.a.b();
                yrd yrdVarP = dsd.p();
                String str3 = pi0Var.a;
                str3.getClass();
                yrdVarP.i();
                ((dsd) yrdVarP.b).r(str3);
                String languageTag4 = localeB4.toLanguageTag();
                yrdVarP.i();
                ((dsd) yrdVarP.b).w(languageTag4);
                Integer num = pi0Var.h;
                if (num != null) {
                    int iIntValue = num.intValue();
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).z(iIntValue);
                }
                String str4 = pi0Var.i;
                if (str4 != null) {
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).x(str4);
                } else {
                    String strF4 = prf.f(localeB4);
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).x(strF4);
                }
                LocationBias locationBias = pi0Var.b;
                if (locationBias != null) {
                    boolean z = locationBias instanceof CircularBounds;
                    crf.f(z || (locationBias instanceof RectangularBounds));
                    zrd zrdVarP = asd.p();
                    if (z) {
                        psd psdVarE2 = lrf.e((CircularBounds) locationBias);
                        zrdVarP.i();
                        ((asd) zrdVarP.b).r(psdVarE2);
                    }
                    if (locationBias instanceof RectangularBounds) {
                        vqd vqdVarF = lrf.f((RectangularBounds) locationBias);
                        zrdVarP.i();
                        ((asd) zrdVarP.b).q(vqdVarF);
                    }
                    asd asdVar = (asd) zrdVarP.d();
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).s(asdVar);
                }
                LocationRestriction locationRestriction = pi0Var.c;
                if (locationRestriction != null) {
                    boolean z2 = locationRestriction instanceof CircularBounds;
                    crf.f(z2 || (locationRestriction instanceof RectangularBounds));
                    bsd bsdVarP = csd.p();
                    if (z2) {
                        psd psdVarE3 = lrf.e((CircularBounds) locationRestriction);
                        bsdVarP.i();
                        ((csd) bsdVarP.b).r(psdVarE3);
                    }
                    if (locationRestriction instanceof RectangularBounds) {
                        vqd vqdVarF2 = lrf.f((RectangularBounds) locationRestriction);
                        bsdVarP.i();
                        ((csd) bsdVarP.b).q(vqdVarF2);
                    }
                    csd csdVar = (csd) bsdVarP.d();
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).t(csdVar);
                }
                LatLng latLng = pi0Var.d;
                if (latLng != null) {
                    a1e a1eVarR = b1e.r();
                    double d = latLng.a;
                    a1eVarR.i();
                    ((b1e) a1eVarR.b).t(d);
                    double d2 = latLng.b;
                    a1eVarR.i();
                    ((b1e) a1eVarR.b).u(d2);
                    b1e b1eVar = (b1e) a1eVarR.d();
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).y(b1eVar);
                }
                for (String str5 : pi0Var.e) {
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).v(str5);
                }
                AutocompleteSessionToken autocompleteSessionToken2 = pi0Var.f;
                if (autocompleteSessionToken2 != null) {
                    String string2 = autocompleteSessionToken2.toString();
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).A(string2);
                }
                for (String str6 : pi0Var.g) {
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).u(str6);
                }
                if (pi0Var.j) {
                    yrdVarP.i();
                    ((dsd) yrdVarP.b).B();
                }
                dsd dsdVar = (dsd) yrdVarP.d();
                v1e v1eVar4 = (v1e) lvdVar4.a;
                z71 z71VarA4 = mvd.e;
                if (z71VarA4 == null) {
                    synchronized (mvd.class) {
                        try {
                            z71VarA4 = mvd.e;
                            if (z71VarA4 == null) {
                                z5e z5eVarJ4 = z71.j();
                                z5eVarJ4.c = a6e.a;
                                z5eVarJ4.d = z71.i("google.maps.places.v1.Places", "AutocompletePlaces");
                                z5eVarJ4.e = true;
                                dsd dsdVarQ = dsd.q();
                                dyd dydVar4 = jje.a;
                                z5eVarJ4.a = new ije(dsdVarQ);
                                z5eVarJ4.b = new ije(msd.q());
                                z71VarA4 = z5eVarJ4.a();
                                mvd.e = z71VarA4;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                        break;
                    }
                }
                return qje.a(v1eVar4.d(z71VarA4, (u1e) lvdVar4.b), dsdVar);
            case 4:
                b8f b8fVar5 = this.b;
                hhf hhfVar = (hhf) this.c;
                lvd lvdVar5 = (lvd) obj;
                Locale localeB5 = b8fVar5.a.b();
                cwd cwdVarP = ewd.p();
                String str7 = hhfVar.b;
                if (str7 != null) {
                    cwdVarP.i();
                    ((ewd) cwdVarP.b).s(str7);
                }
                String str8 = hhfVar.a;
                cwdVarP.i();
                ((ewd) cwdVarP.b).r(str8);
                int i4 = hhfVar.d;
                if (i4 == 0) {
                    i = 2;
                } else if (i4 - 1 == 1) {
                    i = 4;
                }
                cwdVarP.i();
                ((ewd) cwdVarP.b).w(i);
                cwdVarP.i();
                ((ewd) cwdVarP.b).x(2);
                String languageTag5 = localeB5.toLanguageTag();
                cwdVarP.i();
                ((ewd) cwdVarP.b).u(languageTag5);
                List list5 = hhfVar.c;
                if (list5 != null) {
                    Iterator it = list5.iterator();
                    while (it.hasNext()) {
                        if (((gtf) it.next()).ordinal() != 0) {
                            throw new RuntimeException(null, null);
                        }
                        cwdVarP.i();
                        ((ewd) cwdVarP.b).t();
                    }
                }
                String strF5 = prf.f(localeB5);
                cwdVarP.i();
                ((ewd) cwdVarP.b).v(strF5);
                ewd ewdVar = (ewd) cwdVarP.d();
                v1e v1eVar5 = (v1e) lvdVar5.a;
                z71 z71VarA5 = mvd.g;
                if (z71VarA5 == null) {
                    synchronized (mvd.class) {
                        try {
                            z71VarA5 = mvd.g;
                            if (z71VarA5 == null) {
                                z5e z5eVarJ5 = z71.j();
                                z5eVarJ5.c = a6e.a;
                                z5eVarJ5.d = z71.i("google.maps.places.v1.Places", "SearchMedia");
                                z5eVarJ5.e = true;
                                ewd ewdVarQ = ewd.q();
                                dyd dydVar5 = jje.a;
                                z5eVarJ5.a = new ije(ewdVarQ);
                                z5eVarJ5.b = new ije(fwd.q());
                                z71VarA5 = z5eVarJ5.a();
                                mvd.g = z71VarA5;
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                        break;
                    }
                }
                return qje.a(v1eVar5.d(z71VarA5, (u1e) lvdVar5.b), ewdVar);
            default:
                b8f b8fVar6 = this.b;
                qj0 qj0Var = (qj0) this.c;
                lvd lvdVar6 = (lvd) obj;
                Locale localeB6 = b8fVar6.a.b();
                twd twdVarP = ywd.p();
                twdVarP.i();
                ((ywd) twdVarP.b).u(false);
                List list6 = qj0Var.c;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list6.iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Integer) it2.next()).intValue();
                    if (iIntValue2 == 0) {
                        arrayList.add(pvd.PRICE_LEVEL_FREE);
                    } else if (iIntValue2 == 1) {
                        arrayList.add(pvd.PRICE_LEVEL_INEXPENSIVE);
                    } else if (iIntValue2 == 2) {
                        arrayList.add(pvd.PRICE_LEVEL_MODERATE);
                    } else if (iIntValue2 == 3) {
                        arrayList.add(pvd.PRICE_LEVEL_EXPENSIVE);
                    } else if (iIntValue2 == 4) {
                        arrayList.add(pvd.PRICE_LEVEL_VERY_EXPENSIVE);
                    }
                }
                twdVarP.i();
                ((ywd) twdVarP.b).v(arrayList);
                twdVarP.i();
                ((ywd) twdVarP.b).x(2);
                String strF6 = prf.f(localeB6);
                twdVarP.i();
                ((ywd) twdVarP.b).t(strF6);
                twdVarP.i();
                ((ywd) twdVarP.b).w(false);
                String str9 = qj0Var.d;
                twdVarP.i();
                ((ywd) twdVarP.b).r(str9);
                String languageTag6 = localeB6.toLanguageTag();
                twdVarP.i();
                ((ywd) twdVarP.b).s(languageTag6);
                ywd ywdVar = (ywd) twdVarP.d();
                v1e v1eVar6 = (v1e) lvdVar6.a;
                z71 z71VarA6 = mvd.b;
                if (z71VarA6 == null) {
                    synchronized (mvd.class) {
                        try {
                            z71VarA6 = mvd.b;
                            if (z71VarA6 == null) {
                                z5e z5eVarJ6 = z71.j();
                                z5eVarJ6.c = a6e.a;
                                z5eVarJ6.d = z71.i("google.maps.places.v1.Places", "SearchText");
                                z5eVarJ6.e = true;
                                ywd ywdVarQ = ywd.q();
                                dyd dydVar6 = jje.a;
                                z5eVarJ6.a = new ije(ywdVarQ);
                                z5eVarJ6.b = new ije(zwd.t());
                                z71VarA6 = z5eVarJ6.a();
                                mvd.b = z71VarA6;
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                        break;
                    }
                }
                return qje.a(v1eVar6.d(z71VarA6, (u1e) lvdVar6.b), ywdVar);
        }
    }
}
