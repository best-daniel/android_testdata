package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class es1 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ File c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ es1(File file, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = file;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        File file = this.c;
        switch (i) {
            case 0:
                es1 es1Var = new es1(file, jf3Var, 0);
                es1Var.b = obj;
                return es1Var;
            case 1:
                es1 es1Var2 = new es1(file, jf3Var, 1);
                es1Var2.b = obj;
                return es1Var2;
            case 2:
                es1 es1Var3 = new es1(file, jf3Var, 2);
                es1Var3.b = obj;
                return es1Var3;
            case 3:
                es1 es1Var4 = new es1(file, jf3Var, 3);
                es1Var4.b = obj;
                return es1Var4;
            default:
                es1 es1Var5 = new es1(file, jf3Var, 4);
                es1Var5.b = obj;
                return es1Var5;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((es1) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object ev9Var;
        Object ev9Var2;
        Object ev9Var3;
        Object ev9Var4;
        Object ev9Var5;
        int i = this.a;
        File file = this.c;
        switch (i) {
            case 0:
                mwc.g(obj);
                try {
                    ev9Var = ImageDecoder.decodeDrawable(ImageDecoder.createSource(file));
                    break;
                } catch (Throwable th) {
                    ev9Var = new ev9(th);
                }
                if (ev9Var instanceof ev9) {
                    return null;
                }
                return ev9Var;
            case 1:
                mwc.g(obj);
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[65536];
                        int i2 = fileInputStream.read(bArr);
                        ev9Var2 = i2 <= 0 ? new byte[0] : Arrays.copyOf(bArr, i2);
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            fcf.e(fileInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    ev9Var2 = new ev9(th4);
                }
                if (ev9Var2 instanceof ev9) {
                    ev9Var2 = null;
                }
                byte[] bArr2 = (byte[]) ev9Var2;
                if (bArr2 == null) {
                    return null;
                }
                return tsf.u(bArr2);
            case 2:
                mwc.g(obj);
                try {
                    ev9Var3 = sz4.k(file);
                    break;
                } catch (Throwable th5) {
                    ev9Var3 = new ev9(th5);
                }
                if (ev9Var3 instanceof ev9) {
                    return null;
                }
                return ev9Var3;
            case 3:
                mwc.g(obj);
                try {
                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(file);
                    sourceCreateSource.getClass();
                    ev9Var4 = lpf.a(sourceCreateSource, 2048);
                    break;
                } catch (Throwable th6) {
                    ev9Var4 = new ev9(th6);
                }
                if (ev9Var4 instanceof ev9) {
                    ev9Var4 = null;
                }
                Bitmap bitmap = (Bitmap) ev9Var4;
                file.delete();
                if (bitmap == null) {
                    return null;
                }
                int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
                if (iMax < 1) {
                    iMax = 1;
                }
                double dMin = Math.min(1.0d, 2048.0d / ((double) iMax));
                int iMax2 = Math.max(1, (int) Math.floor(((double) bitmap.getWidth()) * dMin));
                int iMax3 = Math.max(1, (int) Math.floor(((double) bitmap.getHeight()) * dMin));
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax2, iMax3, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, iMax2, iMax3), new Paint(2));
                bitmapCreateBitmap.setHasAlpha(false);
                return bitmapCreateBitmap;
            default:
                mwc.g(obj);
                try {
                    ev9Var5 = sz4.k(file);
                    break;
                } catch (Throwable th7) {
                    ev9Var5 = new ev9(th7);
                }
                if (ev9Var5 instanceof ev9) {
                    return null;
                }
                return ev9Var5;
        }
    }
}
