/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b$a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class g$b {
    private g$b() {
    }

    public /* synthetic */ g$b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final g c() {
        return (g)g.b().getValue();
    }

    public final g a(Context object) {
        block6: {
            block5: {
                if (object == null) break block5;
                boolean bl = object instanceof u;
                if (bl) {
                    g$b g$b = g.h;
                    object = (u)object;
                    object = g$b.b((u)object);
                } else {
                    object = g.h.c();
                }
                if (object != null) break block6;
            }
            object = this.c();
        }
        return object;
    }

    public final g b(u object) {
        Map map2 = g.c();
        object = (g)map2.get(object);
        if (object == null) {
            object = this.c();
        }
        return object;
    }

    public final g d(u u8) {
        Intrinsics.h(u8, "lifecycleOwner");
        Map map2 = g.c();
        Object object = map2.get(u8);
        if (object == null) {
            object = new Object(u8, null);
            Lifecycle lifecycle = u8.getLifecycle();
            g$b$a g$b$a = new g$b$a();
            lifecycle.a(g$b$a);
            map2.put(u8, object);
        }
        return (g)object;
    }
}

