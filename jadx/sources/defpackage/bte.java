package defpackage;

import android.content.Context;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bte {
    public static final z23 a = new z23(new c33(3), false, -1754425679);
    public static final z23 b = new z23(new c33(4), false, 606335218);
    public static final z23 c = new z23(new c33(5), false, -1327871181);
    public static final z23 d = new z23(new c33(6), false, 1032889716);
    public static final z23 e = new z23(new c33(7), false, -901316683);
    public static final z23 f = new z23(new c33(8), false, 1459444214);
    public static final z23 g = new z23(new c33(9), false, -474762185);
    public static final z23 h = new z23(new c33(10), false, 1885998712);
    public static final z23 i = new z23(new c33(11), false, -48207687);

    public static final ir8 a(e26 e26Var, Context context) {
        if (e26Var instanceof ju0) {
            return swe.a(new fn(((ju0) e26Var).a), 1);
        }
        return e26Var instanceof vc4 ? new wc4(lue.a(e26Var, context.getResources()).mutate()) : new b46(e26Var);
    }

    public static void b(byte[] bArr) {
        if (bArr == null || bArr.length < 8 || bArr.length > 4194304) {
            ms4.o("BDS state encoding size out of bounds");
        }
    }

    public static int c(byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        if (bArr.length >= 40) {
            int length = bArr.length - 32;
            f4a f4aVar = new f4a();
            if (bArr2 != null) {
                f4aVar.update(bArr2, 0, bArr2.length);
            }
            f4aVar.update(bArr, 0, length);
            byte[] bArr3 = new byte[32];
            f4aVar.a(bArr3, 0);
            for (int i2 = 0; i2 != 32; i2++) {
                if (bArr3[i2] != bArr[length + i2]) {
                    str = "BDS state checksum does not match";
                }
            }
            return length;
        }
        str = "BDS state encoding size out of bounds";
        ms4.o(str);
        return 0;
    }

    public static boolean d(byte[] bArr, int i2) {
        return bArr != null && bArr.length >= 4 && (bArr[0] & 255) == 66 && (bArr[1] & 255) == 68 && (bArr[2] & 255) == ((i2 >>> 8) & 255) && (bArr[3] & 255) == 0;
    }

    public static Map e(Map map, b bVar) {
        c cVar = bVar instanceof c ? (c) bVar : null;
        if (cVar == null) {
            return map;
        }
        LinkedHashMap linkedHashMapQ = jq7.q(map);
        for (Map.Entry entry : cVar.a.entrySet()) {
            String str = (String) entry.getKey();
            b bVar2 = (b) entry.getValue();
            if (bVar2 instanceof JsonNull) {
                linkedHashMapQ.remove(str);
            } else {
                linkedHashMapQ.put(str, bVar2);
            }
        }
        return linkedHashMapQ;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01d4  */
    public static gn0 f(DataInputStream dataInputStream, in0 in0Var) {
        gn0 gn0Var;
        String str;
        int i2;
        String str2;
        int i3 = dataInputStream.readInt();
        int i4 = dataInputStream.readInt();
        int i5 = dataInputStream.readInt();
        int i6 = dataInputStream.readInt();
        boolean zG = g(dataInputStream);
        if (i3 < 2 || i3 > 30) {
            gn0Var = null;
            str = "BDS tree height out of bounds";
        } else if (i4 < 2 || i4 > i3) {
            gn0Var = null;
            str = "BDS k out of bounds";
        } else {
            int i7 = i3 - i4;
            if ((i7 & 1) == 0) {
                int i8 = 1;
                int i9 = (1 << i3) - 1;
                if (i5 >= 0 && i5 <= i9 && i6 >= 0 && i6 <= i5 + 1) {
                    e4d e4dVarI = !g(dataInputStream) ? null : i(dataInputStream, 0, i3, in0Var);
                    if (e4dVarI == null || e4dVarI.a == i3) {
                        int iH = h(dataInputStream, i3, "BDS authentication path");
                        if (iH == 0 || iH == i3) {
                            ArrayList arrayList = new ArrayList(iH);
                            int i10 = 0;
                            while (true) {
                                i2 = i8;
                                if (i10 >= iH) {
                                    break;
                                }
                                arrayList.add(i(dataInputStream, i10, i10, in0Var));
                                i10++;
                                i8 = i2;
                            }
                            if ((e4dVarI == null ? i2 : 0) == arrayList.isEmpty()) {
                                int iH2 = h(dataInputStream, i4 - 1, "BDS retain map");
                                TreeMap treeMap = new TreeMap();
                                int i11 = i7 - 1;
                                gn0Var = null;
                                int i12 = 0;
                                while (i12 < iH2) {
                                    int i13 = dataInputStream.readInt();
                                    if (i13 <= i11 || i13 < i7 || i13 > i3 - 2) {
                                        str = "invalid BDS retain height";
                                    } else {
                                        int i14 = i4;
                                        LinkedList linkedList = new LinkedList();
                                        int i15 = i5;
                                        int i16 = 0;
                                        for (int iH3 = h(dataInputStream, Math.min((i2 << ((i3 - i13) - 1)) - 1, in0Var.a), "BDS retain queue"); i16 < iH3; iH3 = iH3) {
                                            linkedList.add(i(dataInputStream, i13, i13, in0Var));
                                            i16++;
                                        }
                                        treeMap.put(Integer.valueOf(i13), linkedList);
                                        i12++;
                                        i11 = i13;
                                        i4 = i14;
                                        i5 = i15;
                                    }
                                }
                                int i17 = i4;
                                int i18 = i5;
                                int iH4 = h(dataInputStream, Math.min(i3, in0Var.a), "BDS stack");
                                Stack stack = new Stack();
                                for (int i19 = 0; i19 < iH4; i19++) {
                                    stack.push(i(dataInputStream, 0, i3, in0Var));
                                }
                                int iH5 = h(dataInputStream, i7, "BDS tree hash");
                                if (iH5 == i7) {
                                    ArrayList arrayList2 = new ArrayList(iH5);
                                    int i20 = 0;
                                    while (i20 < iH5) {
                                        int i21 = dataInputStream.readInt();
                                        int i22 = dataInputStream.readInt();
                                        int i23 = dataInputStream.readInt();
                                        boolean zG2 = g(dataInputStream);
                                        boolean zG3 = g(dataInputStream);
                                        if (i21 != i20 || i22 < 0 || i22 > i21 || i23 < 0 || i23 > i9) {
                                            str = "invalid BDS tree hash state";
                                        } else {
                                            e4d e4dVarI2 = !g(dataInputStream) ? null : i(dataInputStream, 0, i3, in0Var);
                                            int i24 = i6;
                                            if (e4dVarI2 == null || e4dVarI2.a <= i21) {
                                                arrayList2.add(new ln0(i21, i22, i23, zG2, zG3, e4dVarI2));
                                                i20++;
                                                iH5 = iH5;
                                                i6 = i24;
                                            } else {
                                                str = "BDS tree hash tail has wrong height";
                                            }
                                        }
                                    }
                                    int i25 = i6;
                                    int iH6 = h(dataInputStream, Math.min(i3, in0Var.a), "BDS keep map");
                                    e4d e4dVar = e4dVarI;
                                    TreeMap treeMap2 = new TreeMap();
                                    int i26 = -1;
                                    int i27 = 0;
                                    while (i27 < iH6) {
                                        int i28 = dataInputStream.readInt();
                                        if (i28 <= i26 || i28 < 0 || i28 > i3 - 2) {
                                            str = "invalid BDS keep height";
                                        } else {
                                            treeMap2.put(Integer.valueOf(i28), i(dataInputStream, i28, i28, in0Var));
                                            i27++;
                                            i26 = i28;
                                        }
                                    }
                                    try {
                                        return new gn0(i3, i17, i18, i25, zG, e4dVar, arrayList, treeMap, stack, arrayList2, treeMap2);
                                    } catch (IllegalStateException e2) {
                                        throw lqf.e("invalid BDS state", e2);
                                    }
                                }
                                str = "BDS tree hash has wrong size";
                            } else {
                                gn0Var = null;
                                str = "inconsistent BDS root and authentication path";
                            }
                        } else {
                            str2 = "BDS authentication path has wrong size";
                        }
                    } else {
                        str2 = "BDS root has wrong height";
                    }
                    ms4.o(str2);
                    return null;
                }
                gn0Var = null;
                str = "BDS index out of bounds";
            } else {
                gn0Var = null;
                str = "BDS k out of bounds";
            }
        }
        ms4.o(str);
        return gn0Var;
    }

    public static boolean g(DataInputStream dataInputStream) throws IOException {
        int unsignedByte = dataInputStream.readUnsignedByte();
        if (unsignedByte <= 1) {
            return unsignedByte == 1;
        }
        ms4.o("invalid boolean in BDS state");
        return false;
    }

    public static int h(DataInputStream dataInputStream, int i2, String str) {
        int i3 = dataInputStream.readInt();
        if (i3 >= 0 && i3 <= i2) {
            return i3;
        }
        ms4.o(str.concat(" size out of bounds"));
        return 0;
    }

    public static e4d i(DataInputStream dataInputStream, int i2, int i3, in0 in0Var) throws IOException {
        int i4 = in0Var.a;
        if (i4 == 0) {
            ms4.o("too many XMSS nodes in BDS state");
            return null;
        }
        in0Var.a = i4 - 1;
        int i5 = dataInputStream.readInt();
        int i6 = dataInputStream.readInt();
        if (i5 < i2 || i5 > i3) {
            ms4.o("XMSS node height out of bounds");
            return null;
        }
        if (i6 < 1 || i6 > 64) {
            ms4.o("XMSS node value size out of bounds");
            return null;
        }
        int i7 = in0Var.b;
        if (i7 == 0) {
            in0Var.b = i6;
        } else if (i7 != i6) {
            ms4.o("inconsistent XMSS node value sizes");
            return null;
        }
        byte[] bArr = new byte[i6];
        dataInputStream.readFully(bArr);
        return new e4d(bArr, i5);
    }

    public static void j(DataOutputStream dataOutputStream, gn0 gn0Var) {
        try {
            gn0Var.c();
            int i2 = gn0Var.b;
            dataOutputStream.writeInt(i2);
            dataOutputStream.writeInt(gn0Var.d);
            dataOutputStream.writeInt(gn0Var.z1);
            dataOutputStream.writeInt(gn0Var.Z);
            dataOutputStream.writeByte(gn0Var.y1 ? 1 : 0);
            e4d e4dVar = gn0Var.e;
            dataOutputStream.writeByte(e4dVar != null ? 1 : 0);
            if (e4dVar != null) {
                k(dataOutputStream, e4dVar, i2);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = gn0Var.f;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                arrayList.add((e4d) obj);
            }
            dataOutputStream.writeInt(arrayList.size());
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                k(dataOutputStream, (e4d) arrayList.get(i4), i2);
            }
            TreeMap treeMap = new TreeMap();
            treeMap.putAll(gn0Var.g);
            dataOutputStream.writeInt(treeMap.size());
            for (Integer num : treeMap.keySet()) {
                List list = (List) treeMap.get(num);
                dataOutputStream.writeInt(num.intValue());
                dataOutputStream.writeInt(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    k(dataOutputStream, (e4d) it.next(), i2);
                }
            }
            Stack stack = gn0Var.X;
            dataOutputStream.writeInt(stack.size());
            Iterator it2 = stack.iterator();
            while (it2.hasNext()) {
                k(dataOutputStream, (e4d) it2.next(), i2);
            }
            ArrayList arrayList3 = gn0Var.c;
            dataOutputStream.writeInt(arrayList3.size());
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList3.get(i5);
                i5++;
                ln0 ln0Var = (ln0) obj2;
                dataOutputStream.writeInt(ln0Var.b);
                dataOutputStream.writeInt(ln0Var.c);
                dataOutputStream.writeInt(ln0Var.d);
                dataOutputStream.writeByte(ln0Var.e ? 1 : 0);
                dataOutputStream.writeByte(ln0Var.f ? 1 : 0);
                e4d e4dVar2 = ln0Var.a;
                dataOutputStream.writeByte(e4dVar2 != null ? 1 : 0);
                if (e4dVar2 != null) {
                    k(dataOutputStream, e4dVar2, i2);
                }
            }
            TreeMap treeMap2 = gn0Var.Y;
            dataOutputStream.writeInt(treeMap2.size());
            for (Integer num2 : treeMap2.keySet()) {
                dataOutputStream.writeInt(num2.intValue());
                k(dataOutputStream, (e4d) treeMap2.get(num2), i2);
            }
        } catch (IllegalStateException e2) {
            throw lqf.e("invalid BDS state", e2);
        }
    }

    public static void k(DataOutputStream dataOutputStream, e4d e4dVar, int i2) throws IOException {
        if (e4dVar == null) {
            ms4.o("null XMSS node");
            return;
        }
        byte[] bArrC = mmf.c(e4dVar.b);
        int i3 = e4dVar.a;
        if (i3 < 0 || i3 > i2 || bArrC.length < 1 || bArrC.length > 64) {
            ms4.o("XMSS node out of bounds");
            return;
        }
        dataOutputStream.writeInt(i3);
        dataOutputStream.writeInt(bArrC.length);
        dataOutputStream.write(bArrC);
    }
}
