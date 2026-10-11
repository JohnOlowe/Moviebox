/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.future.d;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.j;
import com.transsion.transfer.androidasync.future.k;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.future.x;
import com.transsion.transfer.androidasync.future.z;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

public class l {
    public static /* synthetic */ void a(Iterator iterator, z z8, w w8, Exception exception) {
        l.e(iterator, z8, w8, exception);
    }

    public static f c(Iterable iterable, z z8) {
        w w8 = new w();
        l.e(iterable.iterator(), z8, w8, null);
        return w8;
    }

    public static f d(Object[] objectArray, z z8) {
        return l.c(Arrays.asList(objectArray), z8);
    }

    private static void e(Iterator object, z object2, w w8, Exception object3) {
        boolean bl;
        while (bl = object.hasNext()) {
            try {
                object3 = object.next();
            }
            catch (Exception exception) {
                continue;
            }
            object3 = object2.then(object3);
            Objects.requireNonNull(w8);
            Object object4 = new j(w8);
            object3 = object3.j((x)object4);
            object4 = new k((Iterator)object, (z)object2, w8);
            object3.e((d)object4);
            return;
        }
        if (object3 == null) {
            object2 = "empty list";
            object = new Exception((String)object2);
            w8.G((Exception)object);
        } else {
            w8.G((Exception)object3);
        }
    }
}

