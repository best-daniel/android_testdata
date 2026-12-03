package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cx extends a5 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ gx d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx(gx gxVar, Context context) {
        super(gxVar);
        this.d = gxVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // defpackage.a5
    public final void B() {
        int i = this.c;
        gx gxVar = this.d;
        switch (i) {
            case 0:
                gxVar.m(true, true);
                break;
            default:
                gxVar.m(true, true);
                break;
        }
    }

    @Override // defpackage.a5
    public final IntentFilter f() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // defpackage.a5
    public final int l() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case 0:
                return yw.a((PowerManager) obj) ? 2 : 1;
            default:
                yaa yaaVar = (yaa) obj;
                LocationManager locationManager = (LocationManager) yaaVar.c;
                rrb rrbVar = (rrb) yaaVar.d;
                if (rrbVar.b <= System.currentTimeMillis()) {
                    Context context = (Context) yaaVar.b;
                    Location lastKnownLocation2 = null;
                    if (apf.c(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (apf.c(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ss0 ss0Var = ss0.e;
                        if (ss0Var == null) {
                            ss0Var = new ss0();
                            ss0.e = ss0Var;
                        }
                        ss0 ss0Var2 = ss0Var;
                        ss0Var2.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        ss0Var2.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = ss0Var2.c == 1;
                        long j2 = ss0Var2.b;
                        long j3 = ss0Var2.a;
                        ss0Var2.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = ss0Var2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        rrbVar.a = z;
                        rrbVar.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = rrbVar.a;
                }
                return z ? 2 : 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx(gx gxVar, yaa yaaVar) {
        super(gxVar);
        this.d = gxVar;
        this.e = yaaVar;
    }
}
