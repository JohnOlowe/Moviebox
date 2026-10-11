.class final LX/2070;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# static fields
.field private static final short:[S


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final dialog:Landroid/app/Dialog;

.field private final webView:Landroid/webkit/WebView;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x1a

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0xb

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2070;->short:[S

    return-void

    :array_0
    .array-data 2
        0xa64s
        0xa67s
        0xa6as
        0xa70s
        0xa71s
        0xa3fs
        0xa67s
        0xa69s
        0xa64s
        0xa6bs
        0xa6es
    .end array-data
.end method

.method constructor <init>(Landroid/webkit/WebView;Landroid/app/Activity;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2070;->webView:Landroid/webkit/WebView;

    iput-object v2, v0, LX/2070;->activity:Landroid/app/Activity;

    iput-object v3, v0, LX/2070;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native cccn(Ljava/lang/Object;)Landroid/webkit/WebView;
.end method

.method public static native cnnn(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native nscc(Ljava/lang/Object;Ljava/lang/Object;)V
.end method

.method public static native ocns()[S
.end method

.method public static native scco(Ljava/lang/Object;)Landroid/app/Dialog;
.end method


# virtual methods
.method public native onDismiss(Landroid/content/DialogInterface;)V
.end method
