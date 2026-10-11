.class final LX/2067;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final short:[S


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final dialog:Landroid/app/Dialog;

.field private final json:Lorg/json/JSONObject;

.field private final toggle:Landroid/widget/CompoundButton;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0xd

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x1f

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2067;->short:[S

    return-void

    :array_0
    .array-data 2
        0x9c5s
        0x9c8s
        0x8f3s
        0x8f4s
        0x8eas
        0x980s
        0x98fs
        0x985s
        0x993s
        0x98es
        0x988s
        0x985s
        0x9cfs
        0x988s
        0x98fs
        0x995s
        0x984s
        0x98fs
        0x995s
        0x9cfs
        0x980s
        0x982s
        0x995s
        0x988s
        0x98es
        0x98fs
        0x9cfs
        0x9b7s
        0x9a8s
        0x9a4s
        0x9b6s
    .end array-data
.end method

.method constructor <init>(Landroid/app/Activity;Lorg/json/JSONObject;Landroid/widget/CompoundButton;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v4, p4

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2067;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2067;->json:Lorg/json/JSONObject;

    iput-object v3, v0, LX/2067;->toggle:Landroid/widget/CompoundButton;

    iput-object v4, v0, LX/2067;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native coon(Ljava/lang/Object;)Lorg/json/JSONObject;
.end method

.method public static native ncoc(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native nocn()[S
.end method

.method public static native snnn(Ljava/lang/Object;)Landroid/app/Dialog;
.end method

.method public static native snsc()V
.end method


# virtual methods
.method public native onClick(Landroid/view/View;)V
.end method
