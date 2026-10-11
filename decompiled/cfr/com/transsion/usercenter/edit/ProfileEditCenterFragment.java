/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.bigkoo.pickerview.view.BasePickerView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.therouter.TheRouter;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.dialog.TRBaseDialog;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.publish.api.IPublishApi;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.ProfileEditCenterFragment$a;
import com.transsion.usercenter.edit.ProfileEditCenterFragment$b;
import com.transsion.usercenter.edit.ProfileEditCenterFragment$c;
import com.transsion.usercenter.edit.ProfileEditCenterFragment$hideRequestLoading$1;
import com.transsion.usercenter.edit.api.RequstUserEntity;
import com.transsion.usercenter.edit.b;
import com.transsion.usercenter.edit.dialog.EditNameDialog;
import com.transsion.usercenter.edit.dialog.EditNameDialog$a;
import com.transsion.usercenter.edit.e;
import com.transsion.usercenter.edit.f;
import com.transsion.usercenter.edit.g;
import com.transsion.usercenter.edit.h;
import com.transsion.usercenter.edit.i;
import com.transsion.usercenter.edit.j;
import com.transsion.usercenter.edit.k;
import com.transsion.usercenter.edit.l;
import com.transsion.usercenter.edit.m;
import com.transsion.usercenter.edit.n;
import com.transsion.usercenter.edit.o;
import com.transsion.usercenter.edit.p;
import com.transsion.usercenter.edit.q;
import com.transsion.usercenter.edit.r;
import com.transsion.usercenter.edit.s;
import com.transsion.usercenter.edit.u;
import com.transsion.usercenter.edit.u$a;
import com.transsion.usercenter.edit.widget.ProfileEditBar;
import com.transsion.usercenter.kids.DeleteKidsProfileDialog;
import com.transsion.usercenter.kids.DeleteKidsProfileDialog$a;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsion.usercenter.kids.PinInputDialog$a;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f$a;
import ej.f$b;
import fw.n0;
import io.reactivex.rxjava3.core.Scheduler;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a$a;
import nw.b$a;
import o5.a;

public final class ProfileEditCenterFragment
extends BaseFragment
implements b,
b$a,
EditNameDialog$a,
TRDialogListener {
    private static final String ARG_KIDS_PROFILE = "arg_kids_profile";
    public static final ProfileEditCenterFragment$a Companion;
    public static final String TAG = "ProfileEditCenterFragment";
    private final int EDIT_AVATAR;
    private final int EDIT_BIRTHDAY;
    private final int EDIT_GENDER;
    private final int EDIT_NAME;
    private final int EDIT_REGION;
    private String avatarUrl;
    private String bucket;
    private String cropImage;
    private KidsProfile currentKidsProfile;
    private EditNameDialog editDialog;
    private String editText;
    private int editType;
    private boolean isChangeAvatar;
    private boolean isClearBirthday;
    private boolean isClearGender;
    private boolean isClearRegion;
    private boolean isKidsMode;
    private String oldBirth;
    private String oldGender;
    private String oldNickName;
    private androidx.activity.result.b photoLaunch;
    private mw.b presenter;
    private final Lazy publishApi$delegate;
    private long respDuration;
    private boolean retry;
    private com.bigkoo.pickerview.view.a timePickerView;
    private UserInfo userEntity;

    static {
        ProfileEditCenterFragment$a profileEditCenterFragment$a;
        Companion = profileEditCenterFragment$a = new ProfileEditCenterFragment$a(null);
    }

    public ProfileEditCenterFragment() {
        this.EDIT_AVATAR = 1;
        this.EDIT_NAME = 2;
        this.EDIT_GENDER = 3;
        this.EDIT_REGION = 4;
        this.EDIT_BIRTHDAY = 5;
        Object object = "";
        this.editText = object;
        this.oldNickName = object;
        this.oldGender = object;
        this.oldBirth = object;
        this.avatarUrl = object;
        this.bucket = object;
        this.cropImage = object;
        object = new q();
        this.publishApi$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void a0(ProfileEditCenterFragment profileEditCenterFragment, String string2) {
        ProfileEditCenterFragment.onError$lambda$31(profileEditCenterFragment, string2);
    }

    public static final /* synthetic */ String access$getCropImage$p(ProfileEditCenterFragment profileEditCenterFragment) {
        return profileEditCenterFragment.cropImage;
    }

    public static final /* synthetic */ void access$hideRequestLoading(ProfileEditCenterFragment profileEditCenterFragment) {
        profileEditCenterFragment.hideRequestLoading();
    }

    public static final /* synthetic */ void access$setRetry$p(ProfileEditCenterFragment profileEditCenterFragment, boolean bl) {
        profileEditCenterFragment.retry = bl;
    }

    public static /* synthetic */ void b0(ProfileEditCenterFragment profileEditCenterFragment) {
        ProfileEditCenterFragment.onDialogConfirm$lambda$34(profileEditCenterFragment);
    }

    private final void birthDayShow() {
        Object object;
        Object object2 = this.userEntity;
        if (object2 != null && (object2 = ((UserInfo)object2).getBirthday()) != null && (object = (n0)this.getMViewBinding()) != null && (object = ((n0)object).b) != null) {
            ((ProfileEditBar)object).setBtnRight((String)object2);
        }
    }

    private final int buildGender(String string2) {
        int n8;
        int n9 = R$string.profile_female;
        String string3 = this.getString(n9);
        if ((n9 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
            n8 = 2;
        } else {
            n9 = R$string.profile_male;
            string3 = this.getString(n9);
            if ((n9 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) {
                n8 = 1;
            } else {
                string3 = "";
                Intrinsics.c(string2, string3);
                n8 = 0;
                string2 = null;
            }
        }
        return n8;
    }

    public static /* synthetic */ IPublishApi c0() {
        return ProfileEditCenterFragment.publishApi_delegate$lambda$0();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final Integer calcAgeFromBirthday(String object) {
        Cloneable cloneable;
        block15: {
            Locale locale;
            Integer n8 = null;
            String string2 = "yyyy-MM-dd";
            try {
                locale = Locale.US;
            }
            catch (Exception exception) {
                return n8;
            }
            cloneable = new SimpleDateFormat(string2, locale);
            object = ((DateFormat)cloneable).parse((String)object);
            if (object != null) break block15;
            return null;
        }
        cloneable = Calendar.getInstance();
        ((Calendar)cloneable).setTime((Date)object);
        object = Calendar.getInstance();
        int n9 = 1;
        int n10 = ((Calendar)object).get(n9);
        n9 = ((Calendar)cloneable).get(n9);
        n10 -= n9;
        n9 = 6;
        int n11 = ((Calendar)object).get(n9);
        int n12 = ((Calendar)cloneable).get(n9);
        if (n11 < n12) {
            n10 += -1;
        }
        n11 = 0;
        object = null;
        n11 = RangesKt.f(n10, 0);
        return n11;
    }

    public static /* synthetic */ void d0(String string2, io.reactivex.rxjava3.core.k k8) {
        ProfileEditCenterFragment.localAvatar$lambda$28(string2, k8);
    }

    private final void defaultShow() {
    }

    public static /* synthetic */ void e0(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        ProfileEditCenterFragment.showKidsProfileData$lambda$13(profileEditCenterFragment, view);
    }

    private final void editAvatar(String string2, String object) {
        int n8;
        this.avatarUrl = string2;
        this.bucket = object;
        this.editText = string2;
        this.editType = n8 = this.EDIT_AVATAR;
        object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).d) != null) {
            object = ((ProfileEditBar)object).getBtnTextValue();
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        String string3 = this.oldNickName;
        int n9 = this.buildGender((String)object);
        String string4 = this.oldBirth;
        this.editRequest(string2, string3, n9, string4, true);
    }

    private final void editBirthday(String string2) {
        int n8;
        this.editText = string2;
        this.editType = n8 = this.EDIT_BIRTHDAY;
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).b) != null) {
            ((ProfileEditBar)object).setBtnRight(string2);
        }
    }

    private final void editGender(String string2) {
        int n8;
        this.editText = string2;
        this.editType = n8 = this.EDIT_GENDER;
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).d) != null) {
            ((ProfileEditBar)object).setBtnRight(string2);
        }
    }

    private final void editNickName(String string2) {
        int n8;
        this.editText = string2;
        this.editType = n8 = this.EDIT_NAME;
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).m) != null) {
            ((TextView)object).setText(string2);
        }
    }

    private final void editRequest(String object, String string2, int n8, String string3, boolean bl) {
        boolean bl2;
        boolean bl3;
        long l8;
        Object object2 = (n0)this.getMViewBinding();
        if (object2 != null && (object2 = ((n0)object2).h) != null) {
            c.k((View)object2);
        }
        this.respDuration = l8 = System.currentTimeMillis();
        object2 = new RequstUserEntity();
        Object object3 = this.userEntity;
        if (object3 != null) {
            object3 = ((UserInfo)object3).getUserId();
        } else {
            bl3 = false;
            object3 = null;
        }
        ((RequstUserEntity)object2).setUserId((String)object3);
        bl3 = TextUtils.isEmpty((CharSequence)object);
        if (!bl3) {
            if (bl) {
                ((RequstUserEntity)object2).setNewAvatarPath((String)object);
            } else {
                ((RequstUserEntity)object2).setAvatar((String)object);
            }
        }
        if (!(bl2 = TextUtils.isEmpty(string2))) {
            ((RequstUserEntity)object2).setNickname(string2);
        }
        object = n8;
        ((RequstUserEntity)object2).setGender((Integer)object);
        bl2 = TextUtils.isEmpty(string3);
        if (!bl2) {
            object = "null";
            bl2 = TextUtils.equals(string3, (CharSequence)object);
            if (bl2) {
                object = "";
                ((RequstUserEntity)object2).setBirthday((String)object);
            } else {
                ((RequstUserEntity)object2).setBirthday(string3);
            }
        } else {
            object = this.oldBirth;
            ((RequstUserEntity)object2).setBirthday((String)object);
        }
        object = this.bucket;
        bl2 = TextUtils.isEmpty((CharSequence)object);
        if (!bl2) {
            object = this.bucket;
            ((RequstUserEntity)object2).setTempBucket((String)object);
        }
        if ((object = this.presenter) != null) {
            ((mw.b)object).e((RequstUserEntity)object2);
        }
    }

    static /* synthetic */ void editRequest$default(ProfileEditCenterFragment profileEditCenterFragment, String string2, String string3, int n8, String string4, boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        String string5 = "";
        if (n10 != 0) {
            string2 = string5;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = string5;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = 0;
        }
        if ((n10 = n9 & 8) != 0) {
            string4 = string5;
        }
        if ((n9 &= 0x10) != 0) {
            bl = false;
        }
        profileEditCenterFragment.editRequest(string2, string3, n8, string4, bl);
    }

    private final void editTipsDialog() {
        block29: {
            Object object = "getString(...)";
            Object object2 = new TRDialog$a();
            int n8 = R$string.profile_back_edit_tips;
            String string2 = this.getString(n8);
            Intrinsics.g(string2, (String)object);
            object2 = ((TRDialog$a)object2).g(string2);
            n8 = R$string.profile_back_edit_yes;
            string2 = this.getString(n8);
            Intrinsics.g(string2, (String)object);
            object2 = ((TRDialog$a)object2).e(string2);
            n8 = R$string.profile_back_edit_no;
            string2 = this.getString(n8);
            Intrinsics.g(string2, (String)object);
            object = ((TRDialog$a)object2).j(string2);
            object2 = this.requireContext();
            n8 = com.tn.lib.widget.R$color.text_01;
            int n9 = androidx.core.content.b.getColor((Context)object2, n8);
            object = ((TRDialog$a)object).d(n9);
            object2 = this.requireContext();
            n8 = com.tn.lib.widget.R$color.text_01;
            n9 = androidx.core.content.b.getColor((Context)object2, n8);
            object = ((TRDialog$a)object).i(n9);
            n9 = com.tn.lib.widget.R$drawable.libui_sub_btn2_normal;
            object = ((TRDialog$a)object).h(n9);
            n9 = com.tn.lib.widget.R$drawable.libui_sub_btn2_normal;
            object = ((TRDialog$a)object).c(n9);
            object = ((TRDialog$a)object).f(this);
            object = ((TRDialog$a)object).a();
            object2 = "edit_tips";
            try {
                ((TRBaseDialog)object).d0(this, (String)object2);
            }
            catch (Exception exception) {
                object = this.getActivity();
                if (object == null) break block29;
                ((Activity)object).finish();
            }
        }
    }

    public static /* synthetic */ void f0(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        ProfileEditCenterFragment.iniData$lambda$2(profileEditCenterFragment, view);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void fastAvatar(String string2) {
        try {
            this.localAvatar(string2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private final void formattingGender() {
        int n8;
        int n9;
        int n10;
        Object object = this.userEntity;
        if (object != null) {
            n10 = ((UserInfo)object).getGender();
            object = n10;
        } else {
            n10 = 0;
            object = null;
        }
        String string2 = "getString(...)";
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 2)) {
            n10 = R$string.profile_female;
            object = this.getString(n10);
            Intrinsics.g(object, string2);
            this.oldGender = object;
        } else if (object != null && (n10 = ((Integer)object).intValue()) == (n9 = 1)) {
            n10 = R$string.profile_male;
            object = this.getString(n10);
            Intrinsics.g(object, string2);
            this.oldGender = object;
        }
    }

    public static /* synthetic */ Unit g0(FragmentActivity fragmentActivity) {
        return ProfileEditCenterFragment.showDeleteProfileOption$lambda$26$lambda$25$lambda$24(fragmentActivity);
    }

    private final void genderShow() {
        int n8;
        int n9;
        Object object = this.userEntity;
        Object object2 = "getString(...)";
        if (object != null && (n9 = ((UserInfo)object).getGender()) == (n8 = 2)) {
            n9 = R$string.profile_female;
            object = this.getString(n9);
            Intrinsics.g(object, (String)object2);
        } else {
            object = this.userEntity;
            if (object != null && (n9 = ((UserInfo)object).getGender()) == (n8 = 1)) {
                n9 = R$string.profile_male;
                object = this.getString(n9);
                Intrinsics.g(object, (String)object2);
            } else {
                object = "";
            }
        }
        object2 = (n0)this.getMViewBinding();
        if (object2 != null && (object2 = ((n0)object2).d) != null) {
            ((ProfileEditBar)object2).setBtnRight((String)object);
        }
    }

    private final IPublishApi getPublishApi() {
        return (IPublishApi)this.publishApi$delegate.getValue();
    }

    public static /* synthetic */ void h0(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        ProfileEditCenterFragment.iniData$lambda$6(profileEditCenterFragment, view);
    }

    private final void headPortrait() {
        Object object;
        Object object2 = this.getActivity();
        if (object2 != null && (object = (n0)this.getMViewBinding()) != null && (object = ((n0)object).n) != null) {
            object2 = ej.f.a.m((Context)object2);
            Object object3 = this.userEntity;
            if (object3 == null || (object3 = ((UserInfo)object3).getAvatar()) == null) {
                object3 = "";
            }
            object2 = ((f$b)object2).g((String)object3);
            int n8 = R$color.color_ff999999;
            object2 = ((f$b)object2).i(n8);
            ((f$b)object2).d((ImageView)object);
        }
    }

    private final void headPortraitBitmap(Bitmap bitmap2) {
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).n) != null) {
            ((AppCompatImageView)object).setImageBitmap(bitmap2);
        }
    }

    private final void hideRequestLoading() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        ProfileEditCenterFragment$hideRequestLoading$1 profileEditCenterFragment$hideRequestLoading$1 = new ProfileEditCenterFragment$hideRequestLoading$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, profileEditCenterFragment$hideRequestLoading$1, 3, null);
    }

    public static /* synthetic */ void i0(String string2, ProfileEditCenterFragment profileEditCenterFragment, String string3, String string4) {
        ProfileEditCenterFragment.onAvatarUrl$lambda$27(string2, profileEditCenterFragment, string3, string4);
    }

    private final void iniData() {
        boolean bl;
        boolean bl2;
        Object object;
        View.OnClickListener onClickListener;
        Object object2 = new mw.b();
        this.presenter = object2;
        ((mw.a)object2).a(this);
        object2 = (n0)this.getMViewBinding();
        if (object2 != null && (object2 = ((n0)object2).j) != null) {
            onClickListener = new s(this);
            ((View)object2).setOnClickListener(onClickListener);
        }
        if ((object2 = (n0)this.getMViewBinding()) != null && (object2 = ((n0)object2).i) != null) {
            onClickListener = new f(this);
            ((View)object2).setOnClickListener(onClickListener);
        }
        if ((object2 = (n0)this.getMViewBinding()) != null && (object2 = ((n0)object2).d) != null) {
            onClickListener = new g(this);
            ((ProfileEditBar)object2).setClickListener(onClickListener);
        }
        if ((object2 = (n0)this.getMViewBinding()) != null && (object2 = ((n0)object2).b) != null) {
            onClickListener = new h(this);
            ((ProfileEditBar)object2).setClickListener(onClickListener);
        }
        object2 = this.getArguments();
        onClickListener = null;
        if (object2 != null) {
            object = ARG_KIDS_PROFILE;
            object2 = (KidsProfile)((Bundle)object2).getParcelable((String)object);
        } else {
            bl2 = false;
            object2 = null;
        }
        if (object2 != null) {
            this.showKidsProfileData((KidsProfile)object2);
            this.showDeleteProfileOption();
            return;
        }
        object2 = this.getArguments();
        if (object2 != null && (bl2 = ((BaseBundle)object2).containsKey((String)(object = "user"))) == (bl = true)) {
            object2 = this.getArguments();
            if (object2 != null) {
                object2 = ((Bundle)object2).getSerializable((String)object);
            } else {
                bl2 = false;
                object2 = null;
            }
            boolean bl3 = object2 instanceof UserInfo;
            if (bl3) {
                this.userEntity = object2 = (UserInfo)object2;
                this.setOldData();
                this.formattingGender();
                object2 = u.b;
                object = ((u$a)object2).a().d();
                if (object != null) {
                    object2 = ((u$a)object2).a();
                    ((u)object2).e(null);
                    this.showEntity((Bitmap)object);
                } else {
                    this.showEntity(null);
                }
                this.showDeleteProfileOption();
            } else {
                object2 = (n0)this.getMViewBinding();
                if (object2 != null && (object2 = ((n0)object2).h) != null) {
                    c.k((View)object2);
                }
                if ((object2 = this.presenter) != null) {
                    ((mw.b)object2).f();
                }
            }
        } else {
            object2 = (n0)this.getMViewBinding();
            if (object2 != null && (object2 = ((n0)object2).h) != null) {
                c.k((View)object2);
            }
            if ((object2 = this.presenter) != null) {
                ((mw.b)object2).f();
            }
        }
    }

    private static final void iniData$lambda$10(ProfileEditCenterFragment profileEditCenterFragment, View object) {
        boolean bl = profileEditCenterFragment.isClearBirthday;
        if (bl) {
            object = (n0)profileEditCenterFragment.getMViewBinding();
            if (object != null && (object = ((n0)object).b) != null && (object = ((ProfileEditBar)object).getSetValue()) != null) {
                profileEditCenterFragment.showTimePicker((String)object);
            }
            return;
        }
        object = (n0)profileEditCenterFragment.getMViewBinding();
        String string2 = null;
        if (object != null && (object = ((n0)object).b) != null) {
            bl = ((ProfileEditBar)object).isEmpty();
            object = bl;
        } else {
            bl = false;
            object = null;
        }
        Intrinsics.e(object);
        bl = (Boolean)object;
        if (!bl) {
            object = (n0)profileEditCenterFragment.getMViewBinding();
            if (object != null && (object = ((n0)object).b) != null && (object = ((ProfileEditBar)object).getSetValue()) != null) {
                profileEditCenterFragment.showTimePicker((String)object);
            }
            return;
        }
        object = profileEditCenterFragment.userEntity;
        if (object != null) {
            string2 = ((UserInfo)object).getBirthday();
        }
        if (bl = TextUtils.isEmpty(string2)) {
            object = "";
            profileEditCenterFragment.showTimePicker((String)object);
        } else {
            object = profileEditCenterFragment.userEntity;
            if (object != null && (object = ((UserInfo)object).getBirthday()) != null) {
                profileEditCenterFragment.showTimePicker((String)object);
            }
        }
    }

    private static final void iniData$lambda$2(ProfileEditCenterFragment profileEditCenterFragment, View object) {
        EditNameDialog editNameDialog;
        boolean bl;
        boolean bl2;
        object = profileEditCenterFragment.editDialog;
        if (object == null) {
            profileEditCenterFragment.editDialog = object = new EditNameDialog();
        }
        if ((object = profileEditCenterFragment.editDialog) != null && (bl2 = ((TRBaseDialog)object).isShow()) == (bl = true)) {
            return;
        }
        object = profileEditCenterFragment.getActivity();
        if (object != null && (editNameDialog = profileEditCenterFragment.editDialog) != null) {
            Object object2 = (n0)profileEditCenterFragment.getMViewBinding();
            object2 = object2 != null && (object2 = ((n0)object2).m) != null ? ((TextView)object2).getText() : null;
            object2 = String.valueOf(object2);
            editNameDialog.m0((Context)object, profileEditCenterFragment, (String)object2);
        }
    }

    private static final void iniData$lambda$5(ProfileEditCenterFragment object, View object2) {
        IPublishApi iPublishApi;
        object2 = ((Fragment)object).getActivity();
        if (object2 != null && (object2 = (iPublishApi = ((ProfileEditCenterFragment)object).getPublishApi()) != null ? iPublishApi.h((Context)object2) : null) != null && (object = ((ProfileEditCenterFragment)object).photoLaunch) != null) {
            ((androidx.activity.result.b)object).a(object2);
        }
    }

    private static final void iniData$lambda$6(ProfileEditCenterFragment profileEditCenterFragment, View object) {
        FragmentActivity fragmentActivity = profileEditCenterFragment.getActivity();
        Object object2 = (n0)profileEditCenterFragment.getMViewBinding();
        object2 = object2 != null && (object2 = ((n0)object2).d) != null ? ((ProfileEditBar)object2).getBtnTextValue() : null;
        object = new nw.b(fragmentActivity, profileEditCenterFragment, (String)object2);
        ((nw.b)object).b();
    }

    private final void initView() {
    }

    private static final void initView$lambda$39(ProfileEditCenterFragment profileEditCenterFragment, ActivityResult object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            if ((object = ((ActivityResult)object).getData()) != null) {
                object2 = "clip_result";
                object = ((Intent)object).getStringExtra((String)object2);
            } else {
                object = null;
            }
            object2 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("result:");
            charSequence.append((String)object);
            String string2 = charSequence.toString();
            int n10 = 4;
            boolean bl = false;
            charSequence = "photoLaunch";
            Object var9_13 = null;
            a$a.f((a$a)object2, (String)charSequence, string2, false, n10, null);
            if (object != null) {
                profileEditCenterFragment.cropImage = object;
            }
            if (object != null) {
                n8 = profileEditCenterFragment.isKidsMode ? 1 : 0;
                if (n8 != 0) {
                    profileEditCenterFragment.fastAvatar((String)object);
                } else {
                    profileEditCenterFragment.uploadImage((String)object);
                }
            }
        } else {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string3 = "photoLaunch";
            String string4 = "fail";
            boolean bl = false;
            a$a.f(a$a, string3, string4, false, n11, null);
        }
    }

    public static /* synthetic */ Unit j0(KidsProfile kidsProfile, FragmentActivity fragmentActivity) {
        return ProfileEditCenterFragment.showDeleteProfileOption$lambda$26$lambda$25(kidsProfile, fragmentActivity);
    }

    public static /* synthetic */ void k0(ProfileEditCenterFragment profileEditCenterFragment, Date date, View view) {
        ProfileEditCenterFragment.showTimePicker$lambda$32(profileEditCenterFragment, date, view);
    }

    public static /* synthetic */ void l0(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        ProfileEditCenterFragment.iniData$lambda$10(profileEditCenterFragment, view);
    }

    private final void loadProfile() {
        Object object = this.avatarUrl;
        int n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 != 0) {
            return;
        }
        n8 = 2;
        Object object2 = null;
        Object object3 = "http:";
        StringsKt.c0((CharSequence)object, (CharSequence)object3, false, n8, null);
        Object object4 = this.getActivity();
        if (object4 != null && (object2 = (n0)this.getMViewBinding()) != null && (object2 = ((n0)object2).n) != null) {
            object3 = ej.f.a;
            object4 = ((f$a)object3).m((Context)object4);
            object = ((f$b)object4).g((String)object);
            ((f$b)object).d((ImageView)object2);
        }
    }

    private final void localAvatar(String object) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object object2 = new k((String)object);
        object = io.reactivex.rxjava3.core.j.g((io.reactivex.rxjava3.core.l)object2);
        object2 = io.reactivex.rxjava3.android.schedulers.b.c();
        object = ((io.reactivex.rxjava3.core.j)object).v((Scheduler)object2);
        object2 = qz.a.c();
        object = ((io.reactivex.rxjava3.core.j)object).E((Scheduler)object2);
        object2 = new ProfileEditCenterFragment$b(ref$ObjectRef, this);
        ((io.reactivex.rxjava3.core.j)object).subscribe((io.reactivex.rxjava3.core.o)object2);
    }

    private static final void localAvatar$lambda$28(String object, io.reactivex.rxjava3.core.k k8) {
        String string2 = "emitter";
        Intrinsics.h(k8, string2);
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string3 = " localAvatar";
        String string4 = "start....";
        a$a.f(a$a, string3, string4, false, n8, null);
        object = mp.a.b((String)object);
        boolean bl = k8.isDisposed();
        if (!bl) {
            k8.onNext(object);
        }
    }

    public static /* synthetic */ void m0(ProfileEditCenterFragment profileEditCenterFragment, ActivityResult activityResult) {
        ProfileEditCenterFragment.initView$lambda$39(profileEditCenterFragment, activityResult);
    }

    public static /* synthetic */ void n0(ProfileEditCenterFragment profileEditCenterFragment, View view) {
        ProfileEditCenterFragment.iniData$lambda$5(profileEditCenterFragment, view);
    }

    private final void nickNameShow() {
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).m) != null) {
            Object object2 = this.userEntity;
            object2 = object2 != null ? ((UserInfo)object2).getNickname() : null;
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public static /* synthetic */ void o0(ProfileEditCenterFragment profileEditCenterFragment, KidsProfile kidsProfile, View view) {
        ProfileEditCenterFragment.showDeleteProfileOption$lambda$26(profileEditCenterFragment, kidsProfile, view);
    }

    private static final void onAvatarUrl$lambda$27(String object, ProfileEditCenterFragment profileEditCenterFragment, String string2, String string3) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            profileEditCenterFragment.hideRequestLoading();
            object = uh.b.a;
            int n8 = R$string.profile_upload_fails;
            ((uh.b$a)object).d(n8);
            return;
        }
        profileEditCenterFragment.fastAvatar(string2);
        profileEditCenterFragment.isChangeAvatar = true;
        profileEditCenterFragment.editAvatar((String)object, string3);
    }

    private static final void onDialogConfirm$lambda$34(ProfileEditCenterFragment e9) {
        if ((e9 = e9.getActivity()) != null) {
            KeyboardUtils.d((Activity)((Object)e9));
        }
    }

    private static final void onError$lambda$31(ProfileEditCenterFragment object, String string2) {
        boolean bl = ((ProfileEditCenterFragment)object).isChangeAvatar;
        long l8 = 0L;
        if (bl) {
            ((ProfileEditCenterFragment)object).isChangeAvatar = false;
            ((ProfileEditCenterFragment)object).respDuration = l8;
            ((ProfileEditCenterFragment)object).hideRequestLoading();
            object = uh.b.a;
            int n8 = R$string.profile_upload_fails;
            ((uh.b$a)object).d(n8);
            return;
        }
        ((ProfileEditCenterFragment)object).respDuration = l8;
        ((ProfileEditCenterFragment)object).isChangeAvatar = false;
        ((ProfileEditCenterFragment)object).hideRequestLoading();
        uh.b.a.e(string2);
    }

    private static final IPublishApi publishApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    private final void setCurrentBirthDay(String object, Calendar calendar) {
        block4: {
            String string2 = "yyyy-MM-dd";
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(string2);
            object = simpleDateFormat.parse((String)object);
            calendar.setTime((Date)object);
            object = this.timePickerView;
            if (object == null) break block4;
            try {
                ((com.bigkoo.pickerview.view.a)object).B(calendar);
            }
            catch (ParseException parseException) {
                parseException.printStackTrace();
            }
        }
    }

    private final void setOldData() {
        Object object = this.userEntity;
        String string2 = null;
        object = object != null ? ((UserInfo)object).getNickname() : null;
        this.oldNickName = object = String.valueOf(object);
        object = this.userEntity;
        if (object != null) {
            string2 = ((UserInfo)object).getBirthday();
        }
        this.oldBirth = object = String.valueOf(string2);
    }

    private final void showDeleteProfileOption() {
        j j8;
        Object object;
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = ARG_KIDS_PROFILE;
            object2 = (KidsProfile)((Bundle)object2).getParcelable((String)object);
        } else {
            object2 = null;
        }
        if (object2 == null) {
            object2 = (n0)this.getMViewBinding();
            if (object2 != null && (object2 = ((n0)object2).g) != null) {
                int n8 = 8;
                ((View)object2).setVisibility(n8);
            }
            return;
        }
        object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).g) != null) {
            j8 = null;
            ((View)object).setVisibility(0);
        }
        if ((object = (n0)this.getMViewBinding()) != null && (object = ((n0)object).g) != null) {
            j8 = new j(this, (KidsProfile)object2);
            ((View)object).setOnClickListener(j8);
        }
    }

    private static final void showDeleteProfileOption$lambda$26(ProfileEditCenterFragment e9, KidsProfile object, View object2) {
        Object object3 = lg.a.a;
        int n8 = 4;
        String string2 = TAG;
        String string3 = "click delete profile.";
        a$a.f((a$a)object3, string2, string3, false, n8, null);
        e9 = e9.requireActivity();
        Intrinsics.g(e9, "requireActivity(...)");
        object2 = new o((KidsProfile)object, (FragmentActivity)e9);
        object3 = KidsAccountManager.a;
        boolean bl = ((KidsAccountManager)object3).i();
        if (bl) {
            object3 = PinInputDialog.o;
            object = ((KidsProfile)object).getKidsId();
            boolean bl2 = true;
            object = ((PinInputDialog$a)object3).c((String)object, bl2, (Function0)object2);
            object2 = "PinInputDialog";
            ((BaseDialog)object).X((Context)((Object)e9), (String)object2);
        } else {
            object2.invoke();
        }
    }

    private static final Unit showDeleteProfileOption$lambda$26$lambda$25(KidsProfile object, FragmentActivity fragmentActivity) {
        DeleteKidsProfileDialog$a deleteKidsProfileDialog$a = DeleteKidsProfileDialog.b;
        object = ((KidsProfile)object).getKidsId();
        n n8 = new n(fragmentActivity);
        deleteKidsProfileDialog$a.a((String)object, n8).X(fragmentActivity, "DeleteKidsProfileDialog");
        return Unit.a;
    }

    private static final Unit showDeleteProfileOption$lambda$26$lambda$25$lambda$24(FragmentActivity fragmentActivity) {
        fragmentActivity.finish();
        return Unit.a;
    }

    private final void showEntity(Bitmap bitmap2) {
        UserInfo userInfo = this.userEntity;
        if (userInfo == null) {
            this.defaultShow();
            return;
        }
        if (bitmap2 == null) {
            this.headPortrait();
        } else {
            this.headPortraitBitmap(bitmap2);
        }
        this.nickNameShow();
        this.genderShow();
        this.birthDayShow();
    }

    private final void showKidsProfileData(KidsProfile object) {
        Object object2;
        int n8;
        Object object3;
        int n9;
        int n10;
        this.isKidsMode = n10 = 1;
        this.currentKidsProfile = object;
        Object object4 = ((KidsProfile)object).getName();
        this.oldNickName = object4;
        object4 = ((KidsProfile)object).getAvatarLocalPath();
        if (object4 != null && (n9 = object4.length()) != 0) {
            this.fastAvatar((String)object4);
        } else {
            object4 = (n0)this.getMViewBinding();
            if (object4 != null && (object4 = ((n0)object4).n) != null) {
                n9 = R$drawable.ic_kids_avatar;
                ((AppCompatImageView)object4).setImageResource(n9);
            }
        }
        object4 = (n0)this.getMViewBinding();
        if (object4 != null && (object4 = ((n0)object4).m) != null) {
            object3 = ((KidsProfile)object).getName();
            ((TextView)object4).setText((CharSequence)object3);
        }
        if ((object4 = (n0)this.getMViewBinding()) != null && (object4 = ((n0)object4).i) != null) {
            object3 = new i(this);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        object4 = ((KidsProfile)object).getGender();
        object3 = "getString(...)";
        if (object4 != null && (n8 = ((Integer)object4).intValue()) == n10) {
            object2 = (n0)this.getMViewBinding();
            if (object2 != null && (object2 = ((n0)object2).d) != null) {
                int n11 = R$string.profile_male;
                object4 = this.getString(n11);
                Intrinsics.g(object4, (String)object3);
                ((ProfileEditBar)object2).setBtnRight((String)object4);
            }
        } else if (object4 != null && (n10 = ((Integer)object4).intValue()) == 0 && (object2 = (n0)this.getMViewBinding()) != null && (object2 = ((n0)object2).d) != null) {
            int n12 = R$string.profile_female;
            object4 = this.getString(n12);
            Intrinsics.g(object4, (String)object3);
            ((ProfileEditBar)object2).setBtnRight((String)object4);
        }
        if ((object = ((KidsProfile)object).getBirthday()) != null) {
            n10 = object.length();
            if (n10 <= 0) {
                object = null;
            }
            if (object != null && (object2 = (n0)this.getMViewBinding()) != null && (object2 = ((n0)object2).b) != null) {
                ((ProfileEditBar)object2).setBtnRight((String)object);
            }
        }
    }

    private static final void showKidsProfileData$lambda$13(ProfileEditCenterFragment object, View object2) {
        IPublishApi iPublishApi;
        object2 = ((Fragment)object).getActivity();
        if (object2 != null && (object2 = (iPublishApi = ((ProfileEditCenterFragment)object).getPublishApi()) != null ? iPublishApi.h((Context)object2) : null) != null && (object = ((ProfileEditCenterFragment)object).photoLaunch) != null) {
            ((androidx.activity.result.b)object).a(object2);
        }
    }

    private final void showRequestLoading() {
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).h) != null) {
            c.k((View)object);
        }
    }

    private final void showTimePicker(String object) {
        boolean bl;
        Object object2 = this.getContext();
        if (object2 == null) {
            return;
        }
        object2 = Calendar.getInstance();
        boolean bl2 = false;
        int n8 = 1;
        int n9 = 1900;
        ((Calendar)object2).set(n9, 0, n8);
        Object object3 = this.timePickerView;
        if (object3 == null) {
            Object object4 = this.getContext();
            Object object5 = new l(this);
            object3 = new a((Context)object4, (q5.c)object5);
            object4 = Calendar.getInstance();
            object3 = ((a)object3).d((Calendar)object2, (Calendar)object4);
            object4 = this.requireContext();
            n9 = com.tn.lib.widget.R$color.text_01;
            n8 = androidx.core.content.b.getColor((Context)object4, n9);
            object3 = ((a)object3).e(n8);
            object4 = this.requireContext();
            n9 = com.tn.lib.widget.R$color.text_03;
            n8 = androidx.core.content.b.getColor((Context)object4, n9);
            object3 = ((a)object3).f(n8);
            object4 = this.requireContext();
            n9 = com.tn.lib.widget.R$color.line_01;
            n8 = androidx.core.content.b.getColor((Context)object4, n9);
            object5 = ((a)object3).b(n8);
            String string2 = "";
            String string3 = "";
            String string4 = "";
            String string5 = "";
            String string6 = "";
            String string7 = "";
            this.timePickerView = object3 = ((a)object5).c(string4, string5, string6, string7, string2, string3).a();
        }
        if (bl2 = TextUtils.isEmpty((CharSequence)object)) {
            object = this.timePickerView;
            if (object != null) {
                object2 = Calendar.getInstance();
                ((com.bigkoo.pickerview.view.a)object).B((Calendar)object2);
            }
        } else {
            Intrinsics.e(object2);
            this.setCurrentBirthDay((String)object, (Calendar)object2);
        }
        if ((object = this.timePickerView) != null && !(bl = ((BasePickerView)object).q()) && (object = this.timePickerView) != null) {
            ((BasePickerView)object).v();
        }
    }

    private static final void showTimePicker$lambda$32(ProfileEditCenterFragment profileEditCenterFragment, Date object, View object2) {
        if (object == null) {
            profileEditCenterFragment.isClearBirthday = true;
            profileEditCenterFragment.editBirthday("");
            return;
        }
        profileEditCenterFragment.isClearBirthday = false;
        object2 = Calendar.getInstance();
        ((Calendar)object2).setTime((Date)object);
        object = new SimpleDateFormat("yyyy-MM-dd");
        object2 = ((Calendar)object2).getTime();
        object = ((DateFormat)object).format((Date)object2);
        Intrinsics.e(object);
        profileEditCenterFragment.editBirthday((String)object);
    }

    public final void checkBack() {
        this.checkEditSubmit(true);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void checkEditSubmit(boolean bl) {
        Object object;
        boolean bl2;
        boolean bl3;
        Object object2;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        String string2;
        int n8;
        Object object3;
        boolean bl7;
        Object object4;
        Object object5;
        ProfileEditCenterFragment profileEditCenterFragment;
        block53: {
            Object object6;
            Object object7;
            Object object8;
            int n9;
            block57: {
                block56: {
                    boolean bl8;
                    Object object9;
                    block55: {
                        block54: {
                            profileEditCenterFragment = this;
                            object5 = this.currentKidsProfile;
                            object4 = "";
                            bl7 = true;
                            float f9 = Float.MIN_VALUE;
                            object3 = null;
                            n8 = 0;
                            string2 = null;
                            if (object5 == null) break block53;
                            object9 = (n0)this.getMViewBinding();
                            if (object9 == null || (object9 = ((n0)object9).m) == null || (object9 = ((TextView)object9).getText()) == null || (object9 = object9.toString()) == null) break block54;
                            int n10 = object9.length();
                            if (n10 <= 0) {
                                n9 = 0;
                                object9 = null;
                            }
                            if (object9 != null) break block55;
                        }
                        object9 = ((KidsProfile)object5).getName();
                    }
                    object8 = object9;
                    object9 = (n0)this.getMViewBinding();
                    if (object9 != null && (object9 = ((n0)object9).d) != null) {
                        object9 = ((ProfileEditBar)object9).getBtnTextValue();
                    } else {
                        n9 = 0;
                        object9 = null;
                    }
                    if (object9 != null) {
                        object4 = object9;
                    }
                    n9 = R$string.profile_male;
                    object9 = profileEditCenterFragment.getString(n9);
                    n9 = Intrinsics.c(object4, object9) ? 1 : 0;
                    object4 = n9 != 0 ? Integer.valueOf(bl7 ? 1 : 0) : ((bl8 = Intrinsics.c(object4, object7 = profileEditCenterFragment.getString((bl7 = R$string.profile_female) ? 1 : 0))) ? Integer.valueOf(0) : ((KidsProfile)object5).getGender());
                    object6 = object4;
                    object4 = (n0)this.getMViewBinding();
                    if (object4 == null || (object4 = ((n0)object4).b) == null || (object4 = ((ProfileEditBar)object4).getSetValue()) == null) break block56;
                    bl7 = object4.length();
                    if (bl7 <= false) {
                        bl8 = false;
                        object4 = null;
                    }
                    if (object4 != null) break block57;
                }
                object4 = ((KidsProfile)object5).getBirthday();
            }
            Object object10 = object4;
            if (object4 == null || (object4 = profileEditCenterFragment.calcAgeFromBirthday((String)object4)) == null) {
                object4 = ((KidsProfile)object5).getAge();
            }
            Object object11 = object4;
            object4 = KidsAccountManager.a;
            object7 = profileEditCenterFragment.cropImage;
            n9 = object7.length();
            if (n9 == 0) {
                object7 = ((KidsProfile)object5).getAvatarLocalPath();
            }
            int n11 = 165;
            boolean bl9 = false;
            Object var21_28 = null;
            boolean bl10 = false;
            Object var23_32 = null;
            object7 = KidsProfile.copy$default((KidsProfile)object5, null, (String)object8, 0, (Integer)object6, (String)object10, null, (String)object7, null, (Integer)object11, n11, null);
            n9 = 2;
            KidsAccountManager.n((KidsAccountManager)object4, (KidsProfile)object7, false, n9, null);
            object4 = this.getActivity();
            if (object4 != null) {
                ((Activity)object4).finish();
            }
            return;
        }
        Object object12 = this.oldNickName;
        Object object13 = (n0)this.getMViewBinding();
        if (object13 != null && (object13 = ((n0)object13).m) != null) {
            object13 = ((TextView)object13).getText();
        } else {
            bl6 = false;
            object13 = null;
        }
        object5 = profileEditCenterFragment.oldNickName;
        bl6 = TextUtils.equals((CharSequence)object13, (CharSequence)object5);
        if (!bl6) {
            object12 = (n0)this.getMViewBinding();
            if (object12 != null && (object12 = ((n0)object12).m) != null) {
                object12 = ((TextView)object12).getText();
            } else {
                boolean bl11 = false;
                object12 = null;
            }
            object12 = String.valueOf(object12);
        }
        if ((object13 = (n0)this.getMViewBinding()) != null && (object13 = ((n0)object13).b) != null) {
            bl6 = ((ProfileEditBar)object13).isEmpty();
            object13 = bl6;
        } else {
            bl6 = false;
            object13 = null;
        }
        Intrinsics.e(object13);
        bl6 = (Boolean)object13;
        if (!bl6) {
            object13 = (n0)this.getMViewBinding();
            if (object13 != null && (object13 = ((n0)object13).b) != null) {
                object13 = ((ProfileEditBar)object13).getBtnTextValue();
            } else {
                bl6 = false;
                object13 = null;
            }
            object5 = profileEditCenterFragment.oldBirth;
            bl6 = TextUtils.equals((CharSequence)object13, (CharSequence)object5);
            if (!bl6) {
                object4 = (n0)this.getMViewBinding();
                if (object4 != null && (object4 = ((n0)object4).b) != null) {
                    object4 = ((ProfileEditBar)object4).getBtnTextValue();
                } else {
                    bl5 = false;
                    object4 = null;
                }
                object4 = String.valueOf(object4);
            }
        }
        if ((object13 = (n0)this.getMViewBinding()) != null && (object13 = ((n0)object13).d) != null) {
            object13 = ((ProfileEditBar)object13).getBtnTextValue();
        } else {
            bl6 = false;
            object13 = null;
        }
        object13 = String.valueOf(object13);
        object5 = (n0)this.getMViewBinding();
        if (object5 != null && (object5 = ((n0)object5).b) != null) {
            object5 = ((ProfileEditBar)object5).getBtnTextValue();
        } else {
            bl4 = false;
            object5 = null;
        }
        String string3 = profileEditCenterFragment.oldBirth;
        bl4 = TextUtils.equals((CharSequence)object5, string3);
        string3 = "null";
        if (!bl4 && (bl4 = profileEditCenterFragment.isClearBirthday)) {
            object5 = (n0)this.getMViewBinding();
            if (object5 != null && (object5 = ((n0)object5).b) != null) {
                object5 = ((ProfileEditBar)object5).getBtnTextValue();
            } else {
                bl4 = false;
                object5 = null;
            }
            object2 = this.getContext();
            if (object2 != null) {
                int n12 = R$string.profile_empty_select;
                object2 = ((Context)object2).getString(n12);
            } else {
                bl3 = false;
                object2 = null;
            }
            bl4 = TextUtils.equals((CharSequence)object5, (CharSequence)object2);
            if (bl4) {
                bl5 = bl7;
                object5 = string3;
            } else {
                object5 = object4;
                bl5 = bl7;
            }
        } else {
            object5 = object4;
            bl5 = false;
            object4 = null;
        }
        object2 = (n0)this.getMViewBinding();
        if (object2 != null && (object2 = ((n0)object2).d) != null) {
            object2 = ((ProfileEditBar)object2).getBtnTextValue();
        } else {
            bl3 = false;
            object2 = null;
        }
        String string4 = profileEditCenterFragment.oldGender;
        bl3 = TextUtils.equals((CharSequence)object2, string4);
        if (!bl3 && (bl3 = profileEditCenterFragment.isClearGender)) {
            object13 = string3;
            bl2 = bl7;
        } else {
            bl2 = false;
            string3 = null;
        }
        if (!bl2 && !bl5 && (bl5 = (boolean)TextUtils.equals((CharSequence)object12, (CharSequence)(object4 = profileEditCenterFragment.oldNickName))) && (bl5 = (boolean)TextUtils.isEmpty((CharSequence)object13)) && (bl5 = (boolean)TextUtils.isEmpty((CharSequence)object5))) {
            object4 = this.getActivity();
            if (object4 != null) {
                ((Activity)object4).finish();
            }
            return;
        }
        if (bl) {
            this.editTipsDialog();
            return;
        }
        object4 = nh.m.a;
        bl5 = ((nh.m)object4).e();
        if (!bl5) {
            object4 = uh.b.a;
            bl7 = R$string.network_fail;
            ((uh.b$a)object4).d(bl7 ? 1 : 0);
            return;
        }
        object4 = profileEditCenterFragment.avatarUrl;
        bl5 = TextUtils.isEmpty((CharSequence)object4);
        if (bl5) {
            object4 = profileEditCenterFragment.userEntity;
            if (object4 != null) {
                string2 = ((UserInfo)object4).getAvatar();
            }
            object = object4 = String.valueOf(string2);
            bl2 = false;
            string3 = null;
        } else {
            object4 = profileEditCenterFragment.avatarUrl;
            bl2 = bl7;
            object = object4;
        }
        n8 = profileEditCenterFragment.buildGender((String)object13);
        object4 = this;
        object3 = object12;
        object12 = object5;
        bl6 = bl2;
        this.editRequest((String)object, (String)object3, n8, (String)object5, bl2);
    }

    public final void confirmSubmit() {
        this.checkEditSubmit(false);
    }

    public n0 getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = n0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        object = new f.j();
        object2 = new e(this);
        this.photoLaunch = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
    }

    public void lazyLoadData() {
        this.initView();
        this.iniData();
    }

    public void onAvatarUrl(String string2, String string3, String string4) {
        Intrinsics.h(string2, "data");
        Intrinsics.h(string3, "localPath");
        Intrinsics.h(string4, "bucket");
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null) {
            m m8 = new m(string2, this, string3, string4);
            fragmentActivity.runOnUiThread(m8);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        mw.b b9 = this.presenter;
        if (b9 != null) {
            b9.b();
        }
    }

    public void onDialogConfirm(String object) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            object = (n0)this.getMViewBinding();
            if (object != null && (object = ((n0)object).j) != null) {
                p p8 = new p(this);
                long l8 = 100;
                ((View)object).postDelayed(p8, l8);
            }
            return;
        }
        if (object != null) {
            this.editNickName((String)object);
        }
    }

    public void onDialogSelect(int n8, String string2) {
        String string3 = "result";
        Intrinsics.h(string2, string3);
        int n9 = 2;
        if (n8 == n9) {
            this.isClearGender = true;
            this.editGender("");
            return;
        }
        this.isClearGender = false;
        this.editGender(string2);
    }

    public void onEditProfile(boolean bl) {
        this.hideRequestLoading();
        Object object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).h) != null) {
            c.g((View)object);
        }
        object = null;
        if (bl) {
            Object object2 = this.getActivity();
            if (object2 != null) {
                KeyboardUtils.d((Activity)object2);
            }
            object2 = uh.b.a;
            int n8 = R$string.profile_saved_success;
            ((uh.b$a)object2).d(n8);
            bl = this.isChangeAvatar;
            Object object3 = new Object[]{};
            Class<ILoginApi> clazz = ILoginApi.class;
            object3 = (ILoginApi)TheRouter.d(clazz, (Object[])object3);
            int n9 = 0;
            Object object4 = null;
            if (object3 != null) {
                object3 = object3.i();
            } else {
                n8 = 0;
                object3 = null;
            }
            int n10 = this.isChangeAvatar;
            Object object5 = "";
            if (n10 != 0) {
                int n11;
                String string2;
                boolean bl2;
                CharSequence charSequence;
                this.isChangeAvatar = false;
                Object object6 = this.editText;
                if (object3 == null || (charSequence = ((UserInfo)object3).getAvatar()) == null) {
                    charSequence = object5;
                }
                if (!(bl2 = StringsKt.W((String)object6, string2 = "http", false, n11 = 2, null)) && (n9 = StringsKt.W((String)charSequence, string2, false, n11, null)) != 0) {
                    int n12 = 6;
                    String string3 = "image/";
                    bl2 = false;
                    string2 = charSequence;
                    n9 = StringsKt.o0(charSequence, string3, 0, false, n12, null);
                    if (n9 > 0) {
                        object4 = ((String)charSequence).substring(0, n9);
                        Intrinsics.g(object4, "substring(...)");
                        charSequence = new StringBuilder();
                        ((StringBuilder)charSequence).append((String)object4);
                        ((StringBuilder)charSequence).append((String)object6);
                        object6 = ((StringBuilder)charSequence).toString();
                    }
                }
                if ((object4 = this.userEntity) != null) {
                    ((UserInfo)object4).setAvatar((String)object6);
                }
                if (object3 != null) {
                    ((UserInfo)object3).setAvatar((String)object6);
                }
                this.editText = object5;
                if (object3 != null && (object4 = ((UserInfo)object3).getUserId()) != null) {
                    object6 = new Object[]{};
                    if ((object6 = (ILoginApi)TheRouter.d(clazz, (Object[])object6)) != null) {
                        object6.f((String)object4);
                    }
                }
            } else {
                Object object7;
                object4 = (n0)this.getMViewBinding();
                if (object4 == null || (object4 = ((n0)object4).m) == null || (object4 = ((TextView)object4).getText()) == null || (object4 = object4.toString()) == null) {
                    object4 = object5;
                }
                if ((n10 = object4.length()) > 0) {
                    object7 = this.userEntity;
                    if (object7 != null) {
                        ((UserInfo)object7).setNickname((String)object4);
                    }
                    if (object3 != null) {
                        ((UserInfo)object3).setNickname((String)object4);
                    }
                }
                if ((object4 = (n0)this.getMViewBinding()) == null || (object4 = ((n0)object4).b) == null || (object4 = ((ProfileEditBar)object4).getBtnTextValue()) == null || (object4 = ((String)object4).toString()) == null) {
                    object4 = object5;
                }
                n10 = R$string.profile_empty_select;
                object7 = this.getString(n10);
                if ((n10 = (int)(Intrinsics.c(object4, object7) ? 1 : 0)) != 0) {
                    object4 = object5;
                }
                if ((object7 = this.userEntity) != null) {
                    ((UserInfo)object7).setBirthday((String)object4);
                }
                if (object3 != null) {
                    ((UserInfo)object3).setBirthday((String)object4);
                }
                if ((object4 = (n0)this.getMViewBinding()) != null && (object4 = ((n0)object4).d) != null && (object4 = ((ProfileEditBar)object4).getBtnTextValue()) != null && (object4 = ((String)object4).toString()) != null) {
                    object5 = object4;
                }
                n9 = this.buildGender((String)object5);
                object7 = this.userEntity;
                if (object7 != null) {
                    ((UserInfo)object7).setGender(n9);
                }
                if (object3 != null) {
                    ((UserInfo)object3).setGender(n9);
                }
            }
            if (object3 != null) {
                object = new Object[]{};
                if ((object = (ILoginApi)TheRouter.d(clazz, (Object[])object)) != null) {
                    object.c((UserInfo)object3);
                }
            }
            if (!bl && (object2 = this.getActivity()) != null) {
                ((Activity)object2).finish();
            }
        } else {
            this.isChangeAvatar = false;
        }
    }

    public void onError(String object, String string2) {
        object = this.getActivity();
        if (object != null) {
            r r8 = new r(this, string2);
            ((Activity)object).runOnUiThread(r8);
        }
    }

    public void onLeftButtonClick(TRDialog e9) {
        String string2 = "dialog";
        Intrinsics.h(e9, string2);
        e9 = this.getActivity();
        if (e9 != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onUserInfo(UserInfo object) {
        this.userEntity = object;
        object = (n0)this.getMViewBinding();
        if (object != null && (object = ((n0)object).h) != null) {
            c.g((View)object);
        }
        this.setOldData();
        this.formattingGender();
        this.showEntity(null);
        this.showDeleteProfileOption();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        Object object = this.getArguments();
        if (object != null) {
            String string2 = "sourceType";
            int n8 = 2;
            int n9 = ((BaseBundle)object).getInt(string2, n8);
            object = n9;
        } else {
            boolean bl = false;
            object = null;
        }
        Intrinsics.e(object);
        ((Integer)object).intValue();
        super.onViewCreated(view, bundle);
    }

    public final void uploadImage(String object) {
        long l8;
        Intrinsics.h(object, "imagePath");
        Object object2 = nh.m.a;
        boolean n8 = ((nh.m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = R$string.network_fail;
            ((uh.b$a)object).d(n9);
            return;
        }
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return;
        }
        this.showRequestLoading();
        this.respDuration = l8 = System.currentTimeMillis();
        object2 = this.presenter;
        if (object2 != null) {
            ProfileEditCenterFragment$c profileEditCenterFragment$c = new ProfileEditCenterFragment$c(this);
            ((mw.b)object2).g((String)object, profileEditCenterFragment$c);
        }
    }
}

