package defpackage;

import com.google.android.libraries.places.internal.zzbtc;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gzd implements ozd {
    public final oxd a;
    public final boolean b;

    public gzd(oxd oxdVar) {
        this.b = oxdVar instanceof kyd;
        this.a = oxdVar;
    }

    @Override // defpackage.ozd
    public final void a(Object obj) {
        vzd vzdVar = ((nyd) obj).zzc;
        if (vzdVar.e) {
            vzdVar.e = false;
        }
        ((kyd) obj).zzb.a();
    }

    @Override // defpackage.ozd
    public final int b(nyd nydVar) {
        vzd vzdVar = nydVar.zzc;
        int iD = vzdVar.d;
        if (iD == -1) {
            iD = 0;
            for (int i = 0; i < vzdVar.a; i++) {
                int i2 = vzdVar.b[i] >>> 3;
                wxd wxdVar = (wxd) vzdVar.c[i];
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i2) * 9;
                int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
                int iC = wxdVar.c();
                int i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                iD = hh3.d((352 - iNumberOfLeadingZeros4) >>> 6, (ih1.b(iC, 9, 352) >>> 6) + iC, ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + i3 + i3, iD);
            }
            vzdVar.d = iD;
        }
        if (this.b) {
            rzd rzdVar = ((kyd) nydVar).zzb.a;
            rzdVar.getClass();
            if (rzdVar.b > 0) {
                rzdVar.a(0).getClass();
                throw null;
            }
        }
        return iD;
    }

    @Override // defpackage.ozd
    public final void c(Object obj, Object obj2) {
        xpf.h(obj, obj2);
        if (this.b) {
            xpf.g(obj, obj2);
        }
    }

    @Override // defpackage.ozd
    public final int d(nyd nydVar) {
        int iHashCode = nydVar.zzc.hashCode();
        if (!this.b) {
            return iHashCode;
        }
        return ((kyd) nydVar).zzb.a.hashCode() + (iHashCode * 53);
    }

    @Override // defpackage.ozd
    public final void e(Object obj, wtc wtcVar) {
        Iterator itC = ((kyd) obj).zzb.c();
        if (itC.hasNext()) {
            throw null;
        }
        vzd vzdVar = ((nyd) obj).zzc;
        for (int i = 0; i < vzdVar.a; i++) {
            int i2 = vzdVar.b[i] >>> 3;
            Object obj2 = vzdVar.c[i];
            boolean z = obj2 instanceof wxd;
            aq0 aq0Var = (aq0) wtcVar.b;
            if (z) {
                aq0Var.q0(i2, (wxd) obj2);
            } else {
                aq0Var.p0(i2, (oxd) obj2);
            }
        }
    }

    @Override // defpackage.ozd
    public final void f(Object obj, c62 c62Var, dyd dydVar) {
        boolean zL;
        fo7 fo7Var = (fo7) c62Var.e;
        vzd vzdVarY = mnf.y(obj);
        ((kyd) obj).p();
        do {
            try {
                if (c62Var.K() == Integer.MAX_VALUE) {
                    break;
                }
                int i = c62Var.b;
                wxd wxdVarM = null;
                oxd oxdVar = this.a;
                if (i == 11) {
                    int iY = 0;
                    while (c62Var.K() != Integer.MAX_VALUE) {
                        int i2 = c62Var.b;
                        if (i2 == 16) {
                            c62Var.D(0);
                            iY = fo7Var.y();
                            dydVar.a(iY, oxdVar);
                        } else if (i2 == 26) {
                            wxdVarM = c62Var.M();
                        } else if (i2 == 12 || !c62Var.L()) {
                            break;
                        }
                    }
                    if (c62Var.b != 12) {
                        throw new zzbtc("Protocol message end-group tag did not match expected tag.");
                    }
                    if (wxdVarM != null) {
                        vzdVarY.d((iY << 3) | 2, wxdVarM);
                    }
                    zL = true;
                } else if ((i & 7) == 2) {
                    dydVar.a(i >>> 3, oxdVar);
                    zL = mnf.x(0, c62Var, vzdVarY);
                } else {
                    zL = c62Var.L();
                }
            } catch (Throwable th) {
                ((nyd) obj).zzc = vzdVarY;
                throw th;
            }
        } while (zL);
        ((nyd) obj).zzc = vzdVarY;
    }

    @Override // defpackage.ozd
    public final boolean g(nyd nydVar, nyd nydVar2) {
        if (!nydVar.zzc.equals(nydVar2.zzc)) {
            return false;
        }
        if (this.b) {
            return ((kyd) nydVar).zzb.equals(((kyd) nydVar2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:51:0x0079 A[EDGE_INSN: B:51:0x0079->B:28:0x0079 BREAK  A[LOOP:1: B:14:0x0046->B:54:0x0046], SYNTHETIC] */
    @Override // defpackage.ozd
    public final void h(Object obj, byte[] bArr, int i, int i2, tpa tpaVar) throws zzbtc {
        int iE;
        nyd nydVar = (nyd) obj;
        vzd vzdVarA = nydVar.zzc;
        if (vzdVarA == vzd.f) {
            vzdVarA = vzd.a();
            nydVar.zzc = vzdVarA;
        }
        vzd vzdVar = vzdVarA;
        ((kyd) obj).p();
        while (i < i2) {
            int iE2 = nof.e(bArr, i, tpaVar);
            int i3 = tpaVar.a;
            dyd dydVar = (dyd) tpaVar.e;
            oxd oxdVar = this.a;
            if (i3 == 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                tpa tpaVar2 = tpaVar;
                wxd wxdVar = null;
                int i5 = 0;
                while (true) {
                    if (iE2 >= i4) {
                        iE = iE2;
                        break;
                    }
                    iE = nof.e(bArr2, iE2, tpaVar2);
                    int i6 = tpaVar2.a;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iE2 = nof.s(i6, bArr2, iE, i4, tpaVar2);
                        } else {
                            iE2 = nof.e(bArr2, iE, tpaVar2);
                            i5 = tpaVar2.a;
                            dydVar.a(i5, oxdVar);
                        }
                    } else if (i7 != 3 || i8 != 2) {
                        if (i6 != 12) {
                            break;
                        } else {
                            iE2 = nof.s(i6, bArr2, iE, i4, tpaVar2);
                        }
                    } else {
                        iE2 = nof.k(bArr2, iE, tpaVar2);
                        wxdVar = (wxd) tpaVar2.d;
                    }
                }
                if (wxdVar != null) {
                    vzdVar.d((i5 << 3) | 2, wxdVar);
                }
                i = iE;
                bArr = bArr2;
                i2 = i4;
                tpaVar = tpaVar2;
            } else if ((i3 & 7) == 2) {
                dydVar.a(i3 >>> 3, oxdVar);
                i = nof.r(i3, bArr, iE2, i2, vzdVar, tpaVar);
            } else {
                i = nof.s(i3, bArr, iE2, i2, tpaVar);
            }
        }
        if (i == i2) {
            return;
        }
        omc.i("Failed to parse the message.");
    }

    @Override // defpackage.ozd
    public final Object zza() {
        oxd oxdVar = this.a;
        return oxdVar instanceof nyd ? ((nyd) oxdVar).d() : ((iyd) ((nyd) oxdVar).c(5, null)).e();
    }

    @Override // defpackage.ozd
    public final boolean zzl(Object obj) {
        ((kyd) obj).zzb.d();
        return true;
    }
}
