package com.transsion.transfer.androidasync.future;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: source */
public class l {
    public static f c(Iterable iterable, z zVar) {
        w wVar = new w();
        e(iterable.iterator(), zVar, wVar, (Exception) null);
        return wVar;
    }

    public static f d(Object[] objArr, z zVar) {
        return c(Arrays.asList(objArr), zVar);
    }

    /* access modifiers changed from: private */
    public static void e(Iterator it, z zVar, w wVar, Exception e11) {
        while (it.hasNext()) {
            try {
                f then = zVar.then(it.next());
                Objects.requireNonNull(wVar);
                then.j(new j(wVar)).e(new k(it, zVar, wVar));
                return;
            } catch (Exception e12) {
                e11 = e12;
            }
        }
        if (e11 == null) {
            wVar.G(new Exception("empty list"));
        } else {
            wVar.G(e11);
        }
    }
}
