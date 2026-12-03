package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ezd {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i, String str, Object obj) {
        byte[] bArr;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        c(i, sb);
        int i2 = 0;
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append('_');
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            String string = (String) obj;
            String[] strArr = szd.a;
            int length = string.length();
            StringBuilder sb3 = null;
            int i4 = 0;
            while (i2 < length) {
                char cCharAt2 = string.charAt(i2);
                if (cCharAt2 > 127) {
                    string = szd.a(string.getBytes(StandardCharsets.UTF_8));
                    sb.append(string);
                    sb.append('\"');
                    return;
                }
                int i5 = i2 + 1;
                String str2 = szd.a[cCharAt2];
                if (str2 != null) {
                    if (sb3 == null) {
                        sb3 = new StringBuilder(length + 16);
                    }
                    if (i4 < i2) {
                        sb3.append((CharSequence) string, i4, i2);
                    }
                    sb3.append(str2);
                    i4 = i5;
                }
                i2 = i5;
            }
            if (sb3 != null) {
                if (i4 < length) {
                    sb3.append((CharSequence) string, i4, length);
                }
                string = sb3.toString();
            }
            sb.append(string);
            sb.append('\"');
            return;
        }
        if (obj instanceof wxd) {
            sb.append(": \"");
            wxd wxdVar = (wxd) obj;
            String[] strArr2 = szd.a;
            int iC = wxdVar.c();
            if (iC == 0) {
                bArr = uyd.a;
            } else {
                byte[] bArr2 = new byte[iC];
                wxdVar.h(bArr2, iC);
                bArr = bArr2;
            }
            sb.append(szd.a(bArr));
            sb.append('\"');
            return;
        }
        if (obj instanceof nyd) {
            sb.append(" {");
            b((nyd) obj, sb, i + 2);
            sb.append('\n');
            c(i, sb);
            sb.append('}');
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i6 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i6, "key", entry.getKey());
        a(sb, i6, "value", entry.getValue());
        sb.append('\n');
        c(i, sb);
        sb.append('}');
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180  */
    public static void b(nyd nydVar, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = nydVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i, strSubstring.substring(0, strSubstring.length() - 4), nyd.j(method2, nydVar, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i, strSubstring.substring(0, strSubstring.length() - 3), nyd.j(method, nydVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objJ = nyd.j(method4, nydVar, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) nyd.j(method5, nydVar, new Object[0])).booleanValue();
                    } else if (objJ instanceof Boolean) {
                        if (((Boolean) objJ).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objJ instanceof Integer) {
                        if (((Integer) objJ).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objJ instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objJ).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objJ instanceof Double)) {
                        if (objJ instanceof String) {
                            zEquals = objJ.equals("");
                        } else if (objJ instanceof wxd) {
                            zEquals = objJ.equals(wxd.b);
                        } else if (!(objJ instanceof oxd) ? !((objJ instanceof Enum) && ((Enum) objJ).ordinal() == 0) : objJ != ((nyd) ((nyd) ((oxd) objJ)).c(6, null))) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objJ).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        a(sb, i, strSubstring, objJ);
                    }
                }
            }
            i2 = i3;
        }
        if (nydVar instanceof kyd) {
            Iterator itC = ((kyd) nydVar).zzb.c();
            while (itC.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itC.next();
                a(sb, i, "[525004180]", entry2.getValue());
            }
        }
        vzd vzdVar = nydVar.zzc;
        if (vzdVar != null) {
            for (int i5 = 0; i5 < vzdVar.a; i5++) {
                a(sb, i, String.valueOf(vzdVar.b[i5] >>> 3), vzdVar.c[i5]);
            }
        }
    }

    public static void c(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(a, 0, i2);
            i -= i2;
        }
    }
}
