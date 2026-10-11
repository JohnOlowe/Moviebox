package com.transsion.json.b;

import com.transsion.json.d;
import com.transsion.json.h;
import com.transsion.json.k;
import com.transsion.json.q;
import com.transsion.json.u;
import java.util.Map;

/* compiled from: source */
public class i extends a {
    public void a(Object obj) {
        String str;
        String str2;
        h b11 = b();
        q x10 = b11.x();
        Map map = (Map) obj;
        try {
            u H = b().H();
            for (Object next : map.keySet()) {
                if (next != null) {
                    str = next.toString();
                } else {
                    str = null;
                }
                x10.a(str);
                if (next != null) {
                    str2 = next.toString();
                } else {
                    str2 = null;
                }
                if (b11.o(str2, map.get(next))) {
                    n a11 = b11.a((d) null, map.get(next));
                    if (!(a11 instanceof g) || !((g) a11).a().booleanValue()) {
                        if (H.e()) {
                            b().E();
                        }
                        H.d();
                        if (next != null) {
                            b().u(next.toString());
                        } else {
                            b().u((String) null);
                        }
                    }
                    if (next != null) {
                        H.b(next.toString());
                    } else {
                        H.b((String) null);
                    }
                    a11.a(map.get(next));
                }
                x10.d();
            }
            b().D();
        } catch (Exception e11) {
            throw new k(String.format("%s: Error while trying to serialize.", new Object[]{x10}), e11);
        }
    }
}
