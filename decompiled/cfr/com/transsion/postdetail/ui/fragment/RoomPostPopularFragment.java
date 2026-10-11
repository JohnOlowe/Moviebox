/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.BaseBundle;
import androidx.lifecycle.LiveData;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsion.postdetail.ui.fragment.RoomPostPopularFragment$a;
import com.transsion.postdetail.ui.fragment.RoomPostPopularFragment$b;
import com.transsion.postdetail.ui.fragment.c5;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import hj.b;
import java.util.HashMap;
import kotlin.Unit;

public class RoomPostPopularFragment
extends RoomPostBaseFragment {
    public static final RoomPostPopularFragment$a Companion;
    private static final String GROUP_ID = "id";
    public static final String SUBPAGE_NAME = "room_detail_popular";

    static {
        RoomPostPopularFragment$a roomPostPopularFragment$a;
        Companion = roomPostPopularFragment$a = new RoomPostPopularFragment$a(null);
    }

    public static /* synthetic */ Unit C0(RoomPostPopularFragment roomPostPopularFragment, PostSubjectBean postSubjectBean) {
        return RoomPostPopularFragment.initViewModel$lambda$1(roomPostPopularFragment, postSubjectBean);
    }

    private static final Unit initViewModel$lambda$1(RoomPostPopularFragment roomPostPopularFragment, PostSubjectBean postSubjectBean) {
        roomPostPopularFragment.updateData(postSubjectBean);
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
        if (object != null && (object = ((RoomPostViewModel)object).I()) != null) {
            c5 c52 = new c5(this);
            RoomPostPopularFragment$b roomPostPopularFragment$b = new RoomPostPopularFragment$b(c52);
            ((LiveData)object).j(this, roomPostPopularFragment$b);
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
            int n8 = 8;
            roomPostViewModel.N(bl2, string2, string3, n8, bl2);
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
        return 0;
    }
}

