package hx;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.InputType;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Simple inline path input view allowing the user to paste or type a custom
 * default download output directory (replacing the default Android/data path),
 * with video files, subtitle, and subtitle_zip all placed directly inside the
 * chosen directory (without any "/d" subfolder).
 */
public class DownloadPathInputView extends LinearLayout {

    public static final String PREFS_NAME = "hx_download_prefs";
    public static final String PREF_KEY_CUSTOM_DIR = "custom_download_dir";
    public static final String MMKV_KEY_ROOT_PATH = "rootPath";
    public static final String MMKV_KEY_DOWNLOAD_ROOT_PATH = "download_root_path";
    public static final String MMKV_KEY_DOWNLOAD_ROOT_PATH_TYPE = "download_root_path_type";

    private static final List<WeakReference<EditText>> ACTIVE_INPUTS =
            new ArrayList<WeakReference<EditText>>();

    private EditText pathInput;

    public DownloadPathInputView(Context context) {
        super(context);
        init(context);
    }

    public DownloadPathInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public DownloadPathInputView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(final Context context) {
        syncSavedOutputDir(context);
        DownloadHistoryManager.ensureInitializedAsync();

        setOrientation(VERTICAL);
        setDescendantFocusability(FOCUS_BEFORE_DESCENDANTS);
        setFocusable(true);
        setFocusableInTouchMode(true);
        int padH = dp(context, 12);
        int padV = dp(context, 8);
        setPadding(padH, padV, padH, padV);

        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(Color.parseColor("#22242E"));
        cardBg.setCornerRadius(dp(context, 8));
        cardBg.setStroke(dp(context, 1), Color.parseColor("#26FFFFFF"));
        setBackground(cardBg);

        // Top row: label + quick chips ("/Download/MovieBox" and "Reset")
        LinearLayout topRow = new LinearLayout(context);
        topRow.setOrientation(HORIZONTAL);
        topRow.setGravity(Gravity.CENTER_VERTICAL);
        LayoutParams topLp = new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
        topLp.bottomMargin = dp(context, 6);
        addView(topRow, topLp);

        TextView label = new TextView(context);
        label.setText("Output Directory:");
        label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        label.setTextColor(Color.parseColor("#B3FFFFFF"));
        LayoutParams labelLp = new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1.0f);
        topRow.addView(label, labelLp);

        TextView quickPublicBtn = new TextView(context);
        quickPublicBtn.setText("/Download/MovieBox");
        quickPublicBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);
        quickPublicBtn.setTextColor(Color.parseColor("#12B886"));
        quickPublicBtn.setPadding(dp(context, 6), dp(context, 2), dp(context, 6), dp(context, 2));
        quickPublicBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                String pub = getRecommendedPublicDir();
                if (pathInput != null) {
                    pathInput.setText(pub);
                    pathInput.setSelection(pub.length());
                }
                applyOutputDirectory(context, pub);
            }
        });
        topRow.addView(quickPublicBtn, new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));

        TextView resetBtn = new TextView(context);
        resetBtn.setText("Reset");
        resetBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);
        resetBtn.setTextColor(Color.parseColor("#99FFFFFF"));
        resetBtn.setPadding(dp(context, 8), dp(context, 2), dp(context, 2), dp(context, 2));
        resetBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                applyOutputDirectory(context, "");
            }
        });
        topRow.addView(resetBtn, new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));

        // Bottom row: EditText + Set button
        LinearLayout inputRow = new LinearLayout(context);
        inputRow.setOrientation(HORIZONTAL);
        inputRow.setGravity(Gravity.CENTER_VERTICAL);
        addView(inputRow, new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));

        pathInput = new EditText(context);
        pathInput.setSingleLine(true);
        pathInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        pathInput.setImeOptions(EditorInfo.IME_ACTION_DONE);
        pathInput.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        pathInput.setTextColor(Color.WHITE);
        pathInput.setHintTextColor(Color.parseColor("#66FFFFFF"));
        pathInput.setHint(getRecommendedPublicDir());
        pathInput.setPadding(dp(context, 10), dp(context, 6), dp(context, 10), dp(context, 6));

        GradientDrawable inputBg = new GradientDrawable();
        inputBg.setColor(Color.parseColor("#15161E"));
        inputBg.setCornerRadius(dp(context, 6));
        inputBg.setStroke(dp(context, 1), Color.parseColor("#33FFFFFF"));
        pathInput.setBackground(inputBg);

        String currentDir = getCurrentOutputDir(context);
        pathInput.setText(currentDir);
        pathInput.clearFocus();

        pathInput.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_DONE
                        || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                    applyOutputDirectory(context, pathInput.getText().toString());
                    hideKeyboard(v);
                    pathInput.clearFocus();
                    return true;
                }
                return false;
            }
        });

        LayoutParams editLp = new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1.0f);
        inputRow.addView(pathInput, editLp);

        TextView saveBtn = new TextView(context);
        saveBtn.setText("Set");
        saveBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        saveBtn.setTypeface(Typeface.DEFAULT_BOLD);
        saveBtn.setTextColor(Color.WHITE);
        saveBtn.setGravity(Gravity.CENTER);
        saveBtn.setPadding(dp(context, 14), dp(context, 7), dp(context, 14), dp(context, 7));

        GradientDrawable btnBg = new GradientDrawable();
        btnBg.setColor(Color.parseColor("#12B886"));
        btnBg.setCornerRadius(dp(context, 6));
        saveBtn.setBackground(btnBg);

        saveBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (pathInput != null) {
                    applyOutputDirectory(context, pathInput.getText().toString());
                    hideKeyboard(pathInput);
                    pathInput.clearFocus();
                }
            }
        });

        LayoutParams btnLp = new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        btnLp.leftMargin = dp(context, 8);
        inputRow.addView(saveBtn, btnLp);

        // History Matcher Bar: Search & Verify 485 Ported History Items with Pictures & Trailers
        LinearLayout historyRow = new LinearLayout(context);
        historyRow.setOrientation(HORIZONTAL);
        historyRow.setGravity(Gravity.CENTER_VERTICAL);
        LayoutParams histRowLp = new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
        histRowLp.topMargin = dp(context, 7);
        addView(historyRow, histRowLp);

        TextView matchHistoryBtn = new TextView(context);
        matchHistoryBtn.setText("Match History (485) · Pictures & Trailers");
        matchHistoryBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        matchHistoryBtn.setTypeface(Typeface.DEFAULT_BOLD);
        matchHistoryBtn.setTextColor(Color.parseColor("#6BFFB8"));
        matchHistoryBtn.setGravity(Gravity.CENTER);
        matchHistoryBtn.setPadding(dp(context, 10), dp(context, 6), dp(context, 10), dp(context, 6));
        GradientDrawable mhBg = new GradientDrawable();
        mhBg.setColor(Color.parseColor("#182B26"));
        mhBg.setCornerRadius(dp(context, 6));
        mhBg.setStroke(dp(context, 1), Color.parseColor("#00C88C"));
        matchHistoryBtn.setBackground(mhBg);
        matchHistoryBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                DownloadHistoryPortDialog.showBrowser(v.getContext());
            }
        });
        LayoutParams mhLp = new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1.0f);
        historyRow.addView(matchHistoryBtn, mhLp);

        TextView restoreBtn = new TextView(context);
        restoreBtn.setText("Sync 485");
        restoreBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        restoreBtn.setTypeface(Typeface.DEFAULT_BOLD);
        restoreBtn.setTextColor(Color.parseColor("#FFD166"));
        restoreBtn.setGravity(Gravity.CENTER);
        restoreBtn.setPadding(dp(context, 10), dp(context, 6), dp(context, 10), dp(context, 6));
        GradientDrawable rsBg = new GradientDrawable();
        rsBg.setColor(Color.parseColor("#2A261B"));
        rsBg.setCornerRadius(dp(context, 6));
        rsBg.setStroke(dp(context, 1), Color.parseColor("#66FFD166"));
        restoreBtn.setBackground(rsBg);
        restoreBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(final View v) {
                v.setEnabled(false);
                Toast.makeText(v.getContext(), "Repairing history, then syncing verified resource IDs and sizes…", Toast.LENGTH_LONG).show();
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        final boolean ok = DownloadHistoryManager.ensureSeeded(v.getContext().getApplicationContext(), true);
                        v.post(new Runnable() {
                            @Override public void run() {
                                v.setEnabled(true);
                                Toast.makeText(v.getContext(), ok
                                        ? "History repaired. Catalog sync continues in the background; view its status in Match History."
                                        : "Could not repair history. Your existing downloads were preserved. Please retry.",
                                        Toast.LENGTH_LONG).show();
                            }
                        });
                    }
                }, "hx-sync-485").start();
            }
        });
        LayoutParams rsLp = new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        rsLp.leftMargin = dp(context, 6);
        historyRow.addView(restoreBtn, rsLp);

        registerInput(pathInput);
    }

    @Override
    public boolean requestChildRectangleOnScreen(View child, android.graphics.Rect rectangle, boolean immediate) {
        // Prevent EditText cursor/focus layout passes from forcing CoordinatorLayout/RecyclerView to scroll back to top
        return false;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (pathInput != null) {
            String dir = getCurrentOutputDir(getContext());
            CharSequence existing = pathInput.getText();
            if (existing == null || !dir.equals(existing.toString())) {
                pathInput.setText(dir);
            }
            pathInput.clearFocus();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        if (pathInput != null && pathInput.getText() != null) {
            String typed = normalizePath(pathInput.getText().toString());
            String current = normalizePath(getCurrentOutputDir(getContext()));
            if (typed.length() > 0 && !typed.equals(current)) {
                applyOutputDirectory(getContext(), typed);
            }
        }
        super.onDetachedFromWindow();
    }

    public static String getRecommendedPublicDir() {
        try {
            File dl = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (dl != null) {
                return new File(dl, "MovieBox").getAbsolutePath();
            }
        } catch (Throwable ignored) {
        }
        return "/storage/emulated/0/Download/MovieBox";
    }

    public static String getDefaultAndroidDataDir(Context context) {
        try {
            if (context != null) {
                File ext = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (ext == null) {
                    ext = context.getFilesDir();
                }
                if (ext != null) {
                    return ext.getAbsolutePath();
                }
            }
        } catch (Throwable ignored) {
        }
        return "/storage/emulated/0/Android/data/com.community.oneroon/files/Download";
    }

    public static String getCurrentOutputDir(Context context) {
        String custom = readMmkvString(MMKV_KEY_ROOT_PATH);
        if (custom != null && custom.trim().length() > 0) {
            return normalizePath(custom);
        }
        if (context != null) {
            try {
                SharedPreferences sp = context.getApplicationContext()
                        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
                String saved = sp.getString(PREF_KEY_CUSTOM_DIR, "");
                if (saved != null && saved.trim().length() > 0) {
                    return normalizePath(saved);
                }
            } catch (Throwable ignored) {
            }
        }
        return getDefaultAndroidDataDir(context);
    }

    public static void syncSavedOutputDir(Context context) {
        FileNameHelper.init(context);
        DownloadHistoryManager.ensureInitializedAsync();
        if (context == null) return;
        try {
            SharedPreferences sp = context.getApplicationContext()
                    .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            String saved = sp.getString(PREF_KEY_CUSTOM_DIR, "");
            if (saved == null || saved.trim().length() == 0) {
                saved = readMmkvString(MMKV_KEY_ROOT_PATH);
            }
            String normalizedCustom = normalizePath(saved);
            String effectiveDir;
            if (normalizedCustom.length() > 0) {
                effectiveDir = normalizedCustom;
                savePrefs(context, effectiveDir);
                writeMmkvPath(effectiveDir, getVideoDownloadDir(effectiveDir));
            } else {
                effectiveDir = getDefaultAndroidDataDir(context);
                writeMmkvPath("", getVideoDownloadDir(effectiveDir));
            }
            ensureDownloadAndSubtitleDirs(effectiveDir);
            refreshDownloadEsHelper(getVideoDownloadDir(effectiveDir));
        } catch (Throwable ignored) {
        }
    }

    public static String getVideoDownloadDir(String baseDir) {
        String norm = normalizePath(baseDir);
        if (norm.length() == 0) return "";
        return new File(norm, "d").getAbsolutePath();
    }

    public static String normalizePath(String rawPath) {
        if (rawPath == null) return "";
        String p = rawPath.trim();
        if (p.length() == 0) return "";
        if (p.startsWith("/sdcard/")) {
            try {
                File ext = Environment.getExternalStorageDirectory();
                if (ext != null) {
                    p = new File(ext, p.substring("/sdcard/".length())).getAbsolutePath();
                }
            } catch (Throwable ignored) {
            }
        } else if ("/sdcard".equals(p)) {
            try {
                File ext = Environment.getExternalStorageDirectory();
                if (ext != null) {
                    p = ext.getAbsolutePath();
                }
            } catch (Throwable ignored) {
            }
        }
        while (p.length() > 1 && p.endsWith("/")) {
            p = p.substring(0, p.length() - 1);
        }
        if (p.length() > 2 && p.endsWith("/d")) {
            p = p.substring(0, p.length() - 2);
        }
        return p;
    }

    public static void ensureDownloadAndSubtitleDirs(String effectiveDir) {
        if (effectiveDir == null || effectiveDir.length() == 0) return;
        try {
            System.setProperty("downloadPath", effectiveDir);
        } catch (Throwable ignored) {
        }
        File baseDir = new File(effectiveDir);
        File videoDir = new File(baseDir, "d");
        File subDir = new File(baseDir, "subtitle");
        File subZipDir = new File(baseDir, "subtitle_zip");
        File synopsisDir = new File(baseDir, SynopsisManager.SYNOPSIS_FOLDER_NAME);
        try {
            baseDir.mkdirs();
            videoDir.mkdirs();
            subDir.mkdirs();
            subZipDir.mkdirs();
            synopsisDir.mkdirs();
        } catch (Throwable ignored) {
        }
        try {
            Class<?> subTaskClass = Class.forName("com.transsion.subtitle_download.task.b");
            try {
                Field bField = subTaskClass.getDeclaredField("b");
                bField.setAccessible(true);
                bField.set(null, subDir.getAbsolutePath());
            } catch (Throwable ignored) {
            }
            try {
                Field cField = subTaskClass.getDeclaredField("c");
                cField.setAccessible(true);
                cField.set(null, subZipDir.getAbsolutePath());
            } catch (Throwable ignored) {
            }
        } catch (Throwable ignored) {
        }
    }

    public static boolean applyOutputDirectory(Context context, String rawPath) {
        String normalized = normalizePath(rawPath);
        String effectiveDir;
        boolean isCustom;
        if (normalized.length() == 0) {
            isCustom = false;
            effectiveDir = getDefaultAndroidDataDir(context);
            savePrefs(context, "");
            writeMmkvPath("", getVideoDownloadDir(effectiveDir));
        } else {
            isCustom = true;
            effectiveDir = normalized;
            File dir = new File(effectiveDir);
            try {
                dir.mkdirs();
            } catch (Throwable ignored) {
            }
            ensureStoragePermissionIfNeeded(context, dir);
            savePrefs(context, effectiveDir);
            writeMmkvPath(effectiveDir, getVideoDownloadDir(effectiveDir));
        }
        ensureDownloadAndSubtitleDirs(effectiveDir);
        refreshDownloadEsHelper(getVideoDownloadDir(effectiveDir));
        updateAllInputs(effectiveDir);

        if (context != null) {
            try {
                String msg = isCustom
                        ? ("Default output directory set to:\n" + effectiveDir)
                        : ("Reset output directory to default:\n" + effectiveDir);
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
            } catch (Throwable ignored) {
            }
        }
        return isCustom;
    }

    private static void savePrefs(Context context, String customDir) {
        if (context == null) return;
        try {
            SharedPreferences sp = context.getApplicationContext()
                    .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            sp.edit().putString(PREF_KEY_CUSTOM_DIR, customDir != null ? customDir : "").apply();
        } catch (Throwable ignored) {
        }
    }

    private static Object getMmkvInstance() {
        try {
            return com.transsion.baselib.report.launch.b.a.b();
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static String readMmkvString(String key) {
        try {
            Object mmkv = getMmkvInstance();
            if (mmkv != null) {
                Method getString = mmkv.getClass().getMethod(
                        "getString", String.class, String.class);
                Object res = getString.invoke(mmkv, key, "");
                return res instanceof String ? (String) res : "";
            }
        } catch (Throwable ignored) {
        }
        return "";
    }

    private static void writeMmkvPath(String customRootPath, String downloadRootPath) {
        try {
            Object mmkv = getMmkvInstance();
            if (mmkv != null) {
                Method putString = mmkv.getClass().getMethod(
                        "putString", String.class, String.class);
                putString.invoke(mmkv, MMKV_KEY_ROOT_PATH, customRootPath);
                putString.invoke(mmkv, MMKV_KEY_DOWNLOAD_ROOT_PATH, downloadRootPath);
                Method putInt = mmkv.getClass().getMethod(
                        "putInt", String.class, int.class);
                putInt.invoke(mmkv, MMKV_KEY_DOWNLOAD_ROOT_PATH_TYPE, Integer.valueOf(1));
            }
        } catch (Throwable ignored) {
        }
    }

    private static void refreshDownloadEsHelper(String effectiveDir) {
        try {
            Class<?> helperClass = Class.forName(
                    "com.transsnet.downloader.manager.DownloadEsHelper");
            Field mField = helperClass.getDeclaredField("m");
            mField.setAccessible(true);
            Object companion = mField.get(null);
            Method aMethod = companion.getClass().getMethod("a");
            Object helper = aMethod.invoke(companion);
            if (helper != null) {
                try {
                    Method xMethod = helperClass.getMethod("X", String.class);
                    xMethod.invoke(helper, effectiveDir);
                } catch (Throwable ignored) {
                }
                try {
                    Method zMethod = helperClass.getMethod("Z", String.class, int.class);
                    zMethod.invoke(helper, effectiveDir, Integer.valueOf(1));
                } catch (Throwable ignored) {
                }
                try {
                    Method iMethod = helperClass.getMethod("i");
                    iMethod.invoke(helper);
                } catch (Throwable ignored) {
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static void ensureStoragePermissionIfNeeded(Context context, File targetDir) {
        if (context == null || targetDir == null) return;
        String path = targetDir.getAbsolutePath();
        if (path.contains("/Android/data/")) return;

        try {
            if (Build.VERSION.SDK_INT >= 30) {
                if (!Environment.isExternalStorageManager() && !canCreateTestFile(targetDir)) {
                    Intent intent = new Intent(
                            Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                            Uri.parse("package:" + context.getPackageName()));
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            } else if (Build.VERSION.SDK_INT >= 23) {
                if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE")
                        != PackageManager.PERMISSION_GRANTED) {
                    Activity act = findActivity(context);
                    if (act != null) {
                        act.requestPermissions(new String[]{
                                "android.permission.READ_EXTERNAL_STORAGE",
                                "android.permission.WRITE_EXTERNAL_STORAGE"
                        }, 4729);
                    }
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static boolean canCreateTestFile(File dir) {
        try {
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File probe = new File(dir, ".mb_probe_" + System.currentTimeMillis());
            if (probe.createNewFile()) {
                probe.delete();
                return true;
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static Activity findActivity(Context context) {
        Context cur = context;
        while (cur instanceof ContextWrapper) {
            if (cur instanceof Activity) {
                return (Activity) cur;
            }
            cur = ((ContextWrapper) cur).getBaseContext();
        }
        return null;
    }

    private static synchronized void registerInput(EditText editText) {
        Iterator<WeakReference<EditText>> it = ACTIVE_INPUTS.iterator();
        while (it.hasNext()) {
            EditText existing = it.next().get();
            if (existing == null || existing == editText) {
                it.remove();
            }
        }
        ACTIVE_INPUTS.add(new WeakReference<EditText>(editText));
    }

    private static synchronized void updateAllInputs(String dir) {
        Iterator<WeakReference<EditText>> it = ACTIVE_INPUTS.iterator();
        while (it.hasNext()) {
            EditText et = it.next().get();
            if (et == null) {
                it.remove();
            } else {
                CharSequence cur = et.getText();
                if (cur == null || !dir.equals(cur.toString())) {
                    et.setText(dir);
                }
                if (et.hasFocus()) {
                    et.setSelection(dir.length());
                }
            }
        }
    }

    private static void hideKeyboard(View v) {
        try {
            InputMethodManager imm = (InputMethodManager) v.getContext()
                    .getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
            }
        } catch (Throwable ignored) {
        }
    }

    private static int dp(Context context, float value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                context.getResources().getDisplayMetrics());
    }
}
