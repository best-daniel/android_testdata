package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gy5 {
    public final /* synthetic */ int a = 0;
    public boolean b;
    public long c;
    public long d;
    public final Object e;

    public gy5(fpd fpdVar) {
        if (fpdVar != null) {
            this.e = fpdVar;
        } else {
            s16.u("ticker");
            throw null;
        }
    }

    public void a() {
        if (this.b) {
            oq3.j("This stopwatch is already running.");
        } else {
            this.b = true;
            this.d = ((fpd) this.e).f();
        }
    }

    public String toString() {
        TimeUnit timeUnit;
        String str;
        switch (this.a) {
            case 1:
                long jF = this.b ? (((fpd) this.e).f() - this.d) + this.c : this.c;
                long j = jF / 86400000000000L;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                if (j > 0) {
                    timeUnit = TimeUnit.DAYS;
                } else if (jF / 3600000000000L > 0) {
                    timeUnit = TimeUnit.HOURS;
                } else if (jF / 60000000000L > 0) {
                    timeUnit = TimeUnit.MINUTES;
                } else if (jF / 1000000000 > 0) {
                    timeUnit = TimeUnit.SECONDS;
                } else if (jF / 1000000 > 0) {
                    timeUnit = TimeUnit.MILLISECONDS;
                } else {
                    timeUnit = jF / 1000 > 0 ? TimeUnit.MICROSECONDS : timeUnit2;
                }
                String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jF / timeUnit2.convert(1L, timeUnit)));
                switch (iud.a[timeUnit.ordinal()]) {
                    case 1:
                        str = "ns";
                        break;
                    case 2:
                        str = "μs";
                        break;
                    case 3:
                        str = "ms";
                        break;
                    case 4:
                        str = "s";
                        break;
                    case 5:
                        str = "min";
                        break;
                    case 6:
                        str = "h";
                        break;
                    case 7:
                        str = "d";
                        break;
                    default:
                        lb8.q();
                        return null;
                }
                return oe9.m(str2, " ", str);
            default:
                return super.toString();
        }
    }

    public gy5(long j, long j2, ArrayList arrayList, boolean z) {
        this.c = j;
        this.d = j2;
        this.e = arrayList;
        this.b = z;
    }
}
