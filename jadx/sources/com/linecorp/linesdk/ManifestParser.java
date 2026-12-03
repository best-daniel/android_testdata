package com.linecorp.linesdk;

import android.content.Context;
import android.os.Bundle;
import com.linecorp.linesdk.api.LineEnvConfig;
import defpackage.ev9;
import defpackage.ih1;
import defpackage.ms4;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ManifestParser {
    public final LineEnvConfig parse(Context context) {
        Object ev9Var;
        String string;
        context.getClass();
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null || (string = bundle.getString("LineEnvConfig")) == null) {
                ev9Var = null;
            } else {
                try {
                    Class<?> cls = Class.forName(string);
                    try {
                        Object objNewInstance = cls.newInstance();
                        objNewInstance.getClass();
                        if (objNewInstance instanceof LineEnvConfig) {
                            ev9Var = (LineEnvConfig) objNewInstance;
                        } else {
                            ms4.h(ih1.h(objNewInstance, "Expected instanceof LineEnvConfig, but found: "));
                            ev9Var = null;
                        }
                    } catch (ReflectiveOperationException e) {
                        s16.r("Unable to instantiate LineEnvConfig implementation for ", cls, e);
                    }
                } catch (ClassNotFoundException e2) {
                    throw new IllegalArgumentException("Unable to find LineEnvConfig implementation", e2);
                }
            }
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        return (LineEnvConfig) (ev9Var instanceof ev9 ? null : ev9Var);
    }
}
