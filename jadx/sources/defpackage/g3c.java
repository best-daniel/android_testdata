package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g3c extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ l3c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g3c(l3c l3cVar, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = l3cVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        l3c l3cVar = this.c;
        switch (i) {
            case 0:
                g3c g3cVar = new g3c(l3cVar, jf3Var, 0);
                long j = ((nh8) obj).a;
                return g3cVar;
            case 1:
                return new g3c(l3cVar, jf3Var, 1);
            default:
                return new g3c(l3cVar, jf3Var, 2);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                long j = ((nh8) obj).a;
                return new g3c(this.c, (jf3) obj2, 0).invokeSuspend(iicVar);
            case 1:
                return ((g3c) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((g3c) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i;
        su suVarC;
        ft2 ft2Var;
        Object et2Var;
        Object suVar;
        CharSequence text;
        int i2;
        Parcel parcel;
        su suVar2;
        int i3 = this.a;
        wk5 wk5Var = wk5.a;
        zh3 zh3Var = zh3.a;
        l3c l3cVar = this.c;
        iic iicVar = iic.a;
        switch (i3) {
            case 0:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mwc.g(obj);
                    } else {
                        if (i4 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mwc.g(obj);
                    }
                    return iicVar;
                }
                mwc.g(obj);
                this.b = 1;
                if (l3cVar.t(this) == zh3Var) {
                    return zh3Var;
                }
                lr8 lr8VarF = l3cVar.f();
                if (lr8VarF != null) {
                    String str = (String) lr8VarF.a;
                    long j = ((p5c) lr8VarF.b).a;
                    o19 o19Var = l3cVar.j;
                    if (o19Var != null) {
                        this.b = 2;
                        Object objC = o19Var.c(str, j, this);
                        if (objC != zh3Var) {
                            objC = iicVar;
                        }
                        if (objC == zh3Var) {
                            return zh3Var;
                        }
                    }
                }
                return iicVar;
            case 1:
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    if (p5c.c(l3cVar.l().b) || !l3cVar.h() || (l3cVar.f instanceof cu8)) {
                        i = 1;
                        suVarC = null;
                    } else {
                        suVarC = e9f.c(l3cVar.l());
                        su suVarE = e9f.e(l3cVar.l(), l3cVar.l().a.b.length());
                        su suVarD = e9f.d(l3cVar.l(), l3cVar.l().a.b.length());
                        qu quVar = new qu(suVarE);
                        quVar.c(suVarD);
                        su suVarL = quVar.l();
                        int iF = p5c.f(l3cVar.l().b);
                        l3cVar.c.invoke(l3c.b(suVarL, faf.d(iF, iF)));
                        l3cVar.r(wk5Var);
                        i = 1;
                        l3cVar.a.e = true;
                    }
                    if (suVarC != null && (ft2Var = l3cVar.h) != null) {
                        et2 et2VarE = dcf.e(suVarC);
                        this.b = i;
                        ((hk) ft2Var).a(et2VarE);
                        if (iicVar == zh3Var) {
                            return zh3Var;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iicVar;
            default:
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    ft2 ft2Var2 = l3cVar.h;
                    if (ft2Var2 != null) {
                        this.b = 1;
                        ClipData primaryClip = ((hk) ft2Var2).a.a().getPrimaryClip();
                        et2Var = primaryClip != null ? new et2(primaryClip) : null;
                        if (et2Var == zh3Var) {
                            return zh3Var;
                        }
                    }
                    return iicVar;
                }
                if (i6 == 1) {
                    mwc.g(obj);
                    et2Var = obj;
                } else {
                    if (i6 != 2) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                    suVar = obj;
                }
                suVar2 = (su) suVar;
                if (suVar2 != null && l3cVar.h()) {
                    qu quVar2 = new qu(e9f.e(l3cVar.l(), l3cVar.l().a.b.length()));
                    quVar2.c(suVar2);
                    su suVarL2 = quVar2.l();
                    su suVarD2 = e9f.d(l3cVar.l(), l3cVar.l().a.b.length());
                    qu quVar3 = new qu(suVarL2);
                    quVar3.c(suVarD2);
                    su suVarL3 = quVar3.l();
                    int length = suVar2.b.length() + p5c.f(l3cVar.l().b);
                    l3cVar.c.invoke(l3c.b(suVarL3, faf.d(length, length)));
                    l3cVar.r(wk5Var);
                    l3cVar.a.e = true;
                }
                return iicVar;
                et2 et2Var2 = (et2) et2Var;
                if (et2Var2 != null) {
                    this.b = 2;
                    int i7 = 0;
                    ClipData.Item itemAt = et2Var2.a.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        suVar = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr.getClass();
                        int length2 = annotationArr.length - 1;
                        if (length2 >= 0) {
                            int i8 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i8];
                                if (rg6.d(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    wq3 wq3Var = new wq3();
                                    Parcel parcelObtain = Parcel.obtain();
                                    wq3Var.a = parcelObtain;
                                    byte[] bArrDecode = Base64.decode(value, i7);
                                    parcelObtain.unmarshall(bArrDecode, i7, bArrDecode.length);
                                    parcelObtain.setDataPosition(i7);
                                    Parcel parcel2 = wq3Var.a;
                                    long jA = qv2.j;
                                    long jA2 = jA;
                                    long jB = k6c.c;
                                    long jB2 = jB;
                                    w65 w65Var = null;
                                    s65 s65Var = null;
                                    t65 t65Var = null;
                                    String string = null;
                                    mq0 mq0Var = null;
                                    w3c w3cVar = null;
                                    g2c g2cVar = null;
                                    b3b b3bVar = null;
                                    while (true) {
                                        if (parcel2.dataAvail() > 1) {
                                            byte b = parcel2.readByte();
                                            i7 = i7;
                                            if (b == 1) {
                                                if (parcel2.dataAvail() >= 8) {
                                                    jA = wq3Var.a();
                                                }
                                            } else if (b == 2) {
                                                if (parcel2.dataAvail() >= 5) {
                                                    jB = wq3Var.b();
                                                }
                                            } else if (b == 3) {
                                                if (parcel2.dataAvail() >= 4) {
                                                    w65Var = new w65(parcel2.readInt());
                                                }
                                            } else if (b == 4) {
                                                if (parcel2.dataAvail() >= 1) {
                                                    byte b2 = parcel2.readByte();
                                                    s65Var = new s65((b2 != 0 && b2 == 1) ? 1 : i7);
                                                }
                                            } else if (b == 5) {
                                                if (parcel2.dataAvail() >= 1) {
                                                    byte b3 = parcel2.readByte();
                                                    if (b3 == 0) {
                                                        i2 = i7;
                                                    } else if (b3 == 1) {
                                                        i2 = 65535;
                                                    } else if (b3 == 3) {
                                                        i2 = 2;
                                                    } else if (b3 == 2) {
                                                        i2 = 1;
                                                    } else {
                                                        i2 = i7;
                                                    }
                                                    t65Var = new t65(i2);
                                                }
                                            } else if (b == 6) {
                                                string = parcel2.readString();
                                            } else if (b == 7) {
                                                if (parcel2.dataAvail() >= 5) {
                                                    jB2 = wq3Var.b();
                                                }
                                            } else if (b == 8) {
                                                if (parcel2.dataAvail() >= 4) {
                                                    mq0Var = new mq0(parcel2.readFloat());
                                                }
                                            } else if (b == 9) {
                                                if (parcel2.dataAvail() >= 8) {
                                                    w3cVar = new w3c(parcel2.readFloat(), parcel2.readFloat());
                                                }
                                            } else if (b == 10) {
                                                if (parcel2.dataAvail() >= 8) {
                                                    jA2 = wq3Var.a();
                                                }
                                            } else if (b != 11) {
                                                parcel = parcel2;
                                                if (b != 12) {
                                                    parcel2 = parcel;
                                                } else if (parcel.dataAvail() >= 20) {
                                                    parcel2 = parcel;
                                                    b3bVar = new b3b(wq3Var.a(), (((long) Float.floatToRawIntBits(parcel.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcel.readFloat())) & 4294967295L), parcel.readFloat());
                                                }
                                            } else if (parcel2.dataAvail() >= 4) {
                                                int i9 = parcel2.readInt();
                                                int i10 = (i9 & 2) != 0 ? 1 : i7;
                                                int i11 = (i9 & 1) != 0 ? 1 : i7;
                                                g2c g2cVar2 = g2c.d;
                                                parcel = parcel2;
                                                g2c g2cVar3 = g2c.c;
                                                if (i10 != 0 && i11 != 0) {
                                                    List listN = kv2.n(g2cVar2, g2cVar3);
                                                    Integer numValueOf = Integer.valueOf(i7);
                                                    int size = listN.size();
                                                    int i12 = i7;
                                                    while (i12 < size) {
                                                        numValueOf = Integer.valueOf(((g2c) listN.get(i12)).a | numValueOf.intValue());
                                                        i12++;
                                                        listN = listN;
                                                    }
                                                    g2cVar = new g2c(numValueOf.intValue());
                                                } else if (i10 != 0) {
                                                    g2cVar = g2cVar2;
                                                } else {
                                                    if (i11 == 0) {
                                                        g2cVar3 = g2c.b;
                                                    }
                                                    g2cVar = g2cVar3;
                                                }
                                                parcel2 = parcel;
                                            }
                                        } else {
                                            i7 = i7;
                                        }
                                    }
                                    arrayList.add(new ru(new jhb(jA, jB, w65Var, s65Var, t65Var, (w55) null, string, jB2, mq0Var, w3cVar, (qg7) null, jA2, g2cVar, b3bVar, 49152), spanStart, spanEnd));
                                } else {
                                    i7 = i7;
                                }
                                if (i8 != length2) {
                                    i8++;
                                    text = text;
                                    i7 = i7;
                                }
                            }
                        } else {
                            text = text;
                        }
                        suVar = new su(4, text.toString(), arrayList);
                    } else {
                        suVar = new su(text.toString());
                    }
                    if (suVar == zh3Var) {
                        return zh3Var;
                    }
                    suVar2 = (su) suVar;
                    if (suVar2 != null) {
                        qu quVar4 = new qu(e9f.e(l3cVar.l(), l3cVar.l().a.b.length()));
                        quVar4.c(suVar2);
                        su suVarL4 = quVar4.l();
                        su suVarD3 = e9f.d(l3cVar.l(), l3cVar.l().a.b.length());
                        qu quVar5 = new qu(suVarL4);
                        quVar5.c(suVarD3);
                        su suVarL5 = quVar5.l();
                        int length3 = suVar2.b.length() + p5c.f(l3cVar.l().b);
                        l3cVar.c.invoke(l3c.b(suVarL5, faf.d(length3, length3)));
                        l3cVar.r(wk5Var);
                        l3cVar.a.e = true;
                    }
                }
                return iicVar;
        }
    }
}
