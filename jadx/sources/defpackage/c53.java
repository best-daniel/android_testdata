package defpackage;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.activity.result.ActivityResult;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c53 implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ o90 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ xh3 d;

    public /* synthetic */ c53(o90 o90Var, Context context, xh3 xh3Var) {
        this.b = o90Var;
        this.c = context;
        this.d = xh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x012c  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strE;
        Object ev9Var;
        Long lValueOf;
        int i = this.a;
        iic iicVar = iic.a;
        boolean z = true;
        xh3 xh3Var = this.d;
        Context context = this.c;
        switch (i) {
            case 0:
                List<Uri> list = (List) obj;
                list.getClass();
                context.getClass();
                o90 o90Var = this.b;
                o90Var.getClass();
                xh3Var.getClass();
                ContentResolver contentResolver = context.getContentResolver();
                for (Uri uri : list) {
                    if (o90Var.f()) {
                        contentResolver.getClass();
                        uri.getClass();
                        String type = contentResolver.getType(uri);
                        if (type == null) {
                            String strC = krf.c(contentResolver, uri);
                            if (strC != null) {
                                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                Set set = uc2.o;
                                type = singleton.getMimeTypeFromExtension(t8f.e(strC));
                            } else {
                                type = null;
                            }
                        }
                        if (type != null && zob.t(type, "video/", false) == z) {
                            File cacheDir = context.getCacheDir();
                            cacheDir.getClass();
                            String strC2 = krf.c(contentResolver, uri);
                            if (strC2 != null) {
                                Set set2 = uc2.o;
                                strE = t8f.e(strC2);
                                if (strE.length() <= 0) {
                                    strE = null;
                                }
                                if (strE == null) {
                                    strE = "mov";
                                }
                            } else {
                                strE = "mov";
                            }
                            File file = new File(cacheDir, "picked-video-" + UUID.randomUUID() + "." + strE);
                            try {
                                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            long jE = tze.e(inputStreamOpenInputStream, fileOutputStream);
                                            fileOutputStream.close();
                                            lValueOf = Long.valueOf(jE);
                                            inputStreamOpenInputStream.close();
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                fcf.e(fileOutputStream, th);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            fcf.e(inputStreamOpenInputStream, th3);
                                            throw th4;
                                        }
                                    }
                                } else {
                                    lValueOf = null;
                                }
                                ev9Var = Boolean.valueOf(lValueOf != null ? z : false);
                            } catch (Throwable th5) {
                                ev9Var = new ev9(th5);
                            }
                            Object obj2 = Boolean.FALSE;
                            if (ev9Var instanceof ev9) {
                                ev9Var = obj2;
                            }
                            if (!((Boolean) ev9Var).booleanValue()) {
                                file.delete();
                                file = null;
                            }
                            if (file == null) {
                                o90Var.n(k90.c);
                            } else {
                                String strC3 = krf.c(contentResolver, uri);
                                if (strC3 == null) {
                                    strC3 = file.getName();
                                }
                                Set set3 = uc2.o;
                                strC3.getClass();
                                String strE2 = t8f.e(strC3);
                                String str = (strE2.equals("mp4") || strE2.equals("m4v")) ? "video/mp4" : "video/quicktime";
                                fv3 fv3Var = q84.a;
                                ContentResolver contentResolver2 = contentResolver;
                                contentResolver = contentResolver2;
                                wye.e(xh3Var, in7.a, null, new zr(o90Var, file, strC3, str, contentResolver2, uri, null, 1), 2);
                                z = true;
                            }
                        }
                    }
                    fv3 fv3Var2 = q84.a;
                    wye.e(xh3Var, in7.a, null, new r1(o90Var, contentResolver, uri, null, 13), 2);
                    z = true;
                }
                clb clbVar = o90Var.h;
                clbVar.k(null, l90.a((l90) clbVar.getValue(), false, false, 1));
                o90Var.m();
                return iicVar;
            default:
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                int i2 = activityResult.a;
                List arrayList = bn4.a;
                if (i2 == -1) {
                    Intent intent = activityResult.b;
                    if (i2 != -1) {
                        intent = null;
                    }
                    if (intent != null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Uri data = intent.getData();
                        if (data != null) {
                            linkedHashSet.add(data);
                        }
                        ClipData clipData = intent.getClipData();
                        if (clipData != null || !linkedHashSet.isEmpty()) {
                            if (clipData != null) {
                                int itemCount = clipData.getItemCount();
                                for (int i3 = 0; i3 < itemCount; i3++) {
                                    Uri uri2 = clipData.getItemAt(i3).getUri();
                                    if (uri2 != null) {
                                        linkedHashSet.add(uri2);
                                    }
                                }
                            }
                            arrayList = new ArrayList(linkedHashSet);
                        }
                    }
                }
                List list2 = arrayList;
                o90 o90Var2 = this.b;
                xb0 xb0Var = o90Var2.l ? xb0.b : o90Var2.f() ? xb0.c : xb0.a;
                context.getClass();
                xh3Var.getClass();
                if (!list2.isEmpty()) {
                    o90Var2.n = true;
                    o90Var2.m();
                    ContentResolver contentResolver3 = context.getContentResolver();
                    File cacheDir2 = context.getCacheDir();
                    fv3 fv3Var3 = q84.a;
                    wye.e(xh3Var, in7.a, null, new ac0(list2, contentResolver3, xb0Var, cacheDir2, o90Var2, (jf3) null, 0), 2);
                }
                clb clbVar2 = o90Var2.h;
                clbVar2.k(null, l90.a((l90) clbVar2.getValue(), false, false, 2));
                o90Var2.m();
                return iicVar;
        }
    }

    public /* synthetic */ c53(Context context, o90 o90Var, xh3 xh3Var) {
        this.c = context;
        this.b = o90Var;
        this.d = xh3Var;
    }
}
