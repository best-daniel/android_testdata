package defpackage;

import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e8a {
    public static final e8a a;
    public static final e8a b;
    public static final e8a c;
    public static final e8a d;
    public static final HashMap e;
    public static final /* synthetic */ e8a[] f;

    /* JADX INFO: Fake field, exist only in values array */
    e8a EF1;

    static {
        e8a e8aVar = new e8a("svg", 0);
        e8a e8aVar2 = new e8a("a", 1);
        e8a e8aVar3 = new e8a("circle", 2);
        e8a e8aVar4 = new e8a("clipPath", 3);
        e8a e8aVar5 = new e8a("defs", 4);
        e8a e8aVar6 = new e8a("desc", 5);
        a = e8aVar6;
        e8a e8aVar7 = new e8a("ellipse", 6);
        e8a e8aVar8 = new e8a("g", 7);
        e8a e8aVar9 = new e8a("image", 8);
        e8a e8aVar10 = new e8a("line", 9);
        e8a e8aVar11 = new e8a("linearGradient", 10);
        e8a e8aVar12 = new e8a("marker", 11);
        e8a e8aVar13 = new e8a("mask", 12);
        e8a e8aVar14 = new e8a("path", 13);
        e8a e8aVar15 = new e8a("pattern", 14);
        e8a e8aVar16 = new e8a("polygon", 15);
        e8a e8aVar17 = new e8a("polyline", 16);
        e8a e8aVar18 = new e8a("radialGradient", 17);
        e8a e8aVar19 = new e8a("rect", 18);
        e8a e8aVar20 = new e8a("solidColor", 19);
        e8a e8aVar21 = new e8a("stop", 20);
        e8a e8aVar22 = new e8a(StringResourceStyler.KEY_STYLE, 21);
        e8a e8aVar23 = new e8a("SWITCH", 22);
        b = e8aVar23;
        e8a e8aVar24 = new e8a("symbol", 23);
        e8a e8aVar25 = new e8a("text", 24);
        e8a e8aVar26 = new e8a("textPath", 25);
        e8a e8aVar27 = new e8a("title", 26);
        c = e8aVar27;
        e8a e8aVar28 = new e8a("tref", 27);
        e8a e8aVar29 = new e8a("tspan", 28);
        e8a e8aVar30 = new e8a("use", 29);
        e8a e8aVar31 = new e8a("view", 30);
        e8a e8aVar32 = new e8a("UNSUPPORTED", 31);
        d = e8aVar32;
        f = new e8a[]{e8aVar, e8aVar2, e8aVar3, e8aVar4, e8aVar5, e8aVar6, e8aVar7, e8aVar8, e8aVar9, e8aVar10, e8aVar11, e8aVar12, e8aVar13, e8aVar14, e8aVar15, e8aVar16, e8aVar17, e8aVar18, e8aVar19, e8aVar20, e8aVar21, e8aVar22, e8aVar23, e8aVar24, e8aVar25, e8aVar26, e8aVar27, e8aVar28, e8aVar29, e8aVar30, e8aVar31, e8aVar32};
        e = new HashMap();
        for (e8a e8aVar33 : values()) {
            if (e8aVar33 == b) {
                e.put("switch", e8aVar33);
            } else if (e8aVar33 != d) {
                e.put(e8aVar33.name(), e8aVar33);
            }
        }
    }

    public static e8a valueOf(String str) {
        return (e8a) Enum.valueOf(e8a.class, str);
    }

    public static e8a[] values() {
        return (e8a[]) f.clone();
    }
}
