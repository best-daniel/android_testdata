package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dmd {
    public static int A(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void B(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + A(parcel, i));
    }

    public static boolean C(jw4 jw4Var, boolean z) {
        int i;
        os8 os8Var = new os8(16);
        boolean z2 = true;
        while (true) {
            os8Var.J(8);
            if (!jw4Var.i(os8Var.a, 0, 8, true)) {
                break;
            }
            long jB = os8Var.B();
            int iM = os8Var.m();
            if (jB != 1) {
                i = 8;
            } else {
                if (!jw4Var.i(os8Var.a, 8, 8, true)) {
                    break;
                }
                os8Var.L(16);
                jB = os8Var.F();
                i = 16;
            }
            long j = i;
            if (jB < j) {
                break;
            }
            int i2 = (int) (jB - j);
            if (z2) {
                if (iM != 1718909296 || i2 < 8) {
                    break;
                }
                os8Var.J(4);
                jw4Var.B(os8Var.a, 0, 4);
                if (os8Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    return true;
                }
                jw4Var.k(i2 - 4);
                z2 = false;
            } else {
                if (iM == 1836086884) {
                    return true;
                }
                if (i2 != 0) {
                    jw4Var.k(i2);
                }
            }
        }
        return false;
    }

    public static int D(Parcel parcel) {
        int i = parcel.readInt();
        int iA = A(parcel, i);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new SafeParcelReader$ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iA + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i2).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new SafeParcelReader$ParseException(sb.toString(), parcel);
    }

    public static void E(Parcel parcel, int i, int i2) {
        int iA = A(parcel, i);
        if (iA == i2) {
            return;
        }
        String hexString = Integer.toHexString(iA);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iA).length() + 4 + 1);
        px3.u(sb, "Expected size ", i2, " got ", iA);
        throw new SafeParcelReader$ParseException(hh3.k(sb, " (0x", hexString, ")"), parcel);
    }

    public static void F(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        String hexString = Integer.toHexString(i);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i).length() + 4 + 1);
        px3.u(sb, "Expected size ", i2, " got ", i);
        throw new SafeParcelReader$ParseException(hh3.k(sb, " (0x", hexString, ")"), parcel);
    }

    public static Modifier a(Modifier modifier, n47 n47Var) {
        return modifier.e(new qo0(0L, n47Var, cjf.a, 1));
    }

    public static final Modifier b(Modifier modifier, long j, e3b e3bVar) {
        return modifier.e(new qo0(j, null, e3bVar, 2));
    }

    public static BigDecimal c(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iA);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i2);
    }

    public static Bundle d(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iA);
        return bundle;
    }

    public static byte[] e(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iA);
        return bArrCreateByteArray;
    }

    public static float[] f(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iA);
        return fArrCreateFloatArray;
    }

    public static int[] g(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iA);
        return iArrCreateIntArray;
    }

    public static Parcelable h(Parcel parcel, int i, Parcelable.Creator creator) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iA);
        return parcelable;
    }

    public static String i(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iA);
        return string;
    }

    public static String[] j(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iA);
        return strArrCreateStringArray;
    }

    public static ArrayList k(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iA);
        return arrayListCreateStringArrayList;
    }

    public static Object[] l(Parcel parcel, int i, Parcelable.Creator creator) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iA);
        return objArrCreateTypedArray;
    }

    public static ArrayList m(Parcel parcel, int i, Parcelable.Creator creator) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iA);
        return arrayListCreateTypedArrayList;
    }

    public static void n(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new SafeParcelReader$ParseException(px3.g(i, "Overread allowed size end=", new StringBuilder(String.valueOf(i).length() + 26)), parcel);
        }
    }

    public static Drawable o(Context context, int i) {
        return ru9.c().d(context, i);
    }

    public static boolean p(Parcel parcel, int i) {
        E(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static byte q(Parcel parcel, int i) {
        E(parcel, i, 4);
        return (byte) parcel.readInt();
    }

    public static double r(Parcel parcel, int i) {
        E(parcel, i, 8);
        return parcel.readDouble();
    }

    public static Double s(Parcel parcel, int i) {
        int iA = A(parcel, i);
        if (iA == 0) {
            return null;
        }
        F(parcel, iA, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float t(Parcel parcel, int i) {
        E(parcel, i, 4);
        return parcel.readFloat();
    }

    public static Float u(Parcel parcel, int i) {
        int iA = A(parcel, i);
        if (iA == 0) {
            return null;
        }
        F(parcel, iA, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder v(Parcel parcel, int i) {
        int iA = A(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iA);
        return strongBinder;
    }

    public static int w(Parcel parcel, int i) {
        E(parcel, i, 4);
        return parcel.readInt();
    }

    public static Integer x(Parcel parcel, int i) {
        int iA = A(parcel, i);
        if (iA == 0) {
            return null;
        }
        F(parcel, iA, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long y(Parcel parcel, int i) {
        E(parcel, i, 8);
        return parcel.readLong();
    }

    public static Long z(Parcel parcel, int i) {
        int iA = A(parcel, i);
        if (iA == 0) {
            return null;
        }
        F(parcel, iA, 8);
        return Long.valueOf(parcel.readLong());
    }
}
