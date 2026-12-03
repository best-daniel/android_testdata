package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a3d extends h0 implements j3d {
    public final /* synthetic */ int a = 0;
    public hg4 b;
    public Object c;
    public Object d;

    public a3d(hg4 hg4Var, byte[] bArr) {
        byte[] bArr2;
        this.b = hg4Var;
        if (bArr == null) {
            bArr2 = null;
        } else {
            byte[] bArr3 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            bArr2 = bArr3;
        }
        this.c = new um3(bArr2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    @Override // defpackage.h0
    public final p0 a() {
        byte[] bArr;
        int iE;
        byte[] byteArray;
        byte[] bArr2;
        byte[] bArr3;
        int iE2;
        byte[] byteArray2;
        byte[] bArr4;
        switch (this.a) {
            case 0:
                hg4 hg4Var = this.b;
                vz9 vz9Var = new vz9(3);
                if (((l0) this.d).equals(j3d.s0)) {
                    yof yofVar = hg4Var.b;
                    int iE3 = (yofVar.e() + 7) / 8;
                    byte[] byteArray3 = yofVar.r().toByteArray();
                    if (iE3 < byteArray3.length) {
                        bArr3 = new byte[iE3];
                        System.arraycopy(byteArray3, byteArray3.length - iE3, bArr3, 0, iE3);
                    } else {
                        if (iE3 > byteArray3.length) {
                            bArr3 = new byte[iE3];
                            System.arraycopy(byteArray3, 0, bArr3, iE3 - byteArray3.length, byteArray3.length);
                        }
                        vz9Var.m(new um3(byteArray3));
                        yof yofVar2 = hg4Var.c;
                        iE2 = (yofVar2.e() + 7) / 8;
                        byteArray2 = yofVar2.r().toByteArray();
                        if (iE2 < byteArray2.length) {
                            bArr4 = new byte[iE2];
                            System.arraycopy(byteArray2, byteArray2.length - iE2, bArr4, 0, iE2);
                        } else {
                            if (iE2 > byteArray2.length) {
                                bArr4 = new byte[iE2];
                                System.arraycopy(byteArray2, 0, bArr4, iE2 - byteArray2.length, byteArray2.length);
                            }
                            vz9Var.m(new um3(byteArray2));
                        }
                        byteArray2 = bArr4;
                        vz9Var.m(new um3(byteArray2));
                    }
                    byteArray3 = bArr3;
                    vz9Var.m(new um3(byteArray3));
                    yof yofVar3 = hg4Var.c;
                    iE2 = (yofVar3.e() + 7) / 8;
                    byteArray2 = yofVar3.r().toByteArray();
                    if (iE2 < byteArray2.length) {
                        bArr4 = new byte[iE2];
                        System.arraycopy(byteArray2, byteArray2.length - iE2, bArr4, 0, iE2);
                    } else {
                        if (iE2 > byteArray2.length) {
                            bArr4 = new byte[iE2];
                            System.arraycopy(byteArray2, 0, bArr4, iE2 - byteArray2.length, byteArray2.length);
                        }
                        vz9Var.m(new um3(byteArray2));
                    }
                    byteArray2 = bArr4;
                    vz9Var.m(new um3(byteArray2));
                } else if (((l0) this.d).equals(j3d.t0)) {
                    yof yofVar4 = hg4Var.b;
                    int iE4 = (yofVar4.e() + 7) / 8;
                    byte[] byteArray4 = yofVar4.r().toByteArray();
                    if (iE4 < byteArray4.length) {
                        bArr = new byte[iE4];
                        System.arraycopy(byteArray4, byteArray4.length - iE4, bArr, 0, iE4);
                    } else {
                        if (iE4 > byteArray4.length) {
                            bArr = new byte[iE4];
                            System.arraycopy(byteArray4, 0, bArr, iE4 - byteArray4.length, byteArray4.length);
                        }
                        vz9Var.m(new um3(byteArray4));
                        yof yofVar5 = hg4Var.c;
                        iE = (yofVar5.e() + 7) / 8;
                        byteArray = yofVar5.r().toByteArray();
                        if (iE < byteArray.length) {
                            bArr2 = new byte[iE];
                            System.arraycopy(byteArray, byteArray.length - iE, bArr2, 0, iE);
                        } else {
                            if (iE > byteArray.length) {
                                bArr2 = new byte[iE];
                                System.arraycopy(byteArray, 0, bArr2, iE - byteArray.length, byteArray.length);
                            }
                            vz9Var.m(new um3(byteArray));
                        }
                        byteArray = bArr2;
                        vz9Var.m(new um3(byteArray));
                    }
                    byteArray4 = bArr;
                    vz9Var.m(new um3(byteArray4));
                    yof yofVar6 = hg4Var.c;
                    iE = (yofVar6.e() + 7) / 8;
                    byteArray = yofVar6.r().toByteArray();
                    if (iE < byteArray.length) {
                        bArr2 = new byte[iE];
                        System.arraycopy(byteArray, byteArray.length - iE, bArr2, 0, iE);
                    } else {
                        if (iE > byteArray.length) {
                            bArr2 = new byte[iE];
                            System.arraycopy(byteArray, 0, bArr2, iE - byteArray.length, byteArray.length);
                        }
                        vz9Var.m(new um3(byteArray));
                    }
                    byteArray = bArr2;
                    vz9Var.m(new um3(byteArray));
                }
                byte[] bArr5 = (byte[]) this.c;
                if (bArr5 != null) {
                    vz9Var.m(new lm3(bArr5));
                }
                return new zm3(vz9Var);
            default:
                return (um3) this.c;
        }
    }

    public /* synthetic */ a3d() {
    }
}
