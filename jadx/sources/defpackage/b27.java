package defpackage;

import java.text.ParseException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class b27 extends mob {
    public oua d;

    static {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static final boolean m(char c) {
        return mob.e(c) || c == '!' || c == '%' || c == '\'' || c == '~' || c == '*' || c == '+' || c == '-' || c == '.' || c == '_' || c == '`';
    }

    public final void i() {
        try {
            char cH = h(0);
            while (true) {
                if (cH != ' ' && cH != '\t') {
                    return;
                }
                a(1);
                cH = h(0);
            }
        } catch (ParseException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0032 A[Catch: ParseException -> 0x0036, LOOP:0: B:24:0x0001->B:20:0x0032, LOOP_END, TRY_LEAVE, TryCatch #0 {ParseException -> 0x0036, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x0011, B:9:0x0013, B:18:0x002d, B:13:0x001c, B:14:0x0021, B:15:0x0026, B:20:0x0032), top: B:24:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0036 A[SYNTHETIC] */
    public final void j(char[] cArr) {
        while (c()) {
            try {
                char cH = h(0);
                boolean zE = false;
                for (char c : cArr) {
                    switch (c) {
                        case 65533:
                            zE = mob.e(cH);
                            break;
                        case 65534:
                            zE = mob.f(cH);
                            break;
                        case 65535:
                            zE = mob.d(cH);
                            break;
                        default:
                            zE = cH == c;
                            break;
                    }
                    if (zE) {
                        if (zE) {
                            return;
                        } else {
                            a(1);
                        }
                    }
                }
                if (zE) {
                    return;
                } else {
                    a(1);
                }
            } catch (ParseException unused) {
                return;
            }
        }
    }

    public final ParseException k() {
        return new ParseException(String.valueOf(this.a), this.c);
    }

    public final String l() {
        int i = this.c;
        int i2 = this.b;
        if (i > i2) {
            return null;
        }
        return i == i2 ? "" : String.valueOf(this.a, i, i2 - i);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00bc A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0092 A[Catch: ParseException -> 0x00c9, TryCatch #4 {ParseException -> 0x00c9, blocks: (B:34:0x008c, B:36:0x0092, B:38:0x009c, B:47:0x00b0, B:48:0x00b3, B:49:0x00b6, B:50:0x00b9, B:52:0x00bd, B:53:0x00c1), top: B:124:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3 A[Catch: ParseException -> 0x00c9, TryCatch #4 {ParseException -> 0x00c9, blocks: (B:34:0x008c, B:36:0x0092, B:38:0x009c, B:47:0x00b0, B:48:0x00b3, B:49:0x00b6, B:50:0x00b9, B:52:0x00bd, B:53:0x00c1), top: B:124:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6 A[Catch: ParseException -> 0x00c9, TryCatch #4 {ParseException -> 0x00c9, blocks: (B:34:0x008c, B:36:0x0092, B:38:0x009c, B:47:0x00b0, B:48:0x00b3, B:49:0x00b6, B:50:0x00b9, B:52:0x00bd, B:53:0x00c1), top: B:124:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9 A[Catch: ParseException -> 0x00c9, TryCatch #4 {ParseException -> 0x00c9, blocks: (B:34:0x008c, B:36:0x0092, B:38:0x009c, B:47:0x00b0, B:48:0x00b3, B:49:0x00b6, B:50:0x00b9, B:52:0x00bd, B:53:0x00c1), top: B:124:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd A[Catch: ParseException -> 0x00c9, FALL_THROUGH, TryCatch #4 {ParseException -> 0x00c9, blocks: (B:34:0x008c, B:36:0x0092, B:38:0x009c, B:47:0x00b0, B:48:0x00b3, B:49:0x00b6, B:50:0x00b9, B:52:0x00bd, B:53:0x00c1), top: B:124:0x008c }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x00b0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:48:0x00b3. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:49:0x00b6. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void n(int r18) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b27.n(int):void");
    }

    public final String o() {
        char[] cArr = this.a;
        int i = this.c;
        try {
            if (mob.f(h(0))) {
                a(1);
                while (mob.f(h(0))) {
                    a(1);
                }
                return String.valueOf(cArr, i, this.c - i);
            }
            throw new ParseException(((Object) cArr) + ": Unexpected token at " + h(0), this.c);
        } catch (ParseException unused) {
            return String.valueOf(cArr, i, this.c - i);
        }
    }

    public final String p() throws ParseException {
        int i = this.c + 1;
        if (h(0) != '\"') {
            return null;
        }
        a(1);
        while (true) {
            int i2 = this.c;
            int i3 = this.b;
            char[] cArr = this.a;
            if (i2 >= i3) {
                throw new ParseException(((Object) cArr) + " getNextChar: End of buffer", this.c);
            }
            int i4 = i2 + 1;
            this.c = i4;
            char c = cArr[i2];
            if (c == '\"') {
                return String.valueOf(cArr, i, (i4 - i) - 1);
            }
            if (c == 0) {
                throw new ParseException(String.valueOf(cArr) + " :unexpected EOL", this.c);
            }
            if (c == '\\') {
                a(1);
            }
        }
    }

    public final String q() {
        int i = this.c;
        while (c() && m(h(0))) {
            try {
                a(1);
            } catch (ParseException unused) {
                return null;
            }
        }
        return String.valueOf(this.a, i, this.c - i);
    }
}
