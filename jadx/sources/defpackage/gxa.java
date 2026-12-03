package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Response;
import okhttp3.internal._HeadersCommonKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gxa {
    /* JADX WARN: Code duplicated, block: B:386:0x08e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:387:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:588:0x0902 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x08ed A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static t06 a(vv9 vv9Var, Class cls, Method method) {
        Type genericReturnType;
        boolean z;
        boolean z2;
        boolean z3;
        rof rofVar;
        int i;
        int i2;
        rof[] rofVarArr;
        int i3;
        int i4;
        rof es8Var;
        rof as8Var;
        vr8 vr8Var;
        vr8 vr8Var2;
        et9 et9Var = new et9(vv9Var, cls, method);
        Annotation[] annotationArr = et9Var.d;
        int length = annotationArr.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            String str = "HEAD";
            boolean z4 = true;
            rof rofVar2 = null;
            if (i6 >= length) {
                if (et9Var.o == null) {
                    throw lof.l(method, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!et9Var.p) {
                    if (et9Var.r) {
                        throw lof.l(method, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (et9Var.q) {
                        throw lof.l(method, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr2 = et9Var.e;
                int length2 = annotationArr2.length;
                et9Var.w = new rof[length2];
                int i7 = length2 - 1;
                int i8 = 0;
                while (i8 < length2) {
                    rof[] rofVarArr2 = et9Var.w;
                    Type type = et9Var.f[i8];
                    Annotation[] annotationArr3 = annotationArr2[i8];
                    int i9 = i8 == i7 ? 1 : i5;
                    if (annotationArr3 != null) {
                        int length3 = annotationArr3.length;
                        rofVar = rofVar2;
                        int i10 = i5;
                        while (i10 < length3) {
                            Annotation annotation = annotationArr3[i10];
                            Annotation[][] annotationArr4 = annotationArr2;
                            int i11 = length2;
                            if (annotation instanceof vjc) {
                                et9Var.c(i8, type);
                                if (et9Var.n) {
                                    throw lof.m(method, i8, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (et9Var.j) {
                                    throw lof.m(method, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (et9Var.k) {
                                    throw lof.m(method, i8, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (et9Var.l) {
                                    throw lof.m(method, i8, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (et9Var.m) {
                                    throw lof.m(method, i8, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (et9Var.s != null) {
                                    throw lof.m(method, i8, "@Url cannot be used with @%s URL", et9Var.o);
                                }
                                et9Var.n = true;
                                if (type != HttpUrl.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw lof.m(method, i8, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                es8Var = new zr8(method, i8, 1);
                                i = i7;
                            } else {
                                i = i7;
                                boolean z5 = annotation instanceof eu8;
                                vv9 vv9Var2 = et9Var.a;
                                if (z5) {
                                    et9Var.c(i8, type);
                                    if (et9Var.k) {
                                        throw lof.m(method, i8, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (et9Var.l) {
                                        throw lof.m(method, i8, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (et9Var.m) {
                                        throw lof.m(method, i8, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (et9Var.n) {
                                        throw lof.m(method, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (et9Var.s == null) {
                                        throw lof.m(method, i8, "@Path can only be used with relative url on @%s", et9Var.o);
                                    }
                                    et9Var.j = true;
                                    eu8 eu8Var = (eu8) annotation;
                                    String strValue = eu8Var.value();
                                    if (!et9.z.matcher(strValue).matches()) {
                                        throw lof.m(method, i8, "@Path parameter name must match %s. Found: %s", et9.y.pattern(), strValue);
                                    }
                                    if (!et9Var.v.contains(strValue)) {
                                        throw lof.m(method, i8, "URL \"%s\" does not contain \"{%s}\".", et9Var.s, strValue);
                                    }
                                    vv9Var2.e(type, annotationArr3);
                                    es8Var = new bs8(et9Var.c, i8, strValue, eu8Var.encoded());
                                } else {
                                    i2 = i10;
                                    rofVarArr = rofVarArr2;
                                    if (annotation instanceof fi9) {
                                        et9Var.c(i8, type);
                                        fi9 fi9Var = (fi9) annotation;
                                        String strValue2 = fi9Var.value();
                                        boolean zEncoded = fi9Var.encoded();
                                        i3 = i9;
                                        Class clsF = lof.f(type);
                                        i4 = length3;
                                        et9Var.k = true;
                                        if (!Iterable.class.isAssignableFrom(clsF)) {
                                            if (clsF.isArray()) {
                                                vv9Var2.e(et9.a(clsF.getComponentType()), annotationArr3);
                                                vr8Var2 = new vr8(new xr8(strValue2, 2, zEncoded), 1);
                                            } else {
                                                vv9Var2.e(type, annotationArr3);
                                                es8Var = new xr8(strValue2, 2, zEncoded);
                                            }
                                            str = str;
                                        } else {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw lof.m(method, i8, clsF.getSimpleName() + " must include generic type (e.g., " + clsF.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            vv9Var2.e(lof.e(0, (ParameterizedType) type), annotationArr3);
                                            vr8Var2 = new vr8(new xr8(strValue2, 2, zEncoded), 0);
                                        }
                                        es8Var = vr8Var2;
                                        str = str;
                                    } else {
                                        i3 = i9;
                                        i4 = length3;
                                        if (annotation instanceof hi9) {
                                            et9Var.c(i8, type);
                                            boolean zEncoded2 = ((hi9) annotation).encoded();
                                            Class clsF2 = lof.f(type);
                                            et9Var.l = true;
                                            if (Iterable.class.isAssignableFrom(clsF2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw lof.m(method, i8, clsF2.getSimpleName() + " must include generic type (e.g., " + clsF2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                vv9Var2.e(lof.e(0, (ParameterizedType) type), annotationArr3);
                                                vr8Var2 = new vr8(new cs8(zEncoded2), 0);
                                            } else if (clsF2.isArray()) {
                                                vv9Var2.e(et9.a(clsF2.getComponentType()), annotationArr3);
                                                vr8Var2 = new vr8(new cs8(zEncoded2), 1);
                                            } else {
                                                vv9Var2.e(type, annotationArr3);
                                                es8Var = new cs8(zEncoded2);
                                            }
                                            es8Var = vr8Var2;
                                        } else if (annotation instanceof gi9) {
                                            et9Var.c(i8, type);
                                            Class clsF3 = lof.f(type);
                                            et9Var.m = true;
                                            if (!Map.class.isAssignableFrom(clsF3)) {
                                                throw lof.m(method, i8, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeH = lof.h(type, clsF3);
                                            if (!(typeH instanceof ParameterizedType)) {
                                                throw lof.m(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeH;
                                            Type typeE = lof.e(0, parameterizedType);
                                            if (String.class != typeE) {
                                                throw lof.m(method, i8, "@QueryMap keys must be of type String: " + typeE, new Object[0]);
                                            }
                                            vv9Var2.e(lof.e(1, parameterizedType), annotationArr3);
                                            es8Var = new yr8(method, i8, ((gi9) annotation).encoded(), 2);
                                        } else {
                                            str = str;
                                            if (annotation instanceof em5) {
                                                et9Var.c(i8, type);
                                                em5 em5Var = (em5) annotation;
                                                String strValue3 = em5Var.value();
                                                Class clsF4 = lof.f(type);
                                                if (Iterable.class.isAssignableFrom(clsF4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw lof.m(method, i8, clsF4.getSimpleName() + " must include generic type (e.g., " + clsF4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    vv9Var2.e(lof.e(0, (ParameterizedType) type), annotationArr3);
                                                    as8Var = new vr8(new xr8(strValue3, 1, em5Var.allowUnsafeNonAsciiValues()), 0);
                                                } else if (clsF4.isArray()) {
                                                    vv9Var2.e(et9.a(clsF4.getComponentType()), annotationArr3);
                                                    as8Var = new vr8(new xr8(strValue3, 1, em5Var.allowUnsafeNonAsciiValues()), 1);
                                                } else {
                                                    vv9Var2.e(type, annotationArr3);
                                                    es8Var = new xr8(strValue3, 1, em5Var.allowUnsafeNonAsciiValues());
                                                }
                                                es8Var = as8Var;
                                            } else if (annotation instanceof hm5) {
                                                if (type == Headers.class) {
                                                    es8Var = new zr8(method, i8, 0);
                                                } else {
                                                    et9Var.c(i8, type);
                                                    Class clsF5 = lof.f(type);
                                                    if (!Map.class.isAssignableFrom(clsF5)) {
                                                        throw lof.m(method, i8, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                    }
                                                    Type typeH2 = lof.h(type, clsF5);
                                                    if (!(typeH2 instanceof ParameterizedType)) {
                                                        throw lof.m(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeH2;
                                                    Type typeE2 = lof.e(0, parameterizedType2);
                                                    if (String.class != typeE2) {
                                                        throw lof.m(method, i8, "@HeaderMap keys must be of type String: " + typeE2, new Object[0]);
                                                    }
                                                    vv9Var2.e(lof.e(1, parameterizedType2), annotationArr3);
                                                    es8Var = new yr8(method, i8, ((hm5) annotation).allowUnsafeNonAsciiValues(), 1);
                                                }
                                            } else if (annotation instanceof ay4) {
                                                et9Var.c(i8, type);
                                                if (!et9Var.q) {
                                                    throw lof.m(method, i8, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                ay4 ay4Var = (ay4) annotation;
                                                String strValue4 = ay4Var.value();
                                                boolean zEncoded3 = ay4Var.encoded();
                                                et9Var.g = true;
                                                Class clsF6 = lof.f(type);
                                                if (Iterable.class.isAssignableFrom(clsF6)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw lof.m(method, i8, clsF6.getSimpleName() + " must include generic type (e.g., " + clsF6.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    vv9Var2.e(lof.e(0, (ParameterizedType) type), annotationArr3);
                                                    as8Var = new vr8(new xr8(strValue4, 0, zEncoded3), 0);
                                                } else if (clsF6.isArray()) {
                                                    vv9Var2.e(et9.a(clsF6.getComponentType()), annotationArr3);
                                                    as8Var = new vr8(new xr8(strValue4, 0, zEncoded3), 1);
                                                } else {
                                                    vv9Var2.e(type, annotationArr3);
                                                    es8Var = new xr8(strValue4, 0, zEncoded3);
                                                }
                                                es8Var = as8Var;
                                            } else if (annotation instanceof ey4) {
                                                et9Var.c(i8, type);
                                                if (!et9Var.q) {
                                                    throw lof.m(method, i8, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                Class clsF7 = lof.f(type);
                                                if (!Map.class.isAssignableFrom(clsF7)) {
                                                    throw lof.m(method, i8, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeH3 = lof.h(type, clsF7);
                                                if (!(typeH3 instanceof ParameterizedType)) {
                                                    throw lof.m(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType3 = (ParameterizedType) typeH3;
                                                int i12 = 0;
                                                Type typeE3 = lof.e(0, parameterizedType3);
                                                if (String.class != typeE3) {
                                                    throw lof.m(method, i8, "@FieldMap keys must be of type String: " + typeE3, new Object[0]);
                                                }
                                                vv9Var2.e(lof.e(1, parameterizedType3), annotationArr3);
                                                et9Var.g = true;
                                                es8Var = new yr8(method, i8, ((ey4) annotation).encoded(), i12);
                                            } else if (annotation instanceof us8) {
                                                et9Var.c(i8, type);
                                                if (!et9Var.r) {
                                                    throw lof.m(method, i8, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                us8 us8Var = (us8) annotation;
                                                et9Var.h = true;
                                                String strValue5 = us8Var.value();
                                                Class clsF8 = lof.f(type);
                                                if (strValue5.isEmpty()) {
                                                    boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsF8);
                                                    ds8 ds8Var = ds8.c;
                                                    if (zIsAssignableFrom) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw lof.m(method, i8, clsF8.getSimpleName() + " must include generic type (e.g., " + clsF8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        if (!MultipartBody.Part.class.isAssignableFrom(lof.f(lof.e(0, (ParameterizedType) type)))) {
                                                            throw lof.m(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        es8Var = new vr8(ds8Var, 0);
                                                    } else if (clsF8.isArray()) {
                                                        if (!MultipartBody.Part.class.isAssignableFrom(clsF8.getComponentType())) {
                                                            throw lof.m(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        es8Var = new vr8(ds8Var, 1);
                                                    } else {
                                                        if (!MultipartBody.Part.class.isAssignableFrom(clsF8)) {
                                                            throw lof.m(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        es8Var = ds8Var;
                                                    }
                                                } else {
                                                    String[] strArr = {"Content-Disposition", oe9.m("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", us8Var.encoding()};
                                                    Headers headers = Headers.b;
                                                    Headers headersA = Headers.Companion.a(strArr);
                                                    if (Iterable.class.isAssignableFrom(clsF8)) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw lof.m(method, i8, clsF8.getSimpleName() + " must include generic type (e.g., " + clsF8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        Type typeE4 = lof.e(0, (ParameterizedType) type);
                                                        if (MultipartBody.Part.class.isAssignableFrom(lof.f(typeE4))) {
                                                            throw lof.m(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        vr8Var = new vr8(new as8(method, i8, headersA, vv9Var2.c(typeE4, annotationArr3, annotationArr)), 0);
                                                    } else if (clsF8.isArray()) {
                                                        Class clsA = et9.a(clsF8.getComponentType());
                                                        if (MultipartBody.Part.class.isAssignableFrom(clsA)) {
                                                            throw lof.m(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        vr8Var = new vr8(new as8(method, i8, headersA, vv9Var2.c(clsA, annotationArr3, annotationArr)), 1);
                                                    } else {
                                                        if (MultipartBody.Part.class.isAssignableFrom(clsF8)) {
                                                            throw lof.m(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        as8Var = new as8(method, i8, headersA, vv9Var2.c(type, annotationArr3, annotationArr));
                                                        es8Var = as8Var;
                                                    }
                                                    es8Var = vr8Var;
                                                }
                                            } else if (annotation instanceof vs8) {
                                                et9Var.c(i8, type);
                                                if (!et9Var.r) {
                                                    throw lof.m(method, i8, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                et9Var.h = true;
                                                Class clsF9 = lof.f(type);
                                                if (!Map.class.isAssignableFrom(clsF9)) {
                                                    throw lof.m(method, i8, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeH4 = lof.h(type, clsF9);
                                                if (!(typeH4 instanceof ParameterizedType)) {
                                                    throw lof.m(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeH4;
                                                Type typeE5 = lof.e(0, parameterizedType4);
                                                if (String.class != typeE5) {
                                                    throw lof.m(method, i8, "@PartMap keys must be of type String: " + typeE5, new Object[0]);
                                                }
                                                Type typeE6 = lof.e(1, parameterizedType4);
                                                if (MultipartBody.Part.class.isAssignableFrom(lof.f(typeE6))) {
                                                    throw lof.m(method, i8, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                es8Var = new as8(method, i8, vv9Var2.c(typeE6, annotationArr3, annotationArr), ((vs8) annotation).encoding());
                                            } else if (annotation instanceof ww0) {
                                                et9Var.c(i8, type);
                                                if (et9Var.q || et9Var.r) {
                                                    throw lof.m(method, i8, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (et9Var.i) {
                                                    throw lof.m(method, i8, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    hg3 hg3VarC = vv9Var2.c(type, annotationArr3, annotationArr);
                                                    et9Var.i = true;
                                                    es8Var = new wr8(method, i8, hg3VarC);
                                                } catch (RuntimeException e) {
                                                    throw lof.n(method, e, i8, "Unable to create @Body converter for %s", type);
                                                }
                                            } else if (annotation instanceof lyb) {
                                                et9Var.c(i8, type);
                                                Class clsF10 = lof.f(type);
                                                for (int i13 = i8 - 1; i13 >= 0; i13--) {
                                                    rof rofVar3 = et9Var.w[i13];
                                                    if ((rofVar3 instanceof es8) && ((es8) rofVar3).c.equals(clsF10)) {
                                                        throw lof.m(method, i8, "@Tag type " + clsF10.getName() + " is duplicate of " + f19.b.l(method, i13) + " and would always overwrite its value.", new Object[0]);
                                                    }
                                                }
                                                es8Var = new es8(clsF10);
                                            } else {
                                                es8Var = null;
                                            }
                                        }
                                        str = str;
                                    }
                                }
                                if (es8Var != null) {
                                    if (rofVar == null) {
                                        throw lof.m(method, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    rofVar = es8Var;
                                }
                                i10 = i2 + 1;
                                annotationArr2 = annotationArr4;
                                i7 = i;
                                length2 = i11;
                                i9 = i3;
                                str = str;
                                rofVarArr2 = rofVarArr;
                                length3 = i4;
                            }
                            i2 = i10;
                            rofVarArr = rofVarArr2;
                            i3 = i9;
                            i4 = length3;
                            if (es8Var != null) {
                                if (rofVar == null) {
                                    throw lof.m(method, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                rofVar = es8Var;
                            }
                            i10 = i2 + 1;
                            annotationArr2 = annotationArr4;
                            i7 = i;
                            length2 = i11;
                            i9 = i3;
                            str = str;
                            rofVarArr2 = rofVarArr;
                            length3 = i4;
                        }
                    } else {
                        rofVar = null;
                    }
                    Annotation[][] annotationArr5 = annotationArr2;
                    int i14 = length2;
                    String str2 = str;
                    int i15 = i7;
                    rof[] rofVarArr3 = rofVarArr2;
                    int i16 = i9;
                    if (rofVar == null) {
                        if (i16 != 0) {
                            try {
                                if (lof.f(type) == jf3.class) {
                                    et9Var.x = true;
                                    rofVar = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw lof.m(method, i8, "No Retrofit annotation found.", new Object[0]);
                    }
                    rofVarArr3[i8] = rofVar;
                    i8++;
                    annotationArr2 = annotationArr5;
                    i7 = i15;
                    length2 = i14;
                    str = str2;
                    i5 = 0;
                    rofVar2 = null;
                }
                String str3 = str;
                if (et9Var.s == null && !et9Var.n) {
                    throw lof.l(method, null, "Missing either @%s URL or @Url parameter.", et9Var.o);
                }
                boolean z6 = et9Var.q;
                if (!z6 && !et9Var.r && !et9Var.p && et9Var.i) {
                    throw lof.l(method, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z6 && !et9Var.g) {
                    throw lof.l(method, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (et9Var.r && !et9Var.h) {
                    throw lof.l(method, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                ft9 ft9Var = new ft9(et9Var);
                Type genericReturnType2 = method.getGenericReturnType();
                if (lof.i(genericReturnType2)) {
                    throw lof.l(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw lof.l(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z7 = ft9Var.l;
                if (z7) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeE7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeE7 instanceof WildcardType) {
                        typeE7 = ((WildcardType) typeE7).getLowerBounds()[0];
                    }
                    if (lof.f(typeE7) == zu9.class && (typeE7 instanceof ParameterizedType)) {
                        typeE7 = lof.e(0, (ParameterizedType) typeE7);
                        z2 = true;
                        z3 = false;
                    } else {
                        if (lof.f(typeE7) == x61.class) {
                            throw lof.l(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", lof.e(0, (ParameterizedType) typeE7));
                        }
                        z3 = lof.b && typeE7 == iic.class;
                        z2 = false;
                    }
                    genericReturnType = new rmc(null, x61.class, typeE7);
                    if (!lof.j(annotations, c9b.class)) {
                        Annotation[] annotationArr6 = new Annotation[annotations.length + 1];
                        annotationArr6[0] = d9b.b;
                        System.arraycopy(annotations, 0, annotationArr6, 1, annotations.length);
                        annotations = annotationArr6;
                    }
                    z = z3;
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z = false;
                    z2 = false;
                }
                try {
                    z61 z61VarA = vv9Var.a(genericReturnType, annotations);
                    Type typeB = z61VarA.b();
                    if (typeB == Response.class) {
                        throw lof.l(method, null, "'" + lof.f(typeB).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeB == zu9.class) {
                        throw lof.l(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (ft9Var.d.equals(str3) && !Void.class.equals(typeB) && (!lof.b || typeB != iic.class)) {
                        throw lof.l(method, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        hg3 hg3VarD = vv9Var.d(typeB, method.getAnnotations());
                        Call.Factory factory = vv9Var.b;
                        if (z7) {
                            return z2 ? new s06(ft9Var, factory, hg3VarD, z61VarA) : new r06(ft9Var, factory, hg3VarD, z61VarA, z);
                        }
                        return new q06(ft9Var, factory, hg3VarD, z61VarA);
                    } catch (RuntimeException e2) {
                        throw lof.l(method, e2, "Unable to create converter for %s", typeB);
                    }
                } catch (RuntimeException e3) {
                    throw lof.l(method, e3, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr[i6];
            if (annotation2 instanceof jm3) {
                et9Var.b("DELETE", ((jm3) annotation2).value(), false);
            } else if (annotation2 instanceof wb5) {
                et9Var.b("GET", ((wb5) annotation2).value(), false);
            } else if (annotation2 instanceof gk5) {
                et9Var.b("HEAD", ((gk5) annotation2).value(), false);
            } else if (annotation2 instanceof qp8) {
                et9Var.b("PATCH", ((qp8) annotation2).value(), true);
            } else if (annotation2 instanceof sp8) {
                et9Var.b("POST", ((sp8) annotation2).value(), true);
            } else if (annotation2 instanceof vp8) {
                et9Var.b("PUT", ((vp8) annotation2).value(), true);
            } else if (annotation2 instanceof sg8) {
                et9Var.b("OPTIONS", ((sg8) annotation2).value(), false);
            } else if (annotation2 instanceof sk5) {
                sk5 sk5Var = (sk5) annotation2;
                et9Var.b(sk5Var.method(), sk5Var.path(), sk5Var.hasBody());
            } else if (annotation2 instanceof km5) {
                km5 km5Var = (km5) annotation2;
                String[] strArrValue = km5Var.value();
                if (strArrValue.length == 0) {
                    throw lof.l(method, null, "@Headers annotation is empty.", new Object[0]);
                }
                boolean zAllowUnsafeNonAsciiValues = km5Var.allowUnsafeNonAsciiValues();
                Headers.Builder builder = new Headers.Builder();
                int length4 = strArrValue.length;
                int i17 = 0;
                while (i17 < length4) {
                    String str4 = strArrValue[i17];
                    int iIndexOf = str4.indexOf(58);
                    boolean z8 = z4;
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str4.length() - 1) {
                        throw lof.l(method, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str4);
                    }
                    String strSubstring = str4.substring(0, iIndexOf);
                    String strTrim = str4.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            kp9 kp9Var = MediaType.d;
                            et9Var.u = MediaType.Companion.a(strTrim);
                        } catch (IllegalArgumentException e4) {
                            throw lof.l(method, e4, "Malformed content type: %s", strTrim);
                        }
                    } else if (zAllowUnsafeNonAsciiValues) {
                        strTrim.getClass();
                        _HeadersCommonKt.f(strSubstring);
                        _HeadersCommonKt.a(builder, strSubstring, strTrim);
                    } else {
                        builder.a(strSubstring, strTrim);
                    }
                    i17++;
                    z4 = z8;
                }
                et9Var.t = _HeadersCommonKt.b(builder);
            } else if (annotation2 instanceof c58) {
                if (et9Var.q) {
                    throw lof.l(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                et9Var.r = true;
            } else if (!(annotation2 instanceof d75)) {
                continue;
            } else {
                if (et9Var.r) {
                    throw lof.l(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                et9Var.q = true;
            }
            i6++;
        }
    }
}
