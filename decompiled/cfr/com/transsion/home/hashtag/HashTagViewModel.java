/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.R$string;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.hashtag.HashTagViewModel$DeeplinkTag;
import com.transsion.home.hashtag.HashTagViewModel$HashtagPayload;
import com.transsion.home.hashtag.HashTagViewModel$loadHashTagList$1;
import com.transsion.home.hashtag.HashTagViewModel$onTagClicked$1;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.home.hashtag.model.HashTagItemType;
import com.transsion.home.hashtag.model.HashTagTab;
import com.transsion.home.net.HashTagListRequest;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lg.a$a;
import okhttp3.RequestBody;
import ol.a;
import zg.c;

public final class HashTagViewModel
extends b {
    private final Application b;
    private final a c;
    private List d;
    private UGCVideoHashTag e;
    private List f;
    private String g;
    private int h;
    private String i;
    private final Map j;
    private final Map k;
    private final Map l;
    private final Map m;
    private final Map n;
    private t1 o;

    public HashTagViewModel(Application linkedHashMap) {
        Intrinsics.h(linkedHashMap, "application");
        super((Application)((Object)linkedHashMap));
        this.b = linkedHashMap;
        linkedHashMap = (a)zg.c.e.a().h(a.class);
        this.c = linkedHashMap;
        linkedHashMap = CollectionsKt.l();
        this.d = linkedHashMap;
        this.g = "ForYou";
        this.j = linkedHashMap = new LinkedHashMap();
        this.k = linkedHashMap = new LinkedHashMap();
        this.l = linkedHashMap = new LinkedHashMap();
        this.m = linkedHashMap = new LinkedHashMap();
        this.n = linkedHashMap = new LinkedHashMap();
    }

    public static final /* synthetic */ RequestBody c(HashTagViewModel hashTagViewModel, String string2, int n8, Set set) {
        return hashTagViewModel.l(string2, n8, set);
    }

    public static final /* synthetic */ String d(HashTagViewModel hashTagViewModel) {
        return hashTagViewModel.g;
    }

    public static final /* synthetic */ a e(HashTagViewModel hashTagViewModel) {
        return hashTagViewModel.c;
    }

    public static final /* synthetic */ void f(HashTagViewModel hashTagViewModel, String string2, Set set, boolean bl, String string3, String string4) {
        hashTagViewModel.n(string2, set, bl, string3, string4);
    }

    public static final /* synthetic */ void g(HashTagViewModel hashTagViewModel, String string2, int n8, Set set, boolean bl, BaseDto baseDto) {
        hashTagViewModel.o(string2, n8, set, bl, baseDto);
    }

    private final List h(Set collection, boolean bl) {
        Object object;
        if (bl && (object = (Collection)this.f) != null && !(bl = object.isEmpty())) {
            HashTagItemType hashTagItemType = HashTagItemType.TAGS;
            List list2 = this.f;
            List list3 = CollectionsKt.R0(collection);
            int n8 = 56;
            object = new HashTagItem(hashTagItemType, list2, list3, null, null, null, n8, null);
            collection = CollectionsKt.e(object);
        } else {
            collection = null;
        }
        return collection;
    }

    private final List i(List list2, Set set, boolean bl) {
        List list3;
        if (bl) {
            int n8;
            list3 = CollectionsKt.c();
            Object object = this.f;
            if (object != null && (n8 = object.isEmpty()) == 0) {
                Object object2 = HashTagItemType.TAGS;
                Object object3 = this.f;
                List list4 = CollectionsKt.R0(set);
                int n9 = 56;
                object = new HashTagItem((HashTagItemType)((Object)object2), (List)object3, list4, null, null, null, n9, null);
                list3.add(object);
                a$a a$a = lg.a.a;
                object = this.f;
                if (object != null) {
                    n8 = object.size();
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
                int n10 = set.size();
                object2 = new StringBuilder();
                object3 = "buildFinalData: insert tags item, tags size=";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(object);
                object = ", selected size=";
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(n10);
                String string2 = ((StringBuilder)object2).toString();
                int n11 = 4;
                String string3 = "HashTagViewModel";
                a$a.f(a$a, string3, string2, false, n11, null);
            }
            object = list2;
            object = list2;
            list3.addAll(object);
            list3 = CollectionsKt.a(list3);
        } else {
            list3 = list2;
        }
        return list3;
    }

    private final List j(Set collection) {
        boolean bl;
        List list2 = CollectionsKt.c();
        UGCVideoHashTag uGCVideoHashTag = this.e;
        if (uGCVideoHashTag != null) {
            list2.add(uGCVideoHashTag);
        }
        if (!(bl = (collection = (Collection)collection).isEmpty())) {
            list2.addAll(collection);
        }
        return CollectionsKt.a(list2);
    }

    private final HashTagItem k(UGCContent uGCContent) {
        String string2 = uGCContent.getTopicType();
        boolean bl = Intrinsics.c(string2, "UGC_VIDEO");
        HashTagItem hashTagItem = null;
        if (bl) {
            UGCVideo uGCVideo = uGCContent.getVideo();
            if (uGCVideo != null) {
                HashTagItemType hashTagItemType = HashTagItemType.HASHTAG_CARD;
                int n8 = 54;
                HashTagItem hashTagItem2 = hashTagItem;
                hashTagItem = new HashTagItem(hashTagItemType, null, null, uGCVideo, null, null, n8, null);
            }
        } else {
            a$a a$a = lg.a.a;
            string2 = uGCContent.getTopicType();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "convertToHashTagItem: unknown or unsupported content type=";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            String string4 = stringBuilder.toString();
            int n9 = 4;
            String string5 = "HashTagViewModel";
            a$a.z(a$a, string5, string4, false, n9, null);
        }
        return hashTagItem;
    }

    private final RequestBody l(String string2, int n8, Set object) {
        List list2 = this.j((Set)object);
        String string3 = this.i;
        int n9 = this.h;
        Object object2 = object;
        object = new HashTagListRequest(n8, 20, list2, string3, n9, string2);
        string2 = com.blankj.utilcode.util.o.j(object);
        object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("createRequestBody: request=");
        ((StringBuilder)object3).append(string2);
        String string4 = ((StringBuilder)object3).toString();
        a$a.f((a$a)object2, "HashTagViewModel", string4, false, 4, null);
        object3 = bh.b.a;
        Intrinsics.e(string2);
        return ((b$a)object3).a(string2);
    }

    private final void n(String string2, Set set, boolean bl, String string3, String string4) {
        HashTagViewModel hashTagViewModel = this;
        Object object = string2;
        boolean bl2 = bl;
        Object object2 = this.m;
        Object object3 = object2.get(string2);
        Object object4 = null;
        if (object3 == null) {
            object3 = new b0(null);
            object2.put(string2, object3);
        }
        Object object5 = object3;
        object5 = (b0)object3;
        object2 = set;
        List list2 = hashTagViewModel.h(set, bl2);
        Object object6 = lg.a.a;
        if (list2 != null) {
            int n8 = list2.size();
            object4 = n8;
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("handleError: errorMsg=");
        object3 = string3;
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append(", errorCode=");
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append(", errorData size=");
        ((StringBuilder)object2).append(object4);
        String string5 = ((StringBuilder)object2).toString();
        int n9 = 4;
        String string6 = "HashTagViewModel";
        a$a.f((a$a)object6, string6, string5, false, n9, null);
        String string7 = "";
        object2 = object6;
        object4 = string4;
        object6 = new RefreshBaseDto(string3, string4, list2, string7, bl);
        ((b0)object5).n(object6);
        if (bl2) {
            object2 = hashTagViewModel.n;
            object3 = object2.get(object);
            if (object3 == null) {
                object4 = Boolean.FALSE;
                object3 = new b0(object4);
                object2.put(object, object3);
            }
            object3 = (b0)object3;
            object = Boolean.FALSE;
            ((b0)object3).n(object);
        }
    }

    private final void o(String string2, int n8, Set set, boolean bl, BaseDto object) {
        String string3;
        Object object2 = ((BaseDto)object).getCode();
        boolean bl2 = Intrinsics.c(object2, string3 = "0");
        if (bl2 && (object2 = ((BaseDto)object).getData()) != null) {
            Object object3 = object = ((BaseDto)object).getData();
            object3 = (UGCContentList)object;
            object2 = this;
            string3 = string2;
            Set set2 = set;
            this.p(string2, n8, set, bl, (UGCContentList)object3);
        } else {
            Object object4 = lg.a.a;
            object2 = ((BaseDto)object).getCode();
            string3 = ((BaseDto)object).getMsg();
            Object object5 = new StringBuilder();
            String string4 = "loadHashTagList failed: code=";
            ((StringBuilder)object5).append(string4);
            ((StringBuilder)object5).append((String)object2);
            ((StringBuilder)object5).append(", msg=");
            ((StringBuilder)object5).append(string3);
            object2 = ((StringBuilder)object5).toString();
            boolean bl3 = true;
            object5 = "HashTagViewModel";
            ((a$a)object4).i((String)object5, (String)object2, bl3);
            object4 = ((BaseDto)object).getMsg();
            if (object4 == null) {
                object4 = "";
            }
            Object object6 = object4;
            object4 = ((BaseDto)object).getCode();
            if (object4 == null) {
                object4 = "-1";
            }
            Object object7 = object4;
            object2 = this;
            string3 = string2;
            object5 = set;
            this.n(string2, set, bl, (String)object6, (String)object4);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void p(String string2, int n8, Set set, boolean bl, UGCContentList uGCContentList) {
        void var13_15;
        Object object;
        boolean bl2;
        Object object2;
        HashTagViewModel hashTagViewModel = this;
        Object object3 = string2;
        boolean bl3 = bl;
        if (uGCContentList == null || (object2 = uGCContentList.getItems()) == null) {
            object2 = CollectionsKt.l();
        }
        object2 = (Iterable)object2;
        Object object4 = new ArrayList();
        object2 = object2.iterator();
        while (bl2 = object2.hasNext()) {
            object = (UGCContent)object2.next();
            if ((object = this.k((UGCContent)object)) == null) continue;
            object4.add(object);
        }
        if (uGCContentList != null && (object2 = uGCContentList.getPager()) != null && (object2 = ((Pager)object2).getHasMore()) != null) {
            boolean n9 = (Boolean)object2;
        } else {
            boolean bl4 = false;
            object2 = null;
        }
        object = (boolean)var13_15;
        hashTagViewModel.l.put(object3, object);
        object = lg.a.a;
        int n9 = object4.size();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("loadHashTagList success, tabSort=");
        charSequence.append((String)object3);
        charSequence.append(", page=");
        charSequence.append(n8);
        String string3 = ", size=";
        charSequence.append(string3);
        charSequence.append(n9);
        charSequence.append(", hasMore=");
        charSequence.append((boolean)var13_15);
        String string4 = charSequence.toString();
        int n10 = 4;
        Object object5 = object;
        a$a.f((a$a)object, "HashTagViewModel", string4, false, n10, null);
        object2 = set;
        List list2 = this.i((List)object4, set, bl3);
        int n11 = list2.size();
        object4 = new StringBuilder();
        charSequence = "loadHashTagList: finalData size=";
        ((StringBuilder)object4).append((String)charSequence);
        ((StringBuilder)object4).append(n11);
        string4 = ((StringBuilder)object4).toString();
        Object object6 = "HashTagViewModel";
        a$a.f((a$a)object, (String)object6, string4, false, n10, null);
        object2 = hashTagViewModel.m;
        object4 = object2.get(object3);
        if (object4 == null) {
            bl2 = false;
            object = null;
            object4 = new b0(null);
            object2.put(object3, object4);
        }
        object5 = object4;
        object5 = (b0)object4;
        object = "0";
        charSequence = "";
        object4 = "";
        object2 = object6;
        object6 = new RefreshBaseDto((String)object4, (String)object, list2, (String)charSequence, bl);
        ((b0)object5).n(object6);
        if (bl3) {
            object2 = hashTagViewModel.n;
            object4 = object2.get(object3);
            if (object4 == null) {
                object = Boolean.FALSE;
                object4 = new b0(object);
                object2.put(object3, object4);
            }
            object4 = (b0)object4;
            object3 = Boolean.FALSE;
            ((b0)object4).n(object3);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void t(String string2, boolean bl) {
        HashTagViewModel$loadHashTagList$1 hashTagViewModel$loadHashTagList$1;
        void var5_8;
        HashTagViewModel hashTagViewModel = this;
        String string3 = string2;
        Integer n8 = (Integer)this.k.get(string2);
        int n9 = n8 != null ? n8 : 1;
        int n10 = n9;
        Set set = (Set)hashTagViewModel.j.get(string3);
        if (set == null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
        }
        void var8_12 = var5_8;
        a$a a$a = lg.a.a;
        n9 = var5_8.size();
        Object object = new StringBuilder();
        ((StringBuilder)object).append("loadHashTagList: start, tabSort=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", page=");
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", isRefresh=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", selectedTags=");
        ((StringBuilder)object).append(n9);
        String string4 = ((StringBuilder)object).toString();
        a$a.f(a$a, "HashTagViewModel", string4, false, 4, null);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        HashTagViewModel$loadHashTagList$1 hashTagViewModel$loadHashTagList$12 = hashTagViewModel$loadHashTagList$1;
        object = this;
        string3 = string2;
        hashTagViewModel$loadHashTagList$1 = new HashTagViewModel$loadHashTagList$1(this, string2, n10, (Set)var8_12, bl, null);
        kotlinx.coroutines.i.d(n02, i02, null, hashTagViewModel$loadHashTagList$1, 2, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void z(String var1_1) {
        block6: {
            var2_2 = this.m;
            var3_3 = var2_2.get(var1_1);
            var4_4 = 0;
            var5_5 = null;
            if (var3_3 == null) {
                var3_3 = new b0(null);
                var2_2.put(var1_1, var3_3);
            }
            if ((var2_2 = (RefreshBaseDto)(var3_3 = (b0)var3_3).f()) == null || (var2_2 = (List)var2_2.getData()) == null) {
                var2_2 = CollectionsKt.l();
            }
            if ((var1_1 = (Set)(var6_6 /* !! */  = this.j).get(var1_1)) == null) {
                var1_1 = new LinkedHashSet();
            }
            if ((var6_6 /* !! */  = (Collection)this.f) != null && !(var7_7 = var6_6 /* !! */ .isEmpty())) {
                var8_8 /* !! */  = HashTagItemType.TAGS;
                var9_9 = this.f;
                var1_1 = (Iterable)var1_1;
                var10_10 = CollectionsKt.R0((Iterable)var1_1);
                var11_11 = 56;
                var12_12 /* !! */  = var5_5;
                var5_5 = new HashTagItem((HashTagItemType)var8_8 /* !! */ , var9_9, var10_10, null, null, null, var11_11, null);
            }
            if (var5_5 == null) lbl-1000:
            // 3 sources

            {
                while (true) {
                    continue;
                    break;
                }
            }
            var1_1 = var2_2;
            var1_1 = (Collection)var2_2;
            var7_7 = var1_1.isEmpty();
            if (var7_7) break block6;
            var7_7 = false;
            var6_6 /* !! */  = ((HashTagItem)var2_2.get(0)).getType();
            if (var6_6 /* !! */  != (var12_12 /* !! */  = HashTagItemType.TAGS)) break block6;
            var1_1 = CollectionsKt.c();
            var1_1.add(var5_5);
            var2_2 = (Iterable)var2_2;
            var4_4 = 1;
            var2_2 = CollectionsKt.d0((Iterable)var2_2, var4_4);
            var1_1.addAll(var2_2);
            var2_2 = CollectionsKt.a((List)var1_1);
            ** GOTO lbl-1000
        }
        var2_2 = CollectionsKt.c();
        var2_2.add(var5_5);
        var2_2.addAll(var1_1);
        var2_2 = CollectionsKt.a((List)var2_2);
        ** while (true)
        var8_8 /* !! */  = var2_2;
        var5_5 = var1_1;
        var1_1 = new RefreshBaseDto("", "0", var2_2, "", true);
        var3_3.n(var1_1);
    }

    public final void A(String string2) {
        Intrinsics.h(string2, "tabSort");
        Object object = this.k;
        boolean bl = true;
        Object object2 = bl ? 1 : 0;
        object.put(string2, object2);
        Object object3 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("refresh: tabSort=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", reset page to 1");
        String string3 = ((StringBuilder)object).toString();
        int n8 = 4;
        String string4 = "HashTagViewModel";
        a$a.f((a$a)object3, string4, string3, false, n8, null);
        object = this.n;
        object2 = object.get(string2);
        if (object2 == null) {
            object3 = Boolean.FALSE;
            object2 = new b0(object3);
            object.put(string2, object2);
        }
        object2 = (b0)object2;
        object = Boolean.TRUE;
        ((b0)object2).n(object);
        this.t(string2, bl);
    }

    public final List m() {
        return this.d;
    }

    public final boolean q(String object) {
        Intrinsics.h(object, "tabSort");
        Map map2 = this.l;
        object = (Boolean)map2.get(object);
        boolean bl = object != null ? (Boolean)object : true;
        return bl;
    }

    public final void r(UGCVideoHashTag uGCVideoHashTag, List list2, int n8, String objectArray) {
        int n9;
        int n10;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        HashTagViewModel hashTagViewModel = this;
        Iterator iterator = uGCVideoHashTag;
        int n11 = n8;
        Object object5 = objectArray;
        LinkedHashSet linkedHashSet = null;
        this.e = uGCVideoHashTag;
        int n12 = 1;
        int n13 = 0;
        Object object6 = null;
        if (list2 != null) {
            boolean bl;
            object4 = list2;
            object4 = list2;
            object3 = new ArrayList();
            object4 = object4.iterator();
            while (bl = object4.hasNext()) {
                int n14;
                object = object2 = object4.next();
                object = ((UGCVideoHashTag)object2).getTitle();
                if (object != null && (n14 = object.length()) != 0) {
                    n14 = 0;
                    object = null;
                } else {
                    n14 = n12;
                }
                if (n14 != 0) continue;
                object3.add(object2);
            }
        } else {
            n10 = 0;
            object3 = null;
        }
        hashTagViewModel.f = object3;
        hashTagViewModel.h = n11;
        hashTagViewModel.i = object5;
        hashTagViewModel.g = object4 = "ForYou";
        object3 = lg.a.a;
        if (iterator != null) {
            iterator = uGCVideoHashTag.getTitle();
        } else {
            n9 = 0;
            iterator = null;
        }
        if (list2 != null) {
            n13 = list2.size();
            object6 = n13;
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("init: hashTag=");
        ((StringBuilder)object2).append((String)((Object)iterator));
        ((StringBuilder)object2).append(", hashTags size=");
        ((StringBuilder)object2).append(object6);
        ((StringBuilder)object2).append(", tabId=");
        ((StringBuilder)object2).append(n11);
        ((StringBuilder)object2).append(", ugcVideoId=");
        ((StringBuilder)object2).append((String)object5);
        object = ((StringBuilder)object2).toString();
        int n15 = 4;
        a$a.f((a$a)object3, "HashTagViewModel", (String)object, false, n15, null);
        Object object7 = hashTagViewModel.b;
        int n16 = R$string.item_tab_hash_tag_for_you;
        object7 = ((Context)object7).getString(n16);
        object5 = "getString(...)";
        Intrinsics.g(object7, (String)object5);
        iterator = new Iterator((String)object4, (String)object7, n12 != 0);
        object6 = hashTagViewModel.b;
        int n17 = R$string.item_tab_hash_tag_most_viewed;
        object = ((Context)object6).getString(n17);
        Intrinsics.g(object, (String)object5);
        object2 = "MostViewed";
        object3 = object7;
        object7 = new HashTagTab((String)object2, (String)object, false, n15, null);
        object4 = hashTagViewModel.b;
        n10 = R$string.item_tab_hash_tag_new;
        object4 = ((Context)object4).getString(n10);
        Intrinsics.g(object4, (String)object5);
        int n18 = 4;
        String string2 = "New";
        object6 = new HashTagTab(string2, (String)object4, false, n18, null);
        n16 = 3;
        object5 = new HashTagTab[n16];
        object5[0] = iterator;
        object5[n12] = object7;
        n9 = 2;
        object5[n9] = object6;
        iterator = CollectionsKt.o((Object[])object5);
        hashTagViewModel.d = iterator;
        iterator = ((Iterable)((Object)iterator)).iterator();
        while ((n11 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object7 = (HashTagTab)iterator.next();
            object5 = hashTagViewModel.j;
            object7 = ((HashTagTab)object7).getId();
            linkedHashSet = new LinkedHashSet();
            object5.put(object7, linkedHashSet);
        }
    }

    public final LiveData s(String string2) {
        Intrinsics.h(string2, "tabSort");
        Map map2 = this.m;
        Object object = map2.get(string2);
        if (object == null) {
            object = new Object(null);
            map2.put(string2, object);
        }
        return (LiveData)object;
    }

    public final void u(String string2) {
        Object object = "tabSort";
        Intrinsics.h(string2, (String)object);
        int n8 = this.q(string2);
        if (n8 == 0) {
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("loadMore: no more data, tabSort=");
            ((StringBuilder)object).append(string2);
            String string3 = ((StringBuilder)object).toString();
            a$a.f(a$a, "HashTagViewModel", string3, false, 4, null);
            return;
        }
        object = (Integer)this.k.get(string2);
        int n9 = 1;
        n8 = object != null ? (Integer)object : n9;
        Comparable<Integer> comparable = n8 += n9;
        this.k.put(string2, comparable);
        a$a a$a = lg.a.a;
        comparable = new Comparable<Integer>();
        ((StringBuilder)comparable).append("loadMore: tabSort=");
        ((StringBuilder)comparable).append(string2);
        ((StringBuilder)comparable).append(", page=");
        ((StringBuilder)comparable).append(n8);
        String string4 = ((StringBuilder)comparable).toString();
        a$a.f(a$a, "HashTagViewModel", string4, false, 4, null);
        this.t(string2, false);
    }

    public final LiveData v(String string2) {
        Intrinsics.h(string2, "tabSort");
        Map map2 = this.n;
        Object object = map2.get(string2);
        if (object == null) {
            Boolean bl = Boolean.FALSE;
            object = new Object(bl);
            map2.put(string2, object);
        }
        return (LiveData)object;
    }

    public final void w(String string2) {
        boolean bl;
        String string3;
        int n8;
        HashTagViewModel hashTagViewModel = this;
        String string4 = string2;
        Intrinsics.h(string2, "tabSort");
        Object object = lg.a.a;
        Object object2 = this.g;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("onTabSelected: tabSort=");
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(", previous=");
        ((StringBuilder)object3).append((String)object2);
        Object object4 = ((StringBuilder)object3).toString();
        int n9 = 4;
        boolean bl2 = false;
        object3 = "HashTagViewModel";
        String string5 = null;
        a$a.f((a$a)object, (String)object3, (String)object4, false, n9, null);
        object2 = this.d;
        int n10 = CollectionsKt.v((Iterable)object2, 10);
        object = new ArrayList(n10);
        object2 = object2.iterator();
        while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            object4 = object3 = object2.next();
            object4 = (HashTagTab)object3;
            bl2 = Intrinsics.c(((HashTagTab)object4).getId(), string4);
            n8 = 3;
            string5 = null;
            n9 = 0;
            string3 = null;
            object3 = HashTagTab.copy$default((HashTagTab)object4, null, null, bl2, n8, null);
            object.add(object3);
        }
        hashTagViewModel.d = object;
        hashTagViewModel.g = string4;
        object2 = hashTagViewModel.m;
        object = object2.get(string4);
        n10 = 0;
        object3 = null;
        if (object == null) {
            object = new b0(null);
            object2.put(string4, object);
        }
        if ((object2 = (RefreshBaseDto)((LiveData)(object = (b0)object)).f()) != null) {
            object3 = object2 = ((BaseDto)object2).getData();
            object3 = (List)object2;
        }
        object2 = object3;
        object2 = (Collection)object3;
        if (object2 != null && !(bl = object2.isEmpty())) {
            object4 = lg.a.a;
            int n11 = object3.size();
            object2 = new StringBuilder();
            object = "onTabSelected: data exists, size=";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(n11);
            string3 = ((StringBuilder)object2).toString();
            n8 = 4;
            string5 = "HashTagViewModel";
            bl2 = false;
            a$a.f((a$a)object4, string5, string3, false, n8, null);
        } else {
            a$a a$a = lg.a.a;
            int n12 = 4;
            String string6 = "HashTagViewModel";
            String string7 = "onTabSelected: no data, start loading";
            a$a.f(a$a, string6, string7, false, n12, null);
            object2 = hashTagViewModel.n;
            object = object2.get(string4);
            if (object == null) {
                object3 = Boolean.FALSE;
                object = new b0(object3);
                object2.put(string4, object);
            }
            object = (b0)object;
            object2 = Boolean.TRUE;
            ((b0)object).n(object2);
            this.A(string2);
        }
    }

    public final void x(UGCVideoHashTag uGCVideoHashTag) {
        Object object;
        n0 n02;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        LinkedHashSet<UGCVideoHashTag> linkedHashSet;
        Object object6;
        HashTagViewModel hashTagViewModel;
        block5: {
            boolean bl;
            hashTagViewModel = this;
            object6 = uGCVideoHashTag;
            Intrinsics.h(uGCVideoHashTag, "tag");
            linkedHashSet = this.j;
            object5 = this.g;
            linkedHashSet = (Set)linkedHashSet.get(object5);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<UGCVideoHashTag>();
            }
            object5 = linkedHashSet;
            object5 = ((Iterable)linkedHashSet).iterator();
            while (bl = object5.hasNext()) {
                object3 = object4 = object5.next();
                object3 = ((UGCVideoHashTag)object4).getTag();
                boolean bl2 = Intrinsics.c(object3, object2 = uGCVideoHashTag.getTag());
                if (!bl2) continue;
                break block5;
            }
            bl = false;
            object4 = null;
        }
        object4 = (UGCVideoHashTag)object4;
        object5 = ", current selected=";
        object3 = ", tabSort=";
        if (object4 != null) {
            linkedHashSet.remove(object4);
            object2 = lg.a.a;
            object6 = uGCVideoHashTag.getTag();
            object4 = hashTagViewModel.g;
            int n8 = linkedHashSet.size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("onTagClicked: unselect tag=");
            charSequence.append((String)object6);
            charSequence.append((String)object3);
            charSequence.append((String)object4);
            charSequence.append((String)object5);
            charSequence.append(n8);
            charSequence = charSequence.toString();
            int n9 = 4;
            n02 = null;
            String string2 = "HashTagViewModel";
            a$a.f((a$a)object2, string2, (String)charSequence, false, n9, null);
        } else {
            linkedHashSet.add((UGCVideoHashTag)object6);
            a$a a$a = lg.a.a;
            object6 = uGCVideoHashTag.getTag();
            object4 = hashTagViewModel.g;
            int n10 = linkedHashSet.size();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "onTagClicked: select tag=";
            stringBuilder.append(string3);
            stringBuilder.append((String)object6);
            stringBuilder.append((String)object3);
            stringBuilder.append((String)object4);
            stringBuilder.append((String)object5);
            stringBuilder.append(n10);
            object = stringBuilder.toString();
            int n11 = 4;
            String string4 = "HashTagViewModel";
            a$a.f(a$a, string4, (String)object, false, n11, null);
        }
        object6 = hashTagViewModel.j;
        object5 = hashTagViewModel.g;
        object6.put(object5, linkedHashSet);
        object6 = hashTagViewModel.g;
        hashTagViewModel.z((String)object6);
        object6 = hashTagViewModel.o;
        if (object6 != null) {
            int n12 = 1;
            t1$a.b((t1)object6, null, n12, null);
        }
        a$a.f(lg.a.a, "HashTagViewModel", "onTagClicked: cancel previous debounce job, will refresh after 700ms", false, 4, null);
        n02 = u0.a(this);
        object = new HashTagViewModel$onTagClicked$1(hashTagViewModel, null);
        hashTagViewModel.o = object6 = kotlinx.coroutines.i.d(n02, null, null, (Function2)object, 3, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Pair y(String object) {
        String string2;
        Object object2;
        boolean bl;
        boolean bl2;
        ArrayList<Object> arrayList;
        Object object3;
        block12: {
            Throwable throwable2;
            block11: {
                Object object4;
                block10: {
                    block9: {
                        Intrinsics.h(object, "raw");
                        try {
                            object3 = Result.Companion;
                            object3 = com.blankj.utilcode.util.o.f();
                            arrayList = HashTagViewModel$HashtagPayload.class;
                            object = ((Gson)object3).fromJson((String)object, (Class)((Object)arrayList));
                            object = (HashTagViewModel$HashtagPayload)object;
                            if (object == null || (object3 = ((HashTagViewModel$HashtagPayload)object).getMainHashtag()) == null) break block9;
                            object3 = ((HashTagViewModel$DeeplinkTag)object3).toUgcTag();
                            break block10;
                        }
                        catch (Throwable throwable2) {
                            break block11;
                        }
                    }
                    bl2 = false;
                    object3 = null;
                }
                if (object != null && (object = ((HashTagViewModel$HashtagPayload)object).getSubHashtag()) != null) {
                    object = (Iterable)object;
                    bl = 10 != 0;
                    bl = CollectionsKt.v((Iterable)object, bl ? 1 : 0);
                    arrayList = new ArrayList<Object>(bl ? 1 : 0);
                    object = object.iterator();
                    while (bl = object.hasNext()) {
                        object2 = object.next();
                        object2 = (HashTagViewModel$DeeplinkTag)object2;
                        object2 = ((HashTagViewModel$DeeplinkTag)object2).toUgcTag();
                        arrayList.add(object2);
                    }
                } else {
                    arrayList = null;
                }
                object2 = lg.a.a;
                string2 = "HashTagViewModel";
                object = object3 != null ? ((UGCVideoHashTag)object3).getTitle() : null;
                if (arrayList != null) {
                    int n8 = arrayList.size();
                    object4 = n8;
                } else {
                    boolean bl3 = false;
                    object4 = null;
                }
                StringBuilder stringBuilder = new StringBuilder();
                String string3 = "parse hashtag json success: main=";
                stringBuilder.append(string3);
                stringBuilder.append((String)object);
                object = ", subs=";
                stringBuilder.append((String)object);
                stringBuilder.append(object4);
                object4 = stringBuilder.toString();
                int n9 = 4;
                stringBuilder = null;
                a$a.f((a$a)object2, string2, (String)object4, false, n9, null);
                object = new Pair(object3, arrayList);
                object = Result.constructor-impl(object);
                break block12;
            }
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object);
        if (object3 != null) {
            arrayList = lg.a.a;
            object3 = ((Throwable)object3).getMessage();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("parse hashtag json failed: ");
            ((StringBuilder)object2).append((String)object3);
            object3 = ((StringBuilder)object2).toString();
            bl = true;
            string2 = "HashTagViewModel";
            ((a$a)((Object)arrayList)).i(string2, (String)object3, bl);
        }
        if (bl2 = Result.isFailure-impl(object)) {
            object = null;
        }
        if ((object = (Pair)object) != null) return object;
        return new Pair(null, null);
    }
}

