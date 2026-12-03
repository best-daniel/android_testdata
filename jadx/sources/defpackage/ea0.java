package defpackage;

import com.pickle.client.protocol.account.AttachmentHttpClient$ClientError;
import java.io.File;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea0 {
    public final o26 a;
    public final File b;
    public final xh3 c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public int g;
    public final HashSet h;
    public final clb i;
    public final am9 j;
    public wz k;
    public wz l;
    public xz m;
    public wz n;
    public cz o;

    public ea0(o26 o26Var, File file, cf3 cf3Var) {
        cf3Var.getClass();
        this.a = o26Var;
        this.b = file;
        this.c = cf3Var;
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        clb clbVarA = anf.a(0L);
        this.i = clbVarA;
        this.j = qj1.c(clbVarA);
    }

    public final void a() {
        clb clbVar;
        Object value;
        do {
            clbVar = this.i;
            value = clbVar.getValue();
        } while (!clbVar.a(value, Long.valueOf(((Number) value).longValue() + 1)));
    }

    public final s90 b(uc2 uc2Var) {
        uc2Var.getClass();
        return (s90) this.e.get(uc2Var.a);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object c(String str, long j, kf3 kf3Var) {
        v90 v90Var;
        long j2;
        jf3 jf3Var;
        Object objG;
        String str2;
        File file;
        jf3 jf3Var2;
        Object objInvoke;
        long j3;
        String str3;
        ut3 ut3Var;
        s8 s8Var;
        Object objG2;
        if (kf3Var instanceof v90) {
            v90Var = (v90) kf3Var;
            int i = v90Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                v90Var.e = i - Integer.MIN_VALUE;
            } else {
                v90Var = new v90(this, kf3Var);
            }
        } else {
            v90Var = new v90(this, kf3Var);
        }
        v90 v90Var2 = v90Var;
        Object obj = v90Var2.c;
        int i2 = v90Var2.e;
        String str4 = 0;
        boolean z = false;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            Long l = (Long) this.d.get(str);
            if ((l != null ? l.longValue() : 0L) > j) {
                return null;
            }
            int i3 = 0;
            if (zob.t(str, "outbox:", false)) {
                cz czVar = this.o;
                if (czVar == null || (file = (File) czVar.invoke(str)) == null) {
                    throw AttachmentHttpClient$ClientError.Transport.a;
                }
                fv3 fv3Var = q84.a;
                ut3 ut3Var2 = ut3.c;
                w90 w90Var = new w90(file, j, z ? 1 : 0, 0);
                v90Var2.a = null;
                v90Var2.b = j;
                v90Var2.e = 1;
                Object objG3 = wye.g(ut3Var2, w90Var, v90Var2);
                if (objG3 != zh3Var) {
                    return objG3;
                }
            } else {
                j2 = j;
                jf3Var = null;
                v90Var2.a = str;
                v90Var2.b = j2;
                v90Var2.e = 2;
                fv3 fv3Var2 = q84.a;
                objG = wye.g(ut3.c, new p36(this.a, str, jf3Var, i3), v90Var2);
                if (objG != zh3Var) {
                    str2 = str;
                }
            }
            return zh3Var;
        }
        if (i2 == 1) {
            mwc.g(obj);
            return obj;
        }
        if (i2 == 2) {
            j2 = v90Var2.b;
            str2 = v90Var2.a;
            mwc.g(obj);
            objG = obj;
            jf3Var = null;
        } else {
            if (i2 == 3) {
                long j4 = v90Var2.b;
                str2 = v90Var2.a;
                mwc.g(obj);
                j2 = j4;
                objInvoke = obj;
                jf3Var = null;
                str3 = str2;
                fv3 fv3Var3 = q84.a;
                ut3Var = ut3.c;
                s8Var = new s8(4, jf3Var, this, (File) objInvoke, str3);
                jf3Var2 = jf3Var;
                v90Var2.a = str3;
                v90Var2.b = j2;
                v90Var2.e = 4;
                if (wye.g(ut3Var, s8Var, v90Var2) != zh3Var) {
                    str2 = str3;
                    j3 = j2;
                    str4 = jf3Var2;
                }
                return zh3Var;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = v90Var2.b;
            str2 = v90Var2.a;
            mwc.g(obj);
        }
        String str5 = str2;
        fv3 fv3Var4 = q84.a;
        ut3 ut3Var3 = ut3.c;
        x90 x90Var = new x90(this, str5, j3, null, 0);
        v90Var2.a = str4;
        v90Var2.b = j3;
        v90Var2.e = 5;
        objG2 = wye.g(ut3Var3, x90Var, v90Var2);
        if (objG2 == zh3Var) {
            return zh3Var;
        }
        return objG2;
        if (((Boolean) objG).booleanValue()) {
            jf3Var2 = jf3Var;
            j3 = j2;
            str4 = jf3Var2;
            String str6 = str2;
            fv3 fv3Var5 = q84.a;
            ut3 ut3Var4 = ut3.c;
            x90 x90Var2 = new x90(this, str6, j3, null, 0);
            v90Var2.a = str4;
            v90Var2.b = j3;
            v90Var2.e = 5;
            objG2 = wye.g(ut3Var4, x90Var2, v90Var2);
            if (objG2 == zh3Var) {
                return objG2;
            }
        } else {
            wz wzVar = this.n;
            if (wzVar == null) {
                throw AttachmentHttpClient$ClientError.Transport.a;
            }
            v90Var2.a = str2;
            v90Var2.b = j2;
            v90Var2.e = 3;
            objInvoke = wzVar.invoke(str2, v90Var2);
            if (objInvoke != zh3Var) {
                str3 = str2;
                fv3 fv3Var6 = q84.a;
                ut3Var = ut3.c;
                s8Var = new s8(4, jf3Var, this, (File) objInvoke, str3);
                jf3Var2 = jf3Var;
                v90Var2.a = str3;
                v90Var2.b = j2;
                v90Var2.e = 4;
                if (wye.g(ut3Var, s8Var, v90Var2) != zh3Var) {
                    str2 = str3;
                    j3 = j2;
                    str4 = jf3Var2;
                    String str7 = str2;
                    fv3 fv3Var7 = q84.a;
                    ut3 ut3Var5 = ut3.c;
                    x90 x90Var3 = new x90(this, str7, j3, null, 0);
                    v90Var2.a = str4;
                    v90Var2.b = j3;
                    v90Var2.e = 5;
                    objG2 = wye.g(ut3Var5, x90Var3, v90Var2);
                    if (objG2 == zh3Var) {
                        return objG2;
                    }
                }
            }
        }
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, kf3 kf3Var) throws AttachmentHttpClient$ClientError.Transport {
        t90 t90Var;
        File file;
        String str2;
        byte[] bArr;
        if (kf3Var instanceof t90) {
            t90Var = (t90) kf3Var;
            int i = t90Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                t90Var.e = i - Integer.MIN_VALUE;
            } else {
                t90Var = new t90(this, kf3Var);
            }
        } else {
            t90Var = new t90(this, kf3Var);
        }
        Object objG = t90Var.c;
        int i2 = t90Var.e;
        o26 o26Var = this.a;
        int i3 = 1;
        jf3 jf3Var = null;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(objG);
            int i4 = 0;
            if (zob.t(str, "outbox:", false)) {
                cz czVar = this.o;
                if (czVar == null || (file = (File) czVar.invoke(str)) == null) {
                    throw AttachmentHttpClient$ClientError.Transport.a;
                }
                fv3 fv3Var = q84.a;
                ut3 ut3Var = ut3.c;
                u90 u90Var = new u90(file, jf3Var, i4);
                t90Var.a = null;
                t90Var.e = 1;
                Object objG2 = wye.g(ut3Var, u90Var, t90Var);
                if (objG2 != zh3Var) {
                    return objG2;
                }
            } else {
                t90Var.a = str;
                t90Var.e = 2;
                fv3 fv3Var2 = q84.a;
                objG = wye.g(ut3.c, new p36(o26Var, str, jf3Var, i3), t90Var);
                if (objG != zh3Var) {
                }
            }
            return zh3Var;
        }
        if (i2 == 1) {
            mwc.g(objG);
            return objG;
        }
        if (i2 == 2) {
            str = t90Var.a;
            mwc.g(objG);
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte[] bArr2 = t90Var.b;
                mwc.g(objG);
                return bArr2;
            }
            str2 = t90Var.a;
            mwc.g(objG);
        }
        bArr = (byte[]) objG;
        t90Var.a = null;
        t90Var.b = bArr;
        t90Var.e = 4;
        if (o26Var.R(t90Var, str2, bArr) != zh3Var) {
            return zh3Var;
        }
        return bArr;
        byte[] bArr3 = (byte[]) objG;
        if (bArr3 != null) {
            return bArr3;
        }
        wz wzVar = this.l;
        if (wzVar == null) {
            throw AttachmentHttpClient$ClientError.Transport.a;
        }
        t90Var.a = str;
        t90Var.e = 3;
        objG = wzVar.invoke(str, t90Var);
        if (objG != zh3Var) {
            str2 = str;
            bArr = (byte[]) objG;
            t90Var.a = null;
            t90Var.b = bArr;
            t90Var.e = 4;
            if (o26Var.R(t90Var, str2, bArr) != zh3Var) {
                return bArr;
            }
        }
        return zh3Var;
    }

    public final wx3 e(uc2 uc2Var) throws Throwable {
        String str = uc2Var.a;
        HashMap map = this.f;
        wx3 wx3Var = (wx3) map.get(str);
        if (wx3Var != null) {
            return wx3Var;
        }
        HashMap map2 = this.e;
        Object obj = map2.get(str);
        jf3 jf3Var = null;
        r90 r90Var = obj instanceof r90 ? (r90) obj : null;
        xh3 xh3Var = this.c;
        if (r90Var != null) {
            return wye.a(xh3Var, null, null, new g6(r90Var, jf3Var, 3), 3);
        }
        map2.put(str, q90.a);
        a();
        int i = this.g;
        fv3 fv3Var = q84.a;
        xx3 xx3VarA = wye.a(xh3Var, in7.a, null, new y90(this, uc2Var, i, str, (jf3) null, 0), 2);
        map.put(str, xx3VarA);
        return xx3VarA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(uc2 uc2Var, kf3 kf3Var) {
        z90 z90Var;
        if (kf3Var instanceof z90) {
            z90Var = (z90) kf3Var;
            int i = z90Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                z90Var.c = i - Integer.MIN_VALUE;
            } else {
                z90Var = new z90(this, kf3Var);
            }
        } else {
            z90Var = new z90(this, kf3Var);
        }
        Object objAwait = z90Var.a;
        int i2 = z90Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objAwait);
                wx3 wx3VarE = e(uc2Var);
                z90Var.c = 1;
                objAwait = wx3VarE.await(z90Var);
                zh3 zh3Var = zh3.a;
                if (objAwait == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objAwait);
            }
            return (File) objAwait;
        } catch (CancellationException unused) {
            xze.o(z90Var.getContext());
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(uc2 uc2Var, kf3 kf3Var) throws AttachmentHttpClient$ClientError.Transport {
        aa0 aa0Var;
        String str;
        String strC;
        ea0 ea0Var;
        File file;
        String str2;
        long length;
        byte[] bArr;
        byte[] bArr2;
        String str3;
        if (kf3Var instanceof aa0) {
            aa0Var = (aa0) kf3Var;
            int i = aa0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aa0Var.f = i - Integer.MIN_VALUE;
            } else {
                aa0Var = new aa0(this, kf3Var);
            }
        } else {
            aa0Var = new aa0(this, kf3Var);
        }
        Object objD = aa0Var.d;
        int i2 = aa0Var.f;
        HashMap map = this.d;
        zh3 zh3Var = zh3.a;
        switch (i2) {
            case 0:
                mwc.g(objD);
                str = uc2Var.a;
                strC = uc2Var.c();
                if (zob.t(uc2Var.a, "outbox:", false)) {
                    cz czVar = this.o;
                    if (czVar == null || (file = (File) czVar.invoke(str)) == null) {
                        throw AttachmentHttpClient$ClientError.Transport.a;
                    }
                    fv3 fv3Var = q84.a;
                    ut3 ut3Var = ut3.c;
                    ba0 ba0Var = new ba0(this, file, str, strC, null, 0);
                    aa0Var.a = null;
                    aa0Var.b = null;
                    aa0Var.f = 1;
                    Object objG = wye.g(ut3Var, ba0Var, aa0Var);
                    if (objG != zh3Var) {
                        return objG;
                    }
                } else {
                    ea0Var = this;
                    str.getClass();
                    o26 o26Var = ea0Var.a;
                    File fileL = o26Var.l(str).isFile() ? o26Var.l(str) : null;
                    if (fileL != null) {
                        fv3 fv3Var2 = q84.a;
                        ut3 ut3Var2 = ut3.c;
                        ba0 ba0Var2 = new ba0(ea0Var, fileL, str, strC, null, 1);
                        aa0Var.a = null;
                        aa0Var.b = null;
                        aa0Var.f = 2;
                        Object objG2 = wye.g(ut3Var2, ba0Var2, aa0Var);
                        if (objG2 != zh3Var) {
                            return objG2;
                        }
                    } else {
                        wz wzVar = ea0Var.n;
                        if (uc2Var.i == null || wzVar == null) {
                            aa0Var.a = str;
                            aa0Var.b = strC;
                            aa0Var.f = 5;
                            objD = ea0Var.d(str, aa0Var);
                            if (objD != zh3Var) {
                                bArr = (byte[]) objD;
                                fv3 fv3Var3 = q84.a;
                                ut3 ut3Var3 = ut3.c;
                                ca0 ca0Var = new ca0(ea0Var, bArr, str, strC, (jf3) null, 0);
                                aa0Var.a = str;
                                aa0Var.b = null;
                                aa0Var.c = bArr;
                                aa0Var.f = 6;
                                objD = wye.g(ut3Var3, ca0Var, aa0Var);
                                if (objD != zh3Var) {
                                    bArr2 = bArr;
                                    str3 = str;
                                    File file2 = (File) objD;
                                    map.put(str3, new Long(bArr2.length));
                                    return file2;
                                }
                            }
                        } else {
                            aa0Var.a = str;
                            aa0Var.b = strC;
                            aa0Var.f = 3;
                            objD = wzVar.invoke(str, aa0Var);
                            if (objD != zh3Var) {
                                fv3 fv3Var4 = q84.a;
                                ut3 ut3Var4 = ut3.c;
                                ba0 ba0Var3 = new ba0(ea0Var, (File) objD, str, strC, null, 2);
                                aa0Var.a = str;
                                aa0Var.b = null;
                                aa0Var.c = null;
                                aa0Var.f = 4;
                                objD = wye.g(ut3Var4, ba0Var3, aa0Var);
                                if (objD != zh3Var) {
                                    str2 = str;
                                    File file3 = (File) objD;
                                    length = file3.length();
                                    if (length > 0) {
                                        map.put(str2, new Long(length));
                                    }
                                    return file3;
                                }
                            }
                        }
                    }
                }
                return zh3Var;
            case 1:
                mwc.g(objD);
                return objD;
            case 2:
                mwc.g(objD);
                return objD;
            case 3:
                String str4 = aa0Var.b;
                String str5 = aa0Var.a;
                mwc.g(objD);
                ea0Var = this;
                strC = str4;
                str = str5;
                fv3 fv3Var5 = q84.a;
                ut3 ut3Var5 = ut3.c;
                ba0 ba0Var4 = new ba0(ea0Var, (File) objD, str, strC, null, 2);
                aa0Var.a = str;
                aa0Var.b = null;
                aa0Var.c = null;
                aa0Var.f = 4;
                objD = wye.g(ut3Var5, ba0Var4, aa0Var);
                if (objD != zh3Var) {
                    str2 = str;
                    File file4 = (File) objD;
                    length = file4.length();
                    if (length > 0) {
                        map.put(str2, new Long(length));
                    }
                    return file4;
                }
                return zh3Var;
            case 4:
                str2 = aa0Var.a;
                mwc.g(objD);
                File file5 = (File) objD;
                length = file5.length();
                if (length > 0) {
                    map.put(str2, new Long(length));
                }
                return file5;
            case 5:
                String str6 = aa0Var.b;
                String str7 = aa0Var.a;
                mwc.g(objD);
                ea0Var = this;
                strC = str6;
                str = str7;
                bArr = (byte[]) objD;
                fv3 fv3Var6 = q84.a;
                ut3 ut3Var6 = ut3.c;
                ca0 ca0Var2 = new ca0(ea0Var, bArr, str, strC, (jf3) null, 0);
                aa0Var.a = str;
                aa0Var.b = null;
                aa0Var.c = bArr;
                aa0Var.f = 6;
                objD = wye.g(ut3Var6, ca0Var2, aa0Var);
                if (objD != zh3Var) {
                    bArr2 = bArr;
                    str3 = str;
                    File file6 = (File) objD;
                    map.put(str3, new Long(bArr2.length));
                    return file6;
                }
                return zh3Var;
            case 6:
                bArr2 = aa0Var.c;
                str3 = aa0Var.a;
                mwc.g(objD);
                File file7 = (File) objD;
                map.put(str3, new Long(bArr2.length));
                return file7;
            default:
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final File h(String str, String str2) {
        Set set = uc2.o;
        String strB = t8f.b(str2);
        if (strB == null) {
            ms4.o("attachment display name is not a file name");
            return null;
        }
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(zq1.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        File file = new File(this.b, x40.C(bArrDigest, "", new gh5(15), 30));
        file.mkdirs();
        return new File(file, strB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (defpackage.wye.g(r7, r1, r0) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.kf3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.da0
            if (r0 == 0) goto L13
            r0 = r7
            da0 r0 = (defpackage.da0) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            da0 r0 = new da0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.a
            int r1 = r0.c
            r2 = 0
            r3 = 2
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.mwc.g(r7)
            goto L6d
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r2
        L31:
            defpackage.mwc.g(r7)
            goto L5a
        L35:
            defpackage.mwc.g(r7)
            java.util.HashMap r7 = r6.d
            r7.clear()
            java.util.HashMap r7 = r6.e
            r7.clear()
            java.util.HashMap r7 = r6.f
            r7.clear()
            int r7 = r6.g
            int r7 = r7 + r4
            r6.g = r7
            r6.a()
            r0.c = r4
            o26 r7 = r6.a
            java.lang.Object r7 = r7.Q(r0)
            if (r7 != r5) goto L5a
            goto L6c
        L5a:
            fv3 r7 = defpackage.q84.a
            ut3 r7 = defpackage.ut3.c
            g6 r1 = new g6
            r4 = 4
            r1.<init>(r6, r2, r4)
            r0.c = r3
            java.lang.Object r6 = defpackage.wye.g(r7, r1, r0)
            if (r6 != r5) goto L6d
        L6c:
            return r5
        L6d:
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea0.i(kf3):java.lang.Object");
    }
}
