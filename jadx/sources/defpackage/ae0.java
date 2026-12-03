package defpackage;

import android.graphics.Matrix;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import androidx.media3.common.b;
import androidx.media3.transformer.ExportException;
import com.caverock.androidsvg.SVGParseException;
import com.caverock.androidsvg.a;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ae0 {
    public int b;
    public Object e = null;
    public Object f = null;
    public boolean a = false;
    public boolean c = false;
    public Object g = null;
    public Object h = null;
    public boolean d = false;
    public Comparable i = null;

    public static void A(z6a z6aVar, String str) throws SVGParseException {
        int i;
        w0 w0Var = new w0(str);
        w0Var.a0();
        String strJ = w0Var.J();
        if ("defer".equals(strJ)) {
            w0Var.a0();
            strJ = w0Var.J();
        }
        p79 p79Var = (p79) y7a.a.get(strJ);
        w0Var.a0();
        if (w0Var.s()) {
            i = 0;
        } else {
            String strJ2 = w0Var.J();
            strJ2.getClass();
            if (strJ2.equals("meet")) {
                i = 1;
            } else {
                if (!strJ2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: ".concat(str));
                }
                i = 2;
            }
        }
        z6aVar.n = new q79(p79Var, i);
    }

    public static HashMap B(w0 w0Var) {
        HashMap map = new HashMap();
        w0Var.a0();
        String strK = w0Var.K('=', false);
        while (strK != null) {
            w0Var.o('=');
            map.put(strK, w0Var.I());
            w0Var.a0();
            strK = w0Var.K('=', false);
        }
        return map;
    }

    public static Matrix C(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        w0 w0Var = new w0(str);
        w0Var.a0();
        while (!w0Var.s()) {
            String str2 = (String) w0Var.d;
            String strSubstring = null;
            if (!w0Var.s()) {
                int i = w0Var.b;
                int iCharAt = str2.charAt(i);
                while (true) {
                    if ((iCharAt >= 97 && iCharAt <= 122) || (iCharAt >= 65 && iCharAt <= 90)) {
                        iCharAt = w0Var.h();
                    }
                }
                int i2 = w0Var.b;
                while (w0.C(iCharAt)) {
                    iCharAt = w0Var.h();
                }
                if (iCharAt == 40) {
                    w0Var.b++;
                    strSubstring = str2.substring(i, i2);
                } else {
                    w0Var.b = i;
                }
            }
            if (strSubstring == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: ".concat(str));
            }
            switch (strSubstring) {
                case "matrix":
                    w0Var.a0();
                    float fG = w0Var.G();
                    w0Var.Z();
                    float fG2 = w0Var.G();
                    w0Var.Z();
                    float fG3 = w0Var.G();
                    w0Var.Z();
                    float fG4 = w0Var.G();
                    w0Var.Z();
                    float fG5 = w0Var.G();
                    w0Var.Z();
                    float fG6 = w0Var.G();
                    w0Var.a0();
                    if (Float.isNaN(fG6) || !w0Var.o(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fG, fG3, fG5, fG2, fG4, fG6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    w0Var.a0();
                    float fG7 = w0Var.G();
                    float fS = w0Var.S();
                    float fS2 = w0Var.S();
                    w0Var.a0();
                    if (Float.isNaN(fG7) || !w0Var.o(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (Float.isNaN(fS)) {
                        matrix.preRotate(fG7);
                    } else {
                        if (Float.isNaN(fS2)) {
                            throw new SVGParseException("Invalid transform list: ".concat(str));
                        }
                        matrix.preRotate(fG7, fS, fS2);
                    }
                    break;
                    break;
                case "scale":
                    w0Var.a0();
                    float fG8 = w0Var.G();
                    float fS3 = w0Var.S();
                    w0Var.a0();
                    if (Float.isNaN(fG8) || !w0Var.o(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fS3)) {
                        matrix.preScale(fG8, fS3);
                    } else {
                        matrix.preScale(fG8, fG8);
                    }
                    break;
                    break;
                case "skewX":
                    w0Var.a0();
                    float fG9 = w0Var.G();
                    w0Var.a0();
                    if (Float.isNaN(fG9) || !w0Var.o(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fG9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    w0Var.a0();
                    float fG10 = w0Var.G();
                    w0Var.a0();
                    if (Float.isNaN(fG10) || !w0Var.o(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fG10)));
                    break;
                    break;
                case "translate":
                    w0Var.a0();
                    float fG11 = w0Var.G();
                    float fS4 = w0Var.S();
                    w0Var.a0();
                    if (Float.isNaN(fG11) || !w0Var.o(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fS4)) {
                        matrix.preTranslate(fG11, fS4);
                    } else {
                        matrix.preTranslate(fG11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new SVGParseException(oe9.m("Invalid transform list fn: ", strSubstring, ")"));
            }
            if (w0Var.s()) {
                return matrix;
            }
            w0Var.Z();
        }
        return matrix;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:150:0x0270  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:235:0x037e  */
    /* JADX WARN: Code duplicated, block: B:310:0x0492  */
    /* JADX WARN: Code duplicated, block: B:343:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:388:0x058a  */
    public static void G(p6a p6aVar, String str, String str2) {
        Boolean bool;
        int i;
        String strK;
        b6a b6aVarV;
        String strSubstring;
        b6a b6aVarV2;
        int i2;
        int i3;
        b6a b6aVarH;
        b6a[] b6aVarArr;
        int i4;
        int i5;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int iOrdinal = d8a.a(str).ordinal();
        int i6 = 5;
        if (iOrdinal == 1) {
            ny7 ny7Var = null;
            if (!"auto".equals(str2) && str2.startsWith("rect(")) {
                w0 w0Var = new w0(str2.substring(5));
                w0Var.a0();
                b6a b6aVarX = x(w0Var);
                w0Var.Z();
                b6a b6aVarX2 = x(w0Var);
                w0Var.Z();
                b6a b6aVarX3 = x(w0Var);
                w0Var.Z();
                b6a b6aVarX4 = x(w0Var);
                w0Var.a0();
                if (w0Var.o(')') || w0Var.s()) {
                    ny7Var = new ny7();
                    ny7Var.a = b6aVarX;
                    ny7Var.b = b6aVarX2;
                    ny7Var.c = b6aVarX3;
                    ny7Var.d = b6aVarX4;
                }
            }
            ny7 ny7Var2 = ny7Var;
            p6aVar.D1 = ny7Var2;
            if (ny7Var2 != null) {
                p6aVar.a |= 1048576;
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            p6aVar.L1 = u(str2);
            p6aVar.a |= 268435456;
            return;
        }
        if (iOrdinal == 4) {
            p6aVar.Y1 = "nonzero".equals(str2) ? 1 : "evenodd".equals(str2) ? 2 : 0;
            p6aVar.a |= 536870912;
        }
        try {
            if (iOrdinal == 5) {
                p6aVar.y1 = q(str2);
                p6aVar.a |= 4096;
                return;
            }
            if (iOrdinal == 8) {
                int i7 = str2.equals("ltr") ? 1 : !str2.equals("rtl") ? 0 : 2;
                p6aVar.W1 = i7;
                if (i7 != 0) {
                    p6aVar.a |= 68719476736L;
                    return;
                }
                return;
            }
            if (iOrdinal == 35) {
                p6aVar.M1 = u(str2);
                p6aVar.a |= 1073741824;
                return;
            }
            if (iOrdinal == 40) {
                p6aVar.Z = y(str2);
                p6aVar.a |= 2048;
                return;
            }
            if (iOrdinal == 42) {
                switch (str2) {
                    case "hidden":
                    case "scroll":
                        bool = Boolean.FALSE;
                        break;
                    case "auto":
                    case "visible":
                        bool = Boolean.TRUE;
                        break;
                    default:
                        bool = null;
                        break;
                }
                p6aVar.C1 = bool;
                if (bool != null) {
                    p6aVar.a |= 524288;
                    return;
                }
                return;
            }
            if (iOrdinal == 78) {
                int i8 = str2.equals("none") ? 1 : !str2.equals("non-scaling-stroke") ? 0 : 2;
                p6aVar.Z1 = i8;
                if (i8 != 0) {
                    p6aVar.a |= 34359738368L;
                    return;
                }
                return;
            }
            t5a t5aVar = t5a.a;
            if (iOrdinal == 58) {
                if (str2.equals("currentColor")) {
                    p6aVar.N1 = t5aVar;
                } else {
                    try {
                        p6aVar.N1 = q(str2);
                    } catch (SVGParseException e) {
                        Log.w("SVGParser", e.getMessage());
                        return;
                    }
                }
                p6aVar.a |= 2147483648L;
                return;
            }
            if (iOrdinal == 59) {
                p6aVar.O1 = y(str2);
                p6aVar.a |= 4294967296L;
                return;
            }
            if (iOrdinal == 74) {
                switch (str2) {
                    case "middle":
                        i = 2;
                        break;
                    case "end":
                        i = 3;
                        break;
                    case "start":
                        i = 1;
                        break;
                    default:
                        i = 0;
                        break;
                }
                p6aVar.X1 = i;
                if (i != 0) {
                    p6aVar.a |= 262144;
                    return;
                }
                return;
            }
            if (iOrdinal == 75) {
                switch (str2) {
                    case "line-through":
                        i6 = 4;
                        break;
                    case "underline":
                        i6 = 2;
                        break;
                    case "none":
                        i6 = 1;
                        break;
                    case "blink":
                        break;
                    case "overline":
                        i6 = 3;
                        break;
                    default:
                        i6 = 0;
                        break;
                }
                p6aVar.V1 = i6;
                if (i6 != 0) {
                    p6aVar.a |= 131072;
                    return;
                }
                return;
            }
            switch (iOrdinal) {
                case 14:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains("|" + str2 + '|')) {
                            p6aVar.H1 = Boolean.valueOf(!str2.equals("none"));
                            p6aVar.a |= 16777216;
                            break;
                        }
                    }
                    break;
                case 15:
                    y6a y6aVarZ = z(str2);
                    p6aVar.b = y6aVarZ;
                    if (y6aVarZ != null) {
                        p6aVar.a |= 1;
                    }
                    break;
                case 16:
                    int i9 = "nonzero".equals(str2) ? 1 : "evenodd".equals(str2) ? 2 : 0;
                    p6aVar.R1 = i9;
                    if (i9 != 0) {
                        p6aVar.a |= 2;
                    }
                    break;
                case 17:
                    Float fY = y(str2);
                    p6aVar.c = fY;
                    if (fY != null) {
                        p6aVar.a |= 4;
                    }
                    break;
                case 18:
                    if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains("|" + str2 + '|')) {
                        w0 w0Var2 = new w0(str2);
                        Integer num = null;
                        String str3 = null;
                        int i10 = 0;
                        while (true) {
                            strK = w0Var2.K('/', false);
                            w0Var2.a0();
                            if (strK == null) {
                                break;
                            } else if (num == null || i10 == 0) {
                                if (!strK.equals(StringResourceStyler.VALUE_NORMAL) && (num != null || (num = (Integer) b8a.a.get(strK)) == null)) {
                                    if (i10 == 0) {
                                        switch (strK) {
                                            case "oblique":
                                                i10 = 3;
                                                break;
                                            case "italic":
                                                i10 = 2;
                                                break;
                                            case "normal":
                                                i10 = 1;
                                                break;
                                            default:
                                                i10 = 0;
                                                break;
                                        }
                                        if (i10 != 0) {
                                            continue;
                                        }
                                    }
                                    if (str3 == null && strK.equals("small-caps")) {
                                        str3 = strK;
                                    }
                                }
                            }
                        }
                        try {
                            b6aVarV = (b6a) a8a.a.get(strK);
                            if (b6aVarV == null) {
                                b6aVarV = v(strK);
                            }
                        } catch (SVGParseException unused) {
                            b6aVarV = null;
                        }
                        if (w0Var2.o('/')) {
                            w0Var2.a0();
                            String strJ = w0Var2.J();
                            if (strJ != null) {
                                v(strJ);
                            }
                            w0Var2.a0();
                        }
                        if (w0Var2.s()) {
                            strSubstring = null;
                        } else {
                            int i11 = w0Var2.b;
                            w0Var2.b = w0Var2.c;
                            strSubstring = ((String) w0Var2.d).substring(i11);
                        }
                        p6aVar.z1 = t(strSubstring);
                        p6aVar.A1 = b6aVarV;
                        p6aVar.B1 = Integer.valueOf(num == null ? 400 : num.intValue());
                        if (i10 == 0) {
                            i10 = 1;
                        }
                        p6aVar.U1 = i10;
                        p6aVar.a |= 122880;
                        break;
                    }
                    break;
                case 19:
                    ArrayList arrayListT = t(str2);
                    p6aVar.z1 = arrayListT;
                    if (arrayListT != null) {
                        p6aVar.a |= 8192;
                    }
                    break;
                case 20:
                    try {
                        b6a b6aVar = (b6a) a8a.a.get(str2);
                        b6aVarV2 = b6aVar == null ? v(str2) : b6aVar;
                    } catch (SVGParseException unused2) {
                        b6aVarV2 = null;
                    }
                    p6aVar.A1 = b6aVarV2;
                    if (b6aVarV2 != null) {
                        p6aVar.a |= 16384;
                    }
                    break;
                case 21:
                    Integer num2 = (Integer) b8a.a.get(str2);
                    p6aVar.B1 = num2;
                    if (num2 != null) {
                        p6aVar.a |= 32768;
                    }
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    switch (str2) {
                        case "oblique":
                            i2 = 3;
                            break;
                        case "italic":
                            i2 = 2;
                            break;
                        case "normal":
                            i2 = 1;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    p6aVar.U1 = i2;
                    if (i2 != 0) {
                        p6aVar.a |= 65536;
                    }
                    break;
                default:
                    switch (iOrdinal) {
                        case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                            switch (str2) {
                                case "optimizeQuality":
                                    i3 = 2;
                                    break;
                                case "auto":
                                    i3 = 1;
                                    break;
                                case "optimizeSpeed":
                                    i3 = 3;
                                    break;
                                default:
                                    i3 = 0;
                                    break;
                            }
                            p6aVar.a2 = i3;
                            if (i3 != 0) {
                                p6aVar.a |= 137438953472L;
                            }
                            break;
                        case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                            String strU = u(str2);
                            p6aVar.E1 = strU;
                            p6aVar.F1 = strU;
                            p6aVar.G1 = strU;
                            p6aVar.a |= 14680064;
                            break;
                        case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                            p6aVar.E1 = u(str2);
                            p6aVar.a |= 2097152;
                            break;
                        case 30:
                            p6aVar.F1 = u(str2);
                            p6aVar.a |= 4194304;
                            break;
                        case 31:
                            p6aVar.G1 = u(str2);
                            p6aVar.a |= 8388608;
                            break;
                        default:
                            switch (iOrdinal) {
                                case 62:
                                    if (str2.equals("currentColor")) {
                                        p6aVar.J1 = t5aVar;
                                    } else {
                                        try {
                                            p6aVar.J1 = q(str2);
                                        } catch (SVGParseException e2) {
                                            Log.w("SVGParser", e2.getMessage());
                                            return;
                                        }
                                    }
                                    p6aVar.a |= 67108864;
                                    break;
                                case 63:
                                    p6aVar.K1 = y(str2);
                                    p6aVar.a |= 134217728;
                                    break;
                                case 64:
                                    y6a y6aVarZ2 = z(str2);
                                    p6aVar.d = y6aVarZ2;
                                    if (y6aVarZ2 != null) {
                                        p6aVar.a |= 8;
                                    }
                                    break;
                                case 65:
                                    if (!"none".equals(str2)) {
                                        w0 w0Var3 = new w0(str2);
                                        w0Var3.a0();
                                        if (w0Var3.s() || (b6aVarH = w0Var3.H()) == null || b6aVarH.i()) {
                                            b6aVarArr = null;
                                        } else {
                                            float f = b6aVarH.a;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(b6aVarH);
                                            while (true) {
                                                if (!w0Var3.s()) {
                                                    w0Var3.Z();
                                                    b6a b6aVarH2 = w0Var3.H();
                                                    if (b6aVarH2 != null && !b6aVarH2.i()) {
                                                        arrayList.add(b6aVarH2);
                                                        f += b6aVarH2.a;
                                                    }
                                                } else if (f != 0.0f) {
                                                    b6aVarArr = (b6a[]) arrayList.toArray(new b6a[arrayList.size()]);
                                                }
                                                b6aVarArr = null;
                                            }
                                        }
                                        p6aVar.X = b6aVarArr;
                                        if (b6aVarArr != null) {
                                            p6aVar.a |= 512;
                                        }
                                    } else {
                                        p6aVar.X = null;
                                        p6aVar.a |= 512;
                                    }
                                    break;
                                case 66:
                                    p6aVar.Y = v(str2);
                                    p6aVar.a |= 1024;
                                    break;
                                case 67:
                                    if ("butt".equals(str2)) {
                                        i4 = 1;
                                    } else if ("round".equals(str2)) {
                                        i4 = 2;
                                    } else {
                                        i4 = "square".equals(str2) ? 3 : 0;
                                    }
                                    p6aVar.S1 = i4;
                                    if (i4 != 0) {
                                        p6aVar.a |= 64;
                                    }
                                    break;
                                case 68:
                                    if ("miter".equals(str2)) {
                                        i5 = 1;
                                    } else if ("round".equals(str2)) {
                                        i5 = 2;
                                    } else {
                                        i5 = "bevel".equals(str2) ? 3 : 0;
                                    }
                                    p6aVar.T1 = i5;
                                    if (i5 != 0) {
                                        p6aVar.a |= 128;
                                    }
                                    break;
                                case 69:
                                    p6aVar.g = Float.valueOf(s(str2));
                                    p6aVar.a |= 256;
                                    break;
                                case 70:
                                    Float fY2 = y(str2);
                                    p6aVar.e = fY2;
                                    if (fY2 != null) {
                                        p6aVar.a |= 16;
                                    }
                                    break;
                                case 71:
                                    p6aVar.f = v(str2);
                                    p6aVar.a |= 32;
                                    break;
                                default:
                                    switch (iOrdinal) {
                                        case 88:
                                            if (str2.equals("currentColor")) {
                                                p6aVar.P1 = t5aVar;
                                            } else {
                                                try {
                                                    p6aVar.P1 = q(str2);
                                                } catch (SVGParseException e3) {
                                                    Log.w("SVGParser", e3.getMessage());
                                                    return;
                                                }
                                            }
                                            p6aVar.a |= 8589934592L;
                                            break;
                                        case 89:
                                            p6aVar.Q1 = y(str2);
                                            p6aVar.a |= 17179869184L;
                                            break;
                                        case 90:
                                            if (str2.indexOf(124) < 0) {
                                                if ("|visible|hidden|collapse|".contains("|" + str2 + '|')) {
                                                    p6aVar.I1 = Boolean.valueOf(str2.equals("visible"));
                                                    p6aVar.a |= 33554432;
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (SVGParseException unused3) {
        }
    }

    public static int b(float f) {
        if (f < 0.0f) {
            return 0;
        }
        if (f > 255.0f) {
            return 255;
        }
        return Math.round(f);
    }

    public static int e(float f, float f2, float f3) {
        float f4 = 0.0f;
        float f5 = f % 360.0f;
        if (f < 0.0f) {
            f5 += 360.0f;
        }
        float f6 = f5 / 60.0f;
        float f7 = f2 / 100.0f;
        float f8 = f3 / 100.0f;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        } else if (f7 > 1.0f) {
            f7 = 1.0f;
        }
        if (f8 >= 0.0f) {
            f4 = f8 > 1.0f ? 1.0f : f8;
        }
        float f9 = f4 <= 0.5f ? (f7 + 1.0f) * f4 : (f4 + f7) - (f7 * f4);
        float f10 = (f4 * 2.0f) - f9;
        return b(f(f10, f9, f6 - 2.0f) * 256.0f) | (b(f(f10, f9, f6 + 2.0f) * 256.0f) << 16) | (b(f(f10, f9, f6) * 256.0f) << 8);
    }

    public static float f(float f, float f2, float f3) {
        if (f3 < 0.0f) {
            f3 += 6.0f;
        }
        if (f3 >= 6.0f) {
            f3 -= 6.0f;
        }
        if (f3 < 1.0f) {
            return hh3.c(f2, f, f3, f);
        }
        if (f3 < 3.0f) {
            return f2;
        }
        return f3 < 4.0f ? hh3.c(4.0f, f3, f2 - f, f) : f;
    }

    public static void i(r6a r6aVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iH = oe9.h(attributes, i);
            if (iH != 73) {
                switch (iH) {
                    case 52:
                        w0 w0Var = new w0(strTrim);
                        HashSet hashSet = new HashSet();
                        while (!w0Var.s()) {
                            String strJ = w0Var.J();
                            if (strJ.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                                hashSet.add(strJ.substring(35));
                            } else {
                                hashSet.add("UNSUPPORTED");
                            }
                            w0Var.a0();
                        }
                        r6aVar.d(hashSet);
                        break;
                    case 53:
                        r6aVar.h(strTrim);
                        break;
                    case 54:
                        w0 w0Var2 = new w0(strTrim);
                        HashSet hashSet2 = new HashSet();
                        while (!w0Var2.s()) {
                            hashSet2.add(w0Var2.J());
                            w0Var2.a0();
                        }
                        r6aVar.i(hashSet2);
                        break;
                    case 55:
                        ArrayList arrayListT = t(strTrim);
                        r6aVar.g(arrayListT != null ? new HashSet(arrayListT) : new HashSet(0));
                        break;
                }
            } else {
                w0 w0Var3 = new w0(strTrim);
                HashSet hashSet3 = new HashSet();
                while (!w0Var3.s()) {
                    String strJ2 = w0Var3.J();
                    int iIndexOf = strJ2.indexOf(45);
                    if (iIndexOf != -1) {
                        strJ2 = strJ2.substring(0, iIndexOf);
                    }
                    hashSet3.add(new Locale(strJ2, "", "").getLanguage());
                    w0Var3.a0();
                }
                r6aVar.j(hashSet3);
            }
        }
    }

    public static void j(v6a v6aVar, Attributes attributes) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String qName = attributes.getQName(i);
            if (qName.equals("id") || qName.equals("xml:id")) {
                v6aVar.c = attributes.getValue(i).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i).trim();
                if ("default".equals(strTrim)) {
                    v6aVar.d = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SVGParseException(ch0.i("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    v6aVar.d = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public static void k(w5a w5aVar, Attributes attributes) throws SVGParseException {
        int i;
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int iH = oe9.h(attributes, i2);
            if (iH == 23) {
                w5aVar.j = C(strTrim);
            } else if (iH != 24) {
                if (iH != 26) {
                    if (iH == 60) {
                        if (strTrim != null) {
                            try {
                                if (strTrim.equals("pad")) {
                                    i = 1;
                                } else if (strTrim.equals("reflect")) {
                                    i = 2;
                                } else if (strTrim.equals("repeat")) {
                                    i = 3;
                                } else {
                                    oq3.n("No enum constant com.caverock.androidsvg.SVG.GradientSpread.".concat(strTrim));
                                }
                                w5aVar.k = i;
                            } catch (IllegalArgumentException unused) {
                                throw new SVGParseException(oe9.m("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                            }
                        } else {
                            s16.u("Name is null");
                        }
                        i = 0;
                        w5aVar.k = i;
                    } else {
                        continue;
                    }
                } else if ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                    w5aVar.l = strTrim;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                w5aVar.i = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    lb8.l("Invalid value for attribute gradientUnits");
                    return;
                }
                w5aVar.i = Boolean.TRUE;
            }
        }
    }

    public static void l(k6a k6aVar, Attributes attributes, String str) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (d8a.a(attributes.getLocalName(i)) == d8a.b) {
                w0 w0Var = new w0(attributes.getValue(i));
                ArrayList arrayList = new ArrayList();
                w0Var.a0();
                while (!w0Var.s()) {
                    float fG = w0Var.G();
                    if (Float.isNaN(fG)) {
                        throw new SVGParseException(oe9.m("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    w0Var.Z();
                    float fG2 = w0Var.G();
                    if (Float.isNaN(fG2)) {
                        throw new SVGParseException(oe9.m("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    w0Var.Z();
                    arrayList.add(Float.valueOf(fG));
                    arrayList.add(Float.valueOf(fG2));
                }
                k6aVar.o = new float[arrayList.size()];
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    k6aVar.o[i2] = ((Float) obj).floatValue();
                    i2++;
                }
            }
        }
    }

    public static void m(v6a v6aVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            if (strTrim.length() != 0) {
                int iH = oe9.h(attributes, i);
                if (iH == 0) {
                    a aVar = new a(strTrim);
                    ArrayList arrayList = null;
                    while (!aVar.s()) {
                        String strJ = aVar.J();
                        if (strJ != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(strJ);
                            aVar.a0();
                        }
                    }
                    v6aVar.g = arrayList;
                } else if (iH != 72) {
                    p6a p6aVar = v6aVar.e;
                    if (p6aVar == null) {
                        p6aVar = new p6a();
                        v6aVar.e = p6aVar;
                    }
                    G(p6aVar, attributes.getLocalName(i), attributes.getValue(i).trim());
                } else {
                    w0 w0Var = new w0(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String strK = w0Var.K(':', false);
                        w0Var.a0();
                        if (!w0Var.o(':')) {
                            break;
                        }
                        w0Var.a0();
                        String strK2 = w0Var.K(';', true);
                        if (strK2 == null) {
                            break;
                        }
                        w0Var.a0();
                        if (w0Var.s() || w0Var.o(';')) {
                            p6a p6aVar2 = v6aVar.f;
                            if (p6aVar2 == null) {
                                p6aVar2 = new p6a();
                                v6aVar.f = p6aVar2;
                            }
                            G(p6aVar2, strK, strK2);
                            w0Var.a0();
                        }
                    }
                }
            }
        }
    }

    public static void n(k7a k7aVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iH = oe9.h(attributes, i);
            if (iH == 9) {
                k7aVar.p = w(strTrim);
            } else if (iH == 10) {
                k7aVar.q = w(strTrim);
            } else if (iH == 82) {
                k7aVar.n = w(strTrim);
            } else if (iH == 83) {
                k7aVar.o = w(strTrim);
            }
        }
    }

    public static void o(z5a z5aVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (d8a.a(attributes.getLocalName(i)) == d8a.c) {
                z5aVar.k(C(attributes.getValue(i)));
            }
        }
    }

    public static void p(b7a b7aVar, Attributes attributes) throws SVGParseException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iH = oe9.h(attributes, i);
            if (iH == 48) {
                A(b7aVar, strTrim);
            } else if (iH != 80) {
                continue;
            } else {
                w0 w0Var = new w0(strTrim);
                w0Var.a0();
                float fG = w0Var.G();
                w0Var.Z();
                float fG2 = w0Var.G();
                w0Var.Z();
                float fG3 = w0Var.G();
                w0Var.Z();
                float fG4 = w0Var.G();
                if (Float.isNaN(fG) || Float.isNaN(fG2) || Float.isNaN(fG3) || Float.isNaN(fG4)) {
                    lb8.l("Invalid viewBox definition - should have four numbers");
                    return;
                } else if (fG3 < 0.0f) {
                    lb8.l("Invalid viewBox. width cannot be negative");
                    return;
                } else {
                    if (fG4 < 0.0f) {
                        lb8.l("Invalid viewBox. height cannot be negative");
                        return;
                    }
                    b7aVar.o = new p68(fG, fG2, fG3, fG4);
                }
            }
        }
    }

    public static s5a q(String str) throws SVGParseException {
        long j;
        int i;
        if (str.charAt(0) == '#') {
            int length = str.length();
            za6 za6Var = null;
            if (1 < length) {
                long j2 = 0;
                int i2 = 1;
                while (true) {
                    if (i2 < length) {
                        char cCharAt = str.charAt(i2);
                        if (cCharAt < '0' || cCharAt > '9') {
                            if (cCharAt >= 'A' && cCharAt <= 'F') {
                                j = j2 * 16;
                                i = cCharAt - 'A';
                            } else if (cCharAt >= 'a' && cCharAt <= 'f') {
                                j = j2 * 16;
                                i = cCharAt - 'a';
                            }
                            j2 = j + ((long) i) + 10;
                        } else {
                            j2 = (j2 * 16) + ((long) (cCharAt - '0'));
                        }
                        if (j2 <= 4294967295L) {
                            i2++;
                        }
                    }
                    if (i2 != 1) {
                        za6Var = new za6(j2, i2);
                    }
                }
            }
            if (za6Var == null) {
                throw new SVGParseException("Bad hex colour value: ".concat(str));
            }
            long j3 = za6Var.b;
            int i3 = za6Var.a;
            if (i3 == 4) {
                int i4 = (int) j3;
                int i5 = i4 & 3840;
                int i6 = i4 & 240;
                int i7 = i4 & 15;
                return new s5a(i7 | (i5 << 8) | (-16777216) | (i5 << 12) | (i6 << 8) | (i6 << 4) | (i7 << 4));
            }
            if (i3 != 5) {
                if (i3 == 7) {
                    return new s5a(((int) j3) | (-16777216));
                }
                if (i3 != 9) {
                    throw new SVGParseException("Bad hex colour value: ".concat(str));
                }
                int i8 = (int) j3;
                return new s5a((i8 >>> 8) | (i8 << 24));
            }
            int i9 = (int) j3;
            int i10 = 61440 & i9;
            int i11 = i9 & 3840;
            int i12 = i9 & 240;
            int i13 = i9 & 15;
            return new s5a((i13 << 24) | (i13 << 28) | (i10 << 8) | (i10 << 4) | (i11 << 4) | i11 | i12 | (i12 >> 4));
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (zStartsWith || lowerCase.startsWith("rgb(")) {
            w0 w0Var = new w0(str.substring(zStartsWith ? 5 : 4));
            w0Var.a0();
            float fG = w0Var.G();
            if (!Float.isNaN(fG) && w0Var.o('%')) {
                fG = (fG * 256.0f) / 100.0f;
            }
            float fM = w0Var.m(fG);
            if (!Float.isNaN(fM) && w0Var.o('%')) {
                fM = (fM * 256.0f) / 100.0f;
            }
            float fM2 = w0Var.m(fM);
            if (!Float.isNaN(fM2) && w0Var.o('%')) {
                fM2 = (fM2 * 256.0f) / 100.0f;
            }
            if (!zStartsWith) {
                w0Var.a0();
                if (Float.isNaN(fM2) || !w0Var.o(')')) {
                    throw new SVGParseException("Bad rgb() colour value: ".concat(str));
                }
                return new s5a((b(fG) << 16) | (-16777216) | (b(fM) << 8) | b(fM2));
            }
            float fM3 = w0Var.m(fM2);
            w0Var.a0();
            if (Float.isNaN(fM3) || !w0Var.o(')')) {
                throw new SVGParseException("Bad rgba() colour value: ".concat(str));
            }
            return new s5a((b(fM3 * 256.0f) << 24) | (b(fG) << 16) | (b(fM) << 8) | b(fM2));
        }
        boolean zStartsWith2 = lowerCase.startsWith("hsla(");
        if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
            Integer num = (Integer) z7a.a.get(lowerCase);
            if (num != null) {
                return new s5a(num.intValue());
            }
            throw new SVGParseException("Invalid colour keyword: ".concat(lowerCase));
        }
        w0 w0Var2 = new w0(str.substring(zStartsWith2 ? 5 : 4));
        w0Var2.a0();
        float fG2 = w0Var2.G();
        float fM4 = w0Var2.m(fG2);
        if (!Float.isNaN(fM4)) {
            w0Var2.o('%');
        }
        float fM5 = w0Var2.m(fM4);
        if (!Float.isNaN(fM5)) {
            w0Var2.o('%');
        }
        if (!zStartsWith2) {
            w0Var2.a0();
            if (Float.isNaN(fM5) || !w0Var2.o(')')) {
                throw new SVGParseException("Bad hsl() colour value: ".concat(str));
            }
            return new s5a(e(fG2, fM4, fM5) | (-16777216));
        }
        float fM6 = w0Var2.m(fM5);
        w0Var2.a0();
        if (Float.isNaN(fM6) || !w0Var2.o(')')) {
            throw new SVGParseException("Bad hsla() colour value: ".concat(str));
        }
        return new s5a((b(fM6 * 256.0f) << 24) | e(fG2, fM4, fM5));
    }

    public static float r(int i, String str) throws SVGParseException {
        float fK = new td0(1).k(0, i, str);
        if (Float.isNaN(fK)) {
            throw new SVGParseException(ch0.i("Invalid float value: ", str));
        }
        return fK;
    }

    public static float s(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return r(length, str);
        }
        lb8.l("Invalid float value (empty string)");
        return 0.0f;
    }

    public static ArrayList t(String str) {
        w0 w0Var = new w0(str);
        ArrayList arrayList = null;
        do {
            String strI = w0Var.I();
            if (strI == null) {
                strI = w0Var.K(',', true);
            }
            if (strI == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strI);
            w0Var.Z();
        } while (!w0Var.s());
        return arrayList;
    }

    public static String u(String str) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static b6a v(String str) throws SVGParseException {
        int iB;
        if (str.length() == 0) {
            lb8.l("Invalid length value (empty string)");
            return null;
        }
        int length = str.length();
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            iB = 9;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                iB = oe9.B(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: ".concat(str));
            }
        } else {
            iB = 1;
        }
        try {
            return new b6a(iB, r(length, str));
        } catch (NumberFormatException e) {
            throw new SVGParseException("Invalid length value: ".concat(str), e);
        }
    }

    public static ArrayList w(String str) throws SVGParseException {
        if (str.length() == 0) {
            lb8.l("Invalid length list (empty string)");
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        w0 w0Var = new w0(str);
        w0Var.a0();
        while (!w0Var.s()) {
            float fG = w0Var.G();
            if (Float.isNaN(fG)) {
                StringBuilder sb = new StringBuilder("Invalid length list value: ");
                String str2 = (String) w0Var.d;
                int i = w0Var.b;
                while (!w0Var.s() && !w0.C(str2.charAt(w0Var.b))) {
                    w0Var.b++;
                }
                String strSubstring = str2.substring(i, w0Var.b);
                w0Var.b = i;
                sb.append(strSubstring);
                throw new SVGParseException(sb.toString());
            }
            int iL = w0Var.L();
            if (iL == 0) {
                iL = 1;
            }
            arrayList.add(new b6a(iL, fG));
            w0Var.Z();
        }
        return arrayList;
    }

    public static b6a x(w0 w0Var) {
        return w0Var.p("auto") ? new b6a(0.0f) : w0Var.H();
    }

    public static Float y(String str) {
        try {
            float fS = s(str);
            float f = 0.0f;
            if (fS < 0.0f) {
                fS = f;
            } else {
                f = 1.0f;
                if (fS > 1.0f) {
                    fS = f;
                }
            }
            return Float.valueOf(fS);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    public static y6a z(String str) {
        boolean zStartsWith = str.startsWith("url(");
        y6a y6aVarQ = s5a.c;
        t5a t5aVar = t5a.a;
        y6a y6aVar = null;
        if (!zStartsWith) {
            if (str.equals("none")) {
                return y6aVarQ;
            }
            if (str.equals("currentColor")) {
                return t5aVar;
            }
            try {
                return q(str);
            } catch (SVGParseException unused) {
                return null;
            }
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new g6a(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        if (strTrim2.length() > 0) {
            if (!strTrim2.equals("none")) {
                if (strTrim2.equals("currentColor")) {
                    y6aVarQ = t5aVar;
                } else {
                    try {
                        y6aVarQ = q(strTrim2);
                    } catch (SVGParseException unused2) {
                        y6aVarQ = null;
                    }
                }
            }
            y6aVar = y6aVarQ;
        }
        return new g6a(strTrim, y6aVar);
    }

    public void D(InputStream inputStream) throws SVGParseException {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            c8a c8aVar = new c8a(this);
            xMLReader.setContentHandler(c8aVar);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", c8aVar);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e) {
            throw new SVGParseException("Stream error", e);
        } catch (ParserConfigurationException e2) {
            throw new SVGParseException("XML parser problem", e2);
        } catch (SAXException e3) {
            throw new SVGParseException("SVG parse error", e3);
        }
    }

    public void E(InputStream inputStream) throws SVGParseException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                f8a f8aVar = new f8a();
                f8aVar.a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        J();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        w0 w0Var = new w0(xmlPullParserNewPullParser.getText());
                        String strJ = w0Var.J();
                        B(w0Var);
                        strJ.equals("xml-stylesheet");
                    } else if (eventType == 10) {
                        if (((o7a) this.e).a == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                D(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        K(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, f8aVar);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        c(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        M(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        L(xmlPullParserNewPullParser.getText());
                    }
                }
            } catch (XmlPullParserException e) {
                throw new SVGParseException("XML parser problem", e);
            }
        } catch (IOException e2) {
            throw new SVGParseException("Stream error", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0314  */
    /* JADX WARN: Code duplicated, block: B:118:0x031b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x033b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public void F(Attributes attributes) throws SVGParseException {
        int iIntValue;
        char c;
        float fG;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        char cCharAt;
        Attributes attributes2 = attributes;
        t6a t6aVar = (t6a) this.f;
        if (t6aVar == null) {
            lb8.l("Invalid document. Root element must be <svg>");
            return;
        }
        h6a h6aVar = new h6a();
        h6aVar.a = (o7a) this.e;
        h6aVar.b = t6aVar;
        j(h6aVar, attributes2);
        m(h6aVar, attributes2);
        o(h6aVar, attributes2);
        i(h6aVar, attributes2);
        byte b = 0;
        int i2 = 0;
        while (i2 < attributes2.getLength()) {
            String strTrim = attributes2.getValue(i2).trim();
            int iH = oe9.h(attributes2, i2);
            float f5 = 0.0f;
            if (iH == 13) {
                w0 w0Var = new w0(strTrim);
                w0 w0Var2 = new w0(6, b);
                w0Var2.b = b;
                w0Var2.c = b;
                w0Var2.e = new byte[8];
                w0Var2.d = new float[16];
                if (!w0Var.s() && ((iIntValue = w0Var.F().intValue()) == 77 || iIntValue == 109)) {
                    float f6 = 0.0f;
                    float f7 = 0.0f;
                    float f8 = 0.0f;
                    float f9 = 0.0f;
                    float f10 = 0.0f;
                    float f11 = 0.0f;
                    while (true) {
                        w0Var.a0();
                        float f12 = f5;
                        switch (iIntValue) {
                            case 65:
                            case 97:
                                c = 'm';
                                float fG2 = w0Var.G();
                                float fM = w0Var.m(fG2);
                                float f13 = f8;
                                float fM2 = w0Var.m(fM);
                                Boolean boolL = w0Var.l(Float.valueOf(fM2));
                                Boolean boolL2 = w0Var.l(boolL);
                                if (boolL2 == null) {
                                    fG = Float.NaN;
                                } else {
                                    w0Var.Z();
                                    fG = w0Var.G();
                                }
                                i2 = i2;
                                float f14 = fG;
                                float fM3 = w0Var.m(f14);
                                if (!Float.isNaN(fM3) && fG2 >= f12 && fM >= f12) {
                                    if (iIntValue == 97) {
                                        f = f14 + f6;
                                        fM3 += f13;
                                    } else {
                                        f = f14;
                                    }
                                    boolean zBooleanValue = boolL.booleanValue();
                                    boolean zBooleanValue2 = boolL2.booleanValue();
                                    float f15 = f;
                                    w0Var2.d(fG2, fM, fM2, zBooleanValue, zBooleanValue2, f15, fM3);
                                    f6 = f15;
                                    f7 = f6;
                                    f8 = fM3;
                                    f9 = f8;
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c && (((cCharAt = ((String) w0Var.d).charAt(i)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                }
                                break;
                            case 67:
                            case 99:
                                float fG3 = w0Var.G();
                                float fM4 = w0Var.m(fG3);
                                float fM5 = w0Var.m(fM4);
                                float fM6 = w0Var.m(fM5);
                                float fM7 = w0Var.m(fM6);
                                float fM8 = w0Var.m(fM7);
                                if (!Float.isNaN(fM8)) {
                                    if (iIntValue == 99) {
                                        fM7 += f6;
                                        fM8 += f8;
                                        fG3 += f6;
                                        fM4 += f8;
                                        fM5 += f6;
                                        fM6 += f8;
                                    }
                                    float f16 = fG3;
                                    f2 = fM5;
                                    f3 = fM8;
                                    c = 'm';
                                    f9 = fM6;
                                    float f17 = fM4;
                                    f4 = fM7;
                                    w0Var2.c(f16, f17, f2, f9, f4, f3);
                                    f7 = f2;
                                    f6 = f4;
                                    f8 = f3;
                                    i2 = i2;
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 72:
                            case 104:
                                float fG4 = w0Var.G();
                                if (!Float.isNaN(fG4)) {
                                    if (iIntValue == 104) {
                                        fG4 += f6;
                                    }
                                    f6 = fG4;
                                    w0Var2.e(f6, f8);
                                    c = 'm';
                                    f7 = f6;
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 76:
                            case 108:
                                float fG5 = w0Var.G();
                                float fM9 = w0Var.m(fG5);
                                if (!Float.isNaN(fM9)) {
                                    if (iIntValue == 108) {
                                        fG5 += f6;
                                        fM9 += f8;
                                    }
                                    f6 = fG5;
                                    f8 = fM9;
                                    w0Var2.e(f6, f8);
                                    c = 'm';
                                    f9 = f8;
                                    f7 = f6;
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 77:
                            case 109:
                                float fG6 = w0Var.G();
                                float fM10 = w0Var.m(fG6);
                                if (!Float.isNaN(fM10)) {
                                    if (iIntValue == 109 && w0Var2.b != 0) {
                                        fG6 += f6;
                                        fM10 += f8;
                                    }
                                    f6 = fG6;
                                    f8 = fM10;
                                    w0Var2.b(f6, f8);
                                    i2 = i2;
                                    f10 = f6;
                                    c = 'm';
                                    f9 = f8;
                                    f11 = f9;
                                    iIntValue = iIntValue != 109 ? 76 : 108;
                                    f7 = f10;
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 81:
                            case 113:
                                float fG7 = w0Var.G();
                                float fM11 = w0Var.m(fG7);
                                float fM12 = w0Var.m(fM11);
                                float fM13 = w0Var.m(fM12);
                                if (!Float.isNaN(fM13)) {
                                    if (iIntValue == 113) {
                                        fM12 += f6;
                                        fM13 += f8;
                                        fG7 += f6;
                                        fM11 += f8;
                                    }
                                    f6 = fM12;
                                    f8 = fM13;
                                    w0Var2.a(fG7, fM11, f6, f8);
                                    i2 = i2;
                                    c = 'm';
                                    f7 = fG7;
                                    f9 = fM11;
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 83:
                            case 115:
                                float f18 = (f6 * 2.0f) - f7;
                                float f19 = (2.0f * f8) - f9;
                                float fG8 = w0Var.G();
                                float fM14 = w0Var.m(fG8);
                                float fM15 = w0Var.m(fM14);
                                float fM16 = w0Var.m(fM15);
                                if (!Float.isNaN(fM16)) {
                                    if (iIntValue == 115) {
                                        fM15 += f6;
                                        fM16 += f8;
                                        fG8 += f6;
                                        fM14 += f8;
                                    }
                                    f2 = fG8;
                                    f9 = fM14;
                                    f3 = fM16;
                                    c = 'm';
                                    f4 = fM15;
                                    w0Var2.c(f18, f19, f2, f9, f4, f3);
                                    f7 = f2;
                                    f6 = f4;
                                    f8 = f3;
                                    i2 = i2;
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 84:
                            case 116:
                                f7 = (f6 * 2.0f) - f7;
                                f9 = (2.0f * f8) - f9;
                                float fG9 = w0Var.G();
                                float fM17 = w0Var.m(fG9);
                                if (!Float.isNaN(fM17)) {
                                    if (iIntValue == 116) {
                                        fG9 += f6;
                                        fM17 += f8;
                                    }
                                    f6 = fG9;
                                    f8 = fM17;
                                    w0Var2.a(f7, f9, f6, f8);
                                    i2 = i2;
                                    c = 'm';
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 86:
                            case 118:
                                float fG10 = w0Var.G();
                                if (!Float.isNaN(fG10)) {
                                    if (iIntValue == 118) {
                                        fG10 += f8;
                                    }
                                    f8 = fG10;
                                    w0Var2.e(f6, f8);
                                    f9 = f8;
                                    c = 'm';
                                    w0Var.Z();
                                    if (w0Var.s()) {
                                        i = w0Var.b;
                                        if (i != w0Var.c) {
                                            iIntValue = w0Var.F().intValue();
                                        }
                                        f5 = f12;
                                        i2 = i2;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i2 = i2;
                                }
                                break;
                            case 90:
                            case 122:
                                w0Var2.close();
                                f6 = f10;
                                f7 = f6;
                                f8 = f11;
                                f9 = f8;
                                c = 'm';
                                w0Var.Z();
                                if (w0Var.s()) {
                                    i = w0Var.b;
                                    if (i != w0Var.c) {
                                        iIntValue = w0Var.F().intValue();
                                    }
                                    f5 = f12;
                                    i2 = i2;
                                }
                                break;
                            default:
                                i2 = i2;
                                break;
                        }
                    }
                } else {
                    i2 = i2;
                }
                h6aVar.o = w0Var2;
            } else {
                if (iH == 43 && s(strTrim) < 0.0f) {
                    lb8.l("Invalid <path> element. pathLength cannot be negative");
                    return;
                }
                i2 = i2;
            }
            i2++;
            attributes2 = attributes;
            b = 0;
        }
        ((t6a) this.f).e(h6aVar);
    }

    public ce0 H(jj4 jj4Var, b bVar) throws ExportException {
        crf.f(bVar.M != -1);
        try {
            ce0 ce0Var = new ce0((qe0) this.h, jj4Var, bVar);
            if (Objects.equals((qe0) this.h, qe0.e)) {
                qe0 qe0Var = ce0Var.a;
                this.h = qe0Var;
                ((pe0) this.g).a(qe0Var);
                pe0 pe0Var = (pe0) this.g;
                re0 re0Var = new re0(0);
                re0Var.a = 0L;
                pe0Var.b(re0Var.b());
                LinkedHashMap linkedHashMap = mq3.a;
                synchronized (mq3.class) {
                }
            }
            ((ArrayList) this.e).add(new zd0(ce0Var));
            this.b++;
            Integer.toHexString(ce0Var.hashCode());
            LinkedHashMap linkedHashMap2 = mq3.a;
            synchronized (mq3.class) {
            }
            return ce0Var;
        } catch (AudioProcessor$UnhandledAudioFormatException e) {
            throw ExportException.b(e, "Error while registering input " + ((ArrayList) this.e).size());
        }
    }

    public void I() {
        ArrayList arrayList = (ArrayList) this.e;
        yd0 yd0Var = new yd0(0);
        Iterator it = arrayList.iterator();
        it.getClass();
        uh6 uh6Var = new uh6(it, yd0Var);
        while (uh6Var.hasNext()) {
            ce0 ce0Var = ((zd0) uh6Var.next()).a;
            crf.q(!ce0Var.m);
            ce0Var.g.j();
            ce0Var.h.j();
            ce0Var.d.clear();
            ce0Var.b.clear();
            ce0Var.c.clear();
            ce0Var.m = true;
            Integer.toHexString(ce0Var.hashCode());
            LinkedHashMap linkedHashMap = mq3.a;
            synchronized (mq3.class) {
            }
        }
        ((ArrayList) this.e).clear();
        wr3 wr3Var = (wr3) this.f;
        wr3Var.a.clear();
        wr3Var.b = 0;
        qe0 qe0Var = qe0.e;
        wr3Var.c = qe0Var;
        wr3Var.d = -1;
        wr3Var.e = new s61[0];
        wr3Var.f = -9223372036854775807L;
        wr3Var.g = -1L;
        wr3Var.h = 0L;
        wr3Var.i = Long.MAX_VALUE;
        wr3Var.j = 0L;
        wr3Var.k = false;
        mq3.a();
        ((pe0) this.g).j();
        this.b = 0;
        this.i = te0.a;
        this.h = qe0Var;
        this.d = false;
        mq3.a();
    }

    public void J() {
        o7a o7aVar = new o7a();
        o7aVar.a = null;
        o7aVar.b = new v51(0);
        o7aVar.c = new HashMap();
        this.e = o7aVar;
    }

    public void K(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        boolean z;
        if (this.a) {
            this.b++;
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            e8a e8aVar = (e8a) e8a.e.get(str2.length() > 0 ? str2 : str3);
            if (e8aVar == null) {
                e8aVar = e8a.d;
            }
            int i = 0;
            switch (e8aVar.ordinal()) {
                case 0:
                    q6a q6aVar = new q6a();
                    q6aVar.a = (o7a) this.e;
                    q6aVar.b = (t6a) this.f;
                    j(q6aVar, attributes);
                    m(q6aVar, attributes);
                    i(q6aVar, attributes);
                    p(q6aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim = attributes.getValue(i).trim();
                        int iH = oe9.h(attributes, i);
                        if (iH == 25) {
                            b6a b6aVarV = v(strTrim);
                            q6aVar.s = b6aVarV;
                            if (b6aVarV.i()) {
                                lb8.l("Invalid <svg> element. height cannot be negative");
                                return;
                            }
                        } else if (iH != 79) {
                            switch (iH) {
                                case 81:
                                    b6a b6aVarV2 = v(strTrim);
                                    q6aVar.r = b6aVarV2;
                                    if (b6aVarV2.i()) {
                                        lb8.l("Invalid <svg> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    q6aVar.p = v(strTrim);
                                    break;
                                case 83:
                                    q6aVar.q = v(strTrim);
                                    break;
                            }
                        } else {
                            continue;
                        }
                        i++;
                    }
                    t6a t6aVar = (t6a) this.f;
                    if (t6aVar == null) {
                        ((o7a) this.e).a = q6aVar;
                    } else {
                        t6aVar.e(q6aVar);
                    }
                    this.f = q6aVar;
                    return;
                case 1:
                case 7:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    y5a y5aVar = new y5a();
                    y5aVar.a = (o7a) this.e;
                    y5aVar.b = (t6a) this.f;
                    j(y5aVar, attributes);
                    m(y5aVar, attributes);
                    o(y5aVar, attributes);
                    i(y5aVar, attributes);
                    ((t6a) this.f).e(y5aVar);
                    this.f = y5aVar;
                    return;
                case 2:
                    t6a t6aVar2 = (t6a) this.f;
                    if (t6aVar2 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    q5a q5aVar = new q5a();
                    q5aVar.a = (o7a) this.e;
                    q5aVar.b = t6aVar2;
                    j(q5aVar, attributes);
                    m(q5aVar, attributes);
                    o(q5aVar, attributes);
                    i(q5aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim2 = attributes.getValue(i).trim();
                        int iH2 = oe9.h(attributes, i);
                        if (iH2 == 6) {
                            q5aVar.o = v(strTrim2);
                        } else if (iH2 == 7) {
                            q5aVar.p = v(strTrim2);
                        } else if (iH2 != 49) {
                            continue;
                        } else {
                            b6a b6aVarV3 = v(strTrim2);
                            q5aVar.q = b6aVarV3;
                            if (b6aVarV3.i()) {
                                lb8.l("Invalid <circle> element. r cannot be negative");
                                return;
                            }
                        }
                        i++;
                    }
                    ((t6a) this.f).e(q5aVar);
                    return;
                case 3:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    r5a r5aVar = new r5a();
                    r5aVar.a = (o7a) this.e;
                    r5aVar.b = (t6a) this.f;
                    j(r5aVar, attributes);
                    m(r5aVar, attributes);
                    o(r5aVar, attributes);
                    i(r5aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim3 = attributes.getValue(i).trim();
                        if (oe9.h(attributes, i) == 3) {
                            if ("objectBoundingBox".equals(strTrim3)) {
                                r5aVar.o = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim3)) {
                                    lb8.l("Invalid value for attribute clipPathUnits");
                                    return;
                                }
                                r5aVar.o = Boolean.TRUE;
                            }
                        }
                        i++;
                    }
                    ((t6a) this.f).e(r5aVar);
                    this.f = r5aVar;
                    return;
                case 4:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    u5a u5aVar = new u5a();
                    u5aVar.a = (o7a) this.e;
                    u5aVar.b = (t6a) this.f;
                    j(u5aVar, attributes);
                    m(u5aVar, attributes);
                    o(u5aVar, attributes);
                    ((t6a) this.f).e(u5aVar);
                    this.f = u5aVar;
                    return;
                case 5:
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    this.c = true;
                    this.g = e8aVar;
                    return;
                case 6:
                    t6a t6aVar3 = (t6a) this.f;
                    if (t6aVar3 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    v5a v5aVar = new v5a();
                    v5aVar.a = (o7a) this.e;
                    v5aVar.b = t6aVar3;
                    j(v5aVar, attributes);
                    m(v5aVar, attributes);
                    o(v5aVar, attributes);
                    i(v5aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim4 = attributes.getValue(i).trim();
                        int iH3 = oe9.h(attributes, i);
                        if (iH3 == 6) {
                            v5aVar.o = v(strTrim4);
                        } else if (iH3 == 7) {
                            v5aVar.p = v(strTrim4);
                        } else if (iH3 == 56) {
                            b6a b6aVarV4 = v(strTrim4);
                            v5aVar.q = b6aVarV4;
                            if (b6aVarV4.i()) {
                                lb8.l("Invalid <ellipse> element. rx cannot be negative");
                                return;
                            }
                        } else if (iH3 != 57) {
                            continue;
                        } else {
                            b6a b6aVarV5 = v(strTrim4);
                            v5aVar.r = b6aVarV5;
                            if (b6aVarV5.i()) {
                                lb8.l("Invalid <ellipse> element. ry cannot be negative");
                                return;
                            }
                        }
                        i++;
                    }
                    ((t6a) this.f).e(v5aVar);
                    return;
                case 8:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    a6a a6aVar = new a6a();
                    a6aVar.a = (o7a) this.e;
                    a6aVar.b = (t6a) this.f;
                    j(a6aVar, attributes);
                    m(a6aVar, attributes);
                    o(a6aVar, attributes);
                    i(a6aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim5 = attributes.getValue(i).trim();
                        int iH4 = oe9.h(attributes, i);
                        if (iH4 == 25) {
                            b6a b6aVarV6 = v(strTrim5);
                            a6aVar.s = b6aVarV6;
                            if (b6aVarV6.i()) {
                                lb8.l("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (iH4 != 26) {
                            if (iH4 != 48) {
                                switch (iH4) {
                                    case 81:
                                        b6a b6aVarV7 = v(strTrim5);
                                        a6aVar.r = b6aVarV7;
                                        if (b6aVarV7.i()) {
                                            lb8.l("Invalid <use> element. width cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                    case 82:
                                        a6aVar.p = v(strTrim5);
                                        break;
                                    case 83:
                                        a6aVar.q = v(strTrim5);
                                        break;
                                }
                            } else {
                                A(a6aVar, strTrim5);
                            }
                        } else if ("".equals(attributes.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                            a6aVar.o = strTrim5;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(a6aVar);
                    this.f = a6aVar;
                    return;
                case 9:
                    t6a t6aVar4 = (t6a) this.f;
                    if (t6aVar4 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    c6a c6aVar = new c6a();
                    c6aVar.a = (o7a) this.e;
                    c6aVar.b = t6aVar4;
                    j(c6aVar, attributes);
                    m(c6aVar, attributes);
                    o(c6aVar, attributes);
                    i(c6aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim6 = attributes.getValue(i).trim();
                        switch (oe9.h(attributes, i)) {
                            case 84:
                                c6aVar.o = v(strTrim6);
                                break;
                            case 85:
                                c6aVar.p = v(strTrim6);
                                break;
                            case 86:
                                c6aVar.q = v(strTrim6);
                                break;
                            case 87:
                                c6aVar.r = v(strTrim6);
                                break;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(c6aVar);
                    return;
                case 10:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    w6a w6aVar = new w6a();
                    w6aVar.a = (o7a) this.e;
                    w6aVar.b = (t6a) this.f;
                    j(w6aVar, attributes);
                    m(w6aVar, attributes);
                    k(w6aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim7 = attributes.getValue(i).trim();
                        switch (oe9.h(attributes, i)) {
                            case 84:
                                w6aVar.m = v(strTrim7);
                                break;
                            case 85:
                                w6aVar.n = v(strTrim7);
                                break;
                            case 86:
                                w6aVar.o = v(strTrim7);
                                break;
                            case 87:
                                w6aVar.p = v(strTrim7);
                                break;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(w6aVar);
                    this.f = w6aVar;
                    return;
                case 11:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    d6a d6aVar = new d6a();
                    d6aVar.a = (o7a) this.e;
                    d6aVar.b = (t6a) this.f;
                    j(d6aVar, attributes);
                    m(d6aVar, attributes);
                    i(d6aVar, attributes);
                    p(d6aVar, attributes);
                    for (int i2 = 0; i2 < attributes.getLength(); i2++) {
                        String strTrim8 = attributes.getValue(i2).trim();
                        int iH5 = oe9.h(attributes, i2);
                        if (iH5 != 41) {
                            if (iH5 == 50) {
                                d6aVar.q = v(strTrim8);
                            } else if (iH5 != 51) {
                                switch (iH5) {
                                    case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                                        b6a b6aVarV8 = v(strTrim8);
                                        d6aVar.t = b6aVarV8;
                                        if (b6aVarV8.i()) {
                                            lb8.l("Invalid <marker> element. markerHeight cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                    case 33:
                                        if ("strokeWidth".equals(strTrim8)) {
                                            d6aVar.p = false;
                                        } else {
                                            if (!"userSpaceOnUse".equals(strTrim8)) {
                                                lb8.l("Invalid value for attribute markerUnits");
                                                return;
                                            }
                                            d6aVar.p = true;
                                        }
                                        break;
                                    case 34:
                                        b6a b6aVarV9 = v(strTrim8);
                                        d6aVar.s = b6aVarV9;
                                        if (b6aVarV9.i()) {
                                            lb8.l("Invalid <marker> element. markerWidth cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                }
                            } else {
                                d6aVar.r = v(strTrim8);
                            }
                        } else if ("auto".equals(strTrim8)) {
                            d6aVar.u = Float.valueOf(Float.NaN);
                        } else {
                            d6aVar.u = Float.valueOf(s(strTrim8));
                        }
                    }
                    ((t6a) this.f).e(d6aVar);
                    this.f = d6aVar;
                    return;
                case 12:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    e6a e6aVar = new e6a();
                    e6aVar.a = (o7a) this.e;
                    e6aVar.b = (t6a) this.f;
                    j(e6aVar, attributes);
                    m(e6aVar, attributes);
                    i(e6aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim9 = attributes.getValue(i).trim();
                        int iH6 = oe9.h(attributes, i);
                        if (iH6 == 25) {
                            b6a b6aVarV10 = v(strTrim9);
                            e6aVar.q = b6aVarV10;
                            if (b6aVarV10.i()) {
                                lb8.l("Invalid <mask> element. height cannot be negative");
                                return;
                            }
                        } else if (iH6 != 36) {
                            if (iH6 != 37) {
                                switch (iH6) {
                                    case 81:
                                        b6a b6aVarV11 = v(strTrim9);
                                        e6aVar.p = b6aVarV11;
                                        if (b6aVarV11.i()) {
                                            lb8.l("Invalid <mask> element. width cannot be negative");
                                            return;
                                        }
                                        break;
                                        break;
                                    case 82:
                                        v(strTrim9);
                                        break;
                                    case 83:
                                        v(strTrim9);
                                        break;
                                }
                            } else if ("objectBoundingBox".equals(strTrim9)) {
                                e6aVar.n = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim9)) {
                                    lb8.l("Invalid value for attribute maskUnits");
                                    return;
                                }
                                e6aVar.n = Boolean.TRUE;
                            }
                        } else if ("objectBoundingBox".equals(strTrim9)) {
                            e6aVar.o = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim9)) {
                                lb8.l("Invalid value for attribute maskContentUnits");
                                return;
                            }
                            e6aVar.o = Boolean.TRUE;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(e6aVar);
                    this.f = e6aVar;
                    return;
                case 13:
                    F(attributes);
                    return;
                case 14:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    j6a j6aVar = new j6a();
                    j6aVar.a = (o7a) this.e;
                    j6aVar.b = (t6a) this.f;
                    j(j6aVar, attributes);
                    m(j6aVar, attributes);
                    i(j6aVar, attributes);
                    p(j6aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim10 = attributes.getValue(i).trim();
                        int iH7 = oe9.h(attributes, i);
                        if (iH7 == 25) {
                            b6a b6aVarV12 = v(strTrim10);
                            j6aVar.v = b6aVarV12;
                            if (b6aVarV12.i()) {
                                lb8.l("Invalid <pattern> element. height cannot be negative");
                                return;
                            }
                        } else if (iH7 != 26) {
                            switch (iH7) {
                                case 44:
                                    if ("objectBoundingBox".equals(strTrim10)) {
                                        j6aVar.q = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim10)) {
                                            lb8.l("Invalid value for attribute patternContentUnits");
                                            return;
                                        }
                                        j6aVar.q = Boolean.TRUE;
                                    }
                                    break;
                                case 45:
                                    j6aVar.r = C(strTrim10);
                                    break;
                                case 46:
                                    if ("objectBoundingBox".equals(strTrim10)) {
                                        j6aVar.p = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim10)) {
                                            lb8.l("Invalid value for attribute patternUnits");
                                            return;
                                        }
                                        j6aVar.p = Boolean.TRUE;
                                    }
                                    break;
                                default:
                                    switch (iH7) {
                                        case 81:
                                            b6a b6aVarV13 = v(strTrim10);
                                            j6aVar.u = b6aVarV13;
                                            if (b6aVarV13.i()) {
                                                lb8.l("Invalid <pattern> element. width cannot be negative");
                                                return;
                                            }
                                            break;
                                            break;
                                        case 82:
                                            j6aVar.s = v(strTrim10);
                                            break;
                                        case 83:
                                            j6aVar.t = v(strTrim10);
                                            break;
                                    }
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                            j6aVar.w = strTrim10;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(j6aVar);
                    this.f = j6aVar;
                    return;
                case 15:
                    t6a t6aVar5 = (t6a) this.f;
                    if (t6aVar5 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    l6a l6aVar = new l6a();
                    l6aVar.a = (o7a) this.e;
                    l6aVar.b = t6aVar5;
                    j(l6aVar, attributes);
                    m(l6aVar, attributes);
                    o(l6aVar, attributes);
                    i(l6aVar, attributes);
                    l(l6aVar, attributes, "polygon");
                    ((t6a) this.f).e(l6aVar);
                    return;
                case 16:
                    t6a t6aVar6 = (t6a) this.f;
                    if (t6aVar6 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    k6a k6aVar = new k6a();
                    k6aVar.a = (o7a) this.e;
                    k6aVar.b = t6aVar6;
                    j(k6aVar, attributes);
                    m(k6aVar, attributes);
                    o(k6aVar, attributes);
                    i(k6aVar, attributes);
                    l(k6aVar, attributes, "polyline");
                    ((t6a) this.f).e(k6aVar);
                    return;
                case 17:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    a7a a7aVar = new a7a();
                    a7aVar.a = (o7a) this.e;
                    a7aVar.b = (t6a) this.f;
                    j(a7aVar, attributes);
                    m(a7aVar, attributes);
                    k(a7aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim11 = attributes.getValue(i).trim();
                        int iH8 = oe9.h(attributes, i);
                        if (iH8 == 6) {
                            a7aVar.m = v(strTrim11);
                        } else if (iH8 == 7) {
                            a7aVar.n = v(strTrim11);
                        } else if (iH8 == 11) {
                            a7aVar.p = v(strTrim11);
                        } else if (iH8 == 12) {
                            a7aVar.q = v(strTrim11);
                        } else if (iH8 != 49) {
                            continue;
                        } else {
                            b6a b6aVarV14 = v(strTrim11);
                            a7aVar.o = b6aVarV14;
                            if (b6aVarV14.i()) {
                                lb8.l("Invalid <radialGradient> element. r cannot be negative");
                                return;
                            }
                        }
                        i++;
                    }
                    ((t6a) this.f).e(a7aVar);
                    this.f = a7aVar;
                    return;
                case 18:
                    t6a t6aVar7 = (t6a) this.f;
                    if (t6aVar7 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    m6a m6aVar = new m6a();
                    m6aVar.a = (o7a) this.e;
                    m6aVar.b = t6aVar7;
                    j(m6aVar, attributes);
                    m(m6aVar, attributes);
                    o(m6aVar, attributes);
                    i(m6aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim12 = attributes.getValue(i).trim();
                        int iH9 = oe9.h(attributes, i);
                        if (iH9 == 25) {
                            b6a b6aVarV15 = v(strTrim12);
                            m6aVar.r = b6aVarV15;
                            if (b6aVarV15.i()) {
                                lb8.l("Invalid <rect> element. height cannot be negative");
                                return;
                            }
                        } else if (iH9 == 56) {
                            b6a b6aVarV16 = v(strTrim12);
                            m6aVar.s = b6aVarV16;
                            if (b6aVarV16.i()) {
                                lb8.l("Invalid <rect> element. rx cannot be negative");
                                return;
                            }
                        } else if (iH9 != 57) {
                            switch (iH9) {
                                case 81:
                                    b6a b6aVarV17 = v(strTrim12);
                                    m6aVar.q = b6aVarV17;
                                    if (b6aVarV17.i()) {
                                        lb8.l("Invalid <rect> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    m6aVar.o = v(strTrim12);
                                    break;
                                case 83:
                                    m6aVar.p = v(strTrim12);
                                    break;
                            }
                        } else {
                            b6a b6aVarV18 = v(strTrim12);
                            m6aVar.t = b6aVarV18;
                            if (b6aVarV18.i()) {
                                lb8.l("Invalid <rect> element. ry cannot be negative");
                                return;
                            }
                        }
                        i++;
                    }
                    ((t6a) this.f).e(m6aVar);
                    return;
                case 19:
                    t6a t6aVar8 = (t6a) this.f;
                    if (t6aVar8 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    n6a n6aVar = new n6a();
                    n6aVar.a = (o7a) this.e;
                    n6aVar.b = t6aVar8;
                    j(n6aVar, attributes);
                    m(n6aVar, attributes);
                    ((t6a) this.f).e(n6aVar);
                    this.f = n6aVar;
                    return;
                case 20:
                    t6a t6aVar9 = (t6a) this.f;
                    if (t6aVar9 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(t6aVar9 instanceof w5a)) {
                        lb8.l("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
                        return;
                    }
                    o6a o6aVar = new o6a();
                    o6aVar.a = (o7a) this.e;
                    o6aVar.b = t6aVar9;
                    j(o6aVar, attributes);
                    m(o6aVar, attributes);
                    for (int i3 = 0; i3 < attributes.getLength(); i3++) {
                        String strTrim13 = attributes.getValue(i3).trim();
                        if (oe9.h(attributes, i3) == 39) {
                            if (strTrim13.length() == 0) {
                                lb8.l("Invalid offset value in <stop> (empty string)");
                                return;
                            }
                            int length = strTrim13.length();
                            if (strTrim13.charAt(strTrim13.length() - 1) == '%') {
                                length--;
                                z = true;
                            } else {
                                z = false;
                            }
                            try {
                                float fR = r(length, strTrim13);
                                float f = 100.0f;
                                if (z) {
                                    fR /= 100.0f;
                                }
                                if (fR < 0.0f) {
                                    f = 0.0f;
                                } else if (fR <= 100.0f) {
                                    f = fR;
                                }
                                o6aVar.h = Float.valueOf(f);
                            } catch (NumberFormatException e) {
                                throw new SVGParseException("Invalid offset value in <stop>: ".concat(strTrim13), e);
                            }
                        }
                    }
                    ((t6a) this.f).e(o6aVar);
                    this.f = o6aVar;
                    return;
                case 21:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    String str4 = "all";
                    boolean zEquals = true;
                    for (int i4 = 0; i4 < attributes.getLength(); i4++) {
                        String strTrim14 = attributes.getValue(i4).trim();
                        int iH10 = oe9.h(attributes, i4);
                        if (iH10 == 38) {
                            str4 = strTrim14;
                        } else if (iH10 == 77) {
                            zEquals = strTrim14.equals("text/css");
                        }
                    }
                    if (zEquals) {
                        a aVar = new a(str4);
                        aVar.a0();
                        ArrayList arrayListC = com.caverock.androidsvg.b.c(aVar);
                        int size = arrayListC.size();
                        while (i < size) {
                            Object obj = arrayListC.get(i);
                            i++;
                            m51 m51Var = (m51) obj;
                            if (m51Var == m51.a || m51Var == m51.b) {
                                this.d = true;
                                return;
                            }
                        }
                    }
                    this.a = true;
                    this.b = 1;
                    return;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    c7a c7aVar = new c7a();
                    c7aVar.a = (o7a) this.e;
                    c7aVar.b = (t6a) this.f;
                    j(c7aVar, attributes);
                    m(c7aVar, attributes);
                    o(c7aVar, attributes);
                    i(c7aVar, attributes);
                    ((t6a) this.f).e(c7aVar);
                    this.f = c7aVar;
                    return;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    d7a d7aVar = new d7a();
                    d7aVar.a = (o7a) this.e;
                    d7aVar.b = (t6a) this.f;
                    j(d7aVar, attributes);
                    m(d7aVar, attributes);
                    i(d7aVar, attributes);
                    p(d7aVar, attributes);
                    ((t6a) this.f).e(d7aVar);
                    this.f = d7aVar;
                    return;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    g7a g7aVar = new g7a();
                    g7aVar.a = (o7a) this.e;
                    g7aVar.b = (t6a) this.f;
                    j(g7aVar, attributes);
                    m(g7aVar, attributes);
                    o(g7aVar, attributes);
                    i(g7aVar, attributes);
                    n(g7aVar, attributes);
                    ((t6a) this.f).e(g7aVar);
                    this.f = g7aVar;
                    return;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    j7a j7aVar = new j7a();
                    j7aVar.a = (o7a) this.e;
                    j7aVar.b = (t6a) this.f;
                    j(j7aVar, attributes);
                    m(j7aVar, attributes);
                    i(j7aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim15 = attributes.getValue(i).trim();
                        int iH11 = oe9.h(attributes, i);
                        if (iH11 != 26) {
                            if (iH11 == 61) {
                                j7aVar.o = v(strTrim15);
                            }
                        } else if ("".equals(attributes.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                            j7aVar.n = strTrim15;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(j7aVar);
                    this.f = j7aVar;
                    t6a t6aVar10 = j7aVar.b;
                    if (t6aVar10 instanceof g7a) {
                        j7aVar.p = (g7a) t6aVar10;
                        return;
                    } else {
                        j7aVar.p = ((h7a) t6aVar10).c();
                        return;
                    }
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    t6a t6aVar11 = (t6a) this.f;
                    if (t6aVar11 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(t6aVar11 instanceof i7a)) {
                        lb8.l("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
                        return;
                    }
                    e7a e7aVar = new e7a();
                    e7aVar.a = (o7a) this.e;
                    e7aVar.b = (t6a) this.f;
                    j(e7aVar, attributes);
                    m(e7aVar, attributes);
                    i(e7aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim16 = attributes.getValue(i).trim();
                        if (oe9.h(attributes, i) == 26 && ("".equals(attributes.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i)))) {
                            e7aVar.n = strTrim16;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(e7aVar);
                    t6a t6aVar12 = e7aVar.b;
                    if (t6aVar12 instanceof g7a) {
                        e7aVar.o = (g7a) t6aVar12;
                        return;
                    } else {
                        e7aVar.o = ((h7a) t6aVar12).c();
                        return;
                    }
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    t6a t6aVar13 = (t6a) this.f;
                    if (t6aVar13 == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(t6aVar13 instanceof i7a)) {
                        lb8.l("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
                        return;
                    }
                    f7a f7aVar = new f7a();
                    f7aVar.a = (o7a) this.e;
                    f7aVar.b = (t6a) this.f;
                    j(f7aVar, attributes);
                    m(f7aVar, attributes);
                    i(f7aVar, attributes);
                    n(f7aVar, attributes);
                    ((t6a) this.f).e(f7aVar);
                    this.f = f7aVar;
                    t6a t6aVar14 = f7aVar.b;
                    if (t6aVar14 instanceof g7a) {
                        f7aVar.r = (g7a) t6aVar14;
                        return;
                    } else {
                        f7aVar.r = ((h7a) t6aVar14).c();
                        return;
                    }
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    m7a m7aVar = new m7a();
                    m7aVar.a = (o7a) this.e;
                    m7aVar.b = (t6a) this.f;
                    j(m7aVar, attributes);
                    m(m7aVar, attributes);
                    o(m7aVar, attributes);
                    i(m7aVar, attributes);
                    while (i < attributes.getLength()) {
                        String strTrim17 = attributes.getValue(i).trim();
                        int iH12 = oe9.h(attributes, i);
                        if (iH12 == 25) {
                            b6a b6aVarV19 = v(strTrim17);
                            m7aVar.s = b6aVarV19;
                            if (b6aVarV19.i()) {
                                lb8.l("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (iH12 != 26) {
                            switch (iH12) {
                                case 81:
                                    b6a b6aVarV20 = v(strTrim17);
                                    m7aVar.r = b6aVarV20;
                                    if (b6aVarV20.i()) {
                                        lb8.l("Invalid <use> element. width cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                                case 82:
                                    m7aVar.p = v(strTrim17);
                                    break;
                                case 83:
                                    m7aVar.q = v(strTrim17);
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                            m7aVar.o = strTrim17;
                        }
                        i++;
                    }
                    ((t6a) this.f).e(m7aVar);
                    this.f = m7aVar;
                    return;
                case 30:
                    if (((t6a) this.f) == null) {
                        lb8.l("Invalid document. Root element must be <svg>");
                        return;
                    }
                    n7a n7aVar = new n7a();
                    n7aVar.a = (o7a) this.e;
                    n7aVar.b = (t6a) this.f;
                    j(n7aVar, attributes);
                    i(n7aVar, attributes);
                    p(n7aVar, attributes);
                    ((t6a) this.f).e(n7aVar);
                    this.f = n7aVar;
                    return;
                default:
                    this.a = true;
                    this.b = 1;
                    return;
            }
        }
    }

    public void L(String str) {
        if (this.a) {
            return;
        }
        if (this.c) {
            StringBuilder sb = (StringBuilder) this.h;
            if (sb == null) {
                sb = new StringBuilder(str.length());
                this.h = sb;
            }
            sb.append(str);
            return;
        }
        if (!this.d) {
            if (((t6a) this.f) instanceof i7a) {
                a(str);
            }
        } else {
            StringBuilder sb2 = (StringBuilder) this.i;
            if (sb2 == null) {
                sb2 = new StringBuilder(str.length());
                this.i = sb2;
            }
            sb2.append(str);
        }
    }

    public void M(char[] cArr, int i, int i2) {
        if (this.a) {
            return;
        }
        if (this.c) {
            StringBuilder sb = (StringBuilder) this.h;
            if (sb == null) {
                sb = new StringBuilder(i2);
                this.h = sb;
            }
            sb.append(cArr, i, i2);
            return;
        }
        if (!this.d) {
            if (((t6a) this.f) instanceof i7a) {
                a(new String(cArr, i, i2));
            }
        } else {
            StringBuilder sb2 = (StringBuilder) this.i;
            if (sb2 == null) {
                sb2 = new StringBuilder(i2);
                this.i = sb2;
            }
            sb2.append(cArr, i, i2);
        }
    }

    public void a(String str) {
        s6a s6aVar = (s6a) ((t6a) this.f);
        int size = s6aVar.i.size();
        x6a x6aVar = size == 0 ? null : (x6a) s6aVar.i.get(size - 1);
        if (x6aVar instanceof l7a) {
            l7a l7aVar = (l7a) x6aVar;
            l7aVar.c = ch0.l(new StringBuilder(), l7aVar.c, str);
        } else {
            t6a t6aVar = (t6a) this.f;
            l7a l7aVar2 = new l7a();
            l7aVar2.c = str;
            t6aVar.e(l7aVar2);
        }
    }

    public void c(String str, String str2, String str3) {
        if (this.a) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.a = false;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            e8a e8aVar = (e8a) e8a.e.get(str2);
            if (e8aVar == null) {
                e8aVar = e8a.d;
            }
            switch (e8aVar.ordinal()) {
                case 0:
                case 3:
                case 4:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 14:
                case 17:
                case 19:
                case 20:
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case 30:
                    this.f = ((x6a) ((t6a) this.f)).b;
                    break;
                case 5:
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    this.c = false;
                    if (((StringBuilder) this.h) != null) {
                        e8a e8aVar2 = (e8a) this.g;
                        if (e8aVar2 == e8a.c || e8aVar2 == e8a.a) {
                            ((o7a) this.e).getClass();
                        }
                        ((StringBuilder) this.h).setLength(0);
                    }
                    break;
                case 21:
                    StringBuilder sb = (StringBuilder) this.i;
                    if (sb != null) {
                        this.d = false;
                        String string = sb.toString();
                        com.caverock.androidsvg.b bVar = new com.caverock.androidsvg.b(1);
                        o7a o7aVar = (o7a) this.e;
                        a aVar = new a(string);
                        aVar.a0();
                        o7aVar.b.b(bVar.e(aVar));
                        ((StringBuilder) this.i).setLength(0);
                    }
                    break;
            }
        }
    }

    public ByteBuffer d() throws ExportException {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2;
        wr3 wr3Var = (wr3) this.f;
        boolean z3 = false;
        if (this.c) {
            z = true;
        } else {
            if (!this.a) {
                try {
                    wr3Var.d((qe0) this.h);
                    this.a = true;
                } catch (AudioProcessor$UnhandledAudioFormatException e) {
                    throw ExportException.b(e, "Error while configuring mixer");
                }
            }
            this.c = true;
            ListIterator listIterator = ((ArrayList) this.e).listIterator();
            while (listIterator.hasNext()) {
                zd0 zd0Var = (zd0) listIterator.next();
                if (zd0Var.b == -1) {
                    ce0 ce0Var = zd0Var.a;
                    if (ce0Var.m) {
                        listIterator.remove();
                        this.b--;
                    } else {
                        try {
                            ce0Var.i();
                            long j = ce0Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.c = false;
                            } else if (j == Long.MIN_VALUE) {
                                zd0Var.b = Integer.MIN_VALUE;
                                this.b--;
                            } else {
                                zd0Var.b = wr3Var.a(ce0Var.a, j);
                            }
                        } catch (AudioProcessor$UnhandledAudioFormatException e2) {
                            throw ExportException.b(e2, "Unhandled format while adding source " + zd0Var.b);
                        }
                    }
                }
            }
            z = this.c;
        }
        if (!z) {
            return te0.a;
        }
        if (!((wr3) this.f).e()) {
            ListIterator listIterator2 = ((ArrayList) this.e).listIterator();
            while (listIterator2.hasNext()) {
                zd0 zd0Var2 = (zd0) listIterator2.next();
                int i = zd0Var2.b;
                wr3 wr3Var2 = (wr3) this.f;
                wr3Var2.c();
                boolean z4 = wr3Var2.a.indexOfKey(i) >= 0;
                ce0 ce0Var2 = zd0Var2.a;
                if (!z4) {
                    z2 = ce0Var2.m;
                } else if (ce0Var2.n()) {
                    wr3 wr3Var3 = (wr3) this.f;
                    wr3Var3.c();
                    long j2 = wr3Var3.j;
                    SparseArray sparseArray = wr3Var3.a;
                    String str = mmc.a;
                    crf.o("Source not found.", sparseArray.indexOfKey(i) >= 0);
                    wr3Var3.j = Math.max(j2, ((vr3) sparseArray.get(i)).a);
                    wr3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = mq3.a;
                    synchronized (mq3.class) {
                    }
                    if (!wr3Var3.k && wr3Var3.e()) {
                        mq3.a();
                        wr3Var3.k = true;
                    }
                    zd0Var2.b = Integer.MIN_VALUE;
                    this.b--;
                    z2 = ce0Var2.m;
                } else {
                    z2 = false;
                }
                if (z2) {
                    listIterator2.remove();
                }
            }
            ArrayList arrayList = (ArrayList) this.e;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                zd0 zd0Var3 = (zd0) obj;
                int i3 = zd0Var3.b;
                try {
                    ((wr3) this.f).f(i3, zd0Var3.a.i());
                } catch (AudioProcessor$UnhandledAudioFormatException e3) {
                    throw ExportException.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
                }
            }
        }
        if (!((ByteBuffer) this.i).hasRemaining()) {
            wr3 wr3Var4 = (wr3) this.f;
            wr3Var4.c();
            if (wr3Var4.e()) {
                byteBuffer = te0.a;
            } else {
                long jMin = wr3Var4.i;
                if (wr3Var4.a.size() == 0) {
                    jMin = Math.min(jMin, wr3Var4.j);
                }
                for (int i4 = 0; i4 < wr3Var4.a.size(); i4++) {
                    jMin = Math.min(jMin, ((vr3) wr3Var4.a.valueAt(i4)).a);
                }
                if (jMin <= wr3Var4.h) {
                    byteBuffer = te0.a;
                } else {
                    s61 s61Var = wr3Var4.e[0];
                    long jMin2 = Math.min(jMin, s61Var.b);
                    ByteBuffer byteBufferDuplicate = ((ByteBuffer) s61Var.c).duplicate();
                    byteBufferDuplicate.position(((int) (wr3Var4.h - s61Var.a)) * wr3Var4.c.d).limit(((int) (jMin2 - s61Var.a)) * wr3Var4.c.d);
                    ByteBuffer byteBufferOrder = byteBufferDuplicate.slice().order(ByteOrder.nativeOrder());
                    if (jMin2 == s61Var.b) {
                        s61[] s61VarArr = wr3Var4.e;
                        s61 s61Var2 = s61VarArr[1];
                        s61VarArr[0] = s61Var2;
                        s61VarArr[1] = wr3Var4.b(s61Var2.b);
                    }
                    wr3Var4.h = jMin2;
                    wr3Var4.g = Math.min(wr3Var4.i, jMin2 + ((long) wr3Var4.d));
                    byteBufferOrder.remaining();
                    LinkedHashMap linkedHashMap2 = mq3.a;
                    synchronized (mq3.class) {
                    }
                    if (!wr3Var4.k && wr3Var4.e()) {
                        mq3.a();
                        wr3Var4.k = true;
                    }
                    byteBuffer = byteBufferOrder;
                }
            }
            this.i = byteBuffer;
        }
        ByteBuffer byteBufferD = (ByteBuffer) this.i;
        if (((pe0) this.g).f()) {
            if (!((ByteBuffer) this.i).hasRemaining() && this.b == 0 && ((wr3) this.f).e()) {
                z3 = true;
            }
            pe0 pe0Var = (pe0) this.g;
            if (z3) {
                pe0Var.h();
            } else {
                pe0Var.i((ByteBuffer) this.i);
            }
            byteBufferD = ((pe0) this.g).d();
        }
        byteBufferD.position();
        byteBufferD.remaining();
        LinkedHashMap linkedHashMap3 = mq3.a;
        synchronized (mq3.class) {
        }
        if (g() && !this.d) {
            mq3.a();
            this.d = true;
        }
        return byteBufferD;
    }

    public boolean g() {
        boolean zE = !((ByteBuffer) this.i).hasRemaining() && this.b == 0 && ((wr3) this.f).e();
        pe0 pe0Var = (pe0) this.g;
        if (pe0Var.f()) {
            zE = pe0Var.e();
        }
        if (zE && !this.d) {
            mq3.a();
            this.d = true;
        }
        return zE;
    }

    public o7a h(InputStream inputStream) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            E(inputStream);
            return (o7a) this.e;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }
}
