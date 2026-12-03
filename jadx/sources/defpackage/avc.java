package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class avc implements srb {
    public static final zk3 e;
    public final os8 a = new os8();
    public final os8 b = new os8();
    public final zuc c;
    public Inflater d;

    static {
        f45 f45Var = b66.b;
        e = new zk3(-9223372036854775807L, -9223372036854775807L, up9.e);
    }

    public avc(List list) {
        int i;
        zuc zucVar = new zuc();
        this.c = zucVar;
        String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = mmc.a;
        for (String str2 : strTrim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] strArrSplit = str2.substring(9).split(",", -1);
                zucVar.f = new int[strArrSplit.length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    int[] iArr = zucVar.f;
                    try {
                        i = Integer.parseInt(strArrSplit[i2].trim(), 16);
                    } catch (RuntimeException e2) {
                        q8f.C("VobsubParser", "Parsing color failed", e2);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    q8f.B("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        zucVar.g = Integer.parseInt(strArrSplit2[0]);
                        zucVar.h = Integer.parseInt(strArrSplit2[1]);
                        zucVar.d = true;
                    } catch (RuntimeException e3) {
                        q8f.C("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x028c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0292  */
    /* JADX WARN: Code duplicated, block: B:106:0x0298  */
    /* JADX WARN: Code duplicated, block: B:92:0x0278  */
    /* JADX WARN: Code duplicated, block: B:95:0x027f  */
    /* JADX WARN: Failed to find 'out' block for switch in B:44:0x00c9. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.srb
    public final void l(byte[] bArr, int i, int i2, rrb rrbVar, md3 md3Var) {
        zk3 zk3Var;
        char c;
        long j;
        char c2;
        wk3 wk3Var;
        long j2;
        long j3;
        up9 up9VarU;
        long j4;
        Rect rect;
        os8 os8Var = this.a;
        os8Var.K(bArr, i + i2);
        os8Var.M(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        String str = mmc.a;
        if (os8Var.a() > 0 && os8Var.j() == 120) {
            os8 os8Var2 = this.b;
            if (mmc.B(os8Var, os8Var2, inflater)) {
                os8Var.K(os8Var2.a, os8Var2.c);
            }
        }
        zuc zucVar = this.c;
        long j5 = -9223372036854775807L;
        zucVar.b = -9223372036854775807L;
        zucVar.c = -9223372036854775807L;
        char c3 = 0;
        zucVar.e = false;
        zucVar.i = null;
        zucVar.j = -1;
        zucVar.k = -1;
        int iA = os8Var.a();
        if (iA < 2 || os8Var.G() != iA) {
            zk3Var = e;
        } else {
            if (zucVar.f == null) {
                q8f.B("VobsubParser", "Skipping SPU (no palette)");
            } else {
                if (zucVar.d) {
                    int i3 = os8Var.b - 2;
                    os8Var.M(os8Var.G() + i3);
                    while (true) {
                        if (os8Var.a() < 4) {
                            j = j5;
                            c2 = c3;
                            c = c2;
                        } else {
                            int i4 = os8Var.b;
                            int iG = os8Var.G() * ModuleDescriptor.MODULE_VERSION;
                            int iG2 = os8Var.G() + i3;
                            c = (iG2 == i4 || iG2 >= os8Var.c) ? c3 : (char) 1;
                            int i5 = c != 0 ? iG2 : os8Var.c;
                            j = j5;
                            char c4 = 1;
                            while (os8Var.b < i5 && c4 != 0) {
                                long j6 = iG;
                                int[] iArr = zucVar.a;
                                char c5 = c3;
                                int iZ = os8Var.z();
                                if (iZ != 255) {
                                    switch (iZ) {
                                        case 0:
                                            c4 = 1;
                                            break;
                                        case 1:
                                            zucVar.b = j6;
                                            c4 = 1;
                                            break;
                                        case 2:
                                            zucVar.c = j6;
                                            c4 = 1;
                                            break;
                                        case 3:
                                            if (os8Var.a() >= 2) {
                                                int iZ2 = os8Var.z();
                                                int iZ3 = os8Var.z();
                                                iArr[3] = zuc.a(zucVar.f, iZ2 >> 4);
                                                iArr[2] = zuc.a(zucVar.f, iZ2 & 15);
                                                iArr[1] = zuc.a(zucVar.f, iZ3 >> 4);
                                                iArr[c5] = zuc.a(zucVar.f, iZ3 & 15);
                                                zucVar.e = true;
                                                c4 = 1;
                                            } else {
                                                q8f.B("VobsubParser", "Incomplete color command");
                                                c4 = c5;
                                            }
                                            break;
                                        case 4:
                                            if (os8Var.a() < 2) {
                                                q8f.B("VobsubParser", "Incomplete alpha command");
                                            } else if (zucVar.e) {
                                                int iZ4 = os8Var.z();
                                                int iZ5 = os8Var.z();
                                                iArr[3] = zuc.c(iArr[3], iZ4 >> 4);
                                                iArr[2] = zuc.c(iArr[2], iZ4 & 15);
                                                iArr[1] = zuc.c(iArr[1], iZ5 >> 4);
                                                iArr[c5] = zuc.c(iArr[c5], iZ5 & 15);
                                                c4 = 1;
                                            } else {
                                                q8f.B("VobsubParser", "Ignoring alpha command before color command");
                                            }
                                            c4 = c5;
                                            break;
                                        case 5:
                                            if (os8Var.a() >= 6) {
                                                int iZ6 = os8Var.z();
                                                int iZ7 = os8Var.z();
                                                int i6 = (iZ6 << 4) | (iZ7 >> 4);
                                                int iZ8 = ((iZ7 & 15) << 8) | os8Var.z();
                                                int iZ9 = os8Var.z();
                                                int iZ10 = os8Var.z();
                                                zucVar.i = new Rect(i6, (iZ9 << 4) | (iZ10 >> 4), iZ8 + 1, (((iZ10 & 15) << 8) | os8Var.z()) + 1);
                                                c4 = 1;
                                            } else {
                                                q8f.B("VobsubParser", "Incomplete area command");
                                                c4 = c5;
                                            }
                                            break;
                                        case 6:
                                            if (os8Var.a() >= 4) {
                                                zucVar.j = os8Var.G();
                                                zucVar.k = os8Var.G();
                                                c4 = 1;
                                            } else {
                                                q8f.B("VobsubParser", "Incomplete offsets command");
                                                c4 = c5;
                                            }
                                            break;
                                        default:
                                            hh3.w(iZ, "Unrecognized command: ", "VobsubParser");
                                            c4 = c5;
                                            break;
                                    }
                                } else {
                                    c4 = c5;
                                }
                                c3 = c5;
                            }
                            c2 = c3;
                            if (c != 0) {
                                os8Var.M(iG2);
                            }
                        }
                        if (c != 0) {
                            j5 = j;
                            c3 = c2;
                        }
                    }
                } else {
                    q8f.B("VobsubParser", "Skipping SPU (no plane)");
                }
                if (zucVar.f != null || !zucVar.d || !zucVar.e || (rect = zucVar.i) == null || zucVar.j == -1 || zucVar.k == -1 || rect.width() < 2 || zucVar.i.height() < 2) {
                    wk3Var = null;
                } else {
                    Rect rect2 = zucVar.i;
                    int[] iArr2 = new int[rect2.height() * rect2.width()];
                    rn1 rn1Var = new rn1();
                    os8Var.M(zucVar.j);
                    rn1Var.k(os8Var);
                    zucVar.b(rn1Var, true, rect2, iArr2);
                    os8Var.M(zucVar.k);
                    rn1Var.k(os8Var);
                    zucVar.b(rn1Var, c2, rect2, iArr2);
                    wk3Var = new wk3(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / zucVar.h, 0, 0, rect2.left / zucVar.g, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / zucVar.g, rect2.height() / zucVar.h, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                }
                j2 = zucVar.c;
                if (j2 != j) {
                    j4 = zucVar.b;
                    if (j4 != j && j2 > j4) {
                        j2 -= j4;
                    }
                    j3 = j2;
                } else {
                    j3 = j;
                }
                if (wk3Var != null) {
                    up9VarU = b66.u(wk3Var);
                } else {
                    f45 f45Var = b66.b;
                    up9VarU = up9.e;
                }
                zk3Var = new zk3(zucVar.b, j3, up9VarU);
            }
            j = -9223372036854775807L;
            c2 = 0;
            if (zucVar.f != null) {
                wk3Var = null;
            } else {
                wk3Var = null;
            }
            j2 = zucVar.c;
            if (j2 != j) {
                j4 = zucVar.b;
                if (j4 != j) {
                    j2 -= j4;
                }
                j3 = j2;
            } else {
                j3 = j;
            }
            if (wk3Var != null) {
                up9VarU = b66.u(wk3Var);
            } else {
                f45 f45Var2 = b66.b;
                up9VarU = up9.e;
            }
            zk3Var = new zk3(zucVar.b, j3, up9VarU);
        }
        md3Var.accept(zk3Var);
    }
}
