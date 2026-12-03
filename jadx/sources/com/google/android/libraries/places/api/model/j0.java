package com.google.android.libraries.places.api.model;

import android.util.Log;
import defpackage.dm3;
import defpackage.e66;
import defpackage.jn;
import defpackage.nl9;
import defpackage.qx7;
import defpackage.yxe;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final e66 a;
    public static final LocalTime b;

    static {
        jn jnVarA = e66.a();
        jnVarA.B(java.time.DayOfWeek.SUNDAY, DayOfWeek.a);
        jnVarA.B(java.time.DayOfWeek.MONDAY, DayOfWeek.b);
        jnVarA.B(java.time.DayOfWeek.TUESDAY, DayOfWeek.c);
        jnVarA.B(java.time.DayOfWeek.WEDNESDAY, DayOfWeek.d);
        jnVarA.B(java.time.DayOfWeek.THURSDAY, DayOfWeek.e);
        jnVarA.B(java.time.DayOfWeek.FRIDAY, DayOfWeek.f);
        jnVarA.B(java.time.DayOfWeek.SATURDAY, DayOfWeek.g);
        a = jnVarA.g(true);
        b = LocalTime.c(23, 59);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d1  */
    public static Boolean a(Place place, long j) {
        ZoneOffset zoneOffsetOfTotalSeconds;
        Place.BusinessStatus businessStatusJ = place.j();
        Integer numE0 = place.E0();
        if (businessStatusJ != null && businessStatusJ != Place.BusinessStatus.a) {
            return Boolean.FALSE;
        }
        if (numE0 != null) {
            try {
                zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(numE0.intValue() * 60);
            } catch (DateTimeException unused) {
                Log.w("Places OpeningHoursUtil", String.format("Cannot find timezone that associates with utcOffsetMinutes %d from Place object.", numE0));
                zoneOffsetOfTotalSeconds = null;
            }
            if (zoneOffsetOfTotalSeconds != null) {
                OpeningHours openingHoursN = place.n();
                if (openingHoursN == null) {
                    openingHoursN = place.U();
                } else {
                    ArrayList arrayList = new ArrayList(openingHoursN.b());
                    if (arrayList.isEmpty()) {
                        openingHoursN = place.U();
                    } else {
                        try {
                            Collections.sort(arrayList, qx7.d);
                            TimeOfWeek timeOfWeekB = ((Period) arrayList.get(0)).b();
                            timeOfWeekB.getClass();
                            LocalDate localDateB = timeOfWeekB.b();
                            TimeOfWeek timeOfWeekA = ((Period) yxe.e(arrayList)).a();
                            timeOfWeekA.getClass();
                            LocalDate localDateB2 = timeOfWeekA.b();
                            if (localDateB == null || localDateB2 == null) {
                                openingHoursN = place.U();
                            } else if (!nl9.a(Long.valueOf(OffsetDateTime.of(java.time.LocalDate.of(localDateB.d(), localDateB.c(), localDateB.b()), java.time.LocalTime.of(0, 0), zoneOffsetOfTotalSeconds).toInstant().toEpochMilli()), Long.valueOf(OffsetDateTime.of(java.time.LocalDate.of(localDateB2.d(), localDateB2.c(), localDateB2.b()), java.time.LocalTime.of(23, 59), zoneOffsetOfTotalSeconds).toInstant().toEpochMilli())).b(Long.valueOf(j))) {
                                openingHoursN = place.U();
                            }
                        } catch (NullPointerException unused2) {
                        }
                    }
                }
                if (openingHoursN != null) {
                    List<Period> listB = openingHoursN.b();
                    if (listB.isEmpty()) {
                        return Boolean.FALSE;
                    }
                    if (listB.size() == 1) {
                        Period period = (Period) listB.get(0);
                        TimeOfWeek timeOfWeekB2 = period.b();
                        if (period.a() == null && timeOfWeekB2 != null && timeOfWeekB2.c() == DayOfWeek.a && timeOfWeekB2.d().a() == 0 && timeOfWeekB2.d().b() == 0) {
                            return Boolean.TRUE;
                        }
                    }
                    for (Period period2 : listB) {
                        if (period2.b() == null || period2.a() == null) {
                        }
                    }
                    OffsetDateTime offsetDateTimeAtOffset = Instant.ofEpochMilli(j).atOffset(zoneOffsetOfTotalSeconds);
                    DayOfWeek dayOfWeek = (DayOfWeek) a.get(offsetDateTimeAtOffset.getDayOfWeek());
                    LocalTime localTimeC = LocalTime.c(offsetDateTimeAtOffset.getHour(), offsetDateTimeAtOffset.getMinute());
                    EnumMap enumMap = new EnumMap(DayOfWeek.class);
                    if (!listB.isEmpty()) {
                        Period zzfxVar = (Period) listB.get(0);
                        int i = 0;
                        while (zzfxVar != null) {
                            TimeOfWeek timeOfWeekB3 = zzfxVar.b();
                            TimeOfWeek timeOfWeekA2 = zzfxVar.a();
                            if (timeOfWeekB3 == null || timeOfWeekA2 == null) {
                                i++;
                                zzfxVar = i >= listB.size() ? null : (Period) listB.get(i);
                            } else {
                                DayOfWeek dayOfWeekC = timeOfWeekB3.c();
                                LocalTime localTimeD = timeOfWeekB3.d();
                                if (timeOfWeekB3.c() != timeOfWeekA2.c()) {
                                    List list = (List) enumMap.getOrDefault(dayOfWeekC, new ArrayList());
                                    list.add(nl9.a(localTimeD, b));
                                    enumMap.put(dayOfWeekC, list);
                                    zzfxVar = new zzfx(TimeOfWeek.a(DayOfWeek.values()[(dayOfWeekC.ordinal() + 1) % 7], LocalTime.c(0, 0)).a(), zzfxVar.a());
                                } else {
                                    i++;
                                    LocalTime localTimeD2 = timeOfWeekA2.d();
                                    List list2 = (List) enumMap.getOrDefault(dayOfWeekC, new ArrayList());
                                    nl9 nl9Var = nl9.c;
                                    localTimeD.getClass();
                                    dm3 dm3Var = new dm3(localTimeD, 2);
                                    localTimeD2.getClass();
                                    list2.add(new nl9(dm3Var, new dm3(localTimeD2, 2)));
                                    enumMap.put(dayOfWeekC, list2);
                                    if (i < listB.size()) {
                                        zzfxVar = (Period) listB.get(i);
                                    }
                                }
                            }
                        }
                    }
                    List list3 = (List) enumMap.get(dayOfWeek);
                    if (list3 == null) {
                        return Boolean.FALSE;
                    }
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        if (((nl9) it.next()).b(localTimeC)) {
                            return Boolean.TRUE;
                        }
                    }
                    return Boolean.FALSE;
                }
            }
        }
        return null;
    }
}
