/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.BaseBundle;
import androidx.lifecycle.LiveData;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsion.postdetail.ui.fragment.RoomPostNewestFragment$a;
import com.transsion.postdetail.ui.fragment.RoomPostNewestFragment$b;
import com.transsion.postdetail.ui.fragment.b5;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import hj.b;
import java.util.HashMap;
import kotlin.Unit;

public class RoomPostNewestFragment
extends RoomPostBaseFragment {
    public static final RoomPostNewestFragment$a Companion;
    private static final String GROUP_ID = "id";
    public static final String SUBPAGE_NAME = "room_detail_newest";

    static {
        RoomPostNewestFragment$a roomPostNewestFragment$a;
        Companion = roomPostNewestFragment$a = new RoomPostNewestFragment$a(null);
    }

    public static /* synthetic */ Unit C0(RoomPostNewestFragment roomPostNewestFragment, PostSubjectBean postSubjectBean) {
        return RoomPostNewestFragment.initViewModel$lambda$1(roomPostNewestFragment, postSubjectBean);
    }

    private static final Unit initViewModel$lambda$1(RoomPostNewestFragment roomPostNewestFragment, PostSubjectBean postSubjectBean) {
        roomPostNewestFragment.updateData(postSubjectBean);
        return Unit.a;
    }

    public void initViewData() {
        Object object;
        super.initViewData();
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = GROUP_ID;
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.setMGroupId((String)object2);
        object2 = this.getMGroupId();
        if (object2 != null && (object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            String string2 = "group_id";
            object2 = (String)((HashMap)object).put(string2, object2);
        }
    }

    public void initViewModel() {
        Object object = this.getMViewModel();
        if (object != null && (object = ((RoomPostViewModel)object).H()) != null) {
            b5 b52 = new b5(this);
            RoomPostNewestFragment$b roomPostNewestFragment$b = new RoomPostNewestFragment$b(b52);
            ((LiveData)object).j(this, roomPostNewestFragment$b);
        }
    }

    public boolean isNeedInsertPublishPost() {
        return false;
    }

    public boolean isStaggeredPost() {
        return false;
    }

    public boolean isSwipeRefreshEnable() {
        return true;
    }

    public void loadData(boolean bl, boolean bl2) {
        RoomPostViewModel roomPostViewModel;
        String string2 = this.getMGroupId();
        if (string2 != null && (roomPostViewModel = this.getMViewModel()) != null) {
            String string3 = this.getMPage();
            PostRankType postRankType = PostRankType.POST_RANK_TYPE_NEW;
            String string4 = postRankType.getValue();
            int n8 = 8;
            roomPostViewModel.M(bl2, string2, string3, n8, string4, bl2);
        }
    }

    public void onItemHeaderClick(PostSubjectItem postSubjectItem) {
        this.openUserCenter(postSubjectItem);
    }

    public String onItemHeaderModuleName() {
        return "user_center";
    }

    public String pageName() {
        return "room_detail";
    }

    public PostAdapterFrom postAdapterFrom() {
        return PostAdapterFrom.DETAIL;
    }

    public String subpageName() {
        return SUBPAGE_NAME;
    }

    public int tabIndex() {
        return 1;
    }
}

