package defpackage;

import android.content.Context;
import android.util.Log;
import com.pickle.client.app.auth.AppKeyVendorError;
import com.pickle.client.app.auth.LoginSessionRequestError;
import com.pickle.client.app.auth.a;
import com.pickle.client.app.auth.j;
import java.io.File;
import java.io.FileOutputStream;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ew {
    public static final List x = kv2.n(Double.valueOf(15.0d), Double.valueOf(60.0d), Double.valueOf(300.0d), Double.valueOf(900.0d));
    public static final Set y = x40.O(new String[]{"invalid_input", "invalid_proof"});
    public final hj7 a;
    public final a b;
    public final File c;
    public final tv d;
    public final q1 e;
    public final t6 f;
    public final t6 g;
    public final oh3 h;
    public final cf3 i;
    public String j;
    public boolean k;
    public ymb l;
    public boolean m;
    public xx3 n;
    public lr8 o;
    public int p;
    public lr8 q;
    public boolean r;
    public boolean s;
    public final LinkedHashSet t;
    public boolean u;
    public volatile zh1 v;
    public volatile b00 w;

    public ew(hj7 hj7Var, Context context, zwa zwaVar) {
        zwaVar.getClass();
        a aVar = new a(context, zwaVar);
        File file = new File(context.getFilesDir(), oe9.m("app_attestation.", zwaVar.a, ".bin"));
        tv tvVar = new tv(context, 0);
        q1 q1Var = new q1(1, j.a, j.class, "open", "open([B)[B", 0, 2);
        t6 t6Var = new t6(10);
        t6 t6Var2 = new t6(11);
        this.a = hj7Var;
        this.b = aVar;
        this.c = file;
        this.d = tvVar;
        this.e = q1Var;
        this.f = t6Var;
        this.g = t6Var2;
        fv3 fv3Var = q84.a;
        oh3 oh3VarT = ut3.c.t(1);
        this.h = oh3VarT;
        this.i = qkf.a(jkf.u(f6f.b(), oh3VarT));
        this.l = new ymb((ur6) null, 3);
        this.t = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kf3 kf3Var) {
        uv uvVar;
        if (kf3Var instanceof uv) {
            uvVar = (uv) kf3Var;
            int i = uvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                uvVar.c = i - Integer.MIN_VALUE;
            } else {
                uvVar = new uv(this, kf3Var);
            }
        } else {
            uvVar = new uv(this, kf3Var);
        }
        Object objL = uvVar.a;
        int i2 = uvVar.c;
        try {
            if (i2 == 0) {
                mwc.g(objL);
                uvVar.c = 1;
                objL = l(uvVar);
                Object obj = zh3.a;
                if (objL == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objL);
            }
            return (c20) objL;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("AppAttestationController", "app_key_enrollment error=".concat(e2.getClass().getSimpleName()));
            return new c20(d20.e, "unexpected:".concat(e2.getClass().getSimpleName()), 4);
        }
    }

    public final Object b(double d, utb utbVar) {
        xx3 xx3Var = this.n;
        jf3 jf3Var = null;
        if (xx3Var == null) {
            return null;
        }
        return sbf.g((long) (d * 1000.0d), new vv(xx3Var, jf3Var, 0), utbVar);
    }

    public final ur6 c() {
        ur6 ur6Var = this.l.a;
        if (ur6Var == null || !rg6.d(ur6Var.d, this.j)) {
            return null;
        }
        return ur6Var;
    }

    public final void d() {
        ymb ymbVar = this.l;
        if (ymbVar.a == null || m(ymb.a(ymbVar, null, null, 2))) {
            try {
                this.b.d = null;
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    keyStore.deleteEntry("pickle.app.key");
                    this.j = null;
                    this.k = true;
                    this.r = true;
                } catch (AppKeyVendorError e) {
                    throw e;
                } catch (Exception e2) {
                    throw new AppKeyVendorError.Failed(6, e2, null);
                }
            } catch (AppKeyVendorError unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172  */
    /* JADX WARN: Code duplicated, block: B:76:0x0178  */
    /* JADX WARN: Code duplicated, block: B:77:0x017b  */
    /* JADX WARN: Code duplicated, block: B:79:0x017e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180  */
    /* JADX WARN: Code duplicated, block: B:83:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x018f A[DONT_INVERT, PHI: r1 r2 r5 r12 r15
      0x018f: PHI (r1v10 int) = (r1v6 int), (r1v6 int), (r1v14 int) binds: [B:61:0x0124, B:62:0x0126, B:84:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r2v9 z20) = (r2v4 z20), (r2v4 z20), (r2v11 z20) binds: [B:61:0x0124, B:62:0x0126, B:84:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r5v18 int) = (r5v13 int), (r5v13 int), (r5v21 int) binds: [B:61:0x0124, B:62:0x0126, B:84:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r12v7 d20) = (r12v4 d20), (r12v4 d20), (r12v10 d20) binds: [B:61:0x0124, B:62:0x0126, B:84:0x018c] A[DONT_GENERATE, DONT_INLINE]
      0x018f: PHI (r15v5 b00) = (r15v3 b00), (r15v3 b00), (r15v6 b00) binds: [B:61:0x0124, B:62:0x0126, B:84:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b6  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ea, code lost:
    
        if (((java.lang.Boolean) r8).booleanValue() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0166, code lost:
    
        if (r3 == r7) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.c20 r18, defpackage.z20 r19, defpackage.kf3 r20) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew.e(c20, z20, kf3):java.lang.Object");
    }

    public final c20 f() {
        double dDoubleValue;
        lr8 lr8Var = this.o;
        if (lr8Var == null) {
            return null;
        }
        c20 c20Var = (c20) lr8Var.a;
        double dDoubleValue2 = ((Number) lr8Var.b).doubleValue();
        if (c20Var.a == d20.a) {
            dDoubleValue = 60.0d;
        } else {
            int i = this.p;
            List list = x;
            dDoubleValue = ((Number) list.get(Math.min(i, list.size()) - 1)).doubleValue();
        }
        if (((Number) this.g.invoke()).doubleValue() - dDoubleValue2 < dDoubleValue) {
            return c20Var;
        }
        return null;
    }

    public final boolean g(double d) {
        wp4 wp4Var = this.l.b;
        if (wp4Var == null) {
            return false;
        }
        if (!rg6.d(wp4Var.a, this.j)) {
            wp4Var = null;
        }
        if (wp4Var == null) {
            return false;
        }
        double dDoubleValue = ((Number) this.f.invoke()).doubleValue() - wp4Var.b;
        return dDoubleValue >= 0.0d && dDoubleValue < d;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean h() throws Exception {
        boolean z;
        ymb ymbVar;
        if (this.m) {
            if (this.k) {
                return true;
            }
            a aVar = this.b;
            if (this.l.a != null) {
                z = true;
            } else {
                z = false;
            }
            byte[] bArrE = aVar.e(z);
            this.j = bArrE != null ? Base64.getEncoder().encodeToString(bArrE) : null;
            this.k = true;
            return true;
        }
        File file = this.c;
        if (file.isFile()) {
            try {
                byte[] bArr = (byte[]) this.e.invoke(sz4.k(file));
                if (bArr == null) {
                    ymbVar = new ymb((ur6) null, 3);
                } else {
                    try {
                        ymbVar = (ymb) ym6.d.b(zob.i(bArr), ymb.Companion.serializer());
                    } catch (Exception unused) {
                        ymbVar = new ymb((ur6) null, 3);
                    }
                }
            } catch (Exception unused2) {
                ymbVar = null;
            }
        } else {
            ymbVar = new ymb((ur6) null, 3);
        }
        if (ymbVar != null) {
            this.l = ymbVar;
            this.m = true;
            if (this.k) {
                return true;
            }
            try {
                a aVar2 = this.b;
                if (this.l.a != null) {
                    z = true;
                } else {
                    z = false;
                }
                byte[] bArrE2 = aVar2.e(z);
                this.j = bArrE2 != null ? Base64.getEncoder().encodeToString(bArrE2) : null;
                this.k = true;
                return true;
            } catch (AppKeyVendorError e) {
                if (e instanceof AppKeyVendorError.Invalidated) {
                    d();
                }
            }
        }
        return false;
    }

    public final void i(c20 c20Var) {
        zh1 zh1Var = this.v;
        if (zh1Var != null) {
            String lowerCase = c20Var.a.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            zh1Var.i("app_key_enrollment_failed", jq7.g(new lr8("outcome", new r0c(lowerCase)), new lr8("cause", new r0c(c20Var.b))));
        }
    }

    public final void j(d20 d20Var, z20 z20Var, String str, String str2, boolean z) {
        zh1 zh1Var = this.v;
        if (zh1Var != null) {
            String lowerCase = d20Var.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            zh1Var.i("app_proof_guidance", jq7.g(new lr8("outcome", new r0c(lowerCase)), new lr8("surface", new r0c(z20Var.a)), new lr8("presentation", new r0c(str)), new lr8("dialog_result", new r0c(str2)), new lr8("recovered", new o0c(z))));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(kf3 kf3Var) {
        bw bwVar;
        if (kf3Var instanceof bw) {
            bwVar = (bw) kf3Var;
            int i = bwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwVar.c = i - Integer.MIN_VALUE;
            } else {
                bwVar = new bw(this, kf3Var);
            }
        } else {
            bwVar = new bw(this, kf3Var);
        }
        Object objG = bwVar.a;
        int i2 = bwVar.c;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                hj7 hj7Var = this.a;
                bwVar.c = 1;
                objG = hj7Var.g(bwVar);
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
            return ((y20) objG).a;
        } catch (LoginSessionRequestError e) {
            Integer num = e.b;
            if (num != null && num.intValue() == 404) {
                this.s = true;
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:68:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v8 */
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
    public final Object l(kf3 kf3Var) {
        dw dwVar;
        String str;
        String str2;
        byte[] bArrJ;
        String str3;
        String str4;
        String str5;
        fb6 fb6Var;
        String str6;
        fb6 fb6Var2;
        String str7;
        String str8;
        ur6 ur6VarC;
        long j;
        d20 d20Var = d20.e;
        if (kf3Var instanceof dw) {
            dwVar = (dw) kf3Var;
            int i = dwVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwVar.g = i - Integer.MIN_VALUE;
            } else {
                dwVar = new dw(this, kf3Var);
            }
        } else {
            dwVar = new dw(this, kf3Var);
        }
        dw dwVar2 = dwVar;
        Object objK = dwVar2.e;
        Object obj = zh3.a;
        String str9 = dwVar2.g;
        try {
            try {
                try {
                    try {
                        if (str9 == 0) {
                            mwc.g(objK);
                            if (!h()) {
                                return new c20(d20Var, "storage", 4);
                            }
                            String strEncodeToString = this.j;
                            if (strEncodeToString == null) {
                                try {
                                    Base64.Encoder encoder = Base64.getEncoder();
                                    a aVar = this.b;
                                    try {
                                        KeyPair keyPairC = a.c("pickle.app.key");
                                        aVar.d = keyPairC.getPrivate();
                                        byte[] encoded = keyPairC.getPublic().getEncoded();
                                        encoded.getClass();
                                        strEncodeToString = encoder.encodeToString(encoded);
                                        this.j = strEncodeToString;
                                    } catch (AppKeyVendorError e) {
                                        throw e;
                                    } catch (Exception e2) {
                                        throw new AppKeyVendorError.Failed(6, e2, null);
                                    }
                                } catch (AppKeyVendorError unused) {
                                    return new c20(d20Var, "app_key", 4);
                                }
                            }
                            String str10 = strEncodeToString;
                            dwVar2.a = str10;
                            dwVar2.g = 1;
                            objK = k(dwVar2);
                            str9 = str10;
                            if (objK != obj) {
                            }
                            return obj;
                        }
                        if (str9 == 1) {
                            String str11 = dwVar2.a;
                            mwc.g(objK);
                            str9 = str11;
                        } else {
                            if (str9 != 2) {
                                if (str9 != 3) {
                                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                fb6Var2 = dwVar2.d;
                                str6 = dwVar2.a;
                                try {
                                    mwc.g(objK);
                                    str8 = str6;
                                    try {
                                        f20 f20Var = (f20) objK;
                                        String str12 = f20Var.a;
                                        double dDoubleValue = ((Number) this.f.invoke()).doubleValue();
                                        int i2 = f20Var.b;
                                        str8.getClass();
                                        ur6VarC = c();
                                        if (ur6VarC != null) {
                                            j = ur6VarC.e;
                                        } else {
                                            j = 0;
                                        }
                                        return m(new ymb(new ur6(str12, dDoubleValue, i2, str8, j), 2)) ? new c20(d20.a, (String) null, 6) : new c20(d20Var, "storage", 4);
                                    } catch (LoginSessionRequestError e3) {
                                        e = e3;
                                        str6 = str8;
                                        eb6 eb6Var = rg6.d(e.X, "get_integrity") ? fb6Var2.b : null;
                                        str6.getClass();
                                        return n(e, str6, "enroll", eb6Var);
                                    }
                                } catch (LoginSessionRequestError e4) {
                                    e = e4;
                                    if (rg6.d(e.X, "get_integrity")) {
                                    }
                                    str6.getClass();
                                    return n(e, str6, "enroll", eb6Var);
                                }
                            }
                            String str13 = dwVar2.c;
                            str3 = dwVar2.b;
                            String str14 = dwVar2.a;
                            mwc.g(objK);
                            str5 = str13;
                            str4 = str14;
                            fb6Var = (fb6) objK;
                            try {
                                hj7 hj7Var = this.a;
                                str4.getClass();
                                str5.getClass();
                                String str15 = fb6Var.a;
                                dwVar2.a = str4;
                                dwVar2.b = null;
                                dwVar2.c = null;
                                dwVar2.d = fb6Var;
                                dwVar2.g = 3;
                                str7 = str4;
                                try {
                                    objK = hj7Var.a(str3, str7, str5, str15, dwVar2);
                                    if (objK != obj) {
                                        str8 = str7;
                                        fb6Var2 = fb6Var;
                                        f20 f20Var2 = (f20) objK;
                                        String str16 = f20Var2.a;
                                        double dDoubleValue2 = ((Number) this.f.invoke()).doubleValue();
                                        int i3 = f20Var2.b;
                                        str8.getClass();
                                        ur6VarC = c();
                                        if (ur6VarC != null) {
                                            j = ur6VarC.e;
                                        } else {
                                            j = 0;
                                        }
                                        if (m(new ymb(new ur6(str16, dDoubleValue2, i3, str8, j), 2))) {
                                        }
                                    }
                                    return obj;
                                } catch (LoginSessionRequestError e5) {
                                    e = e5;
                                    str6 = str7;
                                    fb6Var2 = fb6Var;
                                    if (rg6.d(e.X, "get_integrity")) {
                                    }
                                    str6.getClass();
                                    return n(e, str6, "enroll", eb6Var);
                                }
                            } catch (LoginSessionRequestError e6) {
                                e = e6;
                                str6 = str4;
                            }
                        }
                        String strEncodeToString2 = Base64.getEncoder().encodeToString(this.b.h(bArrJ));
                        a aVar2 = this.b;
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrJ);
                        bArrDigest.getClass();
                        String strC = x40.C(bArrDigest, "", new y5(5), 30);
                        dwVar2.a = str;
                        dwVar2.b = str2;
                        dwVar2.c = strEncodeToString2;
                        dwVar2.g = 2;
                        Object objD = aVar2.d(strC, dwVar2);
                        if (objD != obj) {
                            str3 = str2;
                            objK = objD;
                            str4 = str;
                            str5 = strEncodeToString2;
                            fb6Var = (fb6) objK;
                            hj7 hj7Var2 = this.a;
                            str4.getClass();
                            str5.getClass();
                            String str17 = fb6Var.a;
                            dwVar2.a = str4;
                            dwVar2.b = null;
                            dwVar2.c = null;
                            dwVar2.d = fb6Var;
                            dwVar2.g = 3;
                            str7 = str4;
                            objK = hj7Var2.a(str3, str7, str5, str17, dwVar2);
                            if (objK != obj) {
                                str8 = str7;
                                fb6Var2 = fb6Var;
                                f20 f20Var3 = (f20) objK;
                                String str18 = f20Var3.a;
                                double dDoubleValue3 = ((Number) this.f.invoke()).doubleValue();
                                int i4 = f20Var3.b;
                                str8.getClass();
                                ur6VarC = c();
                                if (ur6VarC != null) {
                                    j = ur6VarC.e;
                                } else {
                                    j = 0;
                                }
                                if (m(new ymb(new ur6(str18, dDoubleValue3, i4, str8, j), 2))) {
                                }
                            }
                        }
                        return obj;
                    } catch (AppKeyVendorError e7) {
                        if (e7 instanceof AppKeyVendorError.Invalidated) {
                            d();
                        }
                        return new c20(d20Var, "app_key", 4);
                    }
                    str2 = (String) objK;
                    str.getClass();
                    str2.getClass();
                    bArrJ = zob.j("pickle-app-key-v1\n" + str2 + "\n" + str);
                } catch (LoginSessionRequestError e8) {
                    e = e8;
                    str9 = str;
                    str9.getClass();
                    return n(e, str9, "challenge", null);
                }
                str = str9;
            } catch (LoginSessionRequestError e9) {
                e = e9;
            }
        } catch (AppKeyVendorError e10) {
            boolean z = e10 instanceof AppKeyVendorError.Unsupported;
            String strI = (z && e10.a.length() == 0) ? "vendor_unsupported" : ch0.i("vendor:", e10.a);
            if (z) {
                d20Var = d20.b;
            } else if (e10 instanceof AppKeyVendorError.ActionRequired) {
                d20Var = d20.c;
            }
            return new c20(d20Var, strI, e10.b);
        }
    }

    public final boolean m(ymb ymbVar) {
        boolean zRenameTo;
        File file = this.c;
        File file2 = new File(file.getParentFile(), ksb.p(file.getName(), ".tmp"));
        try {
            byte[] bArr = (byte[]) this.d.invoke(zob.j(ym6.d.d(ymb.Companion.serializer(), ymbVar)));
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                zRenameTo = file2.renameTo(file);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fcf.e(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            zRenameTo = false;
        }
        if (zRenameTo) {
            this.l = ymbVar;
            return true;
        }
        file2.delete();
        return false;
    }

    public final c20 n(LoginSessionRequestError loginSessionRequestError, String str, String str2, eb6 eb6Var) {
        d20 d20Var;
        Integer num = loginSessionRequestError.b;
        String str3 = loginSessionRequestError.a;
        d20 d20Var2 = d20.d;
        if (num != null && num.intValue() == 404) {
            d20Var = d20.b;
        } else {
            d20Var = y.contains(str3) ? d20Var2 : d20.e;
        }
        if (d20Var == d20Var2) {
            m(ymb.a(this.l, null, new wp4(((Number) this.f.invoke()).doubleValue(), str), 1));
        }
        String strM = oe9.m(str2, ":", str3);
        if (eb6Var == null || d20Var != d20Var2) {
            eb6Var = null;
        }
        return new c20(d20Var, strM, eb6Var);
    }

    public final String o(byte[] bArr) {
        try {
            return Base64.getEncoder().encodeToString(this.b.h(bArr));
        } catch (AppKeyVendorError e) {
            if (!(e instanceof AppKeyVendorError.Invalidated)) {
                return null;
            }
            d();
            return null;
        }
    }

    public final void p() {
        if (this.n != null) {
            return;
        }
        this.n = wye.a(this.i, null, null, new wv(this, null, 2), 3);
    }
}
