package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class at4 {
    public static final String[] G;
    public static final int[] H;
    public static final byte[] I;
    public static final xs4 J;
    public static final xs4[][] K;
    public static final xs4[] L;
    public static final HashMap[] M;
    public static final HashMap[] N;
    public static final Set O;
    public static final HashMap P;
    public static final Charset Q;
    public static final byte[] R;
    public static final byte[] S;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final boolean e;
    public final HashMap[] f;
    public final HashSet g;
    public ByteOrder h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public int m;
    public ws4 n;
    public static final boolean o = Log.isLoggable("ExifInterface", 3);
    public static final List p = Arrays.asList(1, 6, 3, 8);
    public static final List q = Arrays.asList(2, 7, 4, 5);
    public static final int[] r = {8, 8, 8};
    public static final int[] s = {8};
    public static final byte[] t = {-1, -40, -1};
    public static final byte[] u = {102, 116, 121, 112};
    public static final byte[] v = {109, 105, 102, 49};
    public static final byte[] w = {104, 101, 105, 99};
    public static final byte[] x = {97, 118, 105, 102};
    public static final byte[] y = {97, 118, 105, 115};
    public static final byte[] z = {79, 76, 89, 77, 80, 0};
    public static final byte[] A = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] B = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] C = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    public static final byte[] D = {82, 73, 70, 70};
    public static final byte[] E = {87, 69, 66, 80};
    public static final byte[] F = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        G = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        H = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        I = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        xs4[] xs4VarArr = {new xs4("NewSubfileType", 254, 4), new xs4("SubfileType", 255, 4), new xs4("ImageWidth", 256, 3, 4), new xs4("ImageLength", 257, 3, 4), new xs4("BitsPerSample", 258, 3), new xs4("Compression", 259, 3), new xs4("PhotometricInterpretation", 262, 3), new xs4("ImageDescription", 270, 2), new xs4("Make", 271, 2), new xs4("Model", 272, 2), new xs4("StripOffsets", 273, 3, 4), new xs4("Orientation", 274, 3), new xs4("SamplesPerPixel", 277, 3), new xs4("RowsPerStrip", 278, 3, 4), new xs4("StripByteCounts", 279, 3, 4), new xs4("XResolution", 282, 5), new xs4("YResolution", 283, 5), new xs4("PlanarConfiguration", 284, 3), new xs4("ResolutionUnit", 296, 3), new xs4("TransferFunction", 301, 3), new xs4("Software", 305, 2), new xs4("DateTime", 306, 2), new xs4("Artist", 315, 2), new xs4("WhitePoint", 318, 5), new xs4("PrimaryChromaticities", 319, 5), new xs4("SubIFDPointer", 330, 4), new xs4("JPEGInterchangeFormat", 513, 4), new xs4("JPEGInterchangeFormatLength", 514, 4), new xs4("YCbCrCoefficients", 529, 5), new xs4("YCbCrSubSampling", 530, 3), new xs4("YCbCrPositioning", 531, 3), new xs4("ReferenceBlackWhite", 532, 5), new xs4("Copyright", 33432, 2), new xs4("ExifIFDPointer", 34665, 4), new xs4("GPSInfoIFDPointer", 34853, 4), new xs4("SensorTopBorder", 4, 4), new xs4("SensorLeftBorder", 5, 4), new xs4("SensorBottomBorder", 6, 4), new xs4("SensorRightBorder", 7, 4), new xs4("ISO", 23, 3), new xs4("JpgFromRaw", 46, 7), new xs4("Xmp", 700, 1)};
        xs4[] xs4VarArr2 = {new xs4("ExposureTime", 33434, 5), new xs4("FNumber", 33437, 5), new xs4("ExposureProgram", 34850, 3), new xs4("SpectralSensitivity", 34852, 2), new xs4("PhotographicSensitivity", 34855, 3), new xs4("OECF", 34856, 7), new xs4("SensitivityType", 34864, 3), new xs4("StandardOutputSensitivity", 34865, 4), new xs4("RecommendedExposureIndex", 34866, 4), new xs4("ISOSpeed", 34867, 4), new xs4("ISOSpeedLatitudeyyy", 34868, 4), new xs4("ISOSpeedLatitudezzz", 34869, 4), new xs4("ExifVersion", 36864, 2), new xs4("DateTimeOriginal", 36867, 2), new xs4("DateTimeDigitized", 36868, 2), new xs4("OffsetTime", 36880, 2), new xs4("OffsetTimeOriginal", 36881, 2), new xs4("OffsetTimeDigitized", 36882, 2), new xs4("ComponentsConfiguration", 37121, 7), new xs4("CompressedBitsPerPixel", 37122, 5), new xs4("ShutterSpeedValue", 37377, 10), new xs4("ApertureValue", 37378, 5), new xs4("BrightnessValue", 37379, 10), new xs4("ExposureBiasValue", 37380, 10), new xs4("MaxApertureValue", 37381, 5), new xs4("SubjectDistance", 37382, 5), new xs4("MeteringMode", 37383, 3), new xs4("LightSource", 37384, 3), new xs4("Flash", 37385, 3), new xs4("FocalLength", 37386, 5), new xs4("SubjectArea", 37396, 3), new xs4("MakerNote", 37500, 7), new xs4("UserComment", 37510, 7), new xs4("SubSecTime", 37520, 2), new xs4("SubSecTimeOriginal", 37521, 2), new xs4("SubSecTimeDigitized", 37522, 2), new xs4("FlashpixVersion", 40960, 7), new xs4("ColorSpace", 40961, 3), new xs4("PixelXDimension", 40962, 3, 4), new xs4("PixelYDimension", 40963, 3, 4), new xs4("RelatedSoundFile", 40964, 2), new xs4("InteroperabilityIFDPointer", 40965, 4), new xs4("FlashEnergy", 41483, 5), new xs4("SpatialFrequencyResponse", 41484, 7), new xs4("FocalPlaneXResolution", 41486, 5), new xs4("FocalPlaneYResolution", 41487, 5), new xs4("FocalPlaneResolutionUnit", 41488, 3), new xs4("SubjectLocation", 41492, 3), new xs4("ExposureIndex", 41493, 5), new xs4("SensingMethod", 41495, 3), new xs4("FileSource", 41728, 7), new xs4("SceneType", 41729, 7), new xs4("CFAPattern", 41730, 7), new xs4("CustomRendered", 41985, 3), new xs4("ExposureMode", 41986, 3), new xs4("WhiteBalance", 41987, 3), new xs4("DigitalZoomRatio", 41988, 5), new xs4("FocalLengthIn35mmFilm", 41989, 3), new xs4("SceneCaptureType", 41990, 3), new xs4("GainControl", 41991, 3), new xs4("Contrast", 41992, 3), new xs4("Saturation", 41993, 3), new xs4("Sharpness", 41994, 3), new xs4("DeviceSettingDescription", 41995, 7), new xs4("SubjectDistanceRange", 41996, 3), new xs4("ImageUniqueID", 42016, 2), new xs4("CameraOwnerName", 42032, 2), new xs4("BodySerialNumber", 42033, 2), new xs4("LensSpecification", 42034, 5), new xs4("LensMake", 42035, 2), new xs4("LensModel", 42036, 2), new xs4("Gamma", 42240, 5), new xs4("DNGVersion", 50706, 1), new xs4("DefaultCropSize", 50720, 3, 4)};
        xs4[] xs4VarArr3 = {new xs4("GPSVersionID", 0, 1), new xs4("GPSLatitudeRef", 1, 2), new xs4("GPSLatitude", 2, 5, 10), new xs4("GPSLongitudeRef", 3, 2), new xs4("GPSLongitude", 4, 5, 10), new xs4("GPSAltitudeRef", 5, 1), new xs4("GPSAltitude", 6, 5), new xs4("GPSTimeStamp", 7, 5), new xs4("GPSSatellites", 8, 2), new xs4("GPSStatus", 9, 2), new xs4("GPSMeasureMode", 10, 2), new xs4("GPSDOP", 11, 5), new xs4("GPSSpeedRef", 12, 2), new xs4("GPSSpeed", 13, 5), new xs4("GPSTrackRef", 14, 2), new xs4("GPSTrack", 15, 5), new xs4("GPSImgDirectionRef", 16, 2), new xs4("GPSImgDirection", 17, 5), new xs4("GPSMapDatum", 18, 2), new xs4("GPSDestLatitudeRef", 19, 2), new xs4("GPSDestLatitude", 20, 5), new xs4("GPSDestLongitudeRef", 21, 2), new xs4("GPSDestLongitude", 22, 5), new xs4("GPSDestBearingRef", 23, 2), new xs4("GPSDestBearing", 24, 5), new xs4("GPSDestDistanceRef", 25, 2), new xs4("GPSDestDistance", 26, 5), new xs4("GPSProcessingMethod", 27, 7), new xs4("GPSAreaInformation", 28, 7), new xs4("GPSDateStamp", 29, 2), new xs4("GPSDifferential", 30, 3), new xs4("GPSHPositioningError", 31, 5)};
        xs4[] xs4VarArr4 = {new xs4("InteroperabilityIndex", 1, 2)};
        xs4[] xs4VarArr5 = {new xs4("NewSubfileType", 254, 4), new xs4("SubfileType", 255, 4), new xs4("ThumbnailImageWidth", 256, 3, 4), new xs4("ThumbnailImageLength", 257, 3, 4), new xs4("BitsPerSample", 258, 3), new xs4("Compression", 259, 3), new xs4("PhotometricInterpretation", 262, 3), new xs4("ImageDescription", 270, 2), new xs4("Make", 271, 2), new xs4("Model", 272, 2), new xs4("StripOffsets", 273, 3, 4), new xs4("ThumbnailOrientation", 274, 3), new xs4("SamplesPerPixel", 277, 3), new xs4("RowsPerStrip", 278, 3, 4), new xs4("StripByteCounts", 279, 3, 4), new xs4("XResolution", 282, 5), new xs4("YResolution", 283, 5), new xs4("PlanarConfiguration", 284, 3), new xs4("ResolutionUnit", 296, 3), new xs4("TransferFunction", 301, 3), new xs4("Software", 305, 2), new xs4("DateTime", 306, 2), new xs4("Artist", 315, 2), new xs4("WhitePoint", 318, 5), new xs4("PrimaryChromaticities", 319, 5), new xs4("SubIFDPointer", 330, 4), new xs4("JPEGInterchangeFormat", 513, 4), new xs4("JPEGInterchangeFormatLength", 514, 4), new xs4("YCbCrCoefficients", 529, 5), new xs4("YCbCrSubSampling", 530, 3), new xs4("YCbCrPositioning", 531, 3), new xs4("ReferenceBlackWhite", 532, 5), new xs4("Copyright", 33432, 2), new xs4("ExifIFDPointer", 34665, 4), new xs4("GPSInfoIFDPointer", 34853, 4), new xs4("DNGVersion", 50706, 1), new xs4("DefaultCropSize", 50720, 3, 4)};
        J = new xs4("StripOffsets", 273, 3);
        K = new xs4[][]{xs4VarArr, xs4VarArr2, xs4VarArr3, xs4VarArr4, xs4VarArr5, xs4VarArr, new xs4[]{new xs4("ThumbnailImage", 256, 7), new xs4("CameraSettingsIFDPointer", 8224, 4), new xs4("ImageProcessingIFDPointer", 8256, 4)}, new xs4[]{new xs4("PreviewImageStart", 257, 4), new xs4("PreviewImageLength", 258, 4)}, new xs4[]{new xs4("AspectFrame", 4371, 3)}, new xs4[]{new xs4("ColorSpace", 55, 3)}};
        L = new xs4[]{new xs4("SubIFDPointer", 330, 4), new xs4("ExifIFDPointer", 34665, 4), new xs4("GPSInfoIFDPointer", 34853, 4), new xs4("InteroperabilityIFDPointer", 40965, 4), new xs4("CameraSettingsIFDPointer", 8224, 1), new xs4("ImageProcessingIFDPointer", 8256, 1)};
        M = new HashMap[10];
        N = new HashMap[10];
        O = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        P = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        Q = charsetForName;
        R = "Exif\u0000\u0000".getBytes(charsetForName);
        S = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            xs4[][] xs4VarArr6 = K;
            if (i >= xs4VarArr6.length) {
                HashMap map = P;
                xs4[] xs4VarArr7 = L;
                map.put(Integer.valueOf(xs4VarArr7[0].a), 5);
                map.put(Integer.valueOf(xs4VarArr7[1].a), 1);
                map.put(Integer.valueOf(xs4VarArr7[2].a), 2);
                map.put(Integer.valueOf(xs4VarArr7[3].a), 3);
                map.put(Integer.valueOf(xs4VarArr7[4].a), 7);
                map.put(Integer.valueOf(xs4VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            M[i] = new HashMap();
            N[i] = new HashMap();
            for (xs4 xs4Var : xs4VarArr6[i]) {
                M[i].put(Integer.valueOf(xs4Var.a), xs4Var);
                N[i].put(xs4Var.b, xs4Var);
            }
            i++;
        }
    }

    public at4(InputStream inputStream) throws IOException {
        xs4[][] xs4VarArr = K;
        this.f = new HashMap[xs4VarArr.length];
        this.g = new HashSet(xs4VarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.e = false;
        boolean z2 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z3 = o;
        if (z2) {
            this.c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z3) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.c = null;
                this.b = null;
            }
        } else {
            this.c = null;
            this.b = null;
        }
        boolean z4 = this.e;
        for (int i = 0; i < xs4VarArr.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z3) {
                        s();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e) {
                if (z3) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z3) {
                    return;
                }
            }
        }
        if (!z4) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = h(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.d;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            vs4 vs4Var = new vs4(inputStream);
            int i3 = this.d;
            if (i3 == 4) {
                g(vs4Var, 0, 0);
            } else if (i3 == 13) {
                j(vs4Var);
            } else if (i3 == 9) {
                k(vs4Var);
            } else if (i3 == 14) {
                o(vs4Var);
            }
        } else {
            zs4 zs4Var = new zs4(inputStream);
            if (z4) {
                if (!n(zs4Var)) {
                    a();
                    if (!z3) {
                        return;
                    }
                }
                s();
            }
            int i4 = this.d;
            if (i4 == 12 || i4 == 15) {
                f(zs4Var, i4);
            } else if (i4 == 7) {
                i(zs4Var);
            } else if (i4 == 10) {
                m(zs4Var);
            } else {
                l(zs4Var);
            }
            zs4Var.c(this.j);
            x(zs4Var);
        }
        a();
        if (!z3) {
            return;
        }
        s();
    }

    public static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d2 / 60.0d) + d;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            s16.t(e);
            return 0.0d;
        }
    }

    public static ByteOrder t(vs4 vs4Var) throws IOException {
        short s2 = vs4Var.readShort();
        boolean z2 = o;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 != 19789) {
            ms4.p(Integer.toHexString(s2), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void A() {
        y(0, 5);
        y(0, 4);
        y(5, 4);
        HashMap[] mapArr = this.f;
        ws4 ws4Var = (ws4) mapArr[1].get("PixelXDimension");
        ws4 ws4Var2 = (ws4) mapArr[1].get("PixelYDimension");
        if (ws4Var != null && ws4Var2 != null) {
            mapArr[0].put("ImageWidth", ws4Var);
            mapArr[0].put("ImageLength", ws4Var2);
        }
        if (mapArr[4].isEmpty() && q(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!q(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        w(0, "ThumbnailOrientation", "Orientation");
        w(0, "ThumbnailImageLength", "ImageLength");
        w(0, "ThumbnailImageWidth", "ImageWidth");
        w(5, "ThumbnailOrientation", "Orientation");
        w(5, "ThumbnailImageLength", "ImageLength");
        w(5, "ThumbnailImageWidth", "ImageWidth");
        w(4, "Orientation", "ThumbnailOrientation");
        w(4, "ImageLength", "ThumbnailImageLength");
        w(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void a() {
        String strC = c("DateTimeOriginal");
        HashMap[] mapArr = this.f;
        if (strC != null && c("DateTime") == null) {
            mapArr[0].put("DateTime", ws4.a(strC));
        }
        if (c("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", ws4.b(0L, this.h));
        }
        if (c("ImageLength") == null) {
            mapArr[0].put("ImageLength", ws4.b(0L, this.h));
        }
        if (c("Orientation") == null) {
            mapArr[0].put("Orientation", ws4.b(0L, this.h));
        }
        if (c("LightSource") == null) {
            mapArr[1].put("LightSource", ws4.b(0L, this.h));
        }
    }

    public final String c(String str) {
        if (str == null) {
            s16.u("tag shouldn't be null");
            return null;
        }
        ws4 ws4VarE = e(str);
        if (ws4VarE != null) {
            int i = ws4VarE.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                ys4[] ys4VarArr = (ys4[]) ws4VarE.h(this.h);
                if (ys4VarArr == null || ys4VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(ys4VarArr));
                    return null;
                }
                ys4 ys4Var = ys4VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (ys4Var.a / ys4Var.b));
                ys4 ys4Var2 = ys4VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (ys4Var2.a / ys4Var2.b));
                ys4 ys4Var3 = ys4VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (ys4Var3.a / ys4Var3.b)));
            }
            boolean zContains = O.contains(str);
            ByteOrder byteOrder = this.h;
            if (!zContains) {
                return ws4VarE.g(byteOrder);
            }
            try {
                return Double.toString(ws4VarE.e(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int d(int i, String str) {
        ws4 ws4VarE = e(str);
        if (ws4VarE != null) {
            try {
                return ws4VarE.f(this.h);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public final ws4 e(String str) {
        ws4 ws4Var;
        int i;
        ws4 ws4Var2;
        if (str == null) {
            s16.u("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (o) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.d) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (ws4Var2 = this.n) != null)) {
            return ws4Var2;
        }
        for (int i2 = 0; i2 < K.length; i2++) {
            ws4 ws4Var3 = (ws4) this.f[i2].get(str);
            if (ws4Var3 != null) {
                return ws4Var3;
            }
        }
        if (!"Xmp".equals(str) || (ws4Var = this.n) == null) {
            return null;
        }
        return ws4Var;
    }

    public final void f(zs4 zs4Var, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        if (i == 15 && Build.VERSION.SDK_INT < 31) {
            g8a.r("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new us4(zs4Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", ws4.d(Integer.parseInt(strExtractMetadata), this.h));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", ws4.d(Integer.parseInt(strExtractMetadata3), this.h));
                }
                if (strExtractMetadata2 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata2);
                    if (i3 == 90) {
                        i2 = 6;
                    } else if (i3 != 180) {
                        i2 = i3 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", ws4.d(i2, this.h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata4);
                    int i5 = Integer.parseInt(strExtractMetadata5);
                    if (i5 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    zs4Var.c(i4);
                    byte[] bArr = new byte[6];
                    zs4Var.readFully(bArr);
                    int i6 = i4 + 6;
                    int i7 = i5 - 6;
                    if (!Arrays.equals(bArr, R)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i7];
                    zs4Var.readFully(bArr2);
                    this.j = i6;
                    u(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i8 = Integer.parseInt(strExtractMetadata8);
                    int i9 = Integer.parseInt(strExtractMetadata9);
                    long j = i8;
                    zs4Var.c(j);
                    byte[] bArr3 = new byte[i9];
                    zs4Var.readFully(bArr3);
                    this.n = new ws4(j, bArr3, 1, i9);
                }
                if (o) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00af A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[LOOP:0: B:10:0x0033->B:56:0x014b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a4. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00a7. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void g(defpackage.vs4 r20, int r21, int r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at4.g(vs4, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01a5  */
    public final int h(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        vs4 vs4Var;
        int i2;
        vs4 vs4Var2;
        int i3;
        int i4;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = t;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr[i6] != bytes[i6]) {
                        vs4 vs4Var3 = null;
                        try {
                            vs4Var = new vs4(bArr);
                            try {
                                try {
                                    long j2 = vs4Var.readInt();
                                    byte[] bArr3 = new byte[4];
                                    vs4Var.readFully(bArr3);
                                    if (Arrays.equals(bArr3, u)) {
                                        if (j2 == 1) {
                                            j2 = vs4Var.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                            }
                                            vs4Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            vs4Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        vs4Var.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, v)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, w)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, x) || Arrays.equals(bArr4, y)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    vs4Var.close();
                                                                    i2 = 12;
                                                                } else if (z4) {
                                                                    vs4Var.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (o) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (vs4Var != null) {
                                                                    vs4Var.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        vs4Var.close();
                                                        i2 = i;
                                                    }
                                                } else {
                                                    i = 0;
                                                }
                                                vs4Var.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        vs4Var.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                vs4Var3 = vs4Var;
                                if (vs4Var3 != null) {
                                    vs4Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            vs4Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (vs4Var3 != null) {
                                vs4Var3.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            vs4Var2 = new vs4(bArr);
                            try {
                                ByteOrder byteOrderT = t(vs4Var2);
                                this.h = byteOrderT;
                                vs4Var2.c = byteOrderT;
                                short s2 = vs4Var2.readShort();
                                i3 = (s2 == 20306 || s2 == 21330) ? 1 : i;
                                vs4Var2.close();
                            } catch (Exception unused2) {
                                if (vs4Var2 != null) {
                                    vs4Var2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                vs4Var3 = vs4Var2;
                                if (vs4Var3 != null) {
                                    vs4Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            vs4Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            vs4 vs4Var4 = new vs4(bArr);
                            try {
                                ByteOrder byteOrderT2 = t(vs4Var4);
                                this.h = byteOrderT2;
                                vs4Var4.c = byteOrderT2;
                                i4 = vs4Var4.readShort() != 85 ? i : 1;
                                vs4Var4.close();
                            } catch (Exception unused4) {
                                vs4Var3 = vs4Var4;
                                if (vs4Var3 != null) {
                                    vs4Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                vs4Var3 = vs4Var4;
                                if (vs4Var3 != null) {
                                    vs4Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = B;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = D;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = E;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void i(zs4 zs4Var) throws IOException {
        int i;
        int i2;
        l(zs4Var);
        HashMap[] mapArr = this.f;
        ws4 ws4Var = (ws4) mapArr[1].get("MakerNote");
        if (ws4Var != null) {
            zs4 zs4Var2 = new zs4(ws4Var.d);
            zs4Var2.c = this.h;
            byte[] bArr = z;
            byte[] bArr2 = new byte[bArr.length];
            zs4Var2.readFully(bArr2);
            zs4Var2.c(0L);
            byte[] bArr3 = A;
            byte[] bArr4 = new byte[bArr3.length];
            zs4Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                zs4Var2.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                zs4Var2.c(12L);
            }
            v(zs4Var2, 6);
            ws4 ws4Var2 = (ws4) mapArr[7].get("PreviewImageStart");
            ws4 ws4Var3 = (ws4) mapArr[7].get("PreviewImageLength");
            if (ws4Var2 != null && ws4Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", ws4Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", ws4Var3);
            }
            ws4 ws4Var4 = (ws4) mapArr[8].get("AspectFrame");
            if (ws4Var4 != null) {
                int[] iArr = (int[]) ws4Var4.h(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                ws4 ws4VarD = ws4.d(i5, this.h);
                ws4 ws4VarD2 = ws4.d(i6, this.h);
                mapArr[0].put("ImageWidth", ws4VarD);
                mapArr[0].put("ImageLength", ws4VarD2);
            }
        }
    }

    public final void j(vs4 vs4Var) throws IOException {
        if (o) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + vs4Var);
        }
        vs4Var.c = ByteOrder.BIG_ENDIAN;
        int i = vs4Var.b;
        vs4Var.a(B.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                return;
            }
            try {
                int i2 = vs4Var.readInt();
                int i3 = vs4Var.readInt();
                int i4 = vs4Var.b;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z2) {
                    this.j = i6;
                    byte[] bArr = new byte[i2];
                    vs4Var.readFully(bArr);
                    int i7 = vs4Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    u(bArr, 0);
                    A();
                    x(new vs4(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = C;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        vs4Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = vs4Var.b - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            vs4Var.readFully(bArr4);
                            this.n = new ws4(i8, bArr4, 1, i9);
                            z3 = true;
                        }
                    }
                }
                vs4Var.a(i5 - vs4Var.b);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void k(vs4 vs4Var) throws IOException {
        boolean z2 = o;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + vs4Var);
        }
        vs4Var.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        vs4Var.readFully(bArr);
        vs4Var.readFully(bArr2);
        vs4Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        vs4Var.a(i - vs4Var.b);
        vs4Var.readFully(bArr4);
        g(new vs4(bArr4), i, 5);
        vs4Var.a(i3 - vs4Var.b);
        vs4Var.c = ByteOrder.BIG_ENDIAN;
        int i4 = vs4Var.readInt();
        if (z2) {
            ih1.p(i4, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = vs4Var.readUnsignedShort();
            int unsignedShort2 = vs4Var.readUnsignedShort();
            if (unsignedShort == J.a) {
                short s2 = vs4Var.readShort();
                short s3 = vs4Var.readShort();
                ws4 ws4VarD = ws4.d(s2, this.h);
                ws4 ws4VarD2 = ws4.d(s3, this.h);
                HashMap[] mapArr = this.f;
                mapArr[0].put("ImageLength", ws4VarD);
                mapArr[0].put("ImageWidth", ws4VarD2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            vs4Var.a(unsignedShort2);
        }
    }

    public final void l(zs4 zs4Var) throws IOException {
        r(zs4Var);
        v(zs4Var, 0);
        z(zs4Var, 0);
        z(zs4Var, 5);
        z(zs4Var, 4);
        A();
        if (this.d == 8) {
            HashMap[] mapArr = this.f;
            ws4 ws4Var = (ws4) mapArr[1].get("MakerNote");
            if (ws4Var != null) {
                zs4 zs4Var2 = new zs4(ws4Var.d);
                zs4Var2.c = this.h;
                zs4Var2.a(6);
                v(zs4Var2, 9);
                ws4 ws4Var2 = (ws4) mapArr[9].get("ColorSpace");
                if (ws4Var2 != null) {
                    mapArr[1].put("ColorSpace", ws4Var2);
                }
            }
        }
    }

    public final void m(zs4 zs4Var) throws IOException {
        if (o) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + zs4Var);
        }
        l(zs4Var);
        HashMap[] mapArr = this.f;
        ws4 ws4Var = (ws4) mapArr[0].get("JpgFromRaw");
        if (ws4Var != null) {
            g(new vs4(ws4Var.d), (int) ws4Var.c, 5);
        }
        ws4 ws4Var2 = (ws4) mapArr[0].get("ISO");
        ws4 ws4Var3 = (ws4) mapArr[1].get("PhotographicSensitivity");
        if (ws4Var2 == null || ws4Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", ws4Var2);
    }

    public final boolean n(zs4 zs4Var) throws IOException {
        byte[] bArr = R;
        byte[] bArr2 = new byte[bArr.length];
        zs4Var.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i2 = zs4Var.a.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.j = bArr.length;
                u(bArrCopyOf2, 0);
                return true;
            }
            i += i2;
            zs4Var.b += i2;
        }
    }

    public final void o(vs4 vs4Var) throws IOException {
        if (o) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + vs4Var);
        }
        vs4Var.c = ByteOrder.LITTLE_ENDIAN;
        vs4Var.a(D.length);
        int i = vs4Var.readInt() + 8;
        byte[] bArr = E;
        vs4Var.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                vs4Var.readFully(bArr2);
                int i2 = vs4Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(F, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    vs4Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = R;
                    if (crf.u(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.j = i3;
                    u(bArrCopyOfRange, 0);
                    x(new vs4(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                vs4Var.a(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void p(vs4 vs4Var, HashMap map) {
        ws4 ws4Var = (ws4) map.get("JPEGInterchangeFormat");
        ws4 ws4Var2 = (ws4) map.get("JPEGInterchangeFormatLength");
        if (ws4Var == null || ws4Var2 == null) {
            return;
        }
        int iF = ws4Var.f(this.h);
        int iF2 = ws4Var2.f(this.h);
        if (this.d == 7) {
            iF += this.k;
        }
        if (iF > 0 && iF2 > 0 && this.a == null && this.c == null && this.b == null) {
            vs4Var.a(iF);
            vs4Var.readFully(new byte[iF2]);
        }
        if (o) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iF + ", length: " + iF2);
        }
    }

    public final boolean q(HashMap map) {
        ws4 ws4Var = (ws4) map.get("ImageLength");
        ws4 ws4Var2 = (ws4) map.get("ImageWidth");
        if (ws4Var == null || ws4Var2 == null) {
            return false;
        }
        return ws4Var.f(this.h) <= 512 && ws4Var2.f(this.h) <= 512;
    }

    public final void r(zs4 zs4Var) throws IOException {
        ByteOrder byteOrderT = t(zs4Var);
        this.h = byteOrderT;
        zs4Var.c = byteOrderT;
        int unsignedShort = zs4Var.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            ms4.p(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = zs4Var.readInt();
        if (i2 < 8) {
            ms4.o(oe9.j(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            zs4Var.a(i3);
        }
    }

    public final void s() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbM = px3.m(i, "The size of tag group[", "]: ");
            sbM.append(mapArr[i].size());
            Log.d("ExifInterface", sbM.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                ws4 ws4Var = (ws4) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + ws4Var.toString() + ", tagValue: '" + ws4Var.g(this.h) + "'");
            }
            i++;
        }
    }

    public final void u(byte[] bArr, int i) throws IOException {
        zs4 zs4Var = new zs4(bArr);
        r(zs4Var);
        v(zs4Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:114:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x021d  */
    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0263  */
    /* JADX WARN: Code duplicated, block: B:131:0x0281  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:136:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x0131  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:81:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    /* JADX WARN: Code duplicated, block: B:89:0x019a  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ce  */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x0263, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01ad, please report this as an issue */
    public final void v(zs4 zs4Var, int i) {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        String str2;
        int unsignedShort;
        long j5;
        String strH;
        int i3;
        int i4 = zs4Var.b;
        int i5 = zs4Var.e;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.g;
        hashSet2.add(numValueOf);
        short s2 = zs4Var.readShort();
        String str3 = "ExifInterface";
        boolean z3 = o;
        if (z3) {
            ih1.p(s2, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            mapArr = this.f;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = zs4Var.readUnsignedShort();
            int unsignedShort3 = zs4Var.readUnsignedShort();
            int i6 = zs4Var.readInt();
            long j6 = ((long) zs4Var.b) + 4;
            short s4 = s2;
            xs4 xs4Var = (xs4) M[i].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d(str3, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), xs4Var != null ? xs4Var.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (xs4Var != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = H;
                    if (unsignedShort3 < iArr.length) {
                        int i7 = xs4Var.c;
                        if (i7 == 7 || unsignedShort3 == 7 || i7 == unsignedShort3 || (i2 = xs4Var.d) == unsignedShort3 || (((i7 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i7 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i7 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i7;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3 != 0) {
                                    ih1.p(i6, "Skip the tag entry since the number of components is invalid: ", str3);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3 != 0) {
                            Log.d(str3, "Skip the tag entry since data format (" + G[unsignedShort3] + ") is unexpected for tag: " + xs4Var.b);
                        }
                    }
                    if (z2) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = zs4Var.readInt();
                            if (z3 != 0) {
                                ih1.p(i3, "seek to data offset: ", str3);
                            }
                            if (this.d == 7) {
                                if ("MakerNote".equals(xs4Var.b)) {
                                    this.k = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(xs4Var.b)) {
                                    this.l = i3;
                                    this.m = i6;
                                    ws4 ws4VarD = ws4.d(6, this.h);
                                    ws4 ws4VarB = ws4.b(this.l, this.h);
                                    ws4 ws4VarB2 = ws4.b(this.m, this.h);
                                    mapArr[4].put("Compression", ws4VarD);
                                    mapArr[4].put("JPEGInterchangeFormat", ws4VarB);
                                    mapArr[4].put("JPEGInterchangeFormatLength", ws4VarB2);
                                }
                            }
                            zs4Var.c(i3);
                        } else {
                            j3 = j3;
                            xs4Var = xs4Var;
                        }
                        num = (Integer) P.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) zs4Var.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = zs4Var.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = zs4Var.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z3 != 0) {
                                    Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), xs4Var.b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strH = strH + " (total length: " + i5 + ")";
                                        }
                                        Log.d(str3, strH);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        zs4Var.c(j5);
                                        v(zs4Var, num.intValue());
                                    } else if (z3 != 0) {
                                        Log.d(str3, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                zs4Var.c(j3);
                                str = str3;
                            } else {
                                unsignedShort = zs4Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3 != 0) {
                                Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), xs4Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strH = strH + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strH);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strH = strH + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strH);
                                }
                            }
                            zs4Var.c(j3);
                            str = str3;
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i8 = zs4Var.b + this.j;
                            byte[] bArr = new byte[(int) j2];
                            zs4Var.readFully(bArr);
                            str = str3;
                            ws4 ws4Var = new ws4(i8, bArr, unsignedShort3, i6);
                            HashMap map = mapArr[i];
                            str2 = xs4Var.b;
                            map.put(str2, ws4Var);
                            if ("DNGVersion".equals(str2)) {
                                this.d = 3;
                            }
                            if (((!"Make".equals(str2) || "Model".equals(str2)) && ws4Var.g(this.h).contains("PENTAX")) || ("Compression".equals(str2) && ws4Var.f(this.h) == 65535)) {
                                this.d = 8;
                            }
                            if (zs4Var.b != j4) {
                                zs4Var.c(j4);
                            }
                        }
                    } else {
                        zs4Var.c(j);
                        str = str3;
                        hashSet = hashSet2;
                    }
                    s3 = (short) (s3 + 1);
                    str3 = str;
                    hashSet2 = hashSet;
                    s2 = s4;
                    z3 = z3;
                }
                j = j6;
                if (z3 != 0) {
                    ih1.p(unsignedShort3, "Skip the tag entry since data format is invalid: ", str3);
                }
                j2 = 0;
                z2 = false;
                if (z2) {
                    zs4Var.c(j);
                    str = str3;
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = zs4Var.readInt();
                        if (z3 != 0) {
                            ih1.p(i3, "seek to data offset: ", str3);
                        }
                        if (this.d == 7) {
                            if ("MakerNote".equals(xs4Var.b)) {
                                this.k = i3;
                            } else if (i != 6) {
                            }
                        }
                        zs4Var.c(i3);
                    } else {
                        j3 = j3;
                        xs4Var = xs4Var;
                    }
                    num = (Integer) P.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) zs4Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = zs4Var.readInt();
                            } else {
                                unsignedShort = zs4Var.readShort();
                            }
                            if (z3 != 0) {
                                Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), xs4Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strH = strH + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strH);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strH = strH + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strH);
                                }
                            }
                            zs4Var.c(j3);
                            str = str3;
                        } else {
                            unsignedShort = zs4Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3 != 0) {
                            Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), xs4Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strH = strH + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strH);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strH = strH + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strH);
                            }
                        }
                        zs4Var.c(j3);
                        str = str3;
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i9 = zs4Var.b + this.j;
                        byte[] bArr2 = new byte[(int) j2];
                        zs4Var.readFully(bArr2);
                        str = str3;
                        ws4 ws4Var2 = new ws4(i9, bArr2, unsignedShort3, i6);
                        HashMap map2 = mapArr[i];
                        str2 = xs4Var.b;
                        map2.put(str2, ws4Var2);
                        if ("DNGVersion".equals(str2)) {
                            this.d = 3;
                        }
                        if (!"Make".equals(str2)) {
                        }
                        this.d = 8;
                        if (zs4Var.b != j4) {
                            zs4Var.c(j4);
                        }
                    }
                }
                s3 = (short) (s3 + 1);
                str3 = str;
                hashSet2 = hashSet;
                s2 = s4;
                z3 = z3;
            } else if (z3) {
                ih1.p(unsignedShort2, "Skip the tag entry since tag number is not defined: ", str3);
            }
            j = j6;
            j2 = 0;
            z2 = false;
            if (z2) {
                zs4Var.c(j);
                str = str3;
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = zs4Var.readInt();
                    if (z3 != 0) {
                        ih1.p(i3, "seek to data offset: ", str3);
                    }
                    if (this.d == 7) {
                        if ("MakerNote".equals(xs4Var.b)) {
                            this.k = i3;
                        } else if (i != 6) {
                        }
                    }
                    zs4Var.c(i3);
                } else {
                    j3 = j3;
                    xs4Var = xs4Var;
                }
                num = (Integer) P.get(Integer.valueOf(unsignedShort2));
                if (z3 != 0) {
                    Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) zs4Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = zs4Var.readInt();
                        } else {
                            unsignedShort = zs4Var.readShort();
                        }
                        if (z3 != 0) {
                            Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), xs4Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strH = strH + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strH);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strH = strH + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strH);
                            }
                        }
                        zs4Var.c(j3);
                        str = str3;
                    } else {
                        unsignedShort = zs4Var.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z3 != 0) {
                        Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), xs4Var.b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strH = strH + " (total length: " + i5 + ")";
                            }
                            Log.d(str3, strH);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strH = px3.h(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strH = strH + " (total length: " + i5 + ")";
                            }
                            Log.d(str3, strH);
                        }
                    }
                    zs4Var.c(j3);
                    str = str3;
                } else {
                    hashSet = hashSet2;
                    j4 = j3;
                    int i10 = zs4Var.b + this.j;
                    byte[] bArr3 = new byte[(int) j2];
                    zs4Var.readFully(bArr3);
                    str = str3;
                    ws4 ws4Var3 = new ws4(i10, bArr3, unsignedShort3, i6);
                    HashMap map3 = mapArr[i];
                    str2 = xs4Var.b;
                    map3.put(str2, ws4Var3);
                    if ("DNGVersion".equals(str2)) {
                        this.d = 3;
                    }
                    if (!"Make".equals(str2)) {
                    }
                    this.d = 8;
                    if (zs4Var.b != j4) {
                        zs4Var.c(j4);
                    }
                }
            }
            s3 = (short) (s3 + 1);
            str3 = str;
            hashSet2 = hashSet;
            s2 = s4;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        String str4 = str3;
        boolean z4 = z3;
        int i11 = zs4Var.readInt();
        if (z4) {
            Log.d(str4, String.format("nextIfdOffset: %d", Integer.valueOf(i11)));
        }
        long j7 = i11;
        if (j7 <= 0) {
            if (z4) {
                ih1.p(i11, "Stop reading file since a wrong offset may cause an infinite loop: ", str4);
            }
        } else {
            if (hashSet3.contains(Integer.valueOf(i11))) {
                if (z4) {
                    ih1.p(i11, "Stop reading file since re-reading an IFD may cause an infinite loop: ", str4);
                    return;
                }
                return;
            }
            zs4Var.c(j7);
            if (mapArr[4].isEmpty()) {
                v(zs4Var, 4);
            } else if (mapArr[5].isEmpty()) {
                v(zs4Var, 5);
            }
        }
    }

    public final void w(int i, String str, String str2) {
        HashMap[] mapArr = this.f;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (ws4) map.get(str));
        mapArr[i].remove(str);
    }

    public final void x(vs4 vs4Var) {
        ws4 ws4Var;
        int iF;
        HashMap map = this.f[4];
        ws4 ws4Var2 = (ws4) map.get("Compression");
        if (ws4Var2 == null) {
            p(vs4Var, map);
            return;
        }
        int iF2 = ws4Var2.f(this.h);
        if (iF2 != 1) {
            if (iF2 == 6) {
                p(vs4Var, map);
                return;
            } else if (iF2 != 7) {
                return;
            }
        }
        ws4 ws4Var3 = (ws4) map.get("BitsPerSample");
        if (ws4Var3 != null) {
            int[] iArr = (int[]) ws4Var3.h(this.h);
            int[] iArr2 = r;
            if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (ws4Var = (ws4) map.get("PhotometricInterpretation")) != null && (((iF = ws4Var.f(this.h)) == 1 && Arrays.equals(iArr, s)) || (iF == 6 && Arrays.equals(iArr, iArr2))))) {
                ws4 ws4Var4 = (ws4) map.get("StripOffsets");
                ws4 ws4Var5 = (ws4) map.get("StripByteCounts");
                if (ws4Var4 == null || ws4Var5 == null) {
                    return;
                }
                long[] jArrT = crf.t(ws4Var4.h(this.h));
                long[] jArrT2 = crf.t(ws4Var5.h(this.h));
                if (jArrT == null || jArrT.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrT2 == null || jArrT2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrT.length != jArrT2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrT2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.i = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrT.length; i3++) {
                    int i4 = (int) jArrT[i3];
                    int i5 = (int) jArrT2[i3];
                    if (i3 < jArrT.length - 1 && i4 + i5 != jArrT[i3 + 1]) {
                        this.i = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        vs4Var.a(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            vs4Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.i) {
                    long j3 = jArrT[0];
                    return;
                }
                return;
            }
        }
        if (o) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void y(int i, int i2) {
        HashMap[] mapArr = this.f;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = o;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        ws4 ws4Var = (ws4) mapArr[i].get("ImageLength");
        ws4 ws4Var2 = (ws4) mapArr[i].get("ImageWidth");
        ws4 ws4Var3 = (ws4) mapArr[i2].get("ImageLength");
        ws4 ws4Var4 = (ws4) mapArr[i2].get("ImageWidth");
        if (ws4Var == null || ws4Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (ws4Var3 == null || ws4Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iF = ws4Var.f(this.h);
        int iF2 = ws4Var2.f(this.h);
        int iF3 = ws4Var3.f(this.h);
        int iF4 = ws4Var4.f(this.h);
        if (iF >= iF3 || iF2 >= iF4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void z(zs4 zs4Var, int i) throws IOException {
        ws4 ws4VarD;
        ws4 ws4VarD2;
        HashMap[] mapArr = this.f;
        ws4 ws4Var = (ws4) mapArr[i].get("DefaultCropSize");
        ws4 ws4Var2 = (ws4) mapArr[i].get("SensorTopBorder");
        ws4 ws4Var3 = (ws4) mapArr[i].get("SensorLeftBorder");
        ws4 ws4Var4 = (ws4) mapArr[i].get("SensorBottomBorder");
        ws4 ws4Var5 = (ws4) mapArr[i].get("SensorRightBorder");
        if (ws4Var != null) {
            int i2 = ws4Var.a;
            ByteOrder byteOrder = this.h;
            if (i2 == 5) {
                ys4[] ys4VarArr = (ys4[]) ws4Var.h(byteOrder);
                if (ys4VarArr == null || ys4VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(ys4VarArr));
                    return;
                } else {
                    ws4VarD = ws4.c(new ys4[]{ys4VarArr[0]}, this.h);
                    ws4VarD2 = ws4.c(new ys4[]{ys4VarArr[1]}, this.h);
                }
            } else {
                int[] iArr = (int[]) ws4Var.h(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                ws4VarD = ws4.d(iArr[0], this.h);
                ws4VarD2 = ws4.d(iArr[1], this.h);
            }
            mapArr[i].put("ImageWidth", ws4VarD);
            mapArr[i].put("ImageLength", ws4VarD2);
            return;
        }
        if (ws4Var2 != null && ws4Var3 != null && ws4Var4 != null && ws4Var5 != null) {
            int iF = ws4Var2.f(this.h);
            int iF2 = ws4Var4.f(this.h);
            int iF3 = ws4Var5.f(this.h);
            int iF4 = ws4Var3.f(this.h);
            if (iF2 <= iF || iF3 <= iF4) {
                return;
            }
            ws4 ws4VarD3 = ws4.d(iF2 - iF, this.h);
            ws4 ws4VarD4 = ws4.d(iF3 - iF4, this.h);
            mapArr[i].put("ImageLength", ws4VarD3);
            mapArr[i].put("ImageWidth", ws4VarD4);
            return;
        }
        ws4 ws4Var6 = (ws4) mapArr[i].get("ImageLength");
        ws4 ws4Var7 = (ws4) mapArr[i].get("ImageWidth");
        if (ws4Var6 == null || ws4Var7 == null) {
            ws4 ws4Var8 = (ws4) mapArr[i].get("JPEGInterchangeFormat");
            ws4 ws4Var9 = (ws4) mapArr[i].get("JPEGInterchangeFormatLength");
            if (ws4Var8 == null || ws4Var9 == null) {
                return;
            }
            int iF5 = ws4Var8.f(this.h);
            int iF6 = ws4Var8.f(this.h);
            zs4Var.c(iF5);
            byte[] bArr = new byte[iF6];
            zs4Var.readFully(bArr);
            g(new vs4(bArr), iF5, i);
        }
    }
}
