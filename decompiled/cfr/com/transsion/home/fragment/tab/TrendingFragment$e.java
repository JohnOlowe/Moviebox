/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import androidx.lifecycle.LiveData;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.moviedetailapi.bean.PostItemType;
import hl.a;
import hl.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class TrendingFragment$e
implements a {
    final /* synthetic */ TrendingFragment a;

    TrendingFragment$e(TrendingFragment trendingFragment) {
        this.a = trendingFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Exception exception2;
        block12: {
            boolean bl;
            String string2;
            Object object2;
            block11: {
                try {
                    object = this.a;
                    object = TrendingFragment.V0((TrendingFragment)object);
                    object2 = null;
                    string2 = "mAdapter";
                    if (object != null) break block11;
                    Intrinsics.z(string2);
                    bl = false;
                    object = null;
                }
                catch (Exception exception2) {
                    break block12;
                }
            }
            object = ((BaseQuickAdapter)object).getData();
            Object object3 = object = object.get(n8);
            object3 = (OperateItem)object;
            object = this.a;
            TrendingFragment.c1((TrendingFragment)object, n8);
            object = ((OperateItem)object3).getType();
            Object object4 = PostItemType.OP_SUBJECTS_MOVIE;
            object4 = ((PostItemType)((Object)object4)).getValue();
            boolean bl2 = Intrinsics.c(object, object4);
            String string3 = "_Full";
            if (bl2) {
                List list2 = ((OperateItem)object3).getSubjects();
                if (list2 == null) return;
                object4 = rl.c.a;
                object = ((OperateItem)object3).getType();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(string3);
                string3 = ((StringBuilder)object2).toString();
                ((rl.c)object4).s((OperateItem)object3, string3, list2, l8, n8);
                return;
            }
            object4 = PostItemType.CUSTOM_DATA;
            bl2 = Intrinsics.c(object, object4 = ((PostItemType)((Object)object4)).getValue());
            if (bl2) {
                object = ((OperateItem)object3).getCustomData();
                if (object == null) return;
                List list3 = ((CustomData)object).getItems();
                if (list3 == null) return;
                object4 = rl.c.a;
                object = ((OperateItem)object3).getType();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(string3);
                string3 = ((StringBuilder)object2).toString();
                ((rl.c)object4).b((OperateItem)object3, string3, list3, l8, n8);
                return;
            }
            object4 = PostItemType.HORIZONTAL_BANNER;
            bl2 = Intrinsics.c(object, object4 = ((PostItemType)((Object)object4)).getValue());
            if (!bl2) {
                object4 = PostItemType.BANNER;
                bl2 = Intrinsics.c(object, object4 = ((PostItemType)((Object)object4)).getValue());
                if (!bl2) {
                    object4 = PostItemType.SPORT_LIVE;
                    bl2 = Intrinsics.c(object, object4 = ((PostItemType)((Object)object4)).getValue());
                    if (bl2) {
                        List list4 = ((OperateItem)object3).getLiveList();
                        if (list4 == null) return;
                        object4 = rl.c.a;
                        object = ((OperateItem)object3).getType();
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append((String)object);
                        ((StringBuilder)object2).append(string3);
                        string3 = ((StringBuilder)object2).toString();
                        ((rl.c)object4).t((OperateItem)object3, string3, list4, l8, n8);
                        return;
                    }
                    object4 = PostItemType.ROOM;
                    bl2 = Intrinsics.c(object, object4 = ((PostItemType)((Object)object4)).getValue());
                    if (bl2) {
                        Object object5 = this.a;
                        if ((object5 = TrendingFragment.X0((TrendingFragment)object5)) == null) return;
                        if ((object5 = ((TrendingViewModel)object5).W()) == null) return;
                        object5 = ((LiveData)object5).f();
                        object5 = (RoomEntranceResponse)object5;
                        return;
                    }
                    object4 = PostItemType.SINGLE_IMAGE;
                    bl = Intrinsics.c(object, object4 = ((PostItemType)((Object)object4)).getValue());
                    if (bl) {
                        object = rl.c.a;
                        ((rl.c)object).e(n8, l8, (OperateItem)object3);
                        return;
                    }
                    object = this.a;
                    if ((object = ((TrendingFragment)object).D1()) == null) return;
                    object4 = this.a;
                    if ((object4 = TrendingFragment.V0((TrendingFragment)object4)) == null) {
                        Intrinsics.z(string2);
                    } else {
                        object2 = object4;
                    }
                    ((c)object).a((BaseProviderMultiAdapter)object2, n8, l8);
                    return;
                }
            }
            if ((object = ((OperateItem)object3).getBanner()) == null) return;
            List list5 = ((BannerBean)object).getBanners();
            if (list5 == null) return;
            object4 = rl.c.a;
            object = ((OperateItem)object3).getType();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(string3);
            string3 = ((StringBuilder)object2).toString();
            ((rl.c)object4).b((OperateItem)object3, string3, list5, l8, n8);
            return;
        }
        String string4 = exception2.getMessage();
        if (string4 == null) return;
        a$a a$a = lg.a.a;
        int n9 = 4;
        Object var13_21 = null;
        String string5 = "reportExposure";
        Object var9_12 = null;
        a$a.f(a$a, string5, string4, false, n9, null);
    }
}

