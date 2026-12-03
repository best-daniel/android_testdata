package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ft3 implements lw4 {
    public int a;
    public int b;
    public up9 c;
    public mm5 d = new mm5();
    public int e;
    public int f;
    public static final int[] g = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final hs3 X = new hs3(new rr3(14));
    public static final hs3 Y = new hs3(new rr3(15));

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new n4());
                break;
            case 1:
                arrayList.add(new p4());
                break;
            case 2:
                arrayList.add(new hd(this.a));
                break;
            case 3:
                arrayList.add(new ki(this.b));
                break;
            case 4:
                iw4 iw4VarW = X.w(0);
                if (iw4VarW == null) {
                    arrayList.add(new p15());
                } else {
                    arrayList.add(iw4VarW);
                }
                break;
            case 5:
                arrayList.add(new i45());
                break;
            case 6:
                arrayList.add(new xr7(this.d, 0));
                break;
            case 7:
                arrayList.add(new l38());
                break;
            case 8:
                arrayList.add(new e95(this.d, 704));
                arrayList.add(new t38(this.d, 0 | 160));
                break;
            case 9:
                arrayList.add(new vh8());
                break;
            case 10:
                arrayList.add(new yf9());
                break;
            case 11:
                if (this.c == null) {
                    f45 f45Var = b66.b;
                    this.c = up9.e;
                }
                arrayList.add(new pec(0, this.d, new l8c(0L), new wn1(this.c)));
                break;
            case 12:
                arrayList.add(new dwc());
                break;
            case 14:
                arrayList.add(new rm5(this.e, 1));
                break;
            case 15:
                iw4 iw4VarW2 = Y.w(new Object[0]);
                if (iw4VarW2 != null) {
                    arrayList.add(iw4VarW2);
                }
                break;
            case 16:
                arrayList.add(new dl0(0, this.d));
                break;
            case 17:
                arrayList.add(new uw0(1));
                break;
            case 18:
                arrayList.add(new gl0(1));
                break;
            case 19:
                arrayList.add(new uw0(0));
                break;
            case 20:
                arrayList.add(new rm5(this.f, 0));
                break;
            case 21:
                arrayList.add(new gl0(0));
                break;
        }
    }

    @Override // defpackage.lw4
    public final synchronized iw4[] c() {
        return d(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0240 A[Catch: all -> 0x0244, TRY_ENTER, TryCatch #0 {all -> 0x0244, blocks: (B:4:0x0003, B:6:0x0019, B:9:0x0020, B:169:0x0240, B:172:0x0246, B:175:0x024e, B:178:0x0254, B:181:0x025a, B:182:0x025d, B:183:0x0260, B:14:0x002d), top: B:188:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0254 A[Catch: all -> 0x0244, TryCatch #0 {all -> 0x0244, blocks: (B:4:0x0003, B:6:0x0019, B:9:0x0020, B:169:0x0240, B:172:0x0246, B:175:0x024e, B:178:0x0254, B:181:0x025a, B:182:0x025d, B:183:0x0260, B:14:0x002d), top: B:188:0x0003 }] */
    /* JADX WARN: switch over string: strings are not added: [[image/heic], [image/heif]] */
    @Override // defpackage.lw4
    public final synchronized iw4[] d(Uri uri, Map map) {
        ArrayList arrayList;
        int i;
        int iC;
        int i2;
        int i3;
        try {
            int[] iArr = g;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
            if (str != null) {
                String strL = vy7.l(str);
                strL.getClass();
                i = 20;
                switch (strL) {
                    case "audio/eac3-joc":
                    case "audio/ac3":
                    case "audio/eac3":
                        i = 0;
                        break;
                    case "video/mp2p":
                        i = 10;
                        break;
                    case "video/mp2t":
                        i = 11;
                        break;
                    case "video/webm":
                    case "audio/x-matroska":
                    case "application/webm":
                    case "audio/webm":
                    case "video/x-matroska":
                        i = 6;
                        break;
                    case "audio/amr-wb":
                    case "audio/amr":
                    case "audio/3gpp":
                        i = 3;
                        break;
                    case "image/avif":
                        i = 21;
                        break;
                    case "image/jpeg":
                        i = 14;
                        break;
                    case "image/webp":
                        i = 18;
                        break;
                    case "application/mp4":
                    case "audio/mp4":
                    case "video/mp4":
                        i = 8;
                        break;
                    case "video/x-msvideo":
                        i = 16;
                        break;
                    case "text/vtt":
                        i = 13;
                        break;
                    case "image/bmp":
                        i = 19;
                        break;
                    case "image/png":
                        i = 17;
                        break;
                    case "video/x-flv":
                        i = 5;
                        break;
                    case "audio/ac4":
                        i = 1;
                        break;
                    case "audio/ogg":
                        i = 9;
                        break;
                    case "audio/wav":
                        i = 12;
                        break;
                    case "audio/flac":
                        i = 4;
                        break;
                    case "audio/midi":
                        i = 15;
                        break;
                    case "audio/mpeg":
                        i = 7;
                        break;
                }
                if (i != -1) {
                    a(i, arrayList);
                }
                iC = orf.c(uri);
                if (iC != -1 && iC != i) {
                    a(iC, arrayList);
                }
                for (i2 = 0; i2 < 21; i2++) {
                    i3 = iArr[i2];
                    if (i3 == i && i3 != iC) {
                        a(i3, arrayList);
                    }
                }
            }
            i = -1;
            if (i != -1) {
                a(i, arrayList);
            }
            iC = orf.c(uri);
            if (iC != -1) {
                a(iC, arrayList);
            }
            while (i2 < 21) {
                i3 = iArr[i2];
                if (i3 == i) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (iw4[]) arrayList.toArray(new iw4[0]);
    }
}
