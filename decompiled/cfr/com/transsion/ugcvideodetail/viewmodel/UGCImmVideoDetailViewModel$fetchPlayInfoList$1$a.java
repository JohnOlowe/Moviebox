/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfoList;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class UGCImmVideoDetailViewModel$fetchPlayInfoList$1$a
implements c {
    final /* synthetic */ UGCVideoList a;
    final /* synthetic */ int b;
    final /* synthetic */ boolean c;
    final /* synthetic */ UGCImmVideoDetailViewModel d;
    final /* synthetic */ boolean e;
    final /* synthetic */ Pager f;

    UGCImmVideoDetailViewModel$fetchPlayInfoList$1$a(UGCVideoList uGCVideoList, int n8, boolean bl, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, boolean bl2, Pager pager) {
        this.a = uGCVideoList;
        this.b = n8;
        this.c = bl;
        this.d = uGCImmVideoDetailViewModel;
        this.e = bl2;
        this.f = pager;
    }

    public final Object a(UGCVideoPlayInfoList object, Continuation object2) {
        int n8;
        boolean bl;
        int n9;
        boolean bl2 = false;
        object2 = null;
        if (object != null) {
            object = ((UGCVideoPlayInfoList)object).getItems();
        } else {
            n9 = 0;
            object = null;
        }
        Iterator iterator = this.a;
        if (iterator != null) {
            iterator = ((UGCVideoList)((Object)iterator)).getItems();
        } else {
            bl = false;
            iterator = null;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object3 = iterator;
        object3 = (Collection)((Object)iterator);
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            object3 = object;
            object3 = (Collection)object;
            if (object3 != null && (n8 = object3.isEmpty()) == 0) {
                Object object4;
                object = (Iterable)object;
                n8 = MapsKt.e(CollectionsKt.v((Iterable)object, 10));
                int n10 = 16;
                n8 = RangesKt.f(n8, n10);
                LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>(n8);
                object = object.iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object4 = object3 = object.next();
                    object4 = ((UGCVideoPlayInfo)object3).getUgcVideoId();
                    linkedHashMap.put(object4, object3);
                }
                n9 = this.b;
                object4 = lg.a.a;
                n8 = this.c ? 1 : 0;
                int n11 = iterator.size() + n9;
                CharSequence charSequence = new StringBuilder();
                charSequence.append("fetchPlayInfoList,isCollectionList:");
                charSequence.append(n8 != 0);
                object3 = ", startPos:";
                charSequence.append((String)object3);
                charSequence.append(n9);
                charSequence.append(", endPos:");
                charSequence.append(n11);
                object = " ";
                charSequence.append((String)object);
                charSequence = charSequence.toString();
                int n12 = 4;
                Object object5 = "UGCImmVideoDetailViewModel";
                a$a.f((a$a)object4, (String)object5, (String)charSequence, false, n12, null);
                iterator = (Iterable)((Object)iterator);
                n9 = this.c ? 1 : 0;
                iterator = iterator.iterator();
                while ((n8 = iterator.hasNext()) != 0) {
                    object3 = (UGCVideo)iterator.next();
                    object4 = ((UGCVideo)object3).getUgcVideoId();
                    object4 = (UGCVideoPlayInfo)linkedHashMap.get(object4);
                    object5 = new UGCImmVideo((UGCVideo)object3, (UGCVideoPlayInfo)object4);
                    if (object4 != null) {
                        n8 = ((UGCVideoPlayInfo)object4).getDownloadStatus();
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    ((UGCImmVideo)object5).setDownloadStatus(n8);
                    ((UGCImmVideo)object5).setCollectionList(n9 != 0);
                    arrayList.add(object5);
                }
            }
        }
        object = UGCImmVideoDetailViewModel.y0(this.d);
        bl = arrayList.isEmpty();
        if (!bl) {
            bl = this.e;
            object3 = this.f;
            object2 = new UGCImmVideoContent(arrayList, bl, (Pager)object3);
        }
        ((b0)object).q(object2);
        n9 = this.c;
        if (n9 != 0 && (n9 = arrayList.isEmpty()) == 0) {
            object = this.d;
            bl2 = this.e;
            ((UGCImmVideoDetailViewModel)object).E0(arrayList, bl2);
        }
        return Unit.a;
    }
}

