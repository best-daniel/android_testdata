package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a60 implements yx4 {
    public final /* synthetic */ int a;
    public final sjc b;
    public final vm8 c;

    public /* synthetic */ a60(sjc sjcVar, vm8 vm8Var, int i) {
        this.a = i;
        this.b = sjcVar;
        this.c = vm8Var;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x033d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:225:0x051e  */
    /* JADX WARN: Code duplicated, block: B:238:0x059f  */
    @Override // defpackage.yx4
    public final Object a(jf3 jf3Var) throws XmlPullParserException, IOException {
        String mimeTypeFromExtension;
        List listE;
        int size;
        Bundle bundle;
        Object obj;
        AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile;
        int iH;
        int i;
        int i2;
        byte[] bArr;
        boolean z;
        int i3;
        Integer numV;
        String mimeTypeFromExtension2;
        Drawable drawable;
        int i4 = this.a;
        char c = 6;
        int i5 = 0;
        jp3 jp3Var = jp3.c;
        sjc sjcVar = this.b;
        vm8 vm8Var = this.c;
        String mimeTypeFromExtension3 = null;
        switch (i4) {
            case 0:
                String strV = jv2.V(jv2.J(cjf.e(sjcVar), 1), "/", null, null, null, 62);
                fhb fhbVar = new fhb(new cm9(tmf.d(vm8Var.a.getAssets().open(strV))), vm8Var.f, new r50(strV));
                if (sob.K(strV)) {
                    mimeTypeFromExtension = null;
                } else {
                    String strE0 = sob.e0('#', strV, strV);
                    String strE1 = sob.e0('?', strE0, strE0);
                    String strC0 = sob.c0(JwtParser.SEPARATOR_CHAR, sob.c0('/', strE1, strE1), "");
                    if (sob.K(strC0)) {
                        mimeTypeFromExtension = null;
                    } else {
                        String lowerCase = strC0.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        mimeTypeFromExtension = (String) wy7.a.get(lowerCase);
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                        }
                    }
                }
                return new bhb(fhbVar, mimeTypeFromExtension, jp3Var);
            case 1:
                Uri uri = Uri.parse(sjcVar.a);
                ContentResolver contentResolver = vm8Var.a.getContentResolver();
                String str = sjcVar.d;
                if (rg6.d(str, "com.android.contacts") && rg6.d(jv2.X(cjf.e(sjcVar)), "display_photo")) {
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        x21.m("Unable to find a contact photo associated with '", uri, "'.");
                        return null;
                    }
                } else if (rg6.d(str, "media") && (size = (listE = cjf.e(sjcVar)).size()) >= 3 && rg6.d(listE.get(size - 3), "audio") && rg6.d(listE.get(size - 2), "albums")) {
                    b8b b8bVar = vm8Var.b;
                    k74 k74Var = b8bVar.a;
                    i74 i74Var = k74Var instanceof i74 ? (i74) k74Var : null;
                    if (i74Var != null) {
                        int i6 = i74Var.a;
                        k74 k74Var2 = b8bVar.b;
                        i74 i74Var2 = k74Var2 instanceof i74 ? (i74) k74Var2 : null;
                        if (i74Var2 != null) {
                            int i7 = i74Var2.a;
                            bundle = new Bundle(1);
                            bundle.putParcelable("android.content.extra.SIZE", new Point(i6, i7));
                        } else {
                            bundle = null;
                        }
                    } else {
                        bundle = null;
                    }
                    obj = null;
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        x21.m("Unable to find a music thumbnail associated with '", uri, "'.");
                        return obj;
                    }
                } else {
                    obj = null;
                    assetFileDescriptorOpenTypedAssetFile = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenTypedAssetFile == null) {
                        x21.m("Unable to open '", uri, "'.");
                        return obj;
                    }
                }
                return new bhb(new fhb(new cm9(tmf.d(assetFileDescriptorOpenTypedAssetFile.createInputStream())), vm8Var.f, new oe3(assetFileDescriptorOpenTypedAssetFile)), contentResolver.getType(uri), jp3Var);
            case 2:
                String str2 = sjcVar.a;
                int I = sob.I(str2, ";base64,", 0, false, 6);
                if (I == -1 || (iH = sob.H(str2, ':', 0, 6)) == -1) {
                    lb8.j(sjcVar, "invalid data uri: ");
                } else {
                    String strSubstring = str2.substring(iH + 1, I);
                    kp0 kp0Var = mp0.c;
                    int i8 = I + 8;
                    int length = str2.length();
                    kp0Var.getClass();
                    boolean z2 = kp0Var.b;
                    rsf.c(i8, length, str2.length());
                    byte[] bytes = str2.substring(i8, length).getBytes(zq1.e);
                    bytes.getClass();
                    int length2 = bytes.length;
                    rsf.c(0, length2, bytes.length);
                    int i9 = -2;
                    if (length2 == 0) {
                        i2 = 0;
                    } else if (length2 != 1) {
                        if (z2) {
                            i = length2;
                            int i10 = 0;
                            while (true) {
                                char c2 = c;
                                if (i10 < length2) {
                                    int i11 = op0.a[bytes[i10] & 255];
                                    if (i11 < 0) {
                                        if (i11 == -2) {
                                            i -= length2 - i10;
                                        } else {
                                            i--;
                                        }
                                    }
                                    i10++;
                                    c = c2;
                                }
                            }
                        } else if (bytes[length2 - 1] == 61) {
                            i = length2 - 1;
                            if (bytes[length2 - 2] == 61) {
                                i = length2 - 2;
                            }
                        } else {
                            i = length2;
                        }
                        i2 = (int) ((((long) i) * 6) / 8);
                    } else {
                        oq3.n(oe9.j(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                    }
                    byte[] bArr2 = new byte[i2];
                    int[] iArr = kp0Var.a ? op0.b : op0.a;
                    int i12 = -8;
                    int i13 = 8;
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = -8;
                    while (true) {
                        if (i14 < length2) {
                            if (i16 != i12 || (i3 = i14 + 3) >= length2) {
                                bArr = bytes;
                            } else {
                                bArr = bytes;
                                int i17 = i14 + 4;
                                int i18 = (iArr[bArr[i14 + 2] & 255] << 6) | (iArr[bytes[i14 + 1] & 255] << 12) | (iArr[bytes[i14] & 255] << 18) | iArr[bArr[i3] & 255];
                                if (i18 >= 0) {
                                    bArr2[i5] = (byte) (i18 >> 16);
                                    int i19 = i5 + 2;
                                    bArr2[i5 + 1] = (byte) (i18 >> 8);
                                    i5 += 3;
                                    bArr2[i19] = (byte) i18;
                                    bytes = bArr;
                                    i14 = i17;
                                }
                                i9 = -2;
                                i12 = -8;
                            }
                            int i20 = bArr[i14] & 255;
                            int i21 = iArr[i20];
                            if (i21 >= 0) {
                                i14++;
                                i15 = (i15 << 6) | i21;
                                int i22 = i16 + 6;
                                if (i22 >= 0) {
                                    bArr2[i5] = (byte) (i15 >>> i22);
                                    i15 &= (1 << i22) - 1;
                                    i16 -= 2;
                                    i5++;
                                } else {
                                    i16 = i22;
                                }
                                bytes = bArr;
                                i9 = -2;
                                i12 = -8;
                                i13 = 8;
                            } else if (i21 == -2) {
                                if (i16 == -8) {
                                    oq3.n(oe9.j(i14, "Redundant pad character at index "));
                                } else if (i16 == -6) {
                                    i14++;
                                    z = true;
                                    i9 = -2;
                                } else if (i16 == -4) {
                                    int i23 = i14 + 1;
                                    if (z2) {
                                        while (i23 < length2) {
                                            if (op0.a[bArr[i23] & 255] == -1) {
                                                i23++;
                                            }
                                        }
                                    }
                                    if (i23 == length2 || bArr[i23] != 61) {
                                        oq3.n(oe9.j(i23, "Missing one pad character at index "));
                                    } else {
                                        i14 = i23 + 1;
                                        z = true;
                                        i9 = -2;
                                    }
                                } else if (i16 == -2) {
                                    i14++;
                                    z = true;
                                    i9 = -2;
                                } else {
                                    oq3.j("Unreachable");
                                }
                            } else {
                                if (!z2) {
                                    char c3 = (char) i20;
                                    g5f.b(i13);
                                    String string = Integer.toString(i20, i13);
                                    string.getClass();
                                    throw new IllegalArgumentException("Invalid symbol '" + c3 + "'(" + string + ") at index " + i14);
                                }
                                i14++;
                                bytes = bArr;
                                i9 = -2;
                                i12 = -8;
                            }
                        } else {
                            bArr = bytes;
                            z = false;
                        }
                    }
                    if (i16 == i9) {
                        oq3.n("The last unit of input does not have enough bits");
                    } else if (i16 != -8 && !z) {
                        oq3.n("The padding option is set to PRESENT, but the input is not properly padded");
                    } else if (i15 == 0) {
                        if (z2) {
                            while (i14 < length2) {
                                if (op0.a[bArr[i14] & 255] == -1) {
                                    i14++;
                                }
                            }
                        }
                        if (i14 < length2) {
                            int i24 = bArr[i14] & 255;
                            StringBuilder sb = new StringBuilder("Symbol '");
                            sb.append((char) i24);
                            sb.append("'(");
                            g5f.b(8);
                            String string2 = Integer.toString(i24, 8);
                            string2.getClass();
                            sb.append(string2);
                            sb.append(") at index ");
                            oq3.n(ch0.h(i14 - 1, " is prohibited after the pad character", sb));
                        } else {
                            if (i5 == i2) {
                                z11 z11Var = new z11();
                                z11Var.write(bArr2, 0, i2);
                                return new bhb(bue.c(z11Var, vm8Var.f), strSubstring, jp3.b);
                            }
                            oq3.j("Check failed.");
                        }
                    } else {
                        oq3.n("The pad bits must be zeros");
                    }
                }
                return null;
            case 3:
                String str3 = du8.b;
                String strD = cjf.d(sjcVar);
                if (strD == null) {
                    oq3.j("filePath == null");
                    return null;
                }
                du8 du8VarE = ir6.e(strD);
                uy4 uy4VarB = bue.b(du8VarE, vm8Var.f, null, null, 28);
                String strC1 = sob.c0(JwtParser.SEPARATOR_CHAR, du8VarE.b(), "");
                if (!sob.K(strC1)) {
                    String lowerCase2 = strC1.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    mimeTypeFromExtension3 = (String) wy7.a.get(lowerCase2);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                    }
                }
                return new bhb(uy4VarB, mimeTypeFromExtension3, jp3Var);
            case 4:
                String str4 = sjcVar.e;
                if (str4 == null) {
                    str4 = "";
                }
                int iH2 = sob.H(str4, '!', 0, 6);
                if (iH2 == -1) {
                    lb8.j(sjcVar, "Invalid jar:file URI: ");
                    return null;
                }
                String str5 = du8.b;
                du8 du8VarE2 = ir6.e(str4.substring(0, iH2));
                du8 du8VarE3 = ir6.e(str4.substring(iH2 + 1, str4.length()));
                iz4 iz4Var = vm8Var.f;
                iz4Var.getClass();
                uy4 uy4VarB2 = bue.b(du8VarE3, wmf.e(du8VarE2, iz4Var, new syc(4)), null, null, 28);
                String strC2 = sob.c0(JwtParser.SEPARATOR_CHAR, du8VarE3.b(), "");
                if (!sob.K(strC2)) {
                    String lowerCase3 = strC2.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    mimeTypeFromExtension3 = (String) wy7.a.get(lowerCase3);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase3);
                    }
                }
                return new bhb(uy4VarB2, mimeTypeFromExtension3, jp3Var);
            default:
                String str6 = sjcVar.d;
                if (str6 != null) {
                    if (sob.K(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        String str7 = (String) jv2.X(cjf.e(sjcVar));
                        if (str7 == null || (numV = zob.v(10, str7)) == null) {
                            lb8.y(sjcVar, "Invalid android.resource URI: ");
                            return null;
                        }
                        int iIntValue = numV.intValue();
                        Context context = vm8Var.a;
                        Resources resources = str6.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str6);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        String string3 = typedValue.string.toString();
                        if (sob.K(string3)) {
                            mimeTypeFromExtension2 = null;
                        } else {
                            String strE2 = sob.e0('#', string3, string3);
                            String strE3 = sob.e0('?', strE2, strE2);
                            String strC3 = sob.c0(JwtParser.SEPARATOR_CHAR, sob.c0('/', strE3, strE3), "");
                            if (sob.K(strC3)) {
                                mimeTypeFromExtension2 = null;
                            } else {
                                String lowerCase4 = strC3.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                mimeTypeFromExtension2 = (String) wy7.a.get(lowerCase4);
                                if (mimeTypeFromExtension2 == null) {
                                    mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase4);
                                }
                            }
                        }
                        if (!rg6.d(mimeTypeFromExtension2, "text/xml")) {
                            return new bhb(new fhb(new cm9(tmf.d(resources.openRawResource(iIntValue, new TypedValue()))), vm8Var.f, new su9(str6, iIntValue)), mimeTypeFromExtension2, jp3Var);
                        }
                        if (str6.equals(context.getPackageName())) {
                            drawable = dmd.o(context, iIntValue);
                            if (drawable == null) {
                                lb8.h(oe9.j(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = xu9.a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                lb8.h(oe9.j(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        }
                        Bitmap.Config[] configArr = fnc.a;
                        boolean z3 = (drawable instanceof VectorDrawable) || (drawable instanceof hoc);
                        if (z3) {
                            drawable = new BitmapDrawable(context.getResources(), rof.d(drawable, (Bitmap.Config) jrf.c(vm8Var, w46.b), vm8Var.b, vm8Var.c, (b8b) jrf.c(vm8Var, v46.b), vm8Var.d == f69.b));
                        }
                        return new r36(lue.b(drawable), z3, jp3Var);
                    }
                }
                lb8.y(sjcVar, "Invalid android.resource URI: ");
                return null;
        }
    }
}
