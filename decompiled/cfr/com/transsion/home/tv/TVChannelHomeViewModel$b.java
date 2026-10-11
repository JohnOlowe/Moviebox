/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import androidx.lifecycle.b0;
import com.transsion.home.tv.TVChannelHomeViewModel;
import com.transsion.home.tv.bean.CountryDataBean;
import com.transsion.home.tv.bean.CountryItem;
import kotlin.collections.CollectionsKt;
import lg.a$a;
import sg.a;

public final class TVChannelHomeViewModel$b
extends a {
    final /* synthetic */ TVChannelHomeViewModel d;
    final /* synthetic */ boolean e;

    TVChannelHomeViewModel$b(TVChannelHomeViewModel tVChannelHomeViewModel, boolean bl) {
        this.d = tVChannelHomeViewModel;
        this.e = bl;
    }

    public void a(String object, String string2) {
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        String string3 = "loadCountryList failed code=";
        charSequence.append(string3);
        charSequence.append((String)object);
        charSequence.append(" msg=");
        charSequence.append(string2);
        object = charSequence.toString();
        boolean bl = true;
        charSequence = "TVChannelHomeViewModel";
        a$a.i((String)charSequence, (String)object, bl);
        boolean bl2 = this.e;
        if (!bl2) {
            object = this.d.q();
            bl = false;
            string2 = null;
            ((b0)object).q(null);
            object = this.d.p();
            ((b0)object).q(null);
        }
    }

    public void e(CountryDataBean object) {
        Object object2;
        if (object == null || (object2 = ((CountryDataBean)object).getItems()) == null) {
            object2 = CollectionsKt.l();
        }
        this.d.m().q(object2);
        boolean bl = this.e;
        String string2 = "TVChannelHomeViewModel";
        if (bl) {
            lg.a.a.c(string2, "loadCountryList success, country list updated, cache hit skip refresh", false);
            return;
        }
        bl = false;
        object2 = null;
        object = object != null ? ((CountryDataBean)object).getCurrentCountry() : null;
        this.d.q().q(object);
        a$a a$a = lg.a.a;
        if (object != null) {
            object2 = ((CountryItem)object).getCountryName();
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "loadCountryList success, first=";
        stringBuilder.append(string3);
        stringBuilder.append((String)object2);
        object2 = stringBuilder.toString();
        a$a.c(string2, (String)object2, false);
        if (object != null && (object = ((CountryItem)object).getCountryCode()) != null) {
            object2 = this.d;
            TVChannelHomeViewModel.h((TVChannelHomeViewModel)object2, (String)object);
        }
    }
}

