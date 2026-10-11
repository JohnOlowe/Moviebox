/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.os.Parcelable;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.home.viewmodel.UGCRankingViewModel$a;
import com.transsion.home.viewmodel.UGCRankingViewModel$startRequest$1;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import ol.d;
import zg.c;

public final class UGCRankingViewModel
extends t0 {
    public static final UGCRankingViewModel$a g;
    public static final int h;
    private final b0 a;
    private final b0 b;
    private String c;
    private final d d;
    private String e;
    private String f;

    static {
        UGCRankingViewModel$a uGCRankingViewModel$a;
        g = uGCRankingViewModel$a = new UGCRankingViewModel$a(null);
        h = 8;
    }

    public UGCRankingViewModel() {
        Object object = new b0();
        this.a = object;
        object = new b0();
        this.b = object;
        this.c = "1";
        this.d = object = (d)zg.c.e.a().h(d.class);
        this.f = "";
    }

    public static final /* synthetic */ void b(UGCRankingViewModel uGCRankingViewModel, UGCRankAllData uGCRankAllData) {
        uGCRankingViewModel.i(uGCRankAllData);
    }

    public static final /* synthetic */ String c(UGCRankingViewModel uGCRankingViewModel) {
        return uGCRankingViewModel.e;
    }

    public static final /* synthetic */ String d(UGCRankingViewModel uGCRankingViewModel) {
        return uGCRankingViewModel.c;
    }

    public static final /* synthetic */ d e(UGCRankingViewModel uGCRankingViewModel) {
        return uGCRankingViewModel.d;
    }

    public static final /* synthetic */ String f(UGCRankingViewModel uGCRankingViewModel) {
        return uGCRankingViewModel.f;
    }

    public static final /* synthetic */ void g(UGCRankingViewModel uGCRankingViewModel, UGCRankAllData uGCRankAllData) {
        uGCRankingViewModel.o(uGCRankAllData);
    }

    public static final /* synthetic */ void h(UGCRankingViewModel uGCRankingViewModel, String string2) {
        uGCRankingViewModel.c = string2;
    }

    private final void i(UGCRankAllData uGCRankAllData) {
        if (uGCRankAllData != null) {
            ArrayList arrayList;
            Object object = uGCRankAllData.getItems();
            if (object != null) {
                boolean bl;
                object = (Iterable)object;
                arrayList = new ArrayList();
                object = object.iterator();
                while (bl = object.hasNext()) {
                    String string2;
                    Object e9 = object.next();
                    Object object2 = e9;
                    object2 = (UGCContent)e9;
                    String string3 = ((UGCContent)object2).getTopicType();
                    boolean bl2 = Intrinsics.c(string3, string2 = "UGC_VIDEO");
                    if (!bl2 || (object2 = ((UGCContent)object2).getVideo()) == null) continue;
                    arrayList.add(e9);
                }
            } else {
                arrayList = null;
            }
            uGCRankAllData.setItems(arrayList);
        }
    }

    private final void o(UGCRankAllData iterator) {
        int n8;
        String string2 = iterator != null ? ((UGCRankAllData)((Object)iterator)).getOps() : null;
        if (string2 != null && (n8 = string2.length()) != 0 && iterator != null && (iterator = ((UGCRankAllData)((Object)iterator)).getItems()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                int n9;
                int n10;
                String string3;
                Parcelable parcelable = (UGCContent)iterator.next();
                Object object = ((UGCContent)parcelable).getVideo();
                parcelable = ((UGCContent)parcelable).getCollection();
                if (object != null && ((string3 = ((UGCVideo)object).getOps()) == null || (n10 = string3.length()) == 0)) {
                    ((UGCVideo)object).setOps(string2);
                }
                if (parcelable == null || (object = ((UGCCollection)parcelable).getOps()) != null && (n9 = object.length()) != 0) continue;
                ((UGCCollection)parcelable).setOps(string2);
            }
        }
    }

    private final void p(boolean bl) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        UGCRankingViewModel$startRequest$1 uGCRankingViewModel$startRequest$1 = new UGCRankingViewModel$startRequest$1(bl, this, null);
        i.d(n02, i02, null, uGCRankingViewModel$startRequest$1, 2, null);
    }

    public final b0 j() {
        return this.b;
    }

    public final b0 k() {
        return this.a;
    }

    public final void l(String string2, String string3) {
        Intrinsics.h(string3, "tabId");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getRankData: category=");
        stringBuilder.append(string2);
        stringBuilder.append(", tabId=");
        stringBuilder.append(string3);
        String string4 = stringBuilder.toString();
        a$a.f(a$a, "UGCRankingViewModel", string4, false, 4, null);
        this.e = string2;
        this.f = string3;
        this.c = "1";
        this.p(false);
    }

    public final void m() {
        a$a a$a = lg.a.a;
        String string2 = this.c;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("loadMore: currentPage=");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        a$a.f(a$a, "UGCRankingViewModel", (String)charSequence, false, 4, null);
        this.p(true);
    }

    public final void n() {
        a$a a$a = lg.a.a;
        String string2 = this.e;
        String string3 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("refresh: category=");
        stringBuilder.append(string2);
        stringBuilder.append(", tabId=");
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        a$a.f(a$a, "UGCRankingViewModel", string3, false, 4, null);
        this.c = "1";
        this.p(false);
    }
}

