/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel$a;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel$getFilterItems$1;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel$getMovieList$2;
import com.transsion.shorttv._channel.ui.viewmodel.c;
import com.transsion.shorttv._channel.ui.viewmodel.d;
import com.transsion.shorttv._channel.ui.viewmodel.e;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import nr.a;

public final class ShortTvMovieViewModel
extends b {
    public static final ShortTvMovieViewModel$a f;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final a e;

    static {
        ShortTvMovieViewModel$a shortTvMovieViewModel$a;
        f = shortTvMovieViewModel$a = new ShortTvMovieViewModel$a(null);
    }

    public ShortTvMovieViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new c();
        this.b = object = LazyKt.b((Function0)object);
        object = new d();
        this.c = object = LazyKt.b((Function0)object);
        object = new e();
        this.d = object = LazyKt.b((Function0)object);
        this.e = object = (a)zg.c.e.a().h(a.class);
    }

    public static /* synthetic */ b0 c() {
        return ShortTvMovieViewModel.o();
    }

    public static /* synthetic */ b0 d() {
        return ShortTvMovieViewModel.g();
    }

    public static /* synthetic */ b0 e() {
        return ShortTvMovieViewModel.n();
    }

    public static final /* synthetic */ a f(ShortTvMovieViewModel shortTvMovieViewModel) {
        return shortTvMovieViewModel.e;
    }

    private static final b0 g() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 n() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 o() {
        b0 b02 = new b0();
        return b02;
    }

    public final void h(String string2) {
        Intrinsics.h(string2, "version");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        ShortTvMovieViewModel$getFilterItems$1 shortTvMovieViewModel$getFilterItems$1 = new ShortTvMovieViewModel$getFilterItems$1(this, string2, null);
        i.d(n02, i02, null, shortTvMovieViewModel$getFilterItems$1, 2, null);
    }

    public final LiveData i() {
        return this.j();
    }

    public final b0 j() {
        return (b0)this.b.getValue();
    }

    public final void k(int n8, int n9, String string2, Map map2, boolean bl) {
        String[] stringArray;
        Iterator iterator;
        boolean bl2;
        Object object;
        int n10;
        Object object2;
        JsonObject jsonObject = new JsonObject();
        Object object3 = n8;
        jsonObject.addProperty("page", (Number)object3);
        object3 = n9;
        Object object4 = "perPage";
        jsonObject.addProperty((String)object4, (Number)object3);
        object3 = "channelId";
        Object object5 = string2;
        jsonObject.addProperty((String)object3, string2);
        if (map2 != null) {
            boolean bl3;
            object3 = map2.entrySet().iterator();
            while (bl3 = object3.hasNext()) {
                object4 = (Map.Entry)object3.next();
                Object object6 = (CharSequence)object4.getValue();
                int n11 = 2;
                boolean bl4 = false;
                String string3 = null;
                object2 = ",";
                n10 = 0;
                object = null;
                bl2 = StringsKt.c0((CharSequence)object6, (CharSequence)object2, false, n11, null);
                if (bl2) {
                    object6 = new JsonArray();
                    iterator = object4.getValue();
                    object = iterator;
                    object = (CharSequence)((Object)iterator);
                    stringArray = new String[]{object2};
                    int n12 = 6;
                    iterator = ((Iterable)StringsKt.S0((CharSequence)object, stringArray, false, 0, n12, null)).iterator();
                    while (bl4 = iterator.hasNext()) {
                        string3 = (String)iterator.next();
                        ((JsonArray)object6).add(string3);
                    }
                    object4 = (String)object4.getKey();
                    jsonObject.add((String)object4, (JsonElement)object6);
                    continue;
                }
                object6 = (String)object4.getKey();
                object4 = (String)object4.getValue();
                jsonObject.addProperty((String)object6, (String)object4);
            }
        }
        object2 = u0.a(this);
        object = y0.b();
        object3 = stringArray;
        object4 = this;
        bl2 = bl;
        object5 = string2;
        iterator = map2;
        stringArray = new ShortTvMovieViewModel$getMovieList$2(jsonObject, this, bl, string2, map2, null);
        object5 = object2;
        iterator = object;
        object2 = stringArray;
        n10 = 2;
        i.d((n0)object5, (CoroutineContext)object, null, (Function2)stringArray, n10, null);
    }

    public final LiveData l() {
        return this.m();
    }

    public final b0 m() {
        return (b0)this.c.getValue();
    }
}

