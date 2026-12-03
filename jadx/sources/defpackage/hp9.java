package defpackage;

import com.google.gson.JsonIOException;
import io.jsonwebtoken.JwtParser;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hp9 implements afc {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;
    public final Object d;

    public hp9(id3 id3Var, hs4 hs4Var, iv2 iv2Var, ArrayList arrayList) {
        this.b = id3Var;
        this.c = hs4Var;
        this.d = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x014c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0165  */
    /* JADX WARN: Code duplicated, block: B:68:0x017f  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x019d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public LinkedHashMap a(v7 v7Var, jfc jfcVar, Class cls, boolean z) {
        char c;
        Method methodD;
        Type type;
        List listSingletonList;
        List list;
        int size;
        dp9 dp9Var;
        int i;
        List list2;
        int i2;
        int i3;
        dp9 dp9Var2;
        Type type2;
        boolean z2;
        jfc jfcVar2;
        Class cls2;
        boolean z3;
        int modifiers;
        boolean z4;
        dn6 dn6Var;
        zec zecVarX;
        boolean z5;
        dp9 dp9Var3;
        String name;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            jfc jfcVar3 = jfcVar;
            Type type3 = jfcVar3.b;
            Class cls3 = cls;
            while (true) {
                Type type4 = jfcVar3.b;
                if (cls3 != Object.class) {
                    Field[] declaredFields = cls3.getDeclaredFields();
                    if (cls3 != cls && declaredFields.length > 0) {
                        da6.h((ArrayList) this.d);
                    }
                    int length = declaredFields.length;
                    boolean z6 = false;
                    int i4 = 0;
                    while (i4 < length) {
                        int i5 = i4;
                        Field field = declaredFields[i5];
                        boolean zC = this.c(field, true);
                        boolean zC2 = this.c(field, z6);
                        if (zC || zC2) {
                            if (!z) {
                                c = 1;
                                methodD = null;
                            } else if (Modifier.isStatic(field.getModifiers())) {
                                zC2 = z6;
                                c = 1;
                                methodD = null;
                            } else {
                                c = 1;
                                methodD = cp9.a.d(cls3, field);
                                cp9.d(methodD);
                                if (methodD.getAnnotation(rva.class) != null && field.getAnnotation(rva.class) == null) {
                                    throw new JsonIOException(oe9.m("@SerializedName on ", cp9.c(methodD, z6), " is not supported"));
                                }
                            }
                            if (methodD == null) {
                                cp9.d(field);
                            }
                            Type typeJ = tg5.j(type4, cls3, field.getGenericType(), new HashMap());
                            rva rvaVar = (rva) field.getAnnotation(rva.class);
                            if (rvaVar == null) {
                                switch (c) {
                                    case 1:
                                        name = field.getName();
                                        break;
                                    case 2:
                                        name = px3.b(field.getName());
                                        break;
                                    case 3:
                                        name = px3.b(px3.a(field.getName(), ' '));
                                        break;
                                    case 4:
                                        name = px3.a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
                                        break;
                                    case 5:
                                        name = px3.a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
                                        break;
                                    case 6:
                                        name = px3.a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
                                        break;
                                    default:
                                        name = px3.a(field.getName(), JwtParser.SEPARATOR_CHAR).toLowerCase(Locale.ENGLISH);
                                        break;
                                }
                                listSingletonList = Collections.singletonList(name);
                                type = type4;
                            } else {
                                String strValue = rvaVar.value();
                                String[] strArrAlternate = rvaVar.alternate();
                                type = type4;
                                if (strArrAlternate.length == 0) {
                                    listSingletonList = Collections.singletonList(strValue);
                                } else {
                                    ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
                                    arrayList.add(strValue);
                                    Collections.addAll(arrayList, strArrAlternate);
                                    list = arrayList;
                                }
                                size = list.size();
                                dp9Var = null;
                                i = 0;
                                list2 = list;
                                while (i < size) {
                                    String str = (String) list2.get(i);
                                    if (i != 0) {
                                        zC = false;
                                    }
                                    List list3 = list2;
                                    jfcVar2 = new jfc(typeJ);
                                    int i6 = size;
                                    cls2 = jfcVar2.a;
                                    if (cls2 == null && cls2.isPrimitive()) {
                                        z3 = c;
                                    } else {
                                        z3 = 0;
                                    }
                                    modifiers = field.getModifiers();
                                    if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                                        z4 = 0;
                                    } else {
                                        z4 = c;
                                    }
                                    int i7 = length;
                                    dn6Var = (dn6) field.getAnnotation(dn6.class);
                                    Type type5 = typeJ;
                                    if (dn6Var != null) {
                                        zecVarX = iv2.a((id3) this.b, v7Var, jfcVar2, dn6Var);
                                    } else {
                                        zecVarX = null;
                                    }
                                    int i8 = i5;
                                    if (zecVarX != null) {
                                        z5 = c;
                                    } else {
                                        z5 = 0;
                                    }
                                    if (zecVarX == null) {
                                        zecVarX = v7Var.x(jfcVar2);
                                    }
                                    boolean z7 = zC;
                                    int i9 = i;
                                    Method method = methodD;
                                    Type type6 = type;
                                    dp9Var3 = dp9Var;
                                    char c2 = c;
                                    dp9Var = (dp9) linkedHashMap.put(str, new dp9(str, field.getName(), z7, zC2, method, field, z5, zecVarX, v7Var, jfcVar2, z3, z4));
                                    if (dp9Var3 == null) {
                                        dp9Var = dp9Var3;
                                    }
                                    v7Var = v7Var;
                                    zC = z7;
                                    zC2 = zC2;
                                    methodD = method;
                                    c = c2;
                                    list2 = list3;
                                    size = i6;
                                    length = i7;
                                    typeJ = type5;
                                    i5 = i8;
                                    type = type6;
                                    i = i9 + 1;
                                    this = this;
                                }
                                i2 = length;
                                i3 = i5;
                                dp9Var2 = dp9Var;
                                type2 = type;
                                z2 = false;
                                if (dp9Var2 == null) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(type3);
                                    g8a.o(sb, " declares multiple JSON fields named ", dp9Var2.a);
                                    return null;
                                }
                            }
                            list = listSingletonList;
                            size = list.size();
                            dp9Var = null;
                            i = 0;
                            list2 = list;
                            while (i < size) {
                                String str2 = (String) list2.get(i);
                                if (i != 0) {
                                    zC = false;
                                }
                                List list4 = list2;
                                jfcVar2 = new jfc(typeJ);
                                int i10 = size;
                                cls2 = jfcVar2.a;
                                if (cls2 == null) {
                                    z3 = 0;
                                } else {
                                    z3 = 0;
                                }
                                modifiers = field.getModifiers();
                                if (Modifier.isStatic(modifiers)) {
                                    z4 = 0;
                                } else {
                                    z4 = 0;
                                }
                                int i11 = length;
                                dn6Var = (dn6) field.getAnnotation(dn6.class);
                                Type type7 = typeJ;
                                if (dn6Var != null) {
                                    zecVarX = iv2.a((id3) this.b, v7Var, jfcVar2, dn6Var);
                                } else {
                                    zecVarX = null;
                                }
                                int i12 = i5;
                                if (zecVarX != null) {
                                    z5 = c;
                                } else {
                                    z5 = 0;
                                }
                                if (zecVarX == null) {
                                    zecVarX = v7Var.x(jfcVar2);
                                }
                                boolean z8 = zC;
                                int i13 = i;
                                Method method2 = methodD;
                                Type type8 = type;
                                dp9Var3 = dp9Var;
                                char c3 = c;
                                dp9Var = (dp9) linkedHashMap.put(str2, new dp9(str2, field.getName(), z8, zC2, method2, field, z5, zecVarX, v7Var, jfcVar2, z3, z4));
                                if (dp9Var3 == null) {
                                    dp9Var = dp9Var3;
                                }
                                v7Var = v7Var;
                                zC = z8;
                                zC2 = zC2;
                                methodD = method2;
                                c = c3;
                                list2 = list4;
                                size = i10;
                                length = i11;
                                typeJ = type7;
                                i5 = i12;
                                type = type8;
                                i = i13 + 1;
                                this = this;
                            }
                            i2 = length;
                            i3 = i5;
                            dp9Var2 = dp9Var;
                            type2 = type;
                            z2 = false;
                            if (dp9Var2 == null) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(type3);
                                g8a.o(sb2, " declares multiple JSON fields named ", dp9Var2.a);
                                return null;
                            }
                        } else {
                            type2 = type4;
                            cls3 = cls3;
                            i2 = length;
                            z2 = z6;
                            i3 = i5;
                        }
                        i4 = i3 + 1;
                        this = this;
                        v7Var = v7Var;
                        declaredFields = declaredFields;
                        cls3 = cls3;
                        z6 = z2;
                        length = i2;
                        type4 = type2;
                    }
                    jfcVar3 = new jfc(tg5.j(type4, cls3, cls3.getGenericSuperclass(), new HashMap()));
                    cls3 = jfcVar3.a;
                }
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.afc
    public final zec b(v7 v7Var, jfc jfcVar) {
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Class cls = jfcVar.a;
                if (!Object.class.isAssignableFrom(cls)) {
                    return null;
                }
                da6.h((ArrayList) obj);
                return cp9.a.g(cls) ? new gp9(cls, a(v7Var, jfcVar, cls, true)) : new fp9(((id3) obj2).b(jfcVar), a(v7Var, jfcVar, cls, false));
            default:
                Class cls2 = jfcVar.a;
                if (cls2 == ((Class) obj2) || cls2 == ((Class) this.c)) {
                    return (zec) obj;
                }
                return null;
        }
    }

    public boolean c(Field field, boolean z) {
        hs4 hs4Var = (hs4) this.c;
        Class<?> type = field.getType();
        hs4Var.getClass();
        if (hs4.e(type)) {
            return false;
        }
        hs4Var.d(z);
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || hs4.e(field.getType())) {
            return false;
        }
        List list = z ? hs4Var.a : hs4Var.b;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
        return true;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "Factory[type=" + ((Class) this.c).getName() + "+" + ((Class) this.b).getName() + ",adapter=" + ((zec) this.d) + "]";
            default:
                return super.toString();
        }
    }

    public hp9(Class cls, Class cls2, zec zecVar) {
        this.b = cls;
        this.c = cls2;
        this.d = zecVar;
    }
}
