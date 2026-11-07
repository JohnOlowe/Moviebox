package hx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Lifecycle integration for:
 *  1. Syncing the saved Download Output Directory + synopsis/ folder on startup
 *  2. Injecting "Advanced Settings" under Me -> Settings -> "Your app and preferences"
 *  3. Suppressing the "Create Study Profile" startup popup on MainActivity
 *  4. Dismissing / unlocking back navigation on NotAvailableActivity
 */
public final class AdvancedSettingsInstaller {

    private static final String SETTING_ACTIVITY_CLASS =
            "com.transsion.usercenter.setting.SettingActivity";
    private static final String MAIN_ACTIVITY_CLASS =
            "com.transsion.subroom.activity.MainActivity";
    private static final String NOT_AVAILABLE_ACTIVITY_CLASS =
            "com.transsion.subroom.activity.NotAvailableActivity";
    private static final int FALLBACK_ADVANCED_SETTINGS_STR_ID = 0x7f120af5;

    private static final AtomicBoolean INSTALLED = new AtomicBoolean(false);

    private AdvancedSettingsInstaller() {}

    public static void install(Context context) {
        if (context == null) return;
        final Context appCtx = context.getApplicationContext() != null
                ? context.getApplicationContext()
                : context;
        try {
            DownloadPathInputView.syncSavedOutputDir(appCtx);
        } catch (Throwable ignored) {}
        try {
            HomePromoFilter.sanitizeCachedHomeData();
            HomePromoFilter.suppressStudyProfileStartupDialog();
        } catch (Throwable ignored) {}

        if (!(appCtx instanceof Application)) return;
        if (!INSTALLED.compareAndSet(false, true)) return;

        final Application app = (Application) appCtx;
        app.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(final Activity activity, Bundle savedInstanceState) {
                if (activity == null) return;
                String name = activity.getClass().getName();
                if (NOT_AVAILABLE_ACTIVITY_CLASS.equals(name)) {
                    // Never trap the user on "Not available in current region."
                    try {
                        activity.finish();
                    } catch (Throwable ignored) {}
                    return;
                }
                if (MAIN_ACTIVITY_CLASS.equals(name)) {
                    HomePromoFilter.suppressStudyProfileStartupDialog();
                    HomePromoFilter.sanitizeCachedHomeData();
                    return;
                }
                if (SETTING_ACTIVITY_CLASS.equals(name)) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            injectAdvancedSettingsRow(activity);
                        }
                    });
                }
            }

            @Override
            public void onActivityStarted(Activity activity) {
                if (activity != null && SETTING_ACTIVITY_CLASS.equals(activity.getClass().getName())) {
                    injectAdvancedSettingsRow(activity);
                }
            }

            @Override
            public void onActivityResumed(Activity activity) {
                if (activity == null) return;
                String name = activity.getClass().getName();
                if (MAIN_ACTIVITY_CLASS.equals(name)) {
                    HomePromoFilter.suppressStudyProfileStartupDialog();
                } else if (SETTING_ACTIVITY_CLASS.equals(name)) {
                    injectAdvancedSettingsRow(activity);
                } else if (NOT_AVAILABLE_ACTIVITY_CLASS.equals(name)) {
                    try {
                        activity.finish();
                    } catch (Throwable ignored) {}
                }
            }

            @Override public void onActivityPaused(Activity activity) {}
            @Override public void onActivityStopped(Activity activity) {}
            @Override public void onActivitySaveInstanceState(Activity activity, Bundle outState) {}
            @Override public void onActivityDestroyed(Activity activity) {}
        });
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static void injectAdvancedSettingsRow(final Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) return;
        try {
            ClassLoader cl = activity.getClassLoader();
            Field adapterField = findField(activity.getClass(), "a");
            Field listField = findField(activity.getClass(), "c");
            if (adapterField == null || listField == null) return;
            final Object adapter = adapterField.get(activity);
            final List dataList = (List) listField.get(activity);
            if (adapter == null || dataList == null || dataList.isEmpty()) return;

            int advStrId = activity.getResources().getIdentifier(
                    "hx_advanced_settings", "string", activity.getPackageName());
            if (advStrId == 0) {
                advStrId = FALLBACK_ADVANCED_SETTINGS_STR_ID;
            }
            final int targetTitleResId = advStrId;

            Class<?> entityClass = cl.loadClass("vw.b");
            Method getTitleId = entityClass.getMethod("i");
            Method getType = entityClass.getMethod("j");
            Method getUiType = entityClass.getMethod("k");
            Method getBgId = entityClass.getMethod("a");
            Method setBgId = entityClass.getMethod("l", Integer.class);
            Field showDividerField = findField(entityClass, "i");

            // Check if already injected
            for (int i = 0; i < dataList.size(); i++) {
                Object item = dataList.get(i);
                if (entityClass.isInstance(item)) {
                    int itemStr = ((Number) getTitleId.invoke(item)).intValue();
                    if (itemStr == targetTitleResId) {
                        wrapItemClickListener(activity, adapter, entityClass, getTitleId, targetTitleResId);
                        return;
                    }
                }
            }

            // Locate the end of "Your app and preferences" (PRIVACY_DATA_SETTING row)
            int privacyIdx = -1;
            for (int i = 0; i < dataList.size(); i++) {
                Object item = dataList.get(i);
                if (!entityClass.isInstance(item)) continue;
                Object typeObj = getType.invoke(item);
                if (typeObj != null && "PRIVACY_DATA_SETTING".equals(typeObj.toString())) {
                    privacyIdx = i;
                    break;
                }
            }
            if (privacyIdx < 0) {
                // Fallback: insert before the second section header (uiType == 0)
                int headersSeen = 0;
                for (int i = 0; i < dataList.size(); i++) {
                    Object item = dataList.get(i);
                    if (!entityClass.isInstance(item)) continue;
                    int uiType = ((Number) getUiType.invoke(item)).intValue();
                    if (uiType == 0) {
                        headersSeen++;
                        if (headersSeen == 2 && i > 0) {
                            privacyIdx = i - 1;
                            break;
                        }
                    }
                }
            }
            if (privacyIdx < 0) return;

            Object privacyItem = dataList.get(privacyIdx);
            Integer bottomCardBg = (Integer) getBgId.invoke(privacyItem);
            Integer midCardBg = null;
            if (privacyIdx > 0 && entityClass.isInstance(dataList.get(privacyIdx - 1))) {
                Object prev = dataList.get(privacyIdx - 1);
                if (((Number) getUiType.invoke(prev)).intValue() == 1) {
                    midCardBg = (Integer) getBgId.invoke(prev);
                }
            }
            if (midCardBg == null) {
                int white6 = activity.getResources().getIdentifier(
                        "white_6", "color", activity.getPackageName());
                if (white6 != 0) midCardBg = Integer.valueOf(white6);
            }
            if (midCardBg != null) {
                setBgId.invoke(privacyItem, midCardBg);
            }
            if (showDividerField != null) {
                showDividerField.setBoolean(privacyItem, true);
            }

            Class<?> settingTypeClass = cl.loadClass(
                    "com.transsion.usercenter.setting.bean.UserSettingType");
            Constructor<?> ctor = entityClass.getConstructor(
                    int.class,
                    settingTypeClass,
                    String.class,
                    Integer.class,
                    int.class,
                    String.class,
                    boolean.class,
                    boolean.class,
                    boolean.class,
                    boolean.class);
            Object advItem = ctor.newInstance(
                    Integer.valueOf(targetTitleResId),
                    null,
                    null,
                    bottomCardBg,
                    Integer.valueOf(1),
                    null,
                    Boolean.FALSE,
                    Boolean.FALSE,
                    Boolean.FALSE,
                    Boolean.FALSE);

            int insertIndex = privacyIdx + 1;
            dataList.add(insertIndex, advItem);

            // Sync adapter's internal list if separate from mDataList
            try {
                Method getAdapterData = adapter.getClass().getMethod("P");
                Object adapterListObj = getAdapterData.invoke(adapter);
                if (adapterListObj instanceof List && adapterListObj != dataList) {
                    List adapterList = (List) adapterListObj;
                    if (!adapterList.contains(advItem)) {
                        int aIdx = Math.min(insertIndex, adapterList.size());
                        adapterList.add(aIdx, advItem);
                    }
                }
            } catch (Throwable ignored) {}

            wrapItemClickListener(activity, adapter, entityClass, getTitleId, targetTitleResId);

            try {
                Method notify = adapter.getClass().getMethod("notifyDataSetChanged");
                notify.invoke(adapter);
            } catch (Throwable ignored) {}
        } catch (Throwable ignored) {}
    }

    private static void wrapItemClickListener(
            final Activity activity,
            final Object adapter,
            final Class<?> entityClass,
            final Method getTitleId,
            final int targetTitleResId) {
        try {
            ClassLoader cl = activity.getClassLoader();
            Class<?> baseQuickAdapterClass = cl.loadClass(
                    "com.chad.library.adapter.base.BaseQuickAdapter");
            Field qField = findField(baseQuickAdapterClass, "q");
            if (qField == null) return;
            final Object existingListener = qField.get(adapter);
            if (existingListener != null && Proxy.isProxyClass(existingListener.getClass())) {
                return;
            }
            Class<?> listenerInterface = qField.getType();
            final Method getItemMethod = baseQuickAdapterClass.getMethod("getItem", int.class);
            Object proxy = Proxy.newProxyInstance(
                    cl,
                    new Class<?>[]{listenerInterface},
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxyObj, Method method, Object[] args) throws Throwable {
                            if (args != null && args.length >= 3 && args[2] instanceof Number) {
                                int pos = ((Number) args[2]).intValue();
                                try {
                                    Object clicked = getItemMethod.invoke(adapter, Integer.valueOf(pos));
                                    if (entityClass.isInstance(clicked)) {
                                        int titleId = ((Number) getTitleId.invoke(clicked)).intValue();
                                        if (titleId == targetTitleResId) {
                                            AdvancedSettingsDialog.show(activity);
                                            return null;
                                        }
                                    }
                                } catch (Throwable ignored) {}
                            }
                            if (existingListener != null) {
                                return method.invoke(existingListener, args);
                            }
                            return null;
                        }
                    });
            qField.set(adapter, proxy);
        } catch (Throwable ignored) {}
    }

    private static Field findField(Class<?> cls, String fieldName) {
        Class<?> cur = cls;
        while (cur != null && cur != Object.class) {
            try {
                Field f = cur.getDeclaredField(fieldName);
                f.setAccessible(true);
                return f;
            } catch (NoSuchFieldException ignored) {
                cur = cur.getSuperclass();
            }
        }
        return null;
    }
}
