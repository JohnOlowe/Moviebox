/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;
import java.util.HashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

public final class RoomPostBaseFragment$a
implements sj.a {
    final /* synthetic */ RoomPostBaseFragment a;

    RoomPostBaseFragment$a(RoomPostBaseFragment roomPostBaseFragment) {
        this.a = roomPostBaseFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Throwable throwable2;
        block6: {
            block4: {
                Object object2;
                block5: {
                    object = this.a;
                    try {
                        object2 = Result.Companion;
                        object2 = ((RoomPostBaseFragment)object).getMAdapter();
                        if (object2 == null) break block4;
                        object2 = ((BaseQuickAdapter)object2).f0(n8);
                        if ((object2 = (PostSubjectItem)object2) == null) break block4;
                        RoomPostBaseFragment.access$checkShowRefreshPopGuide((RoomPostBaseFragment)object);
                        Object object3 = RoomPostBaseFragment.access$getMExposureList((RoomPostBaseFragment)object);
                        Object object4 = ((PostSubjectItem)object2).getPostId();
                        boolean bl = CollectionsKt.b0((Iterable)object3, object4);
                        if (bl) break block5;
                        object3 = ((PostSubjectItem)object2).getPostId();
                        if (object3 != null) {
                            object4 = RoomPostBaseFragment.access$getMExposureList((RoomPostBaseFragment)object);
                            ((HashSet)object4).add(object3);
                        }
                        object3 = com.transsion.postdetail.helper.a.a;
                        object4 = ((RoomPostBaseFragment)object).getMPageFrom();
                        String string2 = ((RoomPostBaseFragment)object).pageName();
                        String string3 = ((RoomPostBaseFragment)object).subpageName();
                        String string4 = ((RoomPostBaseFragment)object).getMGroupId();
                        ((a)object3).w((String)object4, string2, string3, n8, l8, (PostSubjectItem)object2, string4);
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                if ((n8 = object instanceof RoomPostExploreFragment) == 0) break block4;
                object = (RoomPostExploreFragment)object;
                ((RoomPostExploreFragment)object).deleteCacheRoom((PostSubjectItem)object2);
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
    }
}

