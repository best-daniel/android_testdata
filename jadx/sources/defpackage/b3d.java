package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b3d extends i0 implements k3d {
    public pg4 a;
    public byte[] b;
    public m0 c;

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        byte[] bArr;
        int iR;
        byte[] byteArray;
        byte[] bArr2;
        vm3 vm3Var;
        byte[] bArr3;
        byte[] bArr4;
        int iR2;
        byte[] byteArray2;
        byte[] bArr5;
        pg4 pg4Var = this.a;
        b0 b0Var = new b0(3);
        int i = 0;
        if (!this.c.r(k3d.T0)) {
            if (this.c.r(k3d.U0)) {
                zof zofVar = pg4Var.b;
                int iR3 = zofVar.r();
                byte[] byteArray3 = zofVar.S().toByteArray();
                if (iR3 < byteArray3.length) {
                    bArr = new byte[iR3];
                    System.arraycopy(byteArray3, byteArray3.length - iR3, bArr, 0, iR3);
                } else {
                    if (iR3 > byteArray3.length) {
                        bArr = new byte[iR3];
                        System.arraycopy(byteArray3, 0, bArr, iR3 - byteArray3.length, byteArray3.length);
                    }
                    b0Var.d(new vm3(byteArray3));
                    zof zofVar2 = pg4Var.c;
                    iR = zofVar2.r();
                    byteArray = zofVar2.S().toByteArray();
                    if (iR < byteArray.length) {
                        bArr2 = new byte[iR];
                        System.arraycopy(byteArray, byteArray.length - iR, bArr2, 0, iR);
                    } else {
                        if (iR > byteArray.length) {
                            bArr2 = new byte[iR];
                            System.arraycopy(byteArray, 0, bArr2, iR - byteArray.length, byteArray.length);
                        }
                        vm3Var = new vm3(byteArray);
                    }
                    byteArray = bArr2;
                    vm3Var = new vm3(byteArray);
                }
                byteArray3 = bArr;
                b0Var.d(new vm3(byteArray3));
                zof zofVar3 = pg4Var.c;
                iR = zofVar3.r();
                byteArray = zofVar3.S().toByteArray();
                if (iR < byteArray.length) {
                    bArr2 = new byte[iR];
                    System.arraycopy(byteArray, byteArray.length - iR, bArr2, 0, iR);
                } else {
                    if (iR > byteArray.length) {
                        bArr2 = new byte[iR];
                        System.arraycopy(byteArray, 0, bArr2, iR - byteArray.length, byteArray.length);
                    }
                    vm3Var = new vm3(byteArray);
                }
                byteArray = bArr2;
                vm3Var = new vm3(byteArray);
            }
            bArr3 = this.b;
            if (bArr3 != null) {
                b0Var.d(new mm3(bArr3, 0));
            }
            an3 an3Var = new an3(b0Var, i);
            an3Var.d = -1;
            return an3Var;
        }
        zof zofVar4 = pg4Var.b;
        int iR4 = zofVar4.r();
        byte[] byteArray4 = zofVar4.S().toByteArray();
        if (iR4 < byteArray4.length) {
            bArr4 = new byte[iR4];
            System.arraycopy(byteArray4, byteArray4.length - iR4, bArr4, 0, iR4);
        } else {
            if (iR4 > byteArray4.length) {
                bArr4 = new byte[iR4];
                System.arraycopy(byteArray4, 0, bArr4, iR4 - byteArray4.length, byteArray4.length);
            }
            b0Var.d(new vm3(byteArray4));
            zof zofVar5 = pg4Var.c;
            iR2 = zofVar5.r();
            byteArray2 = zofVar5.S().toByteArray();
            if (iR2 < byteArray2.length) {
                bArr5 = new byte[iR2];
                System.arraycopy(byteArray2, byteArray2.length - iR2, bArr5, 0, iR2);
            } else {
                if (iR2 > byteArray2.length) {
                    bArr5 = new byte[iR2];
                    System.arraycopy(byteArray2, 0, bArr5, iR2 - byteArray2.length, byteArray2.length);
                }
                vm3Var = new vm3(byteArray2);
            }
            byteArray2 = bArr5;
            vm3Var = new vm3(byteArray2);
        }
        byteArray4 = bArr4;
        b0Var.d(new vm3(byteArray4));
        zof zofVar6 = pg4Var.c;
        iR2 = zofVar6.r();
        byteArray2 = zofVar6.S().toByteArray();
        if (iR2 < byteArray2.length) {
            bArr5 = new byte[iR2];
            System.arraycopy(byteArray2, byteArray2.length - iR2, bArr5, 0, iR2);
        } else {
            if (iR2 > byteArray2.length) {
                bArr5 = new byte[iR2];
                System.arraycopy(byteArray2, 0, bArr5, iR2 - byteArray2.length, byteArray2.length);
            }
            vm3Var = new vm3(byteArray2);
        }
        byteArray2 = bArr5;
        vm3Var = new vm3(byteArray2);
        b0Var.d(vm3Var);
        bArr3 = this.b;
        if (bArr3 != null) {
            b0Var.d(new mm3(bArr3, 0));
        }
        an3 an3Var2 = new an3(b0Var, i);
        an3Var2.d = -1;
        return an3Var2;
    }
}
