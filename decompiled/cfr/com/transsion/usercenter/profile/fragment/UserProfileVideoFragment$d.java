/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.transsion.baselib.helper.a;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class UserProfileVideoFragment$d
implements sj.a {
    final /* synthetic */ UserProfileVideoFragment a;

    UserProfileVideoFragment$d(UserProfileVideoFragment userProfileVideoFragment) {
        this.a = userProfileVideoFragment;
    }

    public void a(int n8, long l8, View object) {
        object = UserProfileVideoFragment.g0(this.a);
        if (object == null) {
            return;
        }
        Object object2 = (UGCVideo)CollectionsKt.l0((List)(object = ((BaseQuickAdapter)object).getData()), n8);
        if (object2 == null) {
            return;
        }
        object = new Object();
        String string2 = "browse_duration";
        Object object3 = String.valueOf(l8);
        object.put(string2, object3);
        object.put("module_name", "item");
        object3 = this.a;
        int n9 = R$string.profile_video;
        object3 = ((Fragment)object3).getString(n9);
        object.put("page_tab_name", object3);
        object3 = ((UGCVideo)object2).getBelongToCollection();
        Class<ILoginApi> clazz = "";
        if (object3 == null || (object3 = ((UGCVideoBelongToCollection)object3).getCollectionId()) == null) {
            object3 = clazz;
        }
        string2 = "belong_to_collection_id";
        object.put(string2, object3);
        object3 = ((UGCVideo)object2).getUgcVideoId();
        if (object3 == null) {
            object3 = clazz;
        }
        string2 = "content_id";
        object.put(string2, object3);
        object3 = ((UGCVideo)object2).getSubjectId();
        if (object3 == null) {
            object3 = clazz;
        }
        object.put("refer_subject_id", object3);
        object3 = "content_type";
        string2 = "ugc_video";
        object.put(object3, string2);
        object2 = ((UGCVideo)object2).getOps();
        if (object2 != null) {
            clazz = object2;
        }
        object.put("ops", clazz);
        object2 = UserProfileVideoFragment.h0(this.a);
        object3 = new Object[]{};
        clazz = ILoginApi.class;
        object3 = (ILoginApi)TheRouter.d(clazz, (Object[])object3);
        object3 = object3 != null && (object3 = object3.i()) != null ? ((UserInfo)object3).getUserId() : null;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        object2 = n8 != 0 ? "me" : "others";
        object.put("uploader_type", object2);
        com.transsion.baselib.helper.a.a.e("Userpage", (Map)object);
    }
}

