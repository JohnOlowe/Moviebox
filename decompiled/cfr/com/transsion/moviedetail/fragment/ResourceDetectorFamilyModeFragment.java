/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import cn.l;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetail.fragment.ResourceDetectorFamilyModeFragment$a;
import com.transsion.moviedetail.fragment.n0;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class ResourceDetectorFamilyModeFragment
extends PageStatusFragment {
    public static final ResourceDetectorFamilyModeFragment$a b;
    private Subject a;

    static {
        ResourceDetectorFamilyModeFragment$a resourceDetectorFamilyModeFragment$a;
        b = resourceDetectorFamilyModeFragment$a = new ResourceDetectorFamilyModeFragment$a(null);
    }

    public static /* synthetic */ void j0(ResourceDetectorFamilyModeFragment resourceDetectorFamilyModeFragment, View view) {
        ResourceDetectorFamilyModeFragment.l0(resourceDetectorFamilyModeFragment, view);
    }

    private static final void l0(ResourceDetectorFamilyModeFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Object object3 = ((ResourceDetectorFamilyModeFragment)object).a;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        object2 = ((Navigator)object2).K("subject_id", (String)object3);
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).b) != null) {
            n0 n02 = new n0(this);
            ((View)object).setOnClickListener(n02);
        }
    }

    public void initViewData() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "movie_detail";
        String string2 = "ResourceDetectorFamilyModeFragment-----initViewData";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        object = this.a;
        if (object != null) {
            if ((object = ((Subject)object).getResourceDetectors()) != null && (object = (ResourceDetectors)CollectionsKt.k0((List)object)) != null) {
                object2 = (l)this.getMViewBinding();
                if (object2 != null && (object2 = ((l)object2).d) != null) {
                    object = ((ResourceDetectors)object).getUploadBy();
                    ((TextView)object2).setText((CharSequence)object);
                }
            } else {
                object = (l)this.getMViewBinding();
                if (object != null && (object = ((l)object).d) != null) {
                    c.g((View)object);
                }
                if ((object = (l)this.getMViewBinding()) != null && (object = ((l)object).c) != null) {
                    c.g((View)object);
                }
            }
        }
    }

    public void initViewModel() {
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public l k0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = l.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void receiveArguments() {
        Object object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            String string2 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            object = null;
        }
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = object;
            object2 = (Subject)object;
        }
        this.a = object2;
    }

    public void retryLoadData() {
    }
}

