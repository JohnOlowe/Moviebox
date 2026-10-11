/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.CalendarContract;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.bean.SubjectType;
import com.transsion.shorttv_pugc.ui.adapter.i;
import com.transsion.shorttv_pugc.ui.adapter.j;
import com.transsion.shorttv_pugc.ui.adapter.k;
import com.transsion.shorttv_pugc.ui.adapter.l;
import com.transsion.shorttv_pugc.ui.adapter.m;
import com.transsion.shorttv_pugc.ui.adapter.n$a;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import et.b;
import et.b$a;
import ht.c;
import java.io.Closeable;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class n
extends BaseQuickAdapter {
    private final String F;
    private final MMKV G;
    private OperateItem H;

    public n(int n8, String string2) {
        Intrinsics.h(string2, "pageName");
        super(n8, null, 2, null);
        this.F = string2;
        MMKV mMKV = MMKV.I("kv_app_home_appointment");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        this.G = mMKV;
    }

    public /* synthetic */ n(int n8, String string2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.pugc_short_tv_op_appointment_item;
        }
        this(n8, string2);
    }

    public static /* synthetic */ Unit B1(boolean bl, n n8, AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        return n.W1(bl, n8, appointSubject, baseViewHolder);
    }

    public static /* synthetic */ Unit C1(n n8) {
        return n.X1(n8);
    }

    public static /* synthetic */ void D1(n n8, AppointSubject appointSubject, int n9, boolean bl, View view) {
        n.K1(n8, appointSubject, n9, bl, view);
    }

    public static /* synthetic */ void E1(int n8, n n9, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n10, boolean bl, View view) {
        n.U1(n8, n9, baseViewHolder, appointSubject, n10, bl, view);
    }

    public static /* synthetic */ void F1(int n8, n n9, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n10, boolean bl, View view) {
        n.T1(n8, n9, baseViewHolder, appointSubject, n10, bl, view);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void G1(AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        block9: {
            object5 = null;
            try {
                object4 = "yyyy-MM-dd";
                object3 = Locale.ENGLISH;
                object2 = new SimpleDateFormat((String)object4, (Locale)object3);
                object4 = appointSubject.getAppointmentDate();
                if (object4 == null) {
                    object4 = "";
                }
                break block9;
            }
            catch (Exception exception) {}
            exception.printStackTrace();
            return;
        }
        object2 = ((DateFormat)object2).parse((String)object4);
        if (object2 == null) {
            return;
        }
        object4 = Calendar.getInstance();
        ((Calendar)object4).setTime((Date)object2);
        int n8 = 18;
        int n9 = 11;
        ((Calendar)object4).set(n9, n8);
        long l8 = ((Calendar)object4).getTimeInMillis();
        Object object6 = Calendar.getInstance();
        ((Calendar)object6).setTime((Date)object2);
        ((Calendar)object6).set(n9, 19);
        long l9 = ((Calendar)object6).getTimeInMillis();
        object2 = this.P1();
        ContentValues contentValues = new ContentValues();
        object4 = l8;
        contentValues.put("dtstart", (Long)object4);
        object4 = l9;
        contentValues.put("dtend", (Long)object4);
        object3 = this.O1(appointSubject);
        contentValues.put("title", (String)object3);
        object3 = this.N1(appointSubject);
        contentValues.put("description", (String)object3);
        contentValues.put("calendar_id", (Long)object2);
        object2 = TimeZone.getDefault().getID();
        contentValues.put("eventTimezone", (String)object2);
        int n10 = 1;
        object4 = n10;
        object3 = "hasAlarm";
        contentValues.put((String)object3, (Integer)object4);
        try {
            object4 = this.getContext();
            object4 = ((Context)object4).getContentResolver();
            object3 = CalendarContract.Events.CONTENT_URI;
            object5 = ((ContentResolver)object4).insert((Uri)object3, contentValues);
        }
        catch (Throwable throwable) {}
        if (object5 != null && (object4 = ((Uri)object5).getLastPathSegment()) != null) {
            object3 = new ContentValues();
            n9 = 0;
            object = 0;
            object6 = "minutes";
            ((ContentValues)object3).put((String)object6, (Integer)object);
            ((ContentValues)object3).put("event_id", (String)object4);
            object4 = n10;
            object = "method";
            ((ContentValues)object3).put((String)object, (Integer)object4);
            try {
                object4 = this.getContext();
                object4 = ((Context)object4).getContentResolver();
                object = CalendarContract.Reminders.CONTENT_URI;
                ((ContentResolver)object4).insert((Uri)object, (ContentValues)object3);
            }
            catch (Throwable throwable) {
                object4 = Unit.a;
            }
        }
        l8 = object5 != null && (object5 = ((Uri)object5).getLastPathSegment()) != null ? Long.parseLong((String)object5) : (long)-1;
        object5 = this.G;
        object = appointSubject.getSubjectId();
        ((MMKV)object5).putLong((String)object, l8);
        this.H1(n10 != 0, baseViewHolder);
        int n11 = R$string.short_tv_appointment_add_success;
        this.a2(n11);
        n8 = ht.b.a(this.getData(), appointSubject);
        object5 = this;
        object4 = appointSubject;
        this.Y1(false, appointSubject, n8, "click_appointment_alert_success", true);
    }

    private final void H1(boolean bl, BaseViewHolder object) {
        int n8 = R$id.sub_operation_appointment_unchecked;
        View view = ((BaseViewHolder)object).getView(n8);
        int n9 = R$id.sub_operation_appointment_checked;
        object = ((BaseViewHolder)object).getView(n9);
        if (bl) {
            ct.b.c(view);
            ct.b.d((View)object);
        } else {
            ct.b.d(view);
            ct.b.c((View)object);
        }
    }

    private final void I1(Function0 function0, Function0 function02) {
        Object object = "android.permission.WRITE_CALENDAR";
        Object object2 = "android.permission.READ_CALENDAR";
        String[] stringArray = new String[]{object, object2};
        boolean bl = PermissionUtils.s(stringArray);
        if (!bl) {
            object = PermissionUtils.x(new String[]{object, object2});
            object2 = new n$a(function0, function02);
            ((PermissionUtils)object).m((PermissionUtils$b)object2).y();
            return;
        }
        function0.invoke();
    }

    private static final void K1(n n8, AppointSubject appointSubject, int n9, boolean bl, View view) {
        n8.R1(appointSubject);
        n8.Y1(false, appointSubject, n9, "click_appointment_poster", bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void L1(TextView textView, AppointSubject object) {
        Exception exception2;
        block3: {
            try {
                int n8;
                Object object2 = "yyyy-MM-dd";
                Locale locale = Locale.ENGLISH;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat((String)object2, locale);
                String string2 = "MMM d";
                object2 = new SimpleDateFormat(string2, locale);
                object = ((AppointSubject)object).getAppointmentDate();
                if (object != null && (n8 = object.length()) != 0) {
                    object = simpleDateFormat.parse((String)object);
                    Intrinsics.e(object);
                    object = ((DateFormat)object2).format((Date)object);
                    textView.setText((CharSequence)object);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            ct.b.c(textView);
            return;
        }
        exception2.printStackTrace();
        ct.b.c(textView);
    }

    private final void M1(AppointSubject object, BaseViewHolder baseViewHolder) {
        Object object2 = this.G;
        Object object3 = ((Subject)object).getSubjectId();
        long l8 = -1;
        long l9 = ((MMKV)object2).getLong((String)object3, l8);
        Uri uri = CalendarContract.Events.CONTENT_URI;
        object2 = ContentUris.withAppendedId(uri, l9);
        object3 = "withAppendedId(...)";
        Intrinsics.g(object2, (String)object3);
        object3 = Result.Companion;
        object3 = this.getContext();
        object3 = ((Context)object3).getContentResolver();
        uri = null;
        int n8 = ((ContentResolver)object3).delete((Uri)object2, null, null);
        object2 = n8;
        try {
            Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object3 = Result.Companion;
            object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
        object2 = this.G;
        object = ((Subject)object).getSubjectId();
        ((MMKV)object2).remove((String)object);
        this.H1(false, baseViewHolder);
        int n9 = R$string.short_tv_appointment_delete_success;
        this.a2(n9);
    }

    private final String N1(AppointSubject object) {
        int n8;
        int n9 = 1;
        Object object2 = ((Subject)object).getSubjectType();
        SubjectType subjectType = SubjectType.MOVIE;
        int n10 = subjectType.getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = Utils.a();
            n10 = R$string.short_tv_appointment_movie_alert_description;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        } else {
            object2 = Utils.a();
            n10 = R$string.short_tv_appointment_series_alert_description;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        }
        return object;
    }

    private final String O1(AppointSubject object) {
        int n8;
        int n9 = 1;
        Object object2 = ((Subject)object).getSubjectType();
        SubjectType subjectType = SubjectType.MOVIE;
        int n10 = subjectType.getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = Utils.a();
            n10 = R$string.short_tv_appointment_movie_alert_title;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        } else {
            object2 = Utils.a();
            n10 = R$string.short_tv_appointment_episode_alert_title;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        }
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Long P1() {
        var1_1 = "calendar_displayName";
        var2_2 = new String[]{"_id", var1_1};
        var3_3 = "visible = 1 AND sync_events = 1";
        var1_1 = this.getContext();
        var4_4 = var1_1.getContentResolver();
        var5_6 = CalendarContract.Calendars.CONTENT_URI;
        var6_8 = 0;
        var7_9 = null;
        var1_1 = var4_4.query(var5_6, var2_2, var3_3, null, null);
        if (var1_1 == null) return null;
        {
            block13: {
                catch (Throwable v0) {
                    return null;
                }
                var8_10 = -1;
                while (true) {
                    var10_11 = var1_1.moveToNext();
                    var3_3 = null;
                    if (var10_11 != 0) {
                        var11_12 = var1_1.getLong(0);
                        var6_8 = 1;
                        var7_9 = var1_1.getString(var6_8);
                        if ((var6_8 = (int)u.b(var7_9)) == 0) continue;
                        var8_10 = var11_12;
                        continue;
                    }
                    break;
                }
                {
                    catch (Throwable var4_5) {
                        break block13;
                    }
                    var13_13 = 0L;
                    cfr_temp_0 = var8_10 - var13_13;
                    var10_11 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    if (var10_11 <= 0) ** GOTO lbl-1000
                    var4_4 = var8_10;
                    {
                        CloseableKt.a((Closeable)var1_1, null);
                        return var4_4;
                    }
lbl-1000:
                    // 1 sources

                    {
                        var15_14 = var1_1.moveToFirst();
                        if (!var15_14) ** GOTO lbl-1000
                        var8_10 = var1_1.getLong(0);
                        var4_4 = var8_10;
                    }
                    CloseableKt.a((Closeable)var1_1, null);
                    return var4_4;
lbl-1000:
                    // 1 sources

                    {
                        var4_4 = Unit.a;
                    }
                    CloseableKt.a((Closeable)var1_1, null);
                    return null;
                }
            }
            try {
                throw var4_5;
            }
            catch (Throwable var5_7) {}
            {
                CloseableKt.a((Closeable)var1_1, var4_5);
                throw var5_7;
            }
        }
    }

    private final HashMap Q1(AppointSubject object, int n8, String object2, boolean bl) {
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        hashMap.put("event_type", object2);
        object2 = ((Subject)object).getSubjectId();
        String string2 = "";
        if (object2 == null) {
            object2 = string2;
        }
        String string3 = "subject_id";
        hashMap.put(string3, object2);
        object2 = ((Subject)object).getSubjectType();
        if (object2 == null || (object2 = ((Integer)object2).toString()) == null) {
            object2 = string2;
        }
        string3 = "subject_type";
        hashMap.put(string3, object2);
        object2 = "sequence";
        String string4 = String.valueOf(n8);
        hashMap.put(object2, string4);
        string4 = ((AppointSubject)object).getAppointmentDate();
        if (string4 == null) {
            string4 = string2;
        }
        object2 = "appointment_date";
        hashMap.put(object2, string4);
        string4 = ((Subject)object).getOps();
        if (string4 != null) {
            string2 = string4;
        }
        hashMap.put("ops", string2);
        string4 = "added";
        object2 = String.valueOf(bl);
        hashMap.put(string4, object2);
        ShortTvExtKt.c((Subject)object, hashMap);
        object = this.H;
        if (object != null) {
            ShortTvExtKt.a((OperateItem)object, hashMap);
        }
        return hashMap;
    }

    private final void R1(Subject object) {
        int n8;
        Object object2 = TheRouter.c("/movie/detail");
        Object object3 = ((Subject)object).getSubjectType();
        if (object3 != null) {
            n8 = (Integer)object3;
        } else {
            object3 = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object3)).getValue();
        }
        object2 = ((Navigator)object2).F("subject_type", n8);
        object = ((Subject)object).getSubjectId();
        object = ((Navigator)object2).K("id", (String)object).z("without_intercept", true);
        object2 = this.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    private final void S1(boolean bl, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n8) {
        int n9;
        Object object = appointSubject.getSubjectId();
        if (object != null && (n9 = object.length()) != 0) {
            this.H1(bl, baseViewHolder);
            n9 = R$id.sub_operation_appointment_checked;
            int n10 = n9 + n8;
            object = baseViewHolder.getView(n9);
            View.OnClickListener onClickListener = new j(n10, this, baseViewHolder, appointSubject, n8, bl);
            ((View)object).setOnClickListener(onClickListener);
            n9 = R$id.sub_operation_appointment_unchecked;
            object = baseViewHolder.getView(n9);
            onClickListener = new k(n10, this, baseViewHolder, appointSubject, n8, bl);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void T1(int n8, n n9, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n10, boolean bl, View object) {
        object = c.a;
        long l8 = 2000L;
        if ((n8 = (int)(((c)object).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        n9.V1(baseViewHolder, appointSubject, false);
        n9.Y1(false, appointSubject, n10, "click_appointment_cancel", bl);
    }

    private static final void U1(int n8, n n9, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n10, boolean bl, View object) {
        object = c.a;
        long l8 = 2000L;
        if ((n8 = (int)(((c)object).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        n9.V1(baseViewHolder, appointSubject, true);
        n9.Y1(false, appointSubject, n10, "click_appointment_add", bl);
    }

    private final void V1(BaseViewHolder object, AppointSubject appointSubject, boolean bl) {
        l l8 = new l(bl, this, appointSubject, (BaseViewHolder)object);
        object = new m(this);
        this.I1(l8, (Function0)object);
    }

    private static final Unit W1(boolean bl, n n8, AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        if (bl) {
            n8.G1(appointSubject, baseViewHolder);
        } else {
            n8.M1(appointSubject, baseViewHolder);
        }
        return Unit.a;
    }

    private static final Unit X1(n n8) {
        int n9 = R$string.short_tv_no_calender_permission;
        n8.a2(n9);
        return Unit.a;
    }

    private final void Y1(boolean bl, AppointSubject serializable, int n8, String string2, boolean bl2) {
        serializable = this.Q1((AppointSubject)serializable, n8, string2, bl2);
        if (bl) {
            hj.i i8 = hj.i.a;
            String string3 = this.F;
            i8.D(string3, (Map)((Object)serializable));
        } else {
            hj.i i9 = hj.i.a;
            String string4 = this.F;
            i9.p(string4, (Map)((Object)serializable));
        }
    }

    private final void a2(int n8) {
        Context context = this.getContext();
        String string2 = this.getContext().getString(n8);
        Toast.makeText(context, string2, 0).show();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    protected void J1(BaseViewHolder baseViewHolder, AppointSubject appointSubject) {
        void var6_11;
        n n8 = this;
        Object object = baseViewHolder;
        AppointSubject appointSubject2 = appointSubject;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(appointSubject, "item");
        int n9 = R$id.sub_operation_appointment_corner;
        Object object2 = (TextView)baseViewHolder.getView(n9);
        int n10 = R$id.sub_operation_appointment_image;
        Object object3 = baseViewHolder.getView(n10);
        View view = object3;
        view = (ImageView)object3;
        n10 = R$id.sub_operation_appointment_item_title;
        object3 = (TextView)baseViewHolder.getView(n10);
        int n11 = R$id.sub_operation_appointment_booked;
        TextView textView = (TextView)baseViewHolder.getView(n11);
        int n12 = R$id.sub_operation_appointment_booked_layout;
        View view2 = baseViewHolder.getView(n12);
        int n13 = R$id.sub_operation_appointment_booked_hot;
        View view3 = baseViewHolder.getView(n13);
        this.L1((TextView)object2, appointSubject);
        b$a b$a = b.a;
        Context context = this.getContext();
        object2 = appointSubject.getCover();
        Object object4 = "";
        Object object5 = object2 != null && (object2 = ((Cover)object2).getUrl()) != null ? object2 : object4;
        object2 = appointSubject.getCover();
        Object object6 = object2 != null && (object2 = ((Cover)object2).getThumbnail()) != null ? object2 : object4;
        int n14 = 8120;
        object4 = view;
        b$a.m(b$a, context, (ImageView)view, (String)object5, 0, 0, false, (String)object6, false, false, false, false, false, 0, n14, null);
        object2 = appointSubject.getTitle();
        ((TextView)object3).setText((CharSequence)object2);
        object2 = appointSubject.getAppointmentCnt();
        long l8 = 0L;
        long l9 = object2 != null ? (Long)object2 : l8;
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 > 0) {
            long l11;
            long l12;
            object2 = NumberFormat.getNumberInstance(Locale.US);
            object3 = appointSubject.getAppointmentCnt();
            long l13 = object3 != null ? (Long)object3 : l8;
            object2 = ((NumberFormat)object2).format(l13);
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" booked");
            object2 = ((StringBuilder)object3).toString();
            ct.b.d(view2);
            textView.setText((CharSequence)object2);
            object2 = appointSubject.getAppointmentCnt();
            if (object2 != null) {
                l8 = (Long)object2;
            }
            if ((l12 = (l11 = l8 - (l9 = 10000L)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) > 0) {
                ct.b.d(view3);
            } else {
                ct.b.b(view3);
            }
        } else {
            ct.b.c(view2);
        }
        object2 = n8.G;
        object3 = appointSubject.getSubjectId();
        long l14 = -1;
        l9 = ((MMKV)object2).getLong((String)object3, l14);
        long l15 = l9 == l14 ? 0 : (l9 < l14 ? -1 : 1);
        if (l15 > 0) {
            boolean bl = true;
        } else {
            boolean bl = false;
            object2 = null;
        }
        void var15_22 = var6_11;
        int n15 = ht.b.a(this.getData(), appointSubject2);
        n8.S1((boolean)var6_11, (BaseViewHolder)object, appointSubject2, n15);
        object = this;
        object3 = appointSubject;
        n11 = n15;
        object4 = view;
        this.Y1(true, appointSubject, n15, "browse_appointment", (boolean)var6_11);
        object = new i(n8, appointSubject2, n15, (boolean)var6_11);
        view.setOnClickListener((View.OnClickListener)object);
    }

    public final void Z1(OperateItem operateItem) {
        Intrinsics.h(operateItem, "item");
        this.H = operateItem;
    }
}

