package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.eq1;
import defpackage.fq1;
import defpackage.jv2;
import defpackage.kv2;
import defpackage.rg6;
import defpackage.xp1;
import defpackage.zob;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcb implements zzbe {
    private final Context zza;
    private final String zzb = "rce_";

    public zzcb(Context context) {
        this.zza = context;
        new zzcu(context);
    }

    @Override // com.google.android.recaptcha.internal.zzbe
    public final String zza(String str) {
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str)));
        if (file.exists()) {
            return new String(zzcu.zza(file), StandardCharsets.UTF_8);
        }
        return null;
    }

    @Override // com.google.android.recaptcha.internal.zzbe
    public final void zzb() {
        try {
            File[] fileArrListFiles = this.zza.getCacheDir().listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (File file : fileArrListFiles) {
                    if (zob.t(file.getName(), this.zzb, false)) {
                        arrayList.add(file);
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((File) obj).delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.recaptcha.internal.zzbe
    public final void zzc(String str, String str2) throws IOException {
        fq1 fq1Var = new fq1('A', 'z');
        ArrayList arrayList = new ArrayList(kv2.d(fq1Var, 10));
        Iterator it = fq1Var.iterator();
        while (((eq1) it).c) {
            arrayList.add(Character.valueOf(((xp1) it).a()));
        }
        List listY0 = jv2.y0(arrayList);
        Collections.shuffle(listY0);
        String strV = jv2.V(((ArrayList) listY0).subList(0, 8), "", null, null, null, 62);
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(strV));
        zzcu.zzb(file, String.valueOf(str2).getBytes(StandardCharsets.UTF_8));
        file.renameTo(new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str))));
    }

    @Override // com.google.android.recaptcha.internal.zzbe
    public final boolean zzd(String str) {
        try {
            File[] fileArrListFiles = this.zza.getCacheDir().listFiles();
            File file = null;
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (rg6.d(file2.getName(), this.zzb + str)) {
                        file = file2;
                        break;
                    }
                }
            }
            return file != null;
        } catch (Exception unused) {
        }
    }
}
