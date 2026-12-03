package defpackage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gz4 implements qt2 {
    public final File a;
    public final k7b b;
    public final cz4 c;
    public final AtomicBoolean d;
    public final n78 e;

    public gz4(File file, k7b k7bVar, cz4 cz4Var) {
        k7bVar.getClass();
        this.a = file;
        this.b = k7bVar;
        this.c = cz4Var;
        this.d = new AtomicBoolean(false);
        this.e = new n78();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:34:0x006f, B:43:0x0080, B:42:0x007d, B:39:0x0078), top: B:50:0x0020, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [gz4] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [wp3] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    public final Object a(wp3 wp3Var, kf3 kf3Var) {
        ez4 ez4Var;
        ?? G;
        Throwable th;
        bz4 bz4Var;
        ?? r5;
        if (kf3Var instanceof ez4) {
            ez4Var = (ez4) kf3Var;
            int i = ez4Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ez4Var.e = i - Integer.MIN_VALUE;
            } else {
                ez4Var = new ez4(this, kf3Var);
            }
        } else {
            ez4Var = new ez4(this, kf3Var);
        }
        Object obj = ez4Var.c;
        int i2 = ez4Var.e;
        n78 n78Var = this.e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = ez4Var.a;
                bz4Var = ez4Var.b;
                try {
                    mwc.g(obj);
                    r5 = this;
                    try {
                        bz4Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        n78Var.h(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        bz4Var.close();
                    } catch (Throwable th4) {
                        yqf.a(th, th4);
                    }
                    throw th;
                }
            }
            mwc.g(obj);
            if (this.d.get()) {
                oq3.j("StorageConnection has already been disposed.");
                return null;
            }
            G = n78Var.g();
            try {
                bz4 bz4Var2 = new bz4(this.a);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) G);
                    ez4Var.b = bz4Var2;
                    ez4Var.a = G;
                    ez4Var.e = 1;
                    Object objInvoke = wp3Var.invoke(bz4Var2, boolValueOf, ez4Var);
                    zh3 zh3Var = zh3.a;
                    if (objInvoke == zh3Var) {
                        return zh3Var;
                    }
                    obj = objInvoke;
                    r5 = G == true ? 1 : 0;
                    bz4Var = bz4Var2;
                    bz4Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        n78Var.h(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = G == true ? 1 : 0;
                    bz4Var = bz4Var2;
                    bz4Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (G != 0) {
                    n78Var.h(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            G = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bc A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x0101, B:66:0x0118, B:68:0x011e, B:69:0x0121, B:61:0x0110, B:60:0x010d), top: B:81:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0101 A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x0101, B:66:0x0118, B:68:0x011e, B:69:0x0121, B:61:0x0110, B:60:0x010d), top: B:81:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2, types: [bb5] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [fz4, java.lang.Object, jf3] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, n78] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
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
    public final Object b(ut1 ut1Var, kf3 kf3Var) throws Throwable {
        ?? fz4Var;
        ?? r11;
        ?? r10;
        ?? r9;
        File file;
        rz4 rz4Var;
        Throwable th;
        rz4 rz4Var2;
        ?? r1;
        File file2;
        if (kf3Var instanceof fz4) {
            fz4 fz4Var2 = (fz4) kf3Var;
            int i = fz4Var2.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                fz4Var2.f = i - Integer.MIN_VALUE;
                fz4Var = fz4Var2;
            } else {
                fz4Var = new fz4(this, kf3Var);
            }
        } else {
            fz4Var = new fz4(this, kf3Var);
        }
        Object obj = fz4Var.d;
        int i2 = fz4Var.f;
        File file3 = this.a;
        zh3 zh3Var = zh3.a;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                mwc.g(obj);
                                if (this.d.get()) {
                                    oq3.j("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        omc.h(file3, "Unable to create parent directories of ");
                                        return null;
                                    }
                                }
                                fz4Var.a = ut1Var;
                                ?? r12 = this.e;
                                fz4Var.b = r12;
                                fz4Var.f = 1;
                                Object objF = r12.f(fz4Var);
                                r9 = r12;
                                r10 = ut1Var;
                                if (objF != zh3Var) {
                                }
                                return zh3Var;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                rz4Var2 = fz4Var.c;
                                File file4 = (File) fz4Var.b;
                                l78 l78Var = (l78) fz4Var.a;
                                try {
                                    mwc.g(obj);
                                    r1 = l78Var;
                                    file2 = file4;
                                    try {
                                        rz4Var2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        try {
                                            Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    ((n78) r1).h(null);
                                    return iic.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        rz4Var2.close();
                                    } catch (Throwable th4) {
                                        yqf.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            l78 l78Var2 = (l78) fz4Var.b;
                            bb5 bb5Var = (bb5) fz4Var.a;
                            mwc.g(obj);
                            r9 = l78Var2;
                            r10 = bb5Var;
                            fz4Var.a = r9;
                            fz4Var.b = file;
                            fz4Var.c = rz4Var;
                            fz4Var.f = 2;
                            if (r10.invoke(rz4Var, fz4Var) != zh3Var) {
                                r1 = r9;
                                file2 = file;
                                rz4Var2 = rz4Var;
                                rz4Var2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                }
                                ((n78) r1).h(null);
                                return iic.a;
                            }
                            return zh3Var;
                        } catch (Throwable th5) {
                            th = th5;
                            rz4Var2 = rz4Var;
                            rz4Var2.close();
                            throw th;
                        }
                        rz4Var = new rz4(file);
                    } catch (IOException e) {
                        e = e;
                        r11 = file;
                        if (!r11.exists()) {
                            throw e;
                        }
                        r11.delete();
                        throw e;
                    }
                    file = new File(file3.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    fz4Var = r9;
                    th = th6;
                    ((n78) fz4Var).h(null);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e2) {
            e = e2;
            r11 = ut1Var;
        }
    }

    @Override // defpackage.qt2
    public final void close() {
        this.d.set(true);
        this.c.invoke();
    }
}
