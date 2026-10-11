/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.report.launch.b;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadList;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c;

final class UGCDownloadViewModel$loadUGCSingleVideoData$1$a
implements c {
    final /* synthetic */ UGCDownloadViewModel a;

    UGCDownloadViewModel$loadUGCSingleVideoData$1$a(UGCDownloadViewModel uGCDownloadViewModel) {
        this.a = uGCDownloadViewModel;
    }

    public final Object a(BaseDto object, Continuation object2) {
        String string2;
        int n8;
        Object object3;
        Object object4;
        Integer n9;
        int n10;
        object2 = null;
        object = object != null ? (UGCVideoDownloadList)((BaseDto)object).getData() : null;
        if (object == null || (object = ((UGCVideoDownloadList)object).getItems()) == null) {
            object = CollectionsKt.l();
        }
        object = (Iterable)object;
        Object object5 = new ArrayList();
        object = object.iterator();
        while (true) {
            boolean bl = object.hasNext();
            n10 = 0;
            n9 = null;
            if (!bl) break;
            object3 = object4 = object.next();
            object3 = ((UGCVideoDownload)object4).getResources();
            if (object3 == null || (n8 = object3.isEmpty()) != 0) {
                n10 = 1;
            }
            if (n10 != 0) continue;
            object5.add(object4);
        }
        object = new LinkedHashSet();
        object4 = object5.iterator();
        while ((n8 = object4.hasNext()) != 0) {
            object3 = ((UGCVideoDownload)object4.next()).getResource();
            if (object3 == null || (object3 = ((UGCVideoDownloadResource)object3).getResolutions()) == null || (object3 = StringsKt.v((String)object3)) == null) continue;
            n8 = ((Number)object3).intValue();
            object3 = Boxing.d(n8);
            object.add(object3);
        }
        object = CollectionsKt.H0(object);
        UGCDownloadViewModel.i(this.a).q(object);
        object4 = object;
        object4 = (Iterable)object;
        object3 = this.a;
        object4 = object4.iterator();
        while (true) {
            boolean bl;
            int n11 = object4.hasNext();
            string2 = "tab";
            if (n11 == 0) break;
            Map<String, ArrayList<Object>> map2 = (Number)object4.next();
            n11 = ((Number)((Object)map2)).intValue();
            b0 b02 = UGCDownloadViewModel.f((UGCDownloadViewModel)object3, n11);
            ArrayList arrayList = new ArrayList();
            Iterator iterator = object5.iterator();
            while (bl = iterator.hasNext()) {
                int n12;
                Object t8 = iterator.next();
                Object object6 = t8;
                object6 = ((UGCVideoDownload)t8).getResource();
                if (object6 == null || (object6 = ((UGCVideoDownloadResource)object6).getResolutions()) == null || (object6 = StringsKt.v((String)object6)) == null || (n12 = ((Integer)object6).intValue()) != n11) continue;
                arrayList.add(t8);
            }
            map2 = (Map)b02.f();
            if (map2 == null || (map2 = MapsKt.w(map2)) == null) {
                map2 = new Map<String, ArrayList<Object>>();
            }
            map2.put(string2, arrayList);
            b02.q(map2);
        }
        object5 = object;
        object5 = object;
        int n13 = object5.isEmpty();
        if (n13 == 0) {
            object5 = b.a.b();
            object4 = "download_last_resolution";
            n13 = object.indexOf(object5 = Boxing.d(((MMKV)object5).getInt((String)object4, 0)));
            if (n13 >= 0) {
                n10 = n13;
            }
            object5 = (Integer)CollectionsKt.l0(object, n10);
            if (object5 == null) {
                object5 = object = CollectionsKt.k0(object);
                object5 = (Integer)object;
            }
            if (object5 != null) {
                object = this.a;
                n13 = ((Number)object5).intValue();
                object4 = ((UGCDownloadViewModel)object).q();
                n9 = Boxing.d(n13);
                ((b0)object4).q(n9);
                object4 = ((UGCDownloadViewModel)object).u();
                object5 = Boxing.d(n13);
                object5 = (b0)object4.get(object5);
                if (object5 != null) {
                    object5 = (Map)((LiveData)object5).f();
                } else {
                    n13 = 0;
                    object5 = null;
                }
                if (object5 != null) {
                    object2 = (List)object5.get(string2);
                }
                object5 = object2;
                object5 = (Collection)object2;
                if (object5 != null && (n13 = (int)(object5.isEmpty() ? 1 : 0)) == 0) {
                    object = ((UGCDownloadViewModel)object).p();
                    Intrinsics.e(object2);
                    ((b0)object).q(object2);
                }
            }
        }
        return Unit.a;
    }
}

