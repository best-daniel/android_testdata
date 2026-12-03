package defpackage;

import android.app.Application;
import android.content.res.AssetManager;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fu2 extends utb implements bb5 {
    public py3 A1;
    public b20 B1;
    public eo4 C1;
    public zwa D1;
    public HttpUrl E1;
    public lka F1;
    public xhc G1;
    public vy3 H1;
    public py3 I1;
    public dpa J1;
    public int K1;
    public int L1;
    public int M1;
    public int N1;
    public /* synthetic */ Object O1;
    public final /* synthetic */ Application P1;
    public final /* synthetic */ v8 Q1;
    public wx3 X;
    public i14 Y;
    public xhc Z;
    public wx3 a;
    public i14 b;
    public wx3 c;
    public b20 d;
    public eo4 e;
    public zwa f;
    public HttpUrl g;
    public String y1;
    public vy3 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu2(Application application, v8 v8Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.P1 = application;
        this.Q1 = v8Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        fu2 fu2Var = new fu2(this.P1, this.Q1, jf3Var);
        fu2Var.O1 = obj;
        return fu2Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((fu2) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:25:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:27:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:29:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:31:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:33:0x0202  */
    /* JADX WARN: Code duplicated, block: B:34:0x0205  */
    /* JADX WARN: Code duplicated, block: B:37:0x020a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0210  */
    /* JADX WARN: Code duplicated, block: B:41:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0215  */
    /* JADX WARN: Code duplicated, block: B:43:0x021e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0222  */
    /* JADX WARN: Code duplicated, block: B:46:0x022b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0288  */
    /* JADX WARN: Code duplicated, block: B:53:0x0298  */
    /* JADX WARN: Code duplicated, block: B:55:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0383  */
    /* JADX WARN: Code duplicated, block: B:72:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x040e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0461  */
    /* JADX WARN: Code duplicated, block: B:83:0x0474  */
    /* JADX WARN: Code duplicated, block: B:84:0x0476  */
    /* JADX WARN: Code duplicated, block: B:87:0x047b  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v19, types: [b20, eo4, i14, java.lang.Object, java.lang.String, okhttp3.HttpUrl, wx3, zwa] */
    /* JADX WARN: Type inference failed for: r13v22 */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx3 wx3VarA;
        wx3 wx3VarA2;
        eo4 eo4Var;
        Object objG;
        i14 i14Var;
        b20 b20Var;
        zwa zwaVar;
        do4 do4VarA;
        int iOrdinal;
        HttpUrl httpUrlF;
        xx3 xx3VarA;
        Object objG2;
        zh3 zh3Var;
        zwa zwaVar2;
        eo4 eo4Var2;
        wx3 wx3Var;
        wx3 wx3Var2;
        i14 i14Var2;
        int i;
        wx3 wx3Var3;
        b20 b20Var2;
        i14 i14Var3;
        int iOrdinal2;
        byte[] bArr;
        xhc xhcVar;
        String str;
        xhc xhcVar2;
        zwa zwaVar3;
        Object objG3;
        String str2;
        int i2;
        wx3 wx3Var4;
        zwa zwaVar4;
        String str3;
        xhc xhcVar3;
        vy3 vy3Var;
        wx3 wx3Var5;
        zwa zwaVar5;
        i14 i14Var4;
        HttpUrl httpUrl;
        eo4 eo4Var3;
        wx3 wx3Var6;
        b20 b20Var3;
        vy3 vy3Var2;
        xhc xhcVar4;
        wx3 wx3Var7;
        ?? r13;
        Object objG4;
        py3 py3Var;
        Object objAwait;
        b20 b20Var4;
        wx3 wx3Var8;
        zwa zwaVar6;
        eo4 eo4Var4;
        HttpUrl httpUrl2;
        xhc xhcVar5;
        py3 py3Var2;
        lka lkaVar;
        Object objAwait2;
        vy3 vy3Var3;
        int i3;
        dpa dpaVar;
        Object objAwait3;
        int i4;
        int i5;
        dpa dpaVar2;
        eo4 eo4Var5;
        HttpUrl httpUrl3;
        xhc xhcVar6;
        wx3 wx3Var9;
        b20 b20Var5;
        int iIntValue;
        Object objAwait4;
        int i6;
        lka lkaVar2;
        xhc xhcVar7;
        b20 b20Var6;
        py3 py3Var3;
        vy3 vy3Var4;
        zwa zwaVar7;
        HttpUrl httpUrl4;
        dpa dpaVar3;
        int i7;
        eo4 eo4Var6;
        boolean z;
        xh3 xh3Var = (xh3) this.O1;
        zh3 zh3Var2 = zh3.a;
        jf3 jf3Var = null;
        switch (this.N1) {
            case 0:
                mwc.g(obj);
                fv3 fv3Var = q84.a;
                ut3 ut3Var = ut3.c;
                wye.e(xh3Var, ut3Var, null, new g6(this.P1, null, 12), 2);
                wx3VarA = wye.a(xh3Var, ut3Var, null, new m6(this.P1, jf3Var, 24), 2);
                AssetManager assets = this.P1.getAssets();
                assets.getClass();
                i14 i14Var5 = new i14("ui", new c60(assets));
                wx3VarA2 = wye.a(xh3Var, ut3Var, null, new eu2(i14Var5, null, 0), 2);
                Application application = this.P1;
                v8 v8Var = this.Q1;
                wi2 wi2Var = new wi2(v8Var, 4);
                ze2 ze2Var = new ze2(v8Var, 10);
                b20 b20Var7 = new b20();
                b20Var7.c = application;
                b20Var7.a = wi2Var;
                b20Var7.b = ze2Var;
                g20 g20Var = h20.b;
                String strR = b20Var7.R();
                ArrayList arrayListQ = b20Var7.Q();
                g20Var.getClass();
                h20.d = strR != null ? g20.b(strR) : null;
                h20.c = g20.c(strR, arrayListQ);
                t8 t8Var = this.Q1.d;
                t8Var.getClass();
                z86 z86Var = new z86();
                z86Var.a = t8Var;
                v6.a.getClass();
                eo4Var = new eo4(z86Var, u6.a());
                g6 g6Var = new g6(eo4Var, null, 13);
                this.O1 = xh3Var;
                this.a = wx3VarA;
                this.b = i14Var5;
                this.c = wx3VarA2;
                this.d = b20Var7;
                this.e = eo4Var;
                this.N1 = 1;
                objG = wye.g(ut3Var, g6Var, this);
                if (objG == zh3Var2) {
                    return zh3Var2;
                }
                i14Var = i14Var5;
                b20Var = b20Var7;
                zwaVar = (zwa) objG;
                LinkedHashMap linkedHashMap = w10.g2;
                zwaVar.getClass();
                eo4Var.getClass();
                do4VarA = eo4Var.a();
                if (do4VarA == null) {
                    httpUrlF = null;
                } else {
                    iOrdinal = zwaVar.ordinal();
                    if (iOrdinal != 0) {
                        httpUrlF = do4VarA.a;
                    } else if (iOrdinal != 1) {
                        httpUrlF = do4VarA.b;
                    } else {
                        if (iOrdinal == 2) {
                            x21.d();
                            return null;
                        }
                        httpUrlF = do4VarA.c;
                    }
                }
                if (httpUrlF == null) {
                    iOrdinal2 = zwaVar.ordinal();
                    if (iOrdinal2 != 0) {
                        httpUrlF = k00.f("https://character-api-prod.picklemem.com", "API_BASE_URL_PROD");
                    } else if (iOrdinal2 != 1) {
                        httpUrlF = k00.f("https://character-api-dev.picklemem.com", "API_BASE_URL_DEV");
                    } else {
                        if (iOrdinal2 == 2) {
                            x21.d();
                            return null;
                        }
                        httpUrlF = k00.f("https://character-api-alpha.picklemem.com", "API_BASE_URL_ALPHA");
                    }
                }
                fv3 fv3Var2 = q84.a;
                ut3 ut3Var2 = ut3.c;
                xx3VarA = wye.a(xh3Var, ut3Var2, null, new m6(this.P1, zwaVar, jf3Var, 25), 2);
                wye.e(xh3Var, ut3Var2, null, new fs1(xx3VarA, this.Q1, null, 22), 2);
                new File(this.P1.getFilesDir(), "definitions");
                eu2 eu2Var = new eu2(i14Var, null, 1);
                this.O1 = null;
                this.a = wx3VarA;
                this.b = i14Var;
                this.c = wx3VarA2;
                this.d = b20Var;
                this.e = eo4Var;
                this.f = zwaVar;
                this.g = httpUrlF;
                this.X = xx3VarA;
                this.Y = i14Var;
                this.K1 = 0;
                this.N1 = 2;
                objG2 = wye.g(ut3Var2, eu2Var, this);
                zh3Var = zh3Var2;
                if (objG2 == zh3Var) {
                    return zh3Var;
                }
                zwaVar2 = zwaVar;
                eo4Var2 = eo4Var;
                wx3Var = wx3VarA2;
                wx3Var2 = wx3VarA;
                i14Var2 = i14Var;
                i = 0;
                wx3Var3 = xx3VarA;
                b20Var2 = b20Var;
                i14Var3 = i14Var2;
                bArr = (byte[]) objG2;
                if (bArr == null) {
                    oq3.j("UI 정의 동봉 스냅샷에 vocabulary.json이 없다: ".concat(i14Var3.b));
                    return null;
                }
                xhcVar = new xhc(bArr);
                h20.b.getClass();
                str = h20.c.a;
                if (i != 0) {
                    str3 = str;
                    i2 = i;
                    xhcVar3 = xhcVar;
                    vy3Var = null;
                    wx3Var5 = wx3Var3;
                    zwaVar5 = zwaVar2;
                    i14Var4 = i14Var3;
                    httpUrl = httpUrlF;
                    eo4Var3 = eo4Var2;
                    wx3Var6 = wx3Var;
                } else {
                    fv3 fv3Var3 = q84.a;
                    ut3 ut3Var3 = ut3.c;
                    ca0 ca0Var = new ca0(this.P1, i14Var2, xhcVar, zwaVar2, (jf3) null, 5);
                    xhcVar2 = xhcVar;
                    zwaVar3 = zwaVar2;
                    this.O1 = null;
                    this.a = wx3Var2;
                    this.b = null;
                    this.c = wx3Var;
                    this.d = b20Var2;
                    this.e = eo4Var2;
                    this.f = zwaVar3;
                    this.g = httpUrlF;
                    this.X = wx3Var3;
                    this.Y = i14Var3;
                    this.Z = xhcVar2;
                    this.y1 = str;
                    this.K1 = i;
                    this.N1 = 3;
                    objG3 = wye.g(ut3Var3, ca0Var, this);
                    if (objG3 == zh3Var) {
                        return zh3Var;
                    }
                    int i8 = i;
                    str2 = str;
                    i2 = i8;
                    wx3Var4 = wx3Var;
                    zwaVar4 = zwaVar3;
                    xhcVar3 = xhcVar2;
                    str3 = str2;
                    vy3Var = (vy3) objG3;
                    i14Var4 = i14Var3;
                    wx3Var5 = wx3Var3;
                    httpUrl = httpUrlF;
                    zwaVar5 = zwaVar4;
                    eo4Var3 = eo4Var2;
                    wx3Var6 = wx3Var4;
                }
                b20Var3 = b20Var2;
                fv3 fv3Var4 = q84.a;
                ut3 ut3Var4 = ut3.c;
                aw awVar = new aw(vy3Var, i14Var4, xhcVar3, str3, wx3Var5, this.Q1, (jf3) null, 6);
                vy3Var2 = vy3Var;
                xhcVar4 = xhcVar3;
                wx3Var7 = wx3Var5;
                r13 = 0;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var6;
                this.d = b20Var3;
                this.e = eo4Var3;
                this.f = zwaVar5;
                this.g = httpUrl;
                this.X = wx3Var7;
                this.Y = null;
                this.Z = xhcVar4;
                this.y1 = null;
                this.z1 = vy3Var2;
                this.K1 = i2;
                this.N1 = 4;
                objG4 = wye.g(ut3Var4, awVar, this);
                if (objG4 == zh3Var) {
                    return zh3Var;
                }
                py3Var = (py3) objG4;
                this.O1 = r13;
                this.a = wx3Var2;
                this.b = r13;
                this.c = wx3Var6;
                this.d = r13;
                this.e = r13;
                this.f = r13;
                this.g = r13;
                this.X = r13;
                this.Y = r13;
                this.Z = xhcVar4;
                this.y1 = r13;
                this.z1 = vy3Var2;
                this.A1 = py3Var;
                this.B1 = b20Var3;
                this.C1 = eo4Var3;
                this.D1 = zwaVar5;
                this.E1 = httpUrl;
                this.K1 = i2;
                this.N1 = 5;
                objAwait = wx3Var7.await(this);
                if (objAwait == zh3Var) {
                    return zh3Var;
                }
                b20Var4 = b20Var3;
                wx3Var8 = wx3Var6;
                zwaVar6 = zwaVar5;
                eo4Var4 = eo4Var3;
                httpUrl2 = httpUrl;
                xhcVar5 = xhcVar4;
                py3Var2 = py3Var;
                lkaVar = (lka) objAwait;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var8;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var2;
                this.I1 = py3Var2;
                this.K1 = i2;
                this.L1 = i2;
                this.N1 = 6;
                objAwait2 = wx3Var8.await(this);
                if (objAwait2 == zh3Var) {
                    return zh3Var;
                }
                vy3Var3 = vy3Var2;
                i3 = i2;
                dpaVar = (dpa) ((lr8) objAwait2).a;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar;
                this.K1 = i3;
                this.L1 = i2;
                this.N1 = 7;
                objAwait3 = wx3Var8.await(this);
                if (objAwait3 == zh3Var) {
                    return zh3Var;
                }
                i4 = i2;
                i5 = i3;
                dpaVar2 = dpaVar;
                eo4Var5 = eo4Var4;
                httpUrl3 = httpUrl2;
                xhcVar6 = xhcVar5;
                wx3Var9 = wx3Var2;
                b20Var5 = b20Var4;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list);
            case 1:
                eo4 eo4Var7 = this.e;
                b20Var = this.d;
                wx3VarA2 = this.c;
                i14 i14Var6 = this.b;
                wx3VarA = this.a;
                mwc.g(obj);
                eo4Var = eo4Var7;
                i14Var = i14Var6;
                objG = obj;
                zwaVar = (zwa) objG;
                LinkedHashMap linkedHashMap2 = w10.g2;
                zwaVar.getClass();
                eo4Var.getClass();
                do4VarA = eo4Var.a();
                if (do4VarA == null) {
                    httpUrlF = null;
                } else {
                    iOrdinal = zwaVar.ordinal();
                    if (iOrdinal != 0) {
                        httpUrlF = do4VarA.a;
                    } else if (iOrdinal != 1) {
                        httpUrlF = do4VarA.b;
                    } else {
                        if (iOrdinal == 2) {
                            x21.d();
                            return null;
                        }
                        httpUrlF = do4VarA.c;
                    }
                }
                if (httpUrlF == null) {
                    iOrdinal2 = zwaVar.ordinal();
                    if (iOrdinal2 != 0) {
                        httpUrlF = k00.f("https://character-api-prod.picklemem.com", "API_BASE_URL_PROD");
                    } else if (iOrdinal2 != 1) {
                        httpUrlF = k00.f("https://character-api-dev.picklemem.com", "API_BASE_URL_DEV");
                    } else {
                        if (iOrdinal2 == 2) {
                            x21.d();
                            return null;
                        }
                        httpUrlF = k00.f("https://character-api-alpha.picklemem.com", "API_BASE_URL_ALPHA");
                    }
                }
                fv3 fv3Var5 = q84.a;
                ut3 ut3Var5 = ut3.c;
                xx3VarA = wye.a(xh3Var, ut3Var5, null, new m6(this.P1, zwaVar, jf3Var, 25), 2);
                wye.e(xh3Var, ut3Var5, null, new fs1(xx3VarA, this.Q1, null, 22), 2);
                new File(this.P1.getFilesDir(), "definitions");
                eu2 eu2Var2 = new eu2(i14Var, null, 1);
                this.O1 = null;
                this.a = wx3VarA;
                this.b = i14Var;
                this.c = wx3VarA2;
                this.d = b20Var;
                this.e = eo4Var;
                this.f = zwaVar;
                this.g = httpUrlF;
                this.X = xx3VarA;
                this.Y = i14Var;
                this.K1 = 0;
                this.N1 = 2;
                objG2 = wye.g(ut3Var5, eu2Var2, this);
                zh3Var = zh3Var2;
                if (objG2 == zh3Var) {
                    return zh3Var;
                }
                zwaVar2 = zwaVar;
                eo4Var2 = eo4Var;
                wx3Var = wx3VarA2;
                wx3Var2 = wx3VarA;
                i14Var2 = i14Var;
                i = 0;
                wx3Var3 = xx3VarA;
                b20Var2 = b20Var;
                i14Var3 = i14Var2;
                bArr = (byte[]) objG2;
                if (bArr == null) {
                    oq3.j("UI 정의 동봉 스냅샷에 vocabulary.json이 없다: ".concat(i14Var3.b));
                    return null;
                }
                xhcVar = new xhc(bArr);
                h20.b.getClass();
                str = h20.c.a;
                if (i != 0) {
                    str3 = str;
                    i2 = i;
                    xhcVar3 = xhcVar;
                    vy3Var = null;
                    wx3Var5 = wx3Var3;
                    zwaVar5 = zwaVar2;
                    i14Var4 = i14Var3;
                    httpUrl = httpUrlF;
                    eo4Var3 = eo4Var2;
                    wx3Var6 = wx3Var;
                } else {
                    fv3 fv3Var6 = q84.a;
                    ut3 ut3Var6 = ut3.c;
                    ca0 ca0Var2 = new ca0(this.P1, i14Var2, xhcVar, zwaVar2, (jf3) null, 5);
                    xhcVar2 = xhcVar;
                    zwaVar3 = zwaVar2;
                    this.O1 = null;
                    this.a = wx3Var2;
                    this.b = null;
                    this.c = wx3Var;
                    this.d = b20Var2;
                    this.e = eo4Var2;
                    this.f = zwaVar3;
                    this.g = httpUrlF;
                    this.X = wx3Var3;
                    this.Y = i14Var3;
                    this.Z = xhcVar2;
                    this.y1 = str;
                    this.K1 = i;
                    this.N1 = 3;
                    objG3 = wye.g(ut3Var6, ca0Var2, this);
                    if (objG3 == zh3Var) {
                        return zh3Var;
                    }
                    int i9 = i;
                    str2 = str;
                    i2 = i9;
                    wx3Var4 = wx3Var;
                    zwaVar4 = zwaVar3;
                    xhcVar3 = xhcVar2;
                    str3 = str2;
                    vy3Var = (vy3) objG3;
                    i14Var4 = i14Var3;
                    wx3Var5 = wx3Var3;
                    httpUrl = httpUrlF;
                    zwaVar5 = zwaVar4;
                    eo4Var3 = eo4Var2;
                    wx3Var6 = wx3Var4;
                }
                b20Var3 = b20Var2;
                fv3 fv3Var7 = q84.a;
                ut3 ut3Var7 = ut3.c;
                aw awVar2 = new aw(vy3Var, i14Var4, xhcVar3, str3, wx3Var5, this.Q1, (jf3) null, 6);
                vy3Var2 = vy3Var;
                xhcVar4 = xhcVar3;
                wx3Var7 = wx3Var5;
                r13 = 0;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var6;
                this.d = b20Var3;
                this.e = eo4Var3;
                this.f = zwaVar5;
                this.g = httpUrl;
                this.X = wx3Var7;
                this.Y = null;
                this.Z = xhcVar4;
                this.y1 = null;
                this.z1 = vy3Var2;
                this.K1 = i2;
                this.N1 = 4;
                objG4 = wye.g(ut3Var7, awVar2, this);
                if (objG4 == zh3Var) {
                    return zh3Var;
                }
                py3Var = (py3) objG4;
                this.O1 = r13;
                this.a = wx3Var2;
                this.b = r13;
                this.c = wx3Var6;
                this.d = r13;
                this.e = r13;
                this.f = r13;
                this.g = r13;
                this.X = r13;
                this.Y = r13;
                this.Z = xhcVar4;
                this.y1 = r13;
                this.z1 = vy3Var2;
                this.A1 = py3Var;
                this.B1 = b20Var3;
                this.C1 = eo4Var3;
                this.D1 = zwaVar5;
                this.E1 = httpUrl;
                this.K1 = i2;
                this.N1 = 5;
                objAwait = wx3Var7.await(this);
                if (objAwait == zh3Var) {
                    return zh3Var;
                }
                b20Var4 = b20Var3;
                wx3Var8 = wx3Var6;
                zwaVar6 = zwaVar5;
                eo4Var4 = eo4Var3;
                httpUrl2 = httpUrl;
                xhcVar5 = xhcVar4;
                py3Var2 = py3Var;
                lkaVar = (lka) objAwait;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var8;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var2;
                this.I1 = py3Var2;
                this.K1 = i2;
                this.L1 = i2;
                this.N1 = 6;
                objAwait2 = wx3Var8.await(this);
                if (objAwait2 == zh3Var) {
                    return zh3Var;
                }
                vy3Var3 = vy3Var2;
                i3 = i2;
                dpaVar = (dpa) ((lr8) objAwait2).a;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar;
                this.K1 = i3;
                this.L1 = i2;
                this.N1 = 7;
                objAwait3 = wx3Var8.await(this);
                if (objAwait3 == zh3Var) {
                    return zh3Var;
                }
                i4 = i2;
                i5 = i3;
                dpaVar2 = dpaVar;
                eo4Var5 = eo4Var4;
                httpUrl3 = httpUrl2;
                xhcVar6 = xhcVar5;
                wx3Var9 = wx3Var2;
                b20Var5 = b20Var4;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list2 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list2);
            case 2:
                int i10 = this.K1;
                i14 i14Var7 = this.Y;
                wx3 wx3Var10 = this.X;
                HttpUrl httpUrl5 = this.g;
                zwa zwaVar8 = this.f;
                eo4 eo4Var8 = this.e;
                b20 b20Var8 = this.d;
                wx3 wx3Var11 = this.c;
                i14 i14Var8 = this.b;
                wx3 wx3Var12 = this.a;
                mwc.g(obj);
                zwaVar2 = zwaVar8;
                wx3Var = wx3Var11;
                i14Var2 = i14Var8;
                wx3Var2 = wx3Var12;
                wx3Var3 = wx3Var10;
                eo4Var2 = eo4Var8;
                b20Var2 = b20Var8;
                zh3Var = zh3Var2;
                httpUrlF = httpUrl5;
                i14Var3 = i14Var7;
                i = i10;
                objG2 = obj;
                bArr = (byte[]) objG2;
                if (bArr == null) {
                    oq3.j("UI 정의 동봉 스냅샷에 vocabulary.json이 없다: ".concat(i14Var3.b));
                    return null;
                }
                xhcVar = new xhc(bArr);
                h20.b.getClass();
                str = h20.c.a;
                if (i != 0) {
                    str3 = str;
                    i2 = i;
                    xhcVar3 = xhcVar;
                    vy3Var = null;
                    wx3Var5 = wx3Var3;
                    zwaVar5 = zwaVar2;
                    i14Var4 = i14Var3;
                    httpUrl = httpUrlF;
                    eo4Var3 = eo4Var2;
                    wx3Var6 = wx3Var;
                } else {
                    fv3 fv3Var8 = q84.a;
                    ut3 ut3Var8 = ut3.c;
                    ca0 ca0Var3 = new ca0(this.P1, i14Var2, xhcVar, zwaVar2, (jf3) null, 5);
                    xhcVar2 = xhcVar;
                    zwaVar3 = zwaVar2;
                    this.O1 = null;
                    this.a = wx3Var2;
                    this.b = null;
                    this.c = wx3Var;
                    this.d = b20Var2;
                    this.e = eo4Var2;
                    this.f = zwaVar3;
                    this.g = httpUrlF;
                    this.X = wx3Var3;
                    this.Y = i14Var3;
                    this.Z = xhcVar2;
                    this.y1 = str;
                    this.K1 = i;
                    this.N1 = 3;
                    objG3 = wye.g(ut3Var8, ca0Var3, this);
                    if (objG3 == zh3Var) {
                        return zh3Var;
                    }
                    int i11 = i;
                    str2 = str;
                    i2 = i11;
                    wx3Var4 = wx3Var;
                    zwaVar4 = zwaVar3;
                    xhcVar3 = xhcVar2;
                    str3 = str2;
                    vy3Var = (vy3) objG3;
                    i14Var4 = i14Var3;
                    wx3Var5 = wx3Var3;
                    httpUrl = httpUrlF;
                    zwaVar5 = zwaVar4;
                    eo4Var3 = eo4Var2;
                    wx3Var6 = wx3Var4;
                }
                b20Var3 = b20Var2;
                fv3 fv3Var9 = q84.a;
                ut3 ut3Var9 = ut3.c;
                aw awVar3 = new aw(vy3Var, i14Var4, xhcVar3, str3, wx3Var5, this.Q1, (jf3) null, 6);
                vy3Var2 = vy3Var;
                xhcVar4 = xhcVar3;
                wx3Var7 = wx3Var5;
                r13 = 0;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var6;
                this.d = b20Var3;
                this.e = eo4Var3;
                this.f = zwaVar5;
                this.g = httpUrl;
                this.X = wx3Var7;
                this.Y = null;
                this.Z = xhcVar4;
                this.y1 = null;
                this.z1 = vy3Var2;
                this.K1 = i2;
                this.N1 = 4;
                objG4 = wye.g(ut3Var9, awVar3, this);
                if (objG4 == zh3Var) {
                    return zh3Var;
                }
                py3Var = (py3) objG4;
                this.O1 = r13;
                this.a = wx3Var2;
                this.b = r13;
                this.c = wx3Var6;
                this.d = r13;
                this.e = r13;
                this.f = r13;
                this.g = r13;
                this.X = r13;
                this.Y = r13;
                this.Z = xhcVar4;
                this.y1 = r13;
                this.z1 = vy3Var2;
                this.A1 = py3Var;
                this.B1 = b20Var3;
                this.C1 = eo4Var3;
                this.D1 = zwaVar5;
                this.E1 = httpUrl;
                this.K1 = i2;
                this.N1 = 5;
                objAwait = wx3Var7.await(this);
                if (objAwait == zh3Var) {
                    return zh3Var;
                }
                b20Var4 = b20Var3;
                wx3Var8 = wx3Var6;
                zwaVar6 = zwaVar5;
                eo4Var4 = eo4Var3;
                httpUrl2 = httpUrl;
                xhcVar5 = xhcVar4;
                py3Var2 = py3Var;
                lkaVar = (lka) objAwait;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var8;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var2;
                this.I1 = py3Var2;
                this.K1 = i2;
                this.L1 = i2;
                this.N1 = 6;
                objAwait2 = wx3Var8.await(this);
                if (objAwait2 == zh3Var) {
                    return zh3Var;
                }
                vy3Var3 = vy3Var2;
                i3 = i2;
                dpaVar = (dpa) ((lr8) objAwait2).a;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar;
                this.K1 = i3;
                this.L1 = i2;
                this.N1 = 7;
                objAwait3 = wx3Var8.await(this);
                if (objAwait3 == zh3Var) {
                    return zh3Var;
                }
                i4 = i2;
                i5 = i3;
                dpaVar2 = dpaVar;
                eo4Var5 = eo4Var4;
                httpUrl3 = httpUrl2;
                xhcVar6 = xhcVar5;
                wx3Var9 = wx3Var2;
                b20Var5 = b20Var4;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list3 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list3);
            case 3:
                i2 = this.K1;
                str2 = this.y1;
                xhc xhcVar8 = this.Z;
                i14Var3 = this.Y;
                wx3Var3 = this.X;
                httpUrlF = this.g;
                zwaVar4 = this.f;
                eo4Var2 = this.e;
                b20Var2 = this.d;
                wx3Var4 = this.c;
                wx3Var2 = this.a;
                mwc.g(obj);
                zh3Var = zh3Var2;
                xhcVar2 = xhcVar8;
                objG3 = obj;
                xhcVar3 = xhcVar2;
                str3 = str2;
                vy3Var = (vy3) objG3;
                i14Var4 = i14Var3;
                wx3Var5 = wx3Var3;
                httpUrl = httpUrlF;
                zwaVar5 = zwaVar4;
                eo4Var3 = eo4Var2;
                wx3Var6 = wx3Var4;
                b20Var3 = b20Var2;
                fv3 fv3Var10 = q84.a;
                ut3 ut3Var10 = ut3.c;
                aw awVar4 = new aw(vy3Var, i14Var4, xhcVar3, str3, wx3Var5, this.Q1, (jf3) null, 6);
                vy3Var2 = vy3Var;
                xhcVar4 = xhcVar3;
                wx3Var7 = wx3Var5;
                r13 = 0;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var6;
                this.d = b20Var3;
                this.e = eo4Var3;
                this.f = zwaVar5;
                this.g = httpUrl;
                this.X = wx3Var7;
                this.Y = null;
                this.Z = xhcVar4;
                this.y1 = null;
                this.z1 = vy3Var2;
                this.K1 = i2;
                this.N1 = 4;
                objG4 = wye.g(ut3Var10, awVar4, this);
                if (objG4 == zh3Var) {
                    return zh3Var;
                }
                py3Var = (py3) objG4;
                this.O1 = r13;
                this.a = wx3Var2;
                this.b = r13;
                this.c = wx3Var6;
                this.d = r13;
                this.e = r13;
                this.f = r13;
                this.g = r13;
                this.X = r13;
                this.Y = r13;
                this.Z = xhcVar4;
                this.y1 = r13;
                this.z1 = vy3Var2;
                this.A1 = py3Var;
                this.B1 = b20Var3;
                this.C1 = eo4Var3;
                this.D1 = zwaVar5;
                this.E1 = httpUrl;
                this.K1 = i2;
                this.N1 = 5;
                objAwait = wx3Var7.await(this);
                if (objAwait == zh3Var) {
                    return zh3Var;
                }
                b20Var4 = b20Var3;
                wx3Var8 = wx3Var6;
                zwaVar6 = zwaVar5;
                eo4Var4 = eo4Var3;
                httpUrl2 = httpUrl;
                xhcVar5 = xhcVar4;
                py3Var2 = py3Var;
                lkaVar = (lka) objAwait;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var8;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var2;
                this.I1 = py3Var2;
                this.K1 = i2;
                this.L1 = i2;
                this.N1 = 6;
                objAwait2 = wx3Var8.await(this);
                if (objAwait2 == zh3Var) {
                    return zh3Var;
                }
                vy3Var3 = vy3Var2;
                i3 = i2;
                dpaVar = (dpa) ((lr8) objAwait2).a;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar;
                this.K1 = i3;
                this.L1 = i2;
                this.N1 = 7;
                objAwait3 = wx3Var8.await(this);
                if (objAwait3 == zh3Var) {
                    return zh3Var;
                }
                i4 = i2;
                i5 = i3;
                dpaVar2 = dpaVar;
                eo4Var5 = eo4Var4;
                httpUrl3 = httpUrl2;
                xhcVar6 = xhcVar5;
                wx3Var9 = wx3Var2;
                b20Var5 = b20Var4;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list4 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list4);
            case 4:
                i2 = this.K1;
                vy3Var2 = this.z1;
                xhcVar4 = this.Z;
                wx3 wx3Var13 = this.X;
                httpUrl = this.g;
                zwaVar5 = this.f;
                eo4Var3 = this.e;
                b20Var3 = this.d;
                wx3Var6 = this.c;
                wx3 wx3Var14 = this.a;
                mwc.g(obj);
                wx3Var7 = wx3Var13;
                wx3Var2 = wx3Var14;
                zh3Var = zh3Var2;
                r13 = 0;
                objG4 = obj;
                py3Var = (py3) objG4;
                this.O1 = r13;
                this.a = wx3Var2;
                this.b = r13;
                this.c = wx3Var6;
                this.d = r13;
                this.e = r13;
                this.f = r13;
                this.g = r13;
                this.X = r13;
                this.Y = r13;
                this.Z = xhcVar4;
                this.y1 = r13;
                this.z1 = vy3Var2;
                this.A1 = py3Var;
                this.B1 = b20Var3;
                this.C1 = eo4Var3;
                this.D1 = zwaVar5;
                this.E1 = httpUrl;
                this.K1 = i2;
                this.N1 = 5;
                objAwait = wx3Var7.await(this);
                if (objAwait == zh3Var) {
                    return zh3Var;
                }
                b20Var4 = b20Var3;
                wx3Var8 = wx3Var6;
                zwaVar6 = zwaVar5;
                eo4Var4 = eo4Var3;
                httpUrl2 = httpUrl;
                xhcVar5 = xhcVar4;
                py3Var2 = py3Var;
                lkaVar = (lka) objAwait;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var8;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var2;
                this.I1 = py3Var2;
                this.K1 = i2;
                this.L1 = i2;
                this.N1 = 6;
                objAwait2 = wx3Var8.await(this);
                if (objAwait2 == zh3Var) {
                    return zh3Var;
                }
                vy3Var3 = vy3Var2;
                i3 = i2;
                dpaVar = (dpa) ((lr8) objAwait2).a;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar;
                this.K1 = i3;
                this.L1 = i2;
                this.N1 = 7;
                objAwait3 = wx3Var8.await(this);
                if (objAwait3 == zh3Var) {
                    return zh3Var;
                }
                i4 = i2;
                i5 = i3;
                dpaVar2 = dpaVar;
                eo4Var5 = eo4Var4;
                httpUrl3 = httpUrl2;
                xhcVar6 = xhcVar5;
                wx3Var9 = wx3Var2;
                b20Var5 = b20Var4;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list5 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list5);
            case 5:
                i2 = this.K1;
                HttpUrl httpUrl6 = this.E1;
                zwa zwaVar9 = this.D1;
                eo4 eo4Var9 = this.C1;
                b20 b20Var9 = this.B1;
                py3 py3Var4 = this.A1;
                vy3 vy3Var5 = this.z1;
                xhc xhcVar9 = this.Z;
                wx3 wx3Var15 = this.c;
                wx3 wx3Var16 = this.a;
                mwc.g(obj);
                httpUrl2 = httpUrl6;
                vy3Var2 = vy3Var5;
                objAwait = obj;
                wx3Var8 = wx3Var15;
                wx3Var2 = wx3Var16;
                eo4Var4 = eo4Var9;
                b20Var4 = b20Var9;
                xhcVar5 = xhcVar9;
                zh3Var = zh3Var2;
                zwaVar6 = zwaVar9;
                py3Var2 = py3Var4;
                lkaVar = (lka) objAwait;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = wx3Var8;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var2;
                this.I1 = py3Var2;
                this.K1 = i2;
                this.L1 = i2;
                this.N1 = 6;
                objAwait2 = wx3Var8.await(this);
                if (objAwait2 == zh3Var) {
                    return zh3Var;
                }
                vy3Var3 = vy3Var2;
                i3 = i2;
                dpaVar = (dpa) ((lr8) objAwait2).a;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar;
                this.K1 = i3;
                this.L1 = i2;
                this.N1 = 7;
                objAwait3 = wx3Var8.await(this);
                if (objAwait3 == zh3Var) {
                    return zh3Var;
                }
                i4 = i2;
                i5 = i3;
                dpaVar2 = dpaVar;
                eo4Var5 = eo4Var4;
                httpUrl3 = httpUrl2;
                xhcVar6 = xhcVar5;
                wx3Var9 = wx3Var2;
                b20Var5 = b20Var4;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list6 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list6);
            case 6:
                i2 = this.L1;
                i3 = this.K1;
                py3Var2 = this.I1;
                vy3 vy3Var6 = this.H1;
                xhcVar5 = this.G1;
                lkaVar = this.F1;
                httpUrl2 = this.E1;
                zwaVar6 = this.D1;
                eo4Var4 = this.C1;
                b20Var4 = this.B1;
                wx3Var8 = this.c;
                wx3Var2 = this.a;
                mwc.g(obj);
                vy3Var3 = vy3Var6;
                zh3Var = zh3Var2;
                objAwait2 = obj;
                dpaVar = (dpa) ((lr8) objAwait2).a;
                this.O1 = null;
                this.a = wx3Var2;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var4;
                this.C1 = eo4Var4;
                this.D1 = zwaVar6;
                this.E1 = httpUrl2;
                this.F1 = lkaVar;
                this.G1 = xhcVar5;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar;
                this.K1 = i3;
                this.L1 = i2;
                this.N1 = 7;
                objAwait3 = wx3Var8.await(this);
                if (objAwait3 == zh3Var) {
                    return zh3Var;
                }
                i4 = i2;
                i5 = i3;
                dpaVar2 = dpaVar;
                eo4Var5 = eo4Var4;
                httpUrl3 = httpUrl2;
                xhcVar6 = xhcVar5;
                wx3Var9 = wx3Var2;
                b20Var5 = b20Var4;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list7 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list7);
            case 7:
                int i12 = this.L1;
                int i13 = this.K1;
                dpa dpaVar4 = this.J1;
                py3 py3Var5 = this.I1;
                vy3 vy3Var7 = this.H1;
                xhcVar6 = this.G1;
                lka lkaVar3 = this.F1;
                httpUrl3 = this.E1;
                zwa zwaVar10 = this.D1;
                eo4Var5 = this.C1;
                b20Var5 = this.B1;
                wx3Var9 = this.a;
                mwc.g(obj);
                i4 = i12;
                i5 = i13;
                dpaVar2 = dpaVar4;
                py3Var2 = py3Var5;
                zh3Var = zh3Var2;
                objAwait3 = obj;
                vy3Var3 = vy3Var7;
                lkaVar = lkaVar3;
                zwaVar6 = zwaVar10;
                iIntValue = ((Number) ((lr8) objAwait3).b).intValue();
                this.O1 = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.X = null;
                this.Y = null;
                this.Z = null;
                this.y1 = null;
                this.z1 = null;
                this.A1 = null;
                this.B1 = b20Var5;
                this.C1 = eo4Var5;
                this.D1 = zwaVar6;
                this.E1 = httpUrl3;
                this.F1 = lkaVar;
                this.G1 = xhcVar6;
                this.H1 = vy3Var3;
                this.I1 = py3Var2;
                this.J1 = dpaVar2;
                this.K1 = i5;
                this.L1 = i4;
                this.M1 = iIntValue;
                this.N1 = 8;
                objAwait4 = wx3Var9.await(this);
                if (objAwait4 == zh3Var) {
                    return zh3Var;
                }
                i6 = i4;
                lkaVar2 = lkaVar;
                xhcVar7 = xhcVar6;
                b20Var6 = b20Var5;
                py3Var3 = py3Var2;
                vy3Var4 = vy3Var3;
                zwaVar7 = zwaVar6;
                httpUrl4 = httpUrl3;
                dpaVar3 = dpaVar2;
                i7 = iIntValue;
                eo4Var6 = eo4Var5;
                List list8 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list8);
            case 8:
                int i14 = this.M1;
                int i15 = this.L1;
                dpa dpaVar5 = this.J1;
                py3 py3Var6 = this.I1;
                vy3 vy3Var8 = this.H1;
                xhc xhcVar10 = this.G1;
                lka lkaVar4 = this.F1;
                HttpUrl httpUrl7 = this.E1;
                zwa zwaVar11 = this.D1;
                eo4 eo4Var10 = this.C1;
                b20 b20Var10 = this.B1;
                mwc.g(obj);
                vy3Var4 = vy3Var8;
                lkaVar2 = lkaVar4;
                xhcVar7 = xhcVar10;
                httpUrl4 = httpUrl7;
                py3Var3 = py3Var6;
                zwaVar7 = zwaVar11;
                dpaVar3 = dpaVar5;
                eo4Var6 = eo4Var10;
                i7 = i14;
                i6 = i15;
                b20Var6 = b20Var10;
                objAwait4 = obj;
                List list9 = (List) objAwait4;
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new hu2(b20Var6, eo4Var6, zwaVar7, httpUrl4, lkaVar2, xhcVar7, z, vy3Var4, py3Var3, dpaVar3, i7, list9);
            default:
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
