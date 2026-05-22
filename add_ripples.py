import re

file_path = r"c:\Users\dhipt\StudioProjects\MyOrdersApp\app\src\main\res\layout\item_order.xml"
with open(file_path, "r", encoding="utf-8") as f:
    content = f.read()

# Add ripple effect to buttons
content = content.replace('android:id="@+id/btnInvoice"', 'android:id="@+id/btnInvoice"\n                android:clickable="true"\n                android:focusable="true"\n                android:foreground="?android:attr/selectableItemBackground"')
content = content.replace('android:id="@+id/btnBookAgain"', 'android:id="@+id/btnBookAgain"\n                android:clickable="true"\n                android:focusable="true"\n                android:foreground="?android:attr/selectableItemBackground"')

with open(file_path, "w", encoding="utf-8") as f:
    f.write(content)

# Also update the Tabs to have ripple
activity_path = r"c:\Users\dhipt\StudioProjects\MyOrdersApp\app\src\main\res\layout\activity_main.xml"
with open(activity_path, "r", encoding="utf-8") as f:
    activity_content = f.read()

activity_content = activity_content.replace('android:text="@string/tab_completed"', 'android:text="@string/tab_completed"\n                        android:clickable="true"\n                        android:focusable="true"\n                        android:background="?android:attr/selectableItemBackground"')
activity_content = activity_content.replace('android:text="@string/tab_cancelled"', 'android:text="@string/tab_cancelled"\n                        android:clickable="true"\n                        android:focusable="true"\n                        android:background="?android:attr/selectableItemBackground"')
activity_content = activity_content.replace('android:text="@string/tab_booked_again"', 'android:text="@string/tab_booked_again"\n                        android:clickable="true"\n                        android:focusable="true"\n                        android:background="?android:attr/selectableItemBackground"')
activity_content = activity_content.replace('android:text="@string/tab_all_orders"', 'android:text="@string/tab_all_orders"\n                        android:clickable="true"\n                        android:focusable="true"')

# Fab
activity_content = activity_content.replace('android:id="@+id/fabHelp"', 'android:id="@+id/fabHelp"\n        android:clickable="true"\n        android:focusable="true"\n        android:foreground="?android:attr/selectableItemBackground"')

with open(activity_path, "w", encoding="utf-8") as f:
    f.write(activity_content)
