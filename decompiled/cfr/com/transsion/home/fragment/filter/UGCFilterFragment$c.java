/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.R$string;
import com.transsion.home.bean.UGCFilterVideoItem;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.bean.ugc.UGCFilterResponse;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import hl.a;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public final class UGCFilterFragment$c
implements a {
    final /* synthetic */ UGCFilterFragment a;

    UGCFilterFragment$c(UGCFilterFragment uGCFilterFragment) {
        this.a = uGCFilterFragment;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void a(int n8, long l8, View object) {
        HashMap<Object, Object> hashMap;
        int n9;
        int n10;
        object = UGCFilterFragment.H0(this.a);
        int n11 = 0;
        Object object2 = null;
        if (object == null || (n10 = ((BaseQuickAdapter)object).s0()) != (n9 = 1)) {
            n9 = 0;
            hashMap = null;
        }
        n8 -= n9;
        object = UGCFilterFragment.H0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n11 = object.size();
        }
        if (n8 >= 0 && n8 < n11) {
            String string2;
            String string3;
            String string4;
            object = UGCFilterFragment.H0(this.a);
            n11 = 0;
            object2 = null;
            if (object != null) {
                object = (UGCFilterVideoItem)((BaseQuickAdapter)object).getItem(n8);
            } else {
                n10 = 0;
                object = null;
            }
            hashMap = new HashMap<Object, Object>();
            Object object3 = "browse_duration";
            Object object4 = String.valueOf(l8);
            hashMap.put(object3, object4);
            hashMap.put("module_name", "item");
            object4 = UGCFilterFragment.L0(this.a);
            Object object5 = "";
            if (object4 == null || (object4 = ((UGCFilterResponse)object4).getItems()) == null) {
                string4 = object5;
                string3 = object5;
                string2 = object5;
            } else {
                boolean bl;
                object4 = (Iterable)object4;
                object3 = this.a;
                object4 = object4.iterator();
                string4 = object5;
                string3 = object5;
                string2 = object5;
                while (bl = object4.hasNext()) {
                    boolean bl2;
                    UGCFilterItem uGCFilterItem = (UGCFilterItem)object4.next();
                    String string5 = uGCFilterItem.getCategoryId();
                    Object object6 = UGCFilterFragment.P0((UGCFilterFragment)object3);
                    if (object6 != null) {
                        object6 = ((Integer)object6).toString();
                    } else {
                        bl2 = false;
                        object6 = null;
                    }
                    boolean bl3 = Intrinsics.c(string5, object6);
                    if (bl3 && (string4 = uGCFilterItem.getName()) == null) {
                        string4 = object5;
                    }
                    string5 = uGCFilterItem.getCategoryId();
                    object6 = UGCFilterFragment.P0((UGCFilterFragment)object3);
                    if (object6 != null) {
                        object6 = ((Integer)object6).toString();
                    } else {
                        bl2 = false;
                        object6 = null;
                    }
                    bl2 = Intrinsics.c(string5, object6);
                    if (bl2) {
                        string4 = uGCFilterItem.getName();
                        if (string4 != null) continue;
                        string4 = object5;
                        continue;
                    }
                    object6 = UGCFilterFragment.Q0((UGCFilterFragment)object3);
                    if (object6 != null) {
                        object6 = ((Integer)object6).toString();
                    } else {
                        bl2 = false;
                        object6 = null;
                    }
                    bl2 = Intrinsics.c(string5, object6);
                    if (bl2) {
                        string3 = uGCFilterItem.getName();
                        if (string3 != null) continue;
                        string3 = object5;
                        continue;
                    }
                    object6 = UGCFilterFragment.R0((UGCFilterFragment)object3);
                    if (object6 != null) {
                        object6 = ((Integer)object6).toString();
                    } else {
                        bl2 = false;
                        object6 = null;
                    }
                    if (!(bl3 = Intrinsics.c(string5, object6)) || (string2 = uGCFilterItem.getName()) != null) continue;
                    string2 = object5;
                }
            }
            object4 = new JSONObject();
            object2 = this.a;
            ((JSONObject)object4).put("categoryLve2", string4);
            ((JSONObject)object4).put("categoryLve3", string3);
            ((JSONObject)object4).put("categoryLve4", string2);
            object3 = UGCFilterFragment.O0((UGCFilterFragment)object2);
            if (object3 == null) {
                object3 = object5;
            }
            string4 = "grade";
            ((JSONObject)object4).put(string4, object3);
            object2 = UGCFilterFragment.J0((UGCFilterFragment)object2).getApiValue();
            object3 = "sort";
            ((JSONObject)object4).put((String)object3, object2);
            object4 = ((JSONObject)object4).toString();
            object2 = "rank_category";
            hashMap.put(object2, object4);
            object4 = UGCFilterFragment.G0(this.a);
            if (object4 == null) {
                object4 = object5;
            }
            hashMap.put("from_opt_id", object4);
            object4 = this.a;
            n11 = R$string.filter;
            object4 = ((Fragment)object4).getString(n11);
            object2 = "title";
            hashMap.put(object2, object4);
            if (object == null || (object4 = ((UGCFilterVideoItem)object).getContent()) == null || (object4 = ((UGCContent)object4).getVideo()) == null || (object4 = ((UGCVideo)object4).getBelongToCollection()) == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
                object4 = object5;
            }
            object2 = "belong_to_collection_id";
            hashMap.put(object2, object4);
            if (!(object != null && (object4 = ((UGCFilterVideoItem)object).getContent()) != null && (object4 = ((UGCContent)object4).getVideo()) != null && (object4 = ((UGCVideo)object4).getUgcVideoId()) != null || object != null && (object4 = ((UGCFilterVideoItem)object).getVideoId()) != null)) {
                object4 = object5;
            }
            object2 = "content_id";
            hashMap.put(object2, object4);
            if (object == null || (object4 = ((UGCFilterVideoItem)object).getContent()) == null || (object4 = ((UGCContent)object4).getVideo()) == null || (object4 = ((UGCVideo)object4).getSubjectId()) == null) {
                object4 = object5;
            }
            hashMap.put("refer_subject_id", object4);
            object2 = "ugc_video";
            hashMap.put("content_type", object2);
            object4 = "position";
            Object object7 = String.valueOf(n8);
            hashMap.put(object4, object7);
            if (object != null && (object7 = ((UGCFilterVideoItem)object).getOps()) != null || object != null && (object7 = ((UGCFilterVideoItem)object).getContent()) != null && (object7 = ((UGCContent)object7).getVideo()) != null && (object7 = ((UGCVideo)object7).getOps()) != null) {
                object5 = object7;
            }
            hashMap.put("ops", object5);
            object7 = com.transsion.baselib.helper.a.a;
            object4 = "/home/ugc_filter";
            ((com.transsion.baselib.helper.a)object7).e((String)object4, hashMap);
        }
    }
}

