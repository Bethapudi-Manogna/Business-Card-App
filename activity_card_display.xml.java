#activity_card_display.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:background="#D8E6D4"
    android:padding="24dp">

    <!-- Logo -->
    <ImageView
        android:id="@+id/logoImage"
        android:layout_width="100dp"
        android:layout_height="100dp"
        android:src="@drawable/android_logo"
        android:contentDescription="@string/logo_desc"
        android:layout_marginBottom="16dp" />

    <!-- Name -->
    <TextView
        android:id="@+id/viewName"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Bethapudi Manogna"
        android:textSize="22sp"
        android:textStyle="bold"
        android:textColor="#000000"
        android:layout_marginBottom="4dp" />

    <!-- Title -->
    <TextView
        android:id="@+id/viewTitle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Android Developer Extraordinaire"
        android:textSize="16sp"
        android:textColor="#2E8B57"
        android:layout_marginBottom="12dp" />

    <!-- Divider -->
    <View
        android:layout_width="200dp"
        android:layout_height="1dp"
        android:background="#A0A0A0"
        android:layout_marginBottom="12dp" />

    <!-- Phone -->
    <TextView
        android:id="@+id/viewPhone"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="📞 +11 444 555 666"
        android:textSize="14sp"
        android:layout_marginBottom="6dp" />

    <!-- Twitter -->
    <TextView
        android:id="@+id/viewTwitter"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="🐦 @AndroidDev"
        android:textSize="14sp"
        android:layout_marginBottom="6dp" />

    <!-- Email -->
    <TextView
        android:id="@+id/viewEmail"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="✉️ manogna@android.com"
        android:textSize="14sp" />

</LinearLayout>