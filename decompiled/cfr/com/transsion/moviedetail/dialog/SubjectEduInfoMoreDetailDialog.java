/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import cn.e;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectEduInfoMoreDetailDialog$a;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import hj.b;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectEduInfoMoreDetailDialog
extends BaseBottomDialogFragment {
    public static final SubjectEduInfoMoreDetailDialog$a d;
    private Subject b;
    private String c;

    static {
        SubjectEduInfoMoreDetailDialog$a subjectEduInfoMoreDetailDialog$a;
        d = subjectEduInfoMoreDetailDialog$a = new SubjectEduInfoMoreDetailDialog$a(null);
    }

    public static /* synthetic */ void o0(SubjectEduInfoMoreDetailDialog subjectEduInfoMoreDetailDialog, View view) {
        SubjectEduInfoMoreDetailDialog.q0(subjectEduInfoMoreDetailDialog, view);
    }

    private static final void q0(SubjectEduInfoMoreDetailDialog subjectEduInfoMoreDetailDialog, View view) {
        BaseBottomDialogFragment.m0(subjectEduInfoMoreDetailDialog, false, 1, null);
    }

    private final void r0(Subject object) {
        int n8;
        Object object2;
        if (object != null) {
            object2 = ((Subject)object).getDescription();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = (e)this.getMViewBinding();
            if (object2 != null && (object2 = ((e)object2).c) != null) {
                ((InfoExtendView)object2).showData((Subject)object);
            }
            if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).c) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = (e)this.getMViewBinding();
            if (object != null && (object = ((e)object).c) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private final void s0(Subject object) {
        Object object2;
        this.b = object;
        Object object3 = (e)this.getMViewBinding();
        if (object3 != null && (object3 = ((e)object3).k) != null) {
            object2 = ((Subject)object).getTitle();
            ((TextView)object3).setText((CharSequence)object2);
        }
        this.r0((Subject)object);
        object3 = ((Subject)object).getSubjectType();
        int n8 = g.a((Integer)object3);
        object2 = (e)this.getMViewBinding();
        if (object2 != null && (object2 = ((e)object2).d) != null) {
            ((AppCompatImageView)object2).setImageResource(n8);
        }
        if ((object3 = ((Subject)object).getCategory()) != null && (object2 = (e)this.getMViewBinding()) != null && (object2 = ((e)object2).f) != null) {
            ((CustomTextViewGroup)object2).setText((String)object3);
        }
        if ((object3 = ((Subject)object).getGenre()) != null && (object2 = (e)this.getMViewBinding()) != null && (object2 = ((e)object2).i) != null) {
            ((CustomTextViewGroup)object2).setText((String)object3);
        }
        if ((object3 = a.a(this.b)) != null && (object2 = (e)this.getMViewBinding()) != null && (object2 = ((e)object2).h) != null) {
            ((CustomTextViewGroup)object2).setText((String)object3);
        }
        if ((object3 = this.getContext()) != null) {
            int n9 = R$string.movie_detail_students;
            long l8 = (object = ((Subject)object).getViewers()) != null ? (Long)object : 0L;
            object = l8;
            int n10 = 1;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object;
            object = ((Context)object3).getString(n9, objectArray);
            if (object != null && (object3 = (e)this.getMViewBinding()) != null && (object3 = ((e)object3).l) != null) {
                ((CustomTextViewGroup)object3).setText((String)object);
            }
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).g) != null) {
            dn.a a9 = new dn.a(this);
            ((View)object).setOnClickListener(a9);
        }
    }

    public void initViewData() {
        String string2;
        Object object;
        Object object2 = this.getArguments();
        int n8 = 0;
        Object object3 = null;
        if (object2 != null) {
            object = "data_key_resource_detectors";
            object2 = ((Bundle)object2).getSerializable((String)object);
        } else {
            object2 = null;
        }
        boolean bl = object2 instanceof Subject;
        object2 = bl ? (Subject)object2 : null;
        this.b = object2;
        object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
        this.c = (String)object2;
        object2 = this.getLogViewConfig();
        if (object2 != null) {
            bl = true;
            ((b)object2).k(bl);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
            object = this.b;
            if (object == null || (object = ((Subject)object).getSubjectId()) == null) {
                object = "";
            }
            string2 = "subject_id";
            object2.put(string2, object);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
            object = this.b;
            if (object != null) {
                object = ((Subject)object).getSubjectType();
            } else {
                bl = false;
                object = null;
            }
            object = String.valueOf(object);
            string2 = "subject_type";
            object2.put(string2, object);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((b)object2).g()) != null) {
            object = this.b;
            if (object != null) {
                object3 = ((Subject)object).getHasResource();
            }
            object3 = String.valueOf(object3);
            object = "has_resource";
            object2.put(object, object3);
        }
        if ((object2 = this.b) != null) {
            object3 = ((Subject)object2).getSubjectType();
            n8 = g.a((Integer)object3);
            object = (e)this.getMViewBinding();
            if (object != null && (object = ((e)object).d) != null) {
                ((AppCompatImageView)object).setImageResource(n8);
            }
            if ((object3 = (e)this.getMViewBinding()) != null && (object3 = ((e)object3).k) != null) {
                object = ((Subject)object2).getTitle();
                ((TextView)object3).setText((CharSequence)object);
            }
            this.s0((Subject)object2);
        }
    }

    public void initViewModel() {
    }

    public b newLogViewConfig() {
        b b9 = new b("detail_info", false, 2, null);
        return b9;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public e p0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = e.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
    }
}

