package com.stytch.dfp;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.bb5;
import defpackage.cf3;
import defpackage.fv3;
import defpackage.ig5;
import defpackage.iic;
import defpackage.in7;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mv6;
import defpackage.mwc;
import defpackage.od;
import defpackage.oq3;
import defpackage.q84;
import defpackage.qkf;
import defpackage.rg6;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zq1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DFP implements Application.ActivityLifecycleCallbacks {
    private static final String CID_KEY = "shard";
    private static final Companion Companion = new Companion(null);
    private static final String DFP_PREFERENCES_NAME = "dfp_preferences";
    private String advertisingId;
    private final Map<String, Function1> callbacks;
    private final Context context;
    private String glString;
    private final Map<String, Boolean> permissionResultMap;
    private final String publicToken;
    private final SharedPreferences sharedPreferences;
    private final String submissionUrl;

    /* JADX INFO: renamed from: com.stytch.dfp.DFP$cleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.dfp.DFP$cleanup$1", f = "DFP.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ DFP $self;
        final /* synthetic */ View $view;
        int label;
        final /* synthetic */ DFP this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, DFP dfp, DFP dfp2, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$view = view;
            this.this$0 = dfp;
            this.$self = dfp2;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass1(this.$view, this.this$0, this.$self, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            ViewParent parent = this.$view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.$view);
            }
            Context context = this.this$0.context;
            Application application = context instanceof Application ? (Application) context : null;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this.$self);
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.dfp.DFP$collectAdvertisingId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.dfp.DFP$collectAdvertisingId$1", f = "DFP.kt", l = {}, m = "invokeSuspend")
    public static final class C00341 extends utb implements bb5 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00341(Context context, jf3<? super C00341> jf3Var) {
            super(2, jf3Var);
            this.$context = context;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DFP.this.new C00341(this.$context, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00341) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            try {
                DFP.this.advertisingId = od.a(this.$context).b;
            } catch (Throwable unused) {
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.dfp.DFP$getTelemetryId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.dfp.DFP$getTelemetryId$1", f = "DFP.kt", l = {}, m = "invokeSuspend")
    public static final class C00351 extends utb implements bb5 {
        final /* synthetic */ String $uuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00351(String str, jf3<? super C00351> jf3Var) {
            super(2, jf3Var);
            this.$uuid = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DFP.this.new C00351(this.$uuid, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00351) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            DFP dfp = DFP.this;
            List telemetryId = dfp.getTelemetryId(dfp.publicToken, DFP.this.submissionUrl, DFP.this.permissionResultMap, DFP.this.context, this.$uuid);
            DFP dfp2 = DFP.this;
            if (telemetryId != null) {
                String str = (String) telemetryId.get(0);
                String str2 = (String) telemetryId.get(1);
                cf3 cf3VarB = qkf.b();
                fv3 fv3Var = q84.a;
                wye.e(cf3VarB, in7.a, null, new DFP$getTelemetryId$1$1$1$1(dfp2, str, str2, null), 2);
            }
            return iic.a;
        }
    }

    static {
        System.loadLibrary("dfp");
    }

    public DFP(Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        this.context = context;
        this.publicToken = str;
        this.submissionUrl = str2;
        SharedPreferences sharedPreferences = context.getSharedPreferences(DFP_PREFERENCES_NAME, 0);
        sharedPreferences.getClass();
        this.sharedPreferences = sharedPreferences;
        this.callbacks = new LinkedHashMap();
        Application application = context instanceof Application ? (Application) context : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
        Map<String, Boolean> mapCheckPermissions = DFPKt.checkPermissions(context, getPossiblePermissions());
        this.permissionResultMap = mapCheckPermissions;
        if (rg6.d(mapCheckPermissions.get("com.google.android.gms.permission.AD_ID"), Boolean.TRUE)) {
            collectAdvertisingId(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup(View view) {
        wye.e(qkf.b(), null, null, new AnonymousClass1(view, this, this, null), 3);
    }

    private final void collectAdvertisingId(Context context) {
        wye.e(ig5.a, null, null, new C00341(context, null), 3);
    }

    private final List<String> getPossiblePermissions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_LOCATION_EXTRA_COMMANDS");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.ACCESS_WIFI_STATE");
        arrayList.add("android.permission.BATTERY_STATS");
        arrayList.add("android.permission.BLUETOOTH");
        arrayList.add("android.permission.CAMERA");
        arrayList.add("android.permission.DIAGNOSTIC");
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.READ_PHONE_STATE");
        arrayList.add("com.google.android.gms.permission.AD_ID");
        arrayList.add("android.permission.READ_PHONE_NUMBERS");
        arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        arrayList.add("android.permission.ACCESS_MEDIA_LOCATION");
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            arrayList.add("android.permission.READ_PRECISE_PHONE_STATE");
        }
        if (i >= 33) {
            arrayList.add("android.permission.READ_BASIC_PHONE_STATE");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native List<String> getTelemetryId(String str, String str2, Map<String, Boolean> map, Context context, String str3);

    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    public final String getGlString() {
        return this.glString;
    }

    public final void getTelemetryId(Function1 function1) {
        function1.getClass();
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.callbacks.put(string, function1);
        wye.e(ig5.a, null, null, new C00351(string, null), 3);
    }

    public final byte[] getVisitorId() {
        String string = this.sharedPreferences.getString(CID_KEY, null);
        if (string == null) {
            return null;
        }
        byte[] bytes = string.getBytes(zq1.a);
        bytes.getClass();
        return bytes;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        activity.getClass();
        GLSurfaceView gLSurfaceView = new GLSurfaceView(activity);
        gLSurfaceView.setRenderer(new GLRenderer(new C00361(gLSurfaceView)));
        activity.addContentView(gLSurfaceView, new ViewGroup.LayoutParams(1, 1));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    public final void saveVisitorId(byte[] bArr) {
        bArr.getClass();
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(CID_KEY, new String(bArr, zq1.a));
        editorEdit.apply();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.stytch.dfp.DFP$onActivityStarted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class C00361 extends mv6 implements Function1 {
        final /* synthetic */ GLSurfaceView $glView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00361(GLSurfaceView gLSurfaceView) {
            super(1);
            this.$glView = gLSurfaceView;
        }

        public final void invoke(String str) {
            str.getClass();
            DFP.this.glString = str;
            DFP.this.cleanup(this.$glView);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return iic.a;
        }
    }

    public /* synthetic */ DFP(Context context, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? ConstantsKt.DEFAULT_DFPPA_DOMAIN : str2);
    }
}
