package defpackage;

import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ecd {
    public static final i66 c = i66.t("applet", "base", "embed", "math", "meta", "object", "svg", "template");
    public static final x7b d = new x7b("script");
    public static final x7b e = new x7b(StringResourceStyler.KEY_STYLE);
    public static final i66 f = i66.t("area", "br", "col", "hr", "img", "input", "link", "param", "source", "track", "wbr");
    public static final i66 g;
    public final LinkedHashMap a = new LinkedHashMap();
    public final ArrayList b = new ArrayList();

    static {
        i66.u("input");
        i66.u("form");
        i66.u("script");
        i66.s("button", "input");
        i66.s("button", "input");
        g = i66.s("a", "area");
        i66.t("alternate", "author", "bookmark", "canonical", "cite", "help", "icon", "license", "next", "prefetch", "dns-prefetch", "prerender", "preconnect", "preload", "prev", "search", "subresource");
        i66.u("form");
        i66.u("input");
        i66.s("input", "textarea");
        i66.o(5, "audio", "img", "input", "source", "video");
        i66.u("iframe");
    }

    public ecd() {
        if (!"a".matches("[a-z0-9-]+")) {
            oq3.n("Invalid element name \"a\". Only lowercase letters, numbers and '-' allowed.");
            throw null;
        }
        if (c.contains("a")) {
            oq3.n("Element \"a\" is not supported.");
            throw null;
        }
    }

    public final void a(fcd fcdVar) {
        i66 i66Var = g;
        if (!i66Var.contains("a")) {
            oq3.n("Attribute \"href\" with a SafeUrl value can only be used by one of the following elements: ".concat(String.valueOf(i66Var)));
            return;
        }
        String str = fcdVar.a;
        the theVar = bcd.a;
        this.a.put("href", fof.g(str));
    }

    public final void b(String str) {
        the theVar = bcd.a;
        Iterator it = Arrays.asList(new dcd(bcd.a(fof.g(str)))).iterator();
        crf.s(!f.contains("a"), "Element \"%s\" is a void element and so cannot have content.", "a");
        crf.s(!d.d.equals("a"), "Element \"%s\" requires SafeScript contents, not SafeHTML or text.", "a");
        crf.s(!e.d.equals("a"), "Element \"%s\" requires SafeStyleSheet contents, not SafeHTML or text.", "a");
        while (it.hasNext()) {
            this.b.add(((dcd) it.next()).a);
        }
    }

    public final dcd c() {
        StringBuilder sb = new StringBuilder("<a");
        for (Map.Entry entry : this.a.entrySet()) {
            sb.append(' ');
            sb.append((String) entry.getKey());
            sb.append("=\"");
            sb.append(bcd.a((String) entry.getValue()));
            sb.append('\"');
        }
        boolean zContains = f.contains("a");
        sb.append('>');
        if (!zContains) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sb.append((String) obj);
            }
            sb.append("</a>");
        }
        return new dcd(sb.toString());
    }
}
